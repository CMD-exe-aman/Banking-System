package service;

import model.Account;
import repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

    private final AccountRepository repo;

    public BankService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account createAccount(Account account) {
        return repo.save(account);
    }

    public Account getAccount(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @Transactional
    public void transferMoney(int from, int to, double amount) {

        Account sender = repo.findById(from)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Account receiver = repo.findById(to)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance ❌");
        }

        sender.setBalance(sender.getBalance() - amount);
        repo.save(sender);

        if (amount > 5000) {
            throw new RuntimeException("Transaction Failed ");
        }

        receiver.setBalance(receiver.getBalance() + amount);
        repo.save(receiver);
    }
}