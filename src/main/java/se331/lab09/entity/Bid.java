package se331.lab09.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;


@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;

    Double amount;
    LocalDateTime datetime;

    @ManyToOne
    @JoinColumn(name = "item_id")
   AuctionItem item;
}