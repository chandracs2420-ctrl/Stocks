package com.example.stocks.Entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

public class StocksPriceHistoryId
        implements Serializable {

    private String tickerSymbol;

    private LocalDate tradingDate;

    public StocksPriceHistoryId() {
    }

    public StocksPriceHistoryId(
            String tickerSymbol,
            LocalDate tradingDate
    ) {

        this.tickerSymbol = tickerSymbol;
        this.tradingDate = tradingDate;

    }

    // equals()

    @Override
    public boolean equals(Object o) {

        if (this == o)
            return true;

        if (!(o instanceof StocksPriceHistoryId))
            return false;

        StocksPriceHistoryId that =
                (StocksPriceHistoryId) o;

        return Objects.equals(
                tickerSymbol,
                that.tickerSymbol
        ) &&
                Objects.equals(
                        tradingDate,
                        that.tradingDate
                );
    }

    // hashCode()

    @Override
    public int hashCode() {

        return Objects.hash(
                tickerSymbol,
                tradingDate
        );

    }
}