class Solution {
    public boolean checkValidCuts(int n, int[][] rectangles) {
        Arrays.sort(rectangles, (a, b) -> Integer.compare(a[0], b[0]));
        

        int start = rectangles[0][0];
        int end = rectangles[0][2];
        
        List<int[]> list = new ArrayList<>();

        for(int i =1; i<rectangles.length; i++){
            int x_start = rectangles[i][0];
            int x_end = rectangles[i][2];
            if( end > x_start){
                end = Math.max(end, x_end);
            }
            else{
                list.add(new int[]{start, end});
                start = x_start;
                end = x_end;
            }
        }
        list.add(new int []{start, end});
        if(list.size()>=3){
            return true;
        }
        
        Arrays.sort(rectangles, (a, b) -> Integer.compare(a[1], b[1]));

        int start2 = rectangles[0][1];
        int end2 = rectangles[0][3];
        
        List<int[]> list2 = new ArrayList<>();

        for(int i =1; i<rectangles.length; i++){
            int y_start = rectangles[i][1];
            int y_end = rectangles[i][3];
            if( end2 > y_start){
                end2 = Math.max(end2, y_end);
            }
            else{
                list2.add(new int[]{start2, end2});
                start2 = y_start;
                end2 = y_end;
            }
        }
        list2.add(new int []{start2, end2});
        if(list2.size()>=3 ){
            return true;
        }
        return false;
         
    }
}