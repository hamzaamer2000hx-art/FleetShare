package com.digitinary.domain.user;

import com.digitinary.domain.common.Money;

public class User {
    private final String id;
    private final String name;
    private Money balance;
    private final MembershipTier tier;

    public User(String id, String name, MembershipTier tier) {
        this.id = id;
        this.name = name;
        this.tier = tier;
        this.balance = new Money(100); // default credit
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public MembershipTier getTier() {
        return tier;
    }
    public Money getBalance() {
        return balance;
    }

    public void debit(Money money) {
        balance = balance.subtract(money);
    }
    public void credit(Money money) {
        balance = balance.add(money);
    }
}


