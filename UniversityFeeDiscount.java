public class UniversityFeeDiscount {
    public static void main(String[] args) {
        
        int fee = 125000;
        int discountPercent = 10;
        
        double discount = (fee * discountPercent) / 100.0;   // Calculating discount
        double finalFee = fee - discount;                    // Discounted fee
        
        System.out.println("The discount amount is INR " + discount + 
                           " and final discounted fee is INR " + finalFee);
    }
}