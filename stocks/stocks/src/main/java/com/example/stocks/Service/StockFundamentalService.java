package com.example.stocks.Service;


import com.example.stocks.Entity.Stocks;
import com.example.stocks.Entity.StocksPriceHistory;
import com.example.stocks.Repository.StockPriceHistoryRepository;
import com.example.stocks.Repository.StockRepository;
import com.example.stocks.Dto.StockResponseDTO;
import com.example.stocks.Dto.TradingHistoryDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StockFundamentalService {

    private final StockRepository stockRepository;

    private final StockPriceHistoryRepository historyRepository;

    public StockFundamentalService(
            StockRepository stockRepository,
            StockPriceHistoryRepository historyRepository
    ) {

        this.stockRepository = stockRepository;
        this.historyRepository = historyRepository;

    }

    public StockResponseDTO getStockFundamentals(
            String tickerSymbol,
            LocalDate fromDate,
            LocalDate toDate
    ) {

        // Get stock fundamentals data
        Stocks stock =
                stockRepository.findByTickerSymbol(
                        tickerSymbol
                );

        // Get trading history data
        List<StocksPriceHistory> historyList =
                historyRepository
                        .findByTickerSymbolAndTradingDateBetween(
                                tickerSymbol,
                                fromDate,
                                toDate
                        );

        // Main Response DTO
        StockResponseDTO response = new StockResponseDTO();
        response.setMarketCap(stock.getMarketCap());
        response.setCurrentRatio(stock.getCurrentRatio());

        // Convert Entity -> DTO
        List<TradingHistoryDTO> tradingHistory =
                historyList.stream().map(history -> {

                    TradingHistoryDTO dto = new TradingHistoryDTO();
                    dto.setTickerSymbol(history.getTickerSymbol());
                    dto.setTradingDate(history.getTradingDate());
                    dto.setClosePrice(history.getClosePrice());
                    dto.setVolume(history.getVolume());
                    return dto;

                }).toList();

        response.setTradingHistory(tradingHistory);
        return response;

    }
}