package com.example.stocks.Service;



import com.example.stocks.Entity.Stocks;
import com.example.stocks.Repository.StockRepo;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class StockServices {

    @Autowired
    StockRepo stockRepo;
    public List<Stocks> getStocks(){
        return stockRepo.findAll();
    }


    public List<Object[]>
    getTop5StocksByMarketCap(){
        return stockRepo.top5StocksByMarketCap();
    }

}