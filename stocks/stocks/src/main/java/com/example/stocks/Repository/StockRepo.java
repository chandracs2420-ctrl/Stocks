package com.example.stocks.Repository;

import com.example.stocks.Entity.Stocks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StockRepo extends JpaRepository<Stocks, String> {
    @Query(value = """

            SELECT *  FROM (

                SELECT
                    sf.ticker_symbol,
                    sf.market_cap,
                    ss.subsector_name,
                    sl.sector_name,
                    ROW_NUMBER()
                    OVER(
                        PARTITION BY ss.subsector_name
                        ORDER BY sf.market_cap DESC
                    ) rn
                FROM endeavour.stock_fundamentals sf
                JOIN endeavour.subsector_lookup ss
                    ON sf.subsector_id = ss.subsector_id
                JOIN endeavour.sector_lookup sl
                    ON ss.sector_id = sl.sector_id
            ) x
            WHERE rn <= 5
            """,
            nativeQuery = true)
    List<Object[]> top5StocksByMarketCap();
}