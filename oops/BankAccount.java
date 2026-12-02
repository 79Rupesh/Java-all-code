public class BankAccount {

    BankAccount(String Account_Holder,int balance){

        System.out.println("Account Holder : "+Account_Holder);
        System.out.println("balance : "+ balance);

    }
    
    public static void main(String[] args) {
        BankAccount B1 = new BankAccount("Rahul",80000);
    }
}
