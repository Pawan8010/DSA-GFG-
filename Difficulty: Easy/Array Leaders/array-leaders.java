class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        // code here
        
        ArrayList<Integer>list=new ArrayList<>();
        
        int n=arr.length;
        // innitilized the int min
        int min= Integer.MIN_VALUE;
        
        // travers loop rom the back
        for(int i=n-1;i>=0;i--){
            if(arr[i]>=min){
                list.add(arr[i]);
                min=arr[i];
            }
        }
        
        
        // i id any elemt is gresder that the int min that is leader
        Collections.sort(list, Collections.reverseOrder());
        return list;
    }
}
