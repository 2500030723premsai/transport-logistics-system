package skill1;

import java.util.Scanner;

public class skill1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 Scanner sc =new Scanner(System.in);
  System.out.println("enter the Price = ");
       double amount = sc.nextDouble();
       System.out.println("enter the gst percent =");
       double gst=sc.nextDouble();
       System.out.println("enter the Discount = ");
       double discount= sc.nextDouble();
        // discount calculate 
       
       double discountamount= (amount*discount)/100;
       double  priceafterdiscount=  amount - discountamount;
       
       // GST calculate 
       double gstamount=(priceafterdiscount * gst);
       double finalprice=priceafterdiscount + gst;
       System.out.println("Your Price After Discount:"+priceafterdiscount);
       System.out.println("GST:"+gstamount);
       System.out.println("Total Bill : " +finalprice);
       
       
       
       
	}

}
