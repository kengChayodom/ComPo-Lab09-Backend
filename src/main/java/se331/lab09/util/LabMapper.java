package se331.lab09.util;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import se331.lab09.dto.AuctionItemDTO;
import se331.lab09.dto.BidDTO;
import se331.lab09.entity.AuctionItem;
import se331.lab09.entity.Bid;

import java.util.List;

@Mapper
public interface LabMapper {
    LabMapper INSTANCE = Mappers.getMapper(LabMapper.class);

    // Map AuctionItem to AuctionItemDTO
    AuctionItemDTO getAuctionItemDTO(AuctionItem auctionItem);
    List<AuctionItemDTO> getAuctionItemDTOs(List<AuctionItem> auctionItems);

    // Map Bid to BidDTO with custom mapping for itemId
    @Mapping(source = "item.id", target = "itemId")
    BidDTO getBidDTO(Bid bid);
    List<BidDTO> getBidDTOs(List<Bid> bids);
}