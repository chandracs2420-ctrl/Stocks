package com.example.stocks.Dto;

import java.util.List;

public class StockResponseDTO {

    private Long marketCap;

    private Double currentRatio;

    private List<TradingHistoryDTO> tradingHistory;

    public Long getMarketCap() {
        return marketCap;
    }

    public void setMarketCap(Long marketCap) {
        this.marketCap = marketCap;
    }

    public Double getCurrentRatio() {
        return currentRatio;
    }

    public void setCurrentRatio(Double currentRatio) {
        this.currentRatio = currentRatio;
    }

    public List<TradingHistoryDTO> getTradingHistory() {
        return tradingHistory;
    }

    public void setTradingHistory(List<TradingHistoryDTO> tradingHistory) {
        this.tradingHistory = tradingHistory;
    }
}
