package com.example.stocks.Repository;

import com.example.stocks.Entity.StocksPriceHistory;
import com.example.stocks.Entity.StocksPriceHistoryId;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface StockPriceHistoryRepository extends JpaRepository<StocksPriceHistory, StocksPriceHistoryId> {
    List<StocksPriceHistory>
    findByTickerSymbolAndTradingDateBetween(
            String tickerSymbol,
            LocalDate fromDate,
            LocalDate toDate
    );
}
