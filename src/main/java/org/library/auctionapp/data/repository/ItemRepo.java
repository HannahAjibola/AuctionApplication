package org.library.auctionapp.data.repository;

import org.library.auctionapp.data.model.Item;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ItemRepo extends MongoRepository<Item, String> {
    Optional<Item> findByItemName(String itemName);

    Optional<Item> findBSellerId(String sellerId);
}
