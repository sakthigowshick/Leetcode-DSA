class StockSpanner {
    Stack<int[]> st;
    int day;

    public StockSpanner() {
        st=new Stack<>();
        day=-1;
    }
    
    public int next(int price) {
        day++;
        while(!st.isEmpty() && st.peek()[1]<=price)
        {
            st.pop();
        }
        int span;
        if(st.isEmpty())
        {
            span=day+1;
        }
        else
        {
            span=day-st.peek()[0];
        }
        st.push(new int[]{day,price});
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */