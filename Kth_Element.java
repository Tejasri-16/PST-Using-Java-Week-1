public class Kth_Element {
    public static void main(String[]args){
        int[]arr={7,10,4,3,20,15};
        int k=3;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
                i=-1;
            }
        }
        System.out.println("Kthsmallestelementis:"+arr[k-1]);
    }
}
