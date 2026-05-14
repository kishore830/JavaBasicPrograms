public class LargestSmallest {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,100,70,16};

        int largest = arr[0];
        int smallest = arr[0];

        for (int num: arr){
            if (num > largest){
                largest = num;
            }

            if (num < smallest){
                smallest = num;
            }
        }
        System.out.println(largest);
        System.out.println(smallest);

    }
}
