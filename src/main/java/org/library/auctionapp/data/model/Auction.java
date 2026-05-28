package org.library.auctionapp.data.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Auction {
    private String id;
    private String itemId;
    private String sellerId;
    private BigDecimal startingPrice;
    private BigDecimal currentPrice;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Status status;
    private String winnerId;
    private LocalDateTime createdAt;
}