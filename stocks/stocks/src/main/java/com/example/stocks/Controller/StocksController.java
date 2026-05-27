package com.example.stocks.Controller;


import com.example.stocks.Entity.Stocks;
import com.example.stocks.Service.StockServices;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/Stocks")
@Slf4j
public class StocksController {
    @Autowired
    private StockServices stockServices;

    @GetMapping("/")

    public List<Stocks> findAll() {
        return stockServices.getStocks();
    }

    @GetMapping("/top5-marketcap")
    public List<Object[]>
    top5MarketCap(){

        return stockServices.getTop5StocksByMarketCap();
    }

}