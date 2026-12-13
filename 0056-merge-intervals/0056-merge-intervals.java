class Solution {
    public int[][] merge(int[][] intervals) {
        
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        Arrays.sort(intervals, (a,b)-> Integer.compare(a[0],b[0]));
        int nr=intervals[0][1];
        int nl = intervals[0][0];
        for(int i=1;i<intervals.length;i++){
            int j = intervals[i][0];
            if(j<=nr){
                 nl = Math.min(nl,j);
                 nr = Math.max(nr,intervals[i][1]);
            }
            else{
                ArrayList<Integer> al2= new ArrayList<>();
                al2.add(nl);
                al2.add(nr);
                al.add(al2);
                nl=intervals[i][0];
                nr=intervals[i][1];

            }
        }
        ArrayList<Integer> al2= new ArrayList<>();
                al2.add(nl);
                al2.add(nr);
                al.add(al2);
        int[][] res = new int[al.size()][2];
        for(int i=0;i<al.size();i++){
            res[i][0] = al.get(i).get(0);
            res[i][1] = al.get(i).get(1);
        }
        return res;
    }
}