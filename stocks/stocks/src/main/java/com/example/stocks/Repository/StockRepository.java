package com.example.stocks.Repository;

import com.example.stocks.Entity.Stocks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository
        extends JpaRepository<Stocks, String> {

    Stocks findByTickerSymbol(String tickerSymbol);

}