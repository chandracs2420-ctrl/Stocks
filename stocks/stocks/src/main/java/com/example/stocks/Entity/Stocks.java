package com.example.stocks.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stock_fundamentals", schema = "endeavour")
public class Stocks {

    @Id
    @Column(name = "ticker_symbol", length = 10)
    private String tickerSymbol;

    @Column(name = "sector_id")
    private Integer sectorId;

    @ManyToOne
    @JoinColumn(name = "subsector_id")
    private Subsector subsector;

    @Column(name = "market_cap")
    private Long marketCap;

    @Column(name = "current_ratio")
    private Double currentRatio;

    @Column(name = "price_to_book_ratio")
    private Double priceToBookRatio;

    @Column(name = "peg")
    private Double peg;

    @Column(name = "epsqq")
    private Double epsqq;

    @Column(name = "eps_nxtyear")
    private Double epsNxtyear;

    @Column(name = "eps_ttm")
    private Double epsTtm;

    @Column(name = "roe")
    private Double roe;

    @Column(name = "insider_ownership")
    private Double insiderOwnership;

    @Column(name = "debt_equity_ratio")
    private Double debtEquityRatio;

    @Column(name = "trailing_pe")
    private Double trailingPe;

    @Column(name = "forward_pe")
    private Double forwardPe;



    public Stocks() {
    }

    // --- Getters and Setters ---

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public Integer getSectorId() {
        return sectorId;
    }

    public void setSectorId(Integer sectorId) {
        this.sectorId = sectorId;
    }

    public Subsector getSubsectorId() {
        return subsector;
    }

    public void setSubsectorId(Subsector subsector) {
        this.subsector = subsector;
    }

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

    public Double getPriceToBookRatio() {
        return priceToBookRatio;
    }

    public void setPriceToBookRatio(Double priceToBookRatio) {
        this.priceToBookRatio = priceToBookRatio;
    }

    public Double getPeg() {
        return peg;
    }

    public void setPeg(Double peg) {
        this.peg = peg;
    }

    public Double getEpsqq() {
        return epsqq;
    }

    public void setEpsqq(Double epsqq) {
        this.epsqq = epsqq;
    }

    public Double getEpsNxtyear() {
        return epsNxtyear;
    }

    public void setEpsNxtyear(Double epsNxtyear) {
        this.epsNxtyear = epsNxtyear;
    }

    public Double getEpsTtm() {
        return epsTtm;
    }

    public void setEpsTtm(Double epsTtm) {
        this.epsTtm = epsTtm;
    }

    public Double getRoe() {
        return roe;
    }

    public void setRoe(Double roe) {
        this.roe = roe;
    }

    public Double getInsiderOwnership() {
        return insiderOwnership;
    }

    public void setInsiderOwnership(Double insiderOwnership) {
        this.insiderOwnership = insiderOwnership;
    }

    public Double getDebtEquityRatio() {
        return debtEquityRatio;
    }

    public void setDebtEquityRatio(Double debtEquityRatio) {
        this.debtEquityRatio = debtEquityRatio;
    }

    public Double getTrailingPe() {
        return trailingPe;
    }

    public void setTrailingPe(Double trailingPe) {
        this.trailingPe = trailingPe;
    }

    public Double getForwardPe() {
        return forwardPe;
    }

    public void setForwardPe(Double forwardPe) {
        this.forwardPe = forwardPe;
    }
}