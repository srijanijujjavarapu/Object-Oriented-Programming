import java.util.Scanner;
public class SimpleInterest{
    public static void main(String[] args){
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the Principle amount:");
        double principleAmt = Myobj.nextDouble();
        System.out.println("Enter the Rate of Interest:");
        double rateofinterest = Myobj.nextDouble();
        System.out.println("Enter the Time in years:");
        double time= Myobj.nextDouble();
        double simple_interest = (principleAmt*rateofinterest*time)/100;
        System.out.println("Simple Interest:" + simple_interest);
        System.out.println("Enter Compounding periods per year:");
        double n=Myobj.nextDouble();
        double final_amt=principleAmt*Math.pow(1+(rateofinterest/n),n*time);
         System.out.println("Compound Interest:" +final_amt );
        Myobj.close();
    }
}