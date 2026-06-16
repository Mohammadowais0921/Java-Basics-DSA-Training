 class SortingExample {
    public static void selectionSort(int[] arr){
          int min_ind,temp;
         for(int i=0;i<arr.length;i++){ 
            min_ind=i;
            for(int j=i-1;j<arr.length;j++){
                 if(arr[j]<arr[min_ind]){
                     min_ind=j;
                 }
            }
            temp=arr[i];
            arr[i]=arr[min_ind];
            arr[min_ind]=temp;
         }
        }
 public static void main(String[] args) {
    int[] arr={5,2,3,1};
    selectionSort(arr);
    for(int ele:arr){
         System.out.println(ele+" ");
    }
 }
}
