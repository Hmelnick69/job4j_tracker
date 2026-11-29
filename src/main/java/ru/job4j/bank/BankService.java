package ru.job4j.bank;

import java.util.*;

public class BankService {
    private final Map<User, List<Account>> users = new HashMap<>();

    public void addUser(User user) {
        users.putIfAbsent(user, new ArrayList<>());
    }

    public void deleteUser(String passport) {
        var deletedUser = findByPassport(passport);
        if (deletedUser == null) {
            return;
        }
        users.remove(deletedUser);
    }

    public void addAccount(String passport, Account account) {
        for (List<Account> accounts : users.values()) {
            if (accounts.contains(account)) {
                return;
            }
        }
        for (Map.Entry<User, List<Account>> entry : users.entrySet()) {
            if (entry.getKey().getPassport().contains(passport)) {
                User user = entry.getKey();
                List<Account> accounts = entry.getValue();
                if (user.getPassport().contains(passport)) {
                    accounts.add(account);
                }
            }
        }
    }

    public User findByPassport(String passport) {
        for (User user : users.keySet()) {
            if (user.getPassport().equals(passport)) {
                return user;
            }
        }
        return null;
    }

    public Account findByRequisite(String passport, String requisite) {
        var user = findByPassport(passport);
        if (!(user == null)) {
            for (Account account : users.get(user)) {
                if (account.getRequisite().equals(requisite)) {
                    return account;
                }
            }
        }
        return null;
    }

    public boolean transferMoney(String sourcePassport, String sourceRequisite,
                                 String destinationPassport, String destinationRequisite,
                                 double amount) {

        boolean result = false;
        var sourceUser = findByRequisite(sourcePassport, sourceRequisite);
        var destinationUser = findByRequisite(destinationPassport, destinationRequisite);
        if (sourceUser == null || destinationUser == null || sourceUser.getBalance() < amount) {
            return result;
        }
        sourceUser.setBalance(sourceUser.getBalance() - amount);
        destinationUser.setBalance(destinationUser.getBalance() + amount);
        return true;
    }

    public List<Account> getAccounts(User user) {
        return users.get(user);
    }
}