import java.util.Scanner;
import java.util.Random;


public class main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        //task 1
        int datapoints[] = new int[100];

        //task 2
        Random rand = new Random();
        for (int i = 0; i < datapoints.length; i++) {
            datapoints[i] = rand.nextInt(100) + 1;
            System.out.println(datapoints[i]);
        }

        //task 3
        for (int i = 0; i < datapoints.length; i++) {
            System.out.printf("%d | ", datapoints[i]);
        }


        //task 4
        int sum = 0;
        for (int i = 0; i < datapoints.length; i++) {
            sum += datapoints[i];
        }
        int average = sum / datapoints.length;
        System.out.println("The average of the datapoints is: " + average);
        System.out.println("The sum of the datapoints is: " + sum);


        //task 5

        int num = safeinput.getRangedInt(in, "Enter a number between 1 and 100 ", 1, 100);
        int count = 0;

        //task 6
        for(int i=0;i<datapoints.length;i++){
            if(datapoints[i] == num){
                count++;
            }
        }


        System.out.println("The number " + num + " appears " + count + " times in the datapoints array.");

        //task 7

        boolean found = false;
        int seven = safeinput.getRangedInt(in, "Enter a number between 1 and 100 ", 1, 100);
        for(int i=0;i<datapoints.length;i++) {
            if (datapoints[i] == seven) {
                System.out.println("The number " + seven + " appears at index " + i);
                found = true;
                break;

            }

        }
        if (!found){
            System.out.println("The number " + seven + " was not found in the datapoints array.");
        }


        //task 8

        int maxIndex = datapoints[0];
        int minIndex = datapoints[0];

        for (int i = 0; i < datapoints.length; i++) {

            for (int j = i + 1; j < datapoints.length; j++) {
                if (datapoints[i] > datapoints[j]) {
                    maxIndex = i;
                }
                if (datapoints[i] < datapoints[j]) {
                    minIndex = i;
                }
            }

        }
        System.out.println("The maximum value in the datapoints array is: " + datapoints[maxIndex] + " at index " + maxIndex);
        System.out.println("The minimum value in the datapoints array is: " + datapoints[minIndex] + " at index " + minIndex);



        //task 9
        System.out.println("The average of the datapoints is: " + getAverage(datapoints));



    }


    public static double getAverage(int values[])
    {
        int sum = 0;
        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }
        return (double) sum / values.length;
    }
    }


