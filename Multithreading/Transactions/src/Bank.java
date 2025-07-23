import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

public class Bank {

    private Map<String, Account> accounts;
    private final Random random = new Random();

    public Bank() {
        accounts = new HashMap<>();
    }
    public synchronized boolean isFraud(String fromAccountNum, String toAccountNum, long amount)
        throws InterruptedException {
        Thread.sleep(1000);
        return random.nextBoolean();
    }

    /**
     * TODO: реализовать метод. Метод переводит деньги между счетами. Если сумма транзакции > 50000,
     * то после совершения транзакции, она отправляется на проверку Службе Безопасности – вызывается
     * метод isFraud. Если возвращается true, то делается блокировка счетов (как – на ваше
     * усмотрение)
     */
    public synchronized void transfer(String fromAccountNum, String toAccountNum, long amount) throws InterruptedException {
        if(getBalance(fromAccountNum) >= amount) {
            if(amount > 50000) {
                boolean isBlocked = isFraud(fromAccountNum, toAccountNum, amount);
                accounts.get(toAccountNum).setBlocked(isBlocked);
            }
            if(accounts.get(fromAccountNum).isBlocked()) {
                System.out.println("Счет" + fromAccountNum + "заблокирован" );
                accounts.get(fromAccountNum).setBlocked(false);
            }else if (accounts.get(toAccountNum).isBlocked()) {
                System.out.println("Счет" + toAccountNum + "заблокирован" );
                accounts.get(toAccountNum).setBlocked(false);
            } else {
                long balance = getBalance(fromAccountNum);
                accounts.get(toAccountNum).setMoney(getBalance(toAccountNum) + amount);
                accounts.get(fromAccountNum).setMoney(getBalance(fromAccountNum) - amount);
                long total = balance - getBalance(fromAccountNum);
                accounts.get(toAccountNum).setMoney(total);
                System.out.println("Перевод" + total + "рублей");
            }
        }else {
            System.out.println("На счете недостаточно средств");
        }
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccNumber(), account);
    }

    /**
     * TODO: реализовать метод. Возвращает остаток на счёте.
     */
    public long getBalance(String accountNum) {
        return accounts.get(accountNum).getMoney();
    }

    public long getSumAllAccounts() {
        Optional<Long> sum = accounts.values().stream().map(Account::getMoney).reduce(Long::sum);
        return sum.get();
    }
    public void detaisReport(){
        accounts. values().forEach(System.out::println);
    }
    public void shortReport(){
        System.out.println("Общая сумма денег в банке" + getSumAllAccounts());
    }
}
