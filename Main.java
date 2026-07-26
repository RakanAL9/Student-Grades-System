import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner in = new Scanner(System.in);
        System.out.println("---Studen grade entry system---");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter the student's grade:");
            arr[i] = in.nextInt();
        }
        System.out.println("Show result :");

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("sum :" + sum);
        int maxNumber=arr[0];
        for (int i=0;i<arr.length;i++){
            if (arr[i]>maxNumber){
               maxNumber=arr[i];
            }
        }
        System.out.println("The max number is :" +maxNumber);
        double avr=sum/arr.length;
        System.out.println("the avr is :" + avr);

        boolean found=false;
        for(int i=0; i<arr.length;i++){
            if(arr[i]==3){
                System.out.println("the number is here !!!");
                found=true;
                break;
            }
        }
        if(found==false){
            System.out.println("the number is not here!!!");
        }

    }
}



