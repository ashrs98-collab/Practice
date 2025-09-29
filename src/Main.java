public class Main {
    public static void main(String[] args) {

        int[] array = new int[10];
        for (int i = 1; i < array.length; i++) array[i] = i;

        int sum = 0;
        int count = 0;
        int max = array[0];
        int min = array[0];

        // ONE pass over the array
        for (int i = 0; i < array.length; i++) {
          sum += array[i];  // TODO: add to sum
          count ++;  // TODO: increment count
           if(array[i]> max){
               max= array[i];// TODO: update max if needed
           }
            if (array[i]<min){
                min = array[i];// TODO: update min if needed
            }
        }

        double avg = (double) sum / (double) count;

        System.out.println("Sum = " + sum);
        System.out.println("Count = " + count);
        System.out.println("Average = " + avg);
        System.out.println("Max = " + max);
        System.out.println("Min = " + min);






    }
}







