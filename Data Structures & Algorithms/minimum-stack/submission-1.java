class MinStack {
    private List<Integer> mins;
    private List<Integer> stack;

    public MinStack() {
        mins = new ArrayList<>();
        stack = new ArrayList<>();
    }

    public void push(int val) {
        stack.add(val);
        // caveat: always push to mins too (can be repeated!)
        // so it is prefixMax
        if (mins.size() == 0)
            mins.add(val);
        else {
            Integer min = Math.min(mins.get(mins.size() - 1), val);
            mins.add(min);
        }
    }

    public void pop() {
        stack.remove(stack.size() - 1);
        mins.remove(mins.size() - 1);
    }

    public int top() {
       return stack.get(stack.size() - 1);
    }

    public int getMin() {
        if (mins.size() == 0) return 0;
        return mins.get(mins.size() - 1);
    }
}
