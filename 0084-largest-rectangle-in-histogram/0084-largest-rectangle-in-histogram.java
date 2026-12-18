class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
       
        //calculating smallest nearest right value;
        Stack<Integer> st = new Stack<>();
        int[] right = new int[heights.length];

        for (int i=heights.length-1 ; i>=0 ; i--){
            while (!st.isEmpty() && heights[st.peek()]>=heights[i]){
                st.pop();
            }
            if (st.isEmpty()){
                right[i] = heights.length;
            }
            else{
                right[i] = st.peek();
            }
            st.push(i);



        }
        st.clear();


        int[] left = new int[heights.length];

        for (int i=0 ; i<heights.length ; i++){
            while (!st.isEmpty() && heights[st.peek()]>=heights[i]){
                st.pop();
            }
            if (st.isEmpty()){
                left[i] = -1;
            }
            else{
                left[i] = st.peek();
            }
            st.push(i);
        }

        for (int i=0 ; i<heights.length ; i++){
            int width = right[i]-left[i] - 1;
            int area = heights[i]*width;
            maxArea = Math.max(area, maxArea);
            
        }
        return maxArea;


            

    
        
    }
}