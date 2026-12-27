import java.util.Scanner;
class Receipt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Restaurant Name
        System.out.println("Enter Restaurant Name: ");
        String restaurantName = input.nextLine();
        //Number of Friends
        System.out.println("Enter Number of Friends: ");
        int numberOfFriends = input.nextInt();
        //Tip percentage
        System.out.println("Enter Tip Percentage: ");
        double tipPercentage = input.nextDouble();
        //Total Bill Amount
        System.out.println("Enter Total Bill Amount: ");
        double totalBillAmount = input.nextDouble();
        //Calculate Tip Amount
        double tipAmount = (tipPercentage / 100) * totalBillAmount;
        //Calculate Total Amount
        double totalAmount = totalBillAmount + tipAmount;
        //Calculate Amount Per Person
        double amountPerPerson = totalAmount / numberOfFriends;
        if(tipPercentage<0 || tipPercentage>100 || numberOfFriends <= 0 || totalBillAmount < 0){
            System.out.println("Invalid input values. Please enter valid values.");
            return;
        }
        System.out.println("------Bill Receipt------");
        System.out.println("Restaurant Name: " + restaurantName);
        System.out.println("Number of Friends: " + numberOfFriends);
        System.out.println("Tip Percentage: " + tipPercentage + "%");
        System.out.println("Total Bill Amount: $" + totalBillAmount);
        System.out.println("Tip Amount: $" + tipAmount);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("Amount Per Person: $" + amountPerPerson);
    }}
    

