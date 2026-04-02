import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //Q1
        System.out.println("please enter the first number: ");
        int num1 = input.nextInt();
        System.out.println("please enter the second number: ");
        int num2 = input.nextInt();

        System.out.println( num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println( num1 + " - " + num2 + " = " + (num1 - num2));
        System.out.println( num1 + " * " + num2 + " = " + (num1 * num2));
        System.out.println( num1 + " / " + num2 + " = " + (num1 / num2));
        System.out.println( num1 + " % " + num2 + " = " + (num1 % num2));

        //Q2
        System.out.println("enter a number to get its multiplication: ");
        int multiplicationNumber = input.nextInt();

        for (int i = 1; i <= 10; i++){
            int total = multiplicationNumber * i;
            System.out.println(multiplicationNumber +" * " + i + " = " + total);
        }

        //Q3
        System.out.println("please enter the radius: ");
        double radius = input.nextDouble();
        double areaOfCircle = Math.PI * radius * radius;
        double perimeterOfCircle = 2 * Math.PI * radius;
        System.out.println("perimeter is: " + perimeterOfCircle);
        System.out.println("area is: " + areaOfCircle);

        //Q4
        System.out.println("Enter the count of number: ");
        int count = input.nextInt();
        int loop = 1;
        double totalAvg = 0;
        double total = 0;
        while (loop <= count){
            System.out.println("Enter an integer: ");
            int numbers = input.nextInt();
            total += numbers;
            loop++;
        }
        totalAvg = total / count;
        System.out.println("the average is: " + totalAvg);

        //Q5
        System.out.println("enter the first integer: ");
        int fNum = input.nextInt();
        System.out.println("enter the second integer: ");
        int secNum = input.nextInt();
        System.out.println("enter the third integer: ");
        int thirdNum = input.nextInt();
        int sumOfNum = fNum + secNum;
        boolean isEqual = sumOfNum == thirdNum; // this is new way to use a condition without an if else
        // if the two numbers is equal it will become true if not it will be false
        System.out.println("the result: " + isEqual);

        //Q6
        System.out.println("enter a word: ");
        String word = input.nextLine();
        for (int i = word.length() -1 ; i >= 0; i--){
            char a = word.charAt(i);
            System.out.print(a);
        }

        //Q7
        System.out.println("enter a number: ");
        int checkNum = input.nextInt();
        if (checkNum % 2 == 0){
            System.out.println("the number is even");
        } else {
            System.out.println("the number is odd");
        }

        //Q8
        System.out.println("enter temperature in Centigrade: ");
        double cTemp = input.nextFloat();
        double fTemp = (cTemp * 1.8) + 32;
        System.out.println("Temperature in Fahrenheit is: " + fTemp);

        //Q9
        System.out.println("please enter a String: ");
        String str = input.nextLine();
        System.out.println("enter a number: ");
        int numOfIndex = input.nextInt();
        for (int i = 0; i <=10;i++){
            // this loop to make the use enter again if he entered more than the length of the String
            if (numOfIndex > str.length()-1) {
                System.out.println("dont enter more than: " + (str.length()-1));
                System.out.println("try enter again");
                numOfIndex = input.nextInt();
            } else {
                break;
            }
        }
        System.out.println(str.charAt(numOfIndex));

        //Q10
        System.out.println("enter the height: ");
        double height = input.nextDouble();
        System.out.println("enter the width: ");
        double width = input.nextDouble();

        double areaOfRect = width * height;
        double perimeterOfRect = 2 * (width + height);
        System.out.println("the area is: " + areaOfRect);
        System.out.println("the perimeter is: " + perimeterOfRect);

        //Q11
        System.out.println("enter the first number: ");
        int fNumToCompare = input.nextInt();
        System.out.println("enter the second number");
        int secNumToCompare = input.nextInt();

        if (fNumToCompare != secNumToCompare) {
            System.out.println(fNumToCompare + " != " + secNumToCompare);
        }
        if (fNumToCompare < secNumToCompare){
            System.out.println(fNumToCompare + " < " + secNumToCompare);
        }
        if (fNumToCompare <= secNumToCompare){
            System.out.println(fNumToCompare + " <= " + secNumToCompare );
        }
        if (fNumToCompare > secNumToCompare) {
            System.out.println(fNumToCompare + " > " + secNumToCompare);
        }
        if (fNumToCompare >= secNumToCompare) {
            System.out.println(fNumToCompare + " >= " + secNumToCompare);
        }

        //Q12
        System.out.println("enter seconds: ");
        int enteredSeconds = input.nextInt();

        int hours = enteredSeconds / 3600;
        int minutes = (enteredSeconds % 3600) / 60;
        int seconds = enteredSeconds % 60;

        System.out.println(hours + ":" + minutes + ":" + seconds);


        //Q13
        System.out.println("enter the first number: ");
        int number1 = input.nextInt();
        System.out.println("enter the second number: ");
        int number2 = input.nextInt();
        System.out.println("enter the third number: ");
        int number3 = input.nextInt();
        System.out.println("enter the forth number: ");
        int number4 = input.nextInt();

        if (number1 == number2 && number2 == number3 && number3 == number4){
            System.out.println("the numbers are equal");
        } else {
            System.out.println("the numbers are not equal!");
        }

        //Q14
        System.out.println("enter a number: ");
        int checkedNum = input.nextInt();
        if (checkedNum == 0){
            System.out.println("the number is zero");
        } else if (checkedNum < 0){
            System.out.println("the number is negative");
        } else {
            System.out.println("the number is positive");
        }

        //Q15
        int negCounter = 0, posCounter = 0, zeroCounter = 0;
        while(true){
            System.out.println("enter numbers as many as you want ( enter -1 to exit ): ");
            int num = input.nextInt();
            if (num == -1){
                break;
            }
            if (num == 0){
                zeroCounter++;
            } else if (num < 0) {
                negCounter++;
            } else {
                posCounter++;
            }
        }
        System.out.println(posCounter + " positives");
        System.out.println(zeroCounter + " zeros");
        System.out.println(negCounter + " negatives");

       //Q16
        System.out.println("enter a number: ");
        int numbToReverse = input.nextInt();
        int reverseNumber =0;
        int reminder;
        while (numbToReverse > 0) {
            reminder = numbToReverse % 10;
            reverseNumber = (reverseNumber * 10) + reminder;
            numbToReverse = numbToReverse / 10;
        }
        System.out.println(reverseNumber);

        //Q17
        System.out.println("how many number you want to enter? ");
        int counts = input.nextInt();
        System.out.println("enter a number: ");
        long number = input.nextInt();
        long largestNum = number, smallestNum = number;

        for (int i = 1; i <= counts; i++){
            System.out.println("enter a number: ");
            number = input.nextInt();
            if (number > largestNum){
                largestNum = number;
            } else if (number < smallestNum){
                smallestNum = number;
            }
        }
        System.out.println("the largest number is: " + largestNum);
        System.out.println("the smallest number is: " + smallestNum);

        //Q18
        System.out.println("please enter a sentence: ");
        String sentence = input.nextLine();
        int letterCounter = 0;
        int j = 0;
        while (j < sentence.length()){
            if (sentence.charAt(j) == 'a') {
                letterCounter++;
            }
            j++;
        }
        System.out.println("number of a's: " + letterCounter);

    }
}
