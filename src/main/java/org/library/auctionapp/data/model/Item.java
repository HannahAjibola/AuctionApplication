package org.library.auctionapp.data.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Item {
    private String id;
    private String itemName;
    private String description;
    private String sellerId;
    private LocalDateTime createdAt;
    private boolean sold;
}
