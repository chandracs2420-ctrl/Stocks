package com.example.stocks.Controller;


import com.example.stocks.Dto.StockResponseDTO;
import com.example.stocks.Service.StockFundamentalService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/stock-fundamentals")
@CrossOrigin("*")
@Slf4j
public class StockFundamentalController {

    private final StockFundamentalService service;

    public StockFundamentalController(
            StockFundamentalService service
    ) {

        this.service = service;
        log.info("executing");


    }

    @GetMapping(
            "/{tickerSymbol}/{fromDate}/{toDate}"
    )
    public StockResponseDTO getStockFundamentals(

            @PathVariable
            String tickerSymbol,

            @PathVariable
            LocalDate fromDate,

            @PathVariable
            LocalDate toDate

    ) {

        return service.getStockFundamentals(

                tickerSymbol,
                fromDate,
                toDate

        );

    }

}
