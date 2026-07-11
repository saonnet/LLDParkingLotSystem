package com.saonnet.lld.service;

import com.saonnet.lld.model.Ticket;
import com.saonnet.lld.strategy.FarePriceStrategy;

import java.math.BigDecimal;
import java.util.List;

public class FareCalculator {

    private List<FarePriceStrategy> fareStrategies;

    public FareCalculator(List<FarePriceStrategy> fareStrategies) {
        this.fareStrategies = fareStrategies;
    }

    public BigDecimal calculateFare(Ticket ticket) {
        BigDecimal fare = BigDecimal.ZERO;

        for(FarePriceStrategy fareStrategy : fareStrategies) {
            fare = fareStrategy.calculateFare(ticket, fare);
        }

        return fare;
    }
}
