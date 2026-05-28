package org.library.auctionapp.data.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class User {
    private String id;
    private String userName;
    private String email;
    private String password;
    private Role role;
    private BigDecimal balance;
    private LocalDateTime createdAt;
}
