class Billing{

     static void generateBilling(double price,int quantity)
        {
            System.out.println("Billing is :"+(price*quantity));
        }
        // return type and parameter
    static double generateBilling(int quantity, double price)
    {
        return quantity*price;
    }


    static double generateBilling(int price)
    {
        return price/100*12;

    }
    
    public static void main(String[] args){
        // no return type and parameter
       

        generateBilling(5.0,10);
     

          
        System.out.println(generateBilling(10, 5.0));

        System.out.println(generateBilling(1000));
    }
}
