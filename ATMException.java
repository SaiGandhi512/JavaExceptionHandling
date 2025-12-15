class ATMException{
    public static void main(String[] args) {
        int balance = 8000;
        int withdraw = 7000;

        try {
            if (withdraw > balance) {
                throw new Exception("Insufficient Balance");
            }
            balance -= withdraw;
            System.out.println("Please collect cash");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}