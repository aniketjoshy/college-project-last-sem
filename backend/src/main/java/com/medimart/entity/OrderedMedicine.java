package com.medimart.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ordered_medicines")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderedMedicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "om_id")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "o_id", nullable = false)
    private Order order;

    @ManyToOne
    @JoinColumn(name = "m_id", nullable = false)
    private Medicine medicine;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "price_at_order", nullable = false)
    private Integer priceAtOrder;
}
