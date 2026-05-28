package org.library.auctionapp.data.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Bid {
    private String id;
    private String auctionId;
    private BigDecimal amount;
    private LocalDateTime timeStamp;
}
