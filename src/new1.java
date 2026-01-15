import java.util.Scanner;

public class new1 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Eter a number :");
        int num = scanner.nextInt();
        if(num >0 && num <10){

        switch (num) {
            case 1:
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("Four");
                break;
            case 5:
                System.out.println("Five");
                break;
            case 6:
                System.out.println("Six");
                break;
            case 7:
                System.out.println("Seven");
                break;
            case 8:
                System.out.println("Eight");
                break;
            case 9:
                System.out.println("Nine");
                break;

        }
        }else if(num>=10&&num<20){
            switch (num){
                case 10:
                    System.out.println("Ten");
                    break;
                case 11:
                    System.out.println("Elevent");
                    break;
                case 12:
                    System.out.println("Twelve");
                    break;
                case 13:
                    System.out.println("Thirteen");
                    break;
                case 14:
                    System.out.println("Fourteen");
                    break;
                case 15:
                    System.out.println("Fifteen");
                    break;
                case 16:
                    System.out.println("Sixteen");
                    break;
                case 17:
                    System.out.println("Seventeen");
                    break;
                case 18:
                    System.out.println("Eighteen");
                    break;
                case 19:
                    System.out.println("Nineteen");
                    break;

            }

        }else if(num>=20 && num <100){
            int tens = num/10;
            int ones = num % 10;
            String tensString = "";
            String[] onesNames = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};

            switch (tens){
                case 2:
                    tensString ="Twenty";
                    break;
                case 3:
                    tensString ="Thirty";
                    break;
                case 4:
                    tensString ="Forty";
                    break;
                case 5:
                    tensString ="Fifty";
                    break;
                case 6:
                    tensString ="Sixty";
                    break;
                case 7:
                    tensString ="Seventy";
                    break;
                case 8:
                    tensString ="Eighty";
                    break;
                case 9:
                    tensString ="Ninety";
                    break;
            }
            if(ones ==0){
                System.out.println(tensString);
            }else{
                System.out.println(tensString + "-"+onesNames[ones]);
            }
        }else{
            System.out.println(" out of ability");

        }

    }
}
