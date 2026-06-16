 class FindingMissingElement {
    public static void main(String[] args) {
        int [] arr={7,4,1,3,5,2};
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
             if(arr[i]>max){
                max=arr[i];
             }
             int sum_natural=max*(max+1)/2;
             int sum_array=0;
                for(int ele:arr){
                    sum_array+=ele;
                }
                System.out.println("The Missing Element is: " + (sum_natural-sum_array));
            }
        }
}
