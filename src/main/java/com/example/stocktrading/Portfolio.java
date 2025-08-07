package com.example.stocktrading;

import java.util.HashMap;
import java.util.Map;

public class Portfolio {
    private double balance;
    private Map<String, Integer> holdings = new HashMap<>();

    public Portfolio(double balance) {
        this.balance = balance;
    }

    public double getBalance() { return balance; }
    public Map<String, Integer> getHoldings() { return holdings; }

    public String buyStock(Stock stock, int qty) {
        double cost = stock.getPrice() * qty;
        if (cost > balance) return "❌ Not enough balance!";
        balance -= cost;
        holdings.put(stock.getSymbol(), holdings.getOrDefault(stock.getSymbol(), 0) + qty);
        return "✅ Bought " + qty + " shares of " + stock.getSymbol();
    }

    public String sellStock(Stock stock, int qty) {
        if (!holdings.containsKey(stock.getSymbol()) || holdings.get(stock.getSymbol()) < qty) {
            return "❌ Not enough shares!";
        }
        holdings.put(stock.getSymbol(), holdings.get(stock.getSymbol()) - qty);
        balance += stock.getPrice() * qty;
        return "✅ Sold " + qty + " shares of " + stock.getSymbol();
    }
}