package se331.lab09.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import se331.lab09.entity.Bid;

public interface BidService {
    Integer getBidSize();
    Page<Bid> getBids(Integer pageSize, Integer page);
    Page<Bid> getBids(Pageable pageable);
    Bid getBid(Long id);
    Bid save(Bid bid);
}