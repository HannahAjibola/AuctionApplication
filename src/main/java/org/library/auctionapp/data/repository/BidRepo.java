package org.library.auctionapp.data.repository;

import org.library.auctionapp.data.model.Bid;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BidRepo extends MongoRepository<Bid, String> {
    Optional<Bid> findByAuctionId(String auctionId);
}
