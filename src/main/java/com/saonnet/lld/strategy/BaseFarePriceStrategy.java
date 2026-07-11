package com.saonnet.lld.strategy;

import com.saonnet.lld.model.Size;
import com.saonnet.lld.model.Ticket;

import java.math.BigDecimal;

public class BaseFarePriceStrategy implements FarePriceStrategy {

    private static final double SMALL_PARKING_LOT_MULTIPLIER = 1;
    private static final double MEDIUM_PARKING_LOT_MULTIPLIER = 1.5;
    private static final double LARGE_PARKING_LOT_MULTIPLIER = 2;


    @Override
    public BigDecimal calculateFare(Ticket ticket, BigDecimal initialPrice) {
        Size parkingLotSize = ticket.getParkingSpot().getSize();
        BigDecimal multiplier;

        switch (parkingLotSize) {
            case SMALL:
                multiplier = new BigDecimal(SMALL_PARKING_LOT_MULTIPLIER);
                break;
            case MEDIUM:
                multiplier = new BigDecimal(MEDIUM_PARKING_LOT_MULTIPLIER);
                break;
            case LARGE:
                multiplier = new BigDecimal(LARGE_PARKING_LOT_MULTIPLIER);
                break;
            default:
                multiplier = new BigDecimal(SMALL_PARKING_LOT_MULTIPLIER);
        }

        return initialPrice.add(ticket.getParkingDuration().multiply(multiplier));
    }
}
