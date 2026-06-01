import java.util.*;
class CurrencyConvertor{
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("----CURRENCY CONVERTOR----");
    System.out.println("1. INR");
    System.out.println("2. USD");
    System.out.println("3. EUR");
    System.out.println("Enter Amount: ");
    double amount = sc.nextDouble();
    System.out.println("Convert amount from (1-3):");
    int from = sc.nextInt();
    System.out.println("Convert amount to (1-3):");
    int to = sc.nextInt();
    double result = 0;
    if(from == 1 && to == 2){
        result = (amount/83);
    }else if(from == 1 &&  to==3){
        result = (amount/90);
    }
    else if(from ==2 && to==1){
        result = (amount*83);
    }else if(from == 2 && to ==3){
        result = (amount*0.92);
    }
    else if(from == 3 && to == 1){
        result = (amount*90);
    }else if(from == 3 && to == 2){
        result =(amount*1.09);
    }
    else if(from == to){
        result = amount;
    }
    System.out.println("Result Amount ="+result);
}
}
