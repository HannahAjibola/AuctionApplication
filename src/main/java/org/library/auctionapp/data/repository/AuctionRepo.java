package org.library.auctionapp.data.repository;

import org.library.auctionapp.data.model.Auction;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface AuctionRepo extends MongoRepository <Auction, String> {
    Optional<Auction> findByItemId(String itemId);

    Optional<Auction> findBySellerId(String sellerId);
}
