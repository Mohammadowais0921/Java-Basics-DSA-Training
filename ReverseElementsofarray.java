 class ReverseElementsofarray {
    public static void main(String args[]){
        int[] arr={4,6,12,89,45,34};
        System.out.println("The Array Elements are:");  
        for(int i=arr.length-1;i>=0;i--){
            System.out.println("The Reverse Element of index " + i + " is : "+arr[i]);

         }
    }
}
