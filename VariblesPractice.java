public class VariblesPractice {
    public static void main(String[] args) {
        Car car1 = new Car(); 
        Car car2 = new Car(); 

        car1.currentSpeed = 20;
        
        System.out.println(car2.currentSpeed);
        System.out.println(car1.currentSpeed);

        Car.numberOfWheels = 3;

        System.out.println(car1.numberOfWheels);
        System.out.println(car2.numberOfWheels);

        System.out.println(car1.byteNumber);
        System.out.println(car1.intNumber);

        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount();

        
        account1.deposit(100);
        account2.deposit(50);
        account1.withdraw(20);

        account1.printInfo();
        account2.printInfo();

        moduloProblem problem = new moduloProblem();

        problem.checkEvenOrOdd(8);



    }
}
    class Car {
        int currentSpeed;
        String brand;
        static final int MAX_SPEED = 200;
        static int numberOfWheels = 4;
        byte byteNumber = 0b011;
        short shortNumber = 2;
        int intNumber = 0x1a;
        long longNumber = 400_000_000_000L;
        float floatNumber = 4.4F;
        boolean booleanValue = false; // It's boolean not Boolean
        char charValue = 'c' ;
        double doubleValue = 1.83248;


        void accelerate(int amount){
            currentSpeed = currentSpeed + amount;
    }    
}

    class BankAccount {
        int balance;
        static int accountCount = 0;

        BankAccount(){
            accountCount++; //constructor updates the static var cause theres only 1 for ever object created and is shared
        }

        int deposit(int amount) {
            return balance = balance + amount;
        }

        int withdraw(int amount) {
            return balance = balance - amount;
        }

        void printInfo() {
            System.out.println("Balance: " + balance);
            System.out.println("Total accounts: " + accountCount);
        }
}

    class moduloProblem {

       void checkEvenOrOdd (int number) {
            if (number % 2 != 0){
                System.out.println("odd");
            }
            if (number % 2 == 0) {
                System.out.println("even");
            }
        
        }

}