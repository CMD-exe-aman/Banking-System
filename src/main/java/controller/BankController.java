package controller;

import model.Account;
import service.BankService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final BankService service;

    public BankController(BankService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Account create(@RequestBody Account account) {
        return service.createAccount(account);
    }

    @GetMapping("/{id}")
    public Account get(@PathVariable int id) {
        return service.getAccount(id);
    }

    @PostMapping("/transfer")
    public String transfer(
            @RequestParam int from,
            @RequestParam int to,
            @RequestParam double amount) {

        try {
            service.transferMoney(from, to, amount);
            return "Transaction Successful ";
        } catch (Exception e) {
            return "Transaction Failed : " + e.getMessage();
        }
    }
}