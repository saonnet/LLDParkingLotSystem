package com.saonnet.lld.strategy;

import com.saonnet.lld.model.Ticket;

import java.math.BigDecimal;

public interface FarePriceStrategy {

    BigDecimal calculateFare(Ticket ticket, BigDecimal initialPrice);
}
