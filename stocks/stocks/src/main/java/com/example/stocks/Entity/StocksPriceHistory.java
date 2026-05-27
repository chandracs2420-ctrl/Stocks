package com.example.stocks.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity

@IdClass(StocksPriceHistoryId.class)

@Table(
        name = "stocks_price_history",
        schema = "endeavour"
)

public class StocksPriceHistory {

    @Id
    @Column(name = "ticker_symbol")
    private String tickerSymbol;

    @Id
    @Column(name = "trading_date")
    private LocalDate tradingDate;

    @Column(name = "open_price")
    private Double openPrice;

    @Column(name = "high_price")
    private Double highPrice;

    @Column(name = "low_price")
    private Double lowPrice;

    @Column(name = "close_price")
    private Double closePrice;

    @Column(name = "volume")
    private Long volume;

    public StocksPriceHistory() {
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(
            String tickerSymbol
    ) {
        this.tickerSymbol = tickerSymbol;
    }

    public LocalDate getTradingDate() {
        return tradingDate;
    }

    public void setTradingDate(
            LocalDate tradingDate
    ) {
        this.tradingDate = tradingDate;
    }

    public Double getOpenPrice() {
        return openPrice;
    }

    public void setOpenPrice(
            Double openPrice
    ) {
        this.openPrice = openPrice;
    }

    public Double getHighPrice() {
        return highPrice;
    }

    public void setHighPrice(
            Double highPrice
    ) {
        this.highPrice = highPrice;
    }

    public Double getLowPrice() {
        return lowPrice;
    }

    public void setLowPrice(
            Double lowPrice
    ) {
        this.lowPrice = lowPrice;
    }

    public Double getClosePrice() {
        return closePrice;
    }

    public void setClosePrice(
            Double closePrice
    ) {
        this.closePrice = closePrice;
    }

    public Long getVolume() {
        return volume;
    }

    public void setVolume(
            Long volume
    ) {
        this.volume = volume;
    }
}
