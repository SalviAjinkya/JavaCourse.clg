public class ArrSumMax {
    public static void main(String[] args) {
        maxNum();
        System.out.println("max: "+ maxNum());
        sumNum();
        System.out.println("sum: "+ sumNum());
    }

    public static int sumNum() {
        int arr[]={10, 20, 30, 40, 50};
        int sum=0;
        for(int i = 0; i < arr.length; i++ ) {
            sum += arr[i];
        }
        return sum;
}

    public static int maxNum() {
        int arr[]={10, 20, 30, 40, 50};
        int max=arr[0];
        for(int i = 0; i < arr.length; i++ ) {
            if (arr [i]>max){
                max = arr[i];
            }
        }
        return max;
    }
}
