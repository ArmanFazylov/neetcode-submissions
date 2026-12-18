// solution using sorting, stacks
// main idea: https://www.youtube.com/shorts/RjQhWV9DOr8
// compose data pieces to list of Pairs
// sort by distance to target
// start from rear, calculate time () left to reach target
// keep times in stack, if time is less than peek(), then merge to fleet
// time: O(nlogn), space: O(n)

/*
edge case
    target=10
position=[6,8]
speed=[3,2]

*/

class Solution {

    private record Pair(
        int idx,
        int speed
    ){}

    public int carFleet(int target, int[] position, int[] speed) {
        List<Pair> list = new ArrayList<>();
        for (int i = 0; i < position.length; i++) {
            list.add(new Pair(position[i], speed[i]));
        }

        // sort from furthest to nearest to target
        Collections.sort(list, (x,y) -> x.idx - y.idx);

        // start from the back and calculate time left: remaining dist / speed
        Stack<Double> fleet = new Stack<>();
        for (int i = list.size() - 1; i >= 0; i--) {
            // caveat: division should be precise
            double time = (target - list.get(i).idx) * 1.0 / list.get(i).speed;
            if (!fleet.isEmpty()) {
                double prev = fleet.peek();
                if (time > prev) {
                    fleet.push(time);
                }
            } else {
                fleet.push(time);
            }
        }
        return fleet.size();
    }
}


/*
    position = [4,1,0,7], 
       speed = [2,2,1,1],   t = 10
                3h 9h 10h 3h


*/