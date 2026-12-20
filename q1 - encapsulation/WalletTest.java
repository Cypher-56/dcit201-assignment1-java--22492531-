public class WalletTest{

    public static void main(String[] args){

        MomoWallet momo1 = new MomoWallet("James", "0241234567", "1234");
        MomoWallet momo2 = new MomoWallet("Kwasi", "0248910111", "5678");

        System.out.println("Deposit: " + momo1.deposit(7000));

        System.out.println("Deposit: " + momo1.deposit(-400));

        System.out.println("Withdraw: " + momo1.withdraw(4000, "1245"));

        System.out.println("Withdraw: " + momo1.withdraw(4000, "1234"));

        System.out.println("Transfer: " + momo1.transfer(momo2, 600, "1234"));

        System.out.println("Not Enough Funds: " + momo1.withdraw(10000, "1245"));

        System.out.println("Daily Limit Reached: " + momo1.withdraw(2000, "1234"));

        System.out.println("Change pin: " + momo1.changePin("1234", "1290"));

        
        try{
            MomoWallet momo3 = new MomoWallet("Appiah", "1234567890", "6789");
        }catch(IllegalArgumentException e){
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println(momo1);
        System.out.println(momo2);


    }
    
}
