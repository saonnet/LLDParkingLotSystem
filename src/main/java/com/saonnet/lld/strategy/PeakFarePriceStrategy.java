package com.saonnet.lld.strategy;

import com.saonnet.lld.model.Ticket;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * In a production app both peak multiplier and peak hour window
 * would be externally configurable(e.g. via spring's application.yml)
 */
public class PeakFarePriceStrategy implements FarePriceStrategy {

    private static final Double PEAK_MULTIPLIER = 2.0;

    /**
     * Checking is vehicle was checked in during the peak hours.
     * Peak hours is between 7-10AM and 5-8PM.
     * @param entryTime
     * @return
     */
    private boolean isInPeakHours(LocalDateTime entryTime) {
        int entryHour = entryTime.getHour();
        return entryHour >= 7 && entryHour < 10 || entryHour >= 17 && entryHour < 20;
    }

    @Override
    public BigDecimal calculateFare(Ticket ticket, BigDecimal initialPrice) {
        LocalDateTime entryTime = ticket.getEntryTime();

        if(isInPeakHours(entryTime)) {
            return initialPrice.multiply(new BigDecimal(PEAK_MULTIPLIER));
        }

        return initialPrice;
    }
}
