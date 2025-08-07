package com.example.stocktrading;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "✅ Stock Trading App is Running!";
    }

    @GetMapping("/api/market")
    public String market() {
        return "📈 Market data will be displayed here!";
    }

    @GetMapping("/api/portfolio")
    public String portfolio() {
        return "💼 Portfolio data will be displayed here!";
    }

    // ✅ Buy Stock
    @GetMapping("/api/buy/{symbol}/{qty}")
    public String buyStock(@PathVariable String symbol, @PathVariable int qty) {
        return "✅ Bought " + qty + " shares of " + symbol;
    }

    // ✅ Sell Stock
    @GetMapping("/api/sell/{symbol}/{qty}")
    public String sellStock(@PathVariable String symbol, @PathVariable int qty) {
        return "✅ Sold " + qty + " shares of " + symbol;
    }
}