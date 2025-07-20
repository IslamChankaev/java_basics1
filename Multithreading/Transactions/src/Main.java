import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank();
        Account account = new Account(100000,"1");
        Account account2 = new Account(200000,"2");

        bank.addAccount(account);
        bank.addAccount(account2);

        ArrayList<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            threads.add(new Thread(() -> {
                for (int j = 0; j < 10; j++) {
                    try {
                        bank.transfer(account.getAccNumber(),account2.getAccNumber(),60000);
                        bank.transfer(account2.getAccNumber(),account.getAccNumber(),60000);
                        bank.shortReport();
                    }catch (InterruptedException e){
                        throw new RuntimeException(e);
                    }
                }
                bank.shortReport();
            }));
        }
        threads.forEach(t->t.start());
    }
}
