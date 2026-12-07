class Solution {
    public static int nth(int col,int row){
        long res=1;
        for(int i=0;i<col;i++){
            res=res*(row-i);
            res=res/(i+1);
        }
        return (int) res;
    }
    public List<Integer> getRow(int rowIndex) {
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<=rowIndex;i++){
            list.add(nth(i,rowIndex));
        }
        return list;
    }
}