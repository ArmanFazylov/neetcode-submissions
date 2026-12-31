/*
    optimal solution using binary search on partitions
    key ideas:
    - How many elements should I take from the smaller array to construct the correct left half?
    - partitions 1&2 = how many elements can you take form left and right sides
    - part1 — how many elements to take from the first array.
    - part2 — how many remaining elements to take from the second array.
    - Four boundary elements — to verify ordering.
    - Binary search — to adjust how many elements you take.
    - half represents the required total number of elements in the left partition.
    -l and r represent the minimum and maximum possible number of elements we can take from nums1 to form the left half. Initially, we can take anywhere from zero elements to all elements of nums1.

    Meaning of every variable
Variable	Meaning
total	Total number of elements in both arrays
half	Required number of elements in the combined left partition
l	Minimum candidate number of elements to take from nums1
r	Maximum candidate number of elements to take from nums1
part1	Number of elements we are currently taking from nums1
part2	Number of elements we must take from nums2

so, let's rename as counts


Could we use total / 2 instead?
Yes! But then the right partition would contain the extra element, and we would need to change how we calculate the odd median.
	(total + 1) / 2	total / 2
Extra element when odd	Left partition	Right partition
Odd median	Math.max(left1, left2)	Math.min(right1, right2)
Even median	Average of boundaries	Average of boundaries
Both approaches are equally correct.

In fact, this is exactly why the Python solution you shared earlier uses total // 2 and returns min(Aright, Bright) for an odd total.

time: O(log(min(m,n))), space: O(1)

*/
class Solution {
    //
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) 
            return findMedianSortedArrays(nums2, nums1);

        int totalCount = nums1.length + nums2.length; // 9.                     10
        int halfCount = (totalCount + 1) / 2;              // 4, but +1 will make 5  5

        // work with smaller array
        int minCount = 0;
        int maxCount = nums1.length;

        while (minCount <= maxCount) {
            // Number of elements to take from each array
            int pick1 = minCount + (maxCount - minCount) / 2;
            int pick2 = halfCount - pick1;

            // boundary values to the left and right of picks
            // pick nothing then left is inf, or pick x, the value to the left is [x-1]
            int toTheLeftOfPick1 = pick1 == 0 ? Integer.MIN_VALUE : nums1[pick1 - 1];
            // pick all then right is inf, or pick x, the idx to right of pick is x
            int toTheRightOfPick1 = pick1 == nums1.length ? Integer.MAX_VALUE : nums1[pick1];

            int toTheLeftOfPick2 = pick2 == 0 ? Integer.MIN_VALUE : nums2[pick2 - 1];
            int toTheRightOfPick2 = pick2 == nums2.length ? Integer.MAX_VALUE : nums2[pick2];

            // validate againts rules (only nums1 matters)
            // (tail of 1 should be < head of 2, tail of 2 < of head of 1)
            if (toTheLeftOfPick1 <= toTheRightOfPick2 && toTheLeftOfPick2 <= toTheRightOfPick1) {
                // ensure even odd
                if (totalCount % 2 == 1) 
                    // return max of left partition
                    return Math.max(toTheLeftOfPick1, toTheLeftOfPick2);
                // return average of max of leftside and min of rightside
                return ((double) Math.max(toTheLeftOfPick1, toTheLeftOfPick2) + Math.min(toTheRightOfPick1, toTheRightOfPick2)) / 2;
            // first array 
            } else if (toTheLeftOfPick1 > toTheRightOfPick2) {
                // Took too many elements from nums1
                maxCount = pick1 - 1;
            } else {
                // Took too few elements from nums1
                minCount = pick1 + 1;
            }
        }
        return -1;
    }
}
