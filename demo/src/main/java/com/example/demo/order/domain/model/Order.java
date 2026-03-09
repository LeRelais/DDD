package com.example.demo.order.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders")
@Data
public class Order {
    @Id
    @Comment("주문 ID(UUID)")
    private UUID id;

    @Column(name = "order_no", nullable = false, unique = true, length = 50)
    @Comment("주문 번호")
    private String orderNo;

    @Column(name = "buyer_id", nullable = false)
    @Comment("구매자 회원 ID(UUID)")
    private UUID buyerId;

    @Column(name = "seller_id", nullable = false)
    @Comment("판매자 회원 ID(UUID)")
    private UUID sellerId;

    @Column(name = "product_id", nullable = false)
    @Comment("상품 ID(UUID)")
    private UUID productId;

    @Column(nullable = false)
    @Comment("주문 수량")
    private Integer quantity;

    @Column(name = "gross_amount", nullable = false, precision = 15, scale = 2)
    @Comment("총 주문 금액")
    private BigDecimal grossAmount;

    @Column(name = "fee_amount", nullable = false, precision = 15, scale = 2)
    @Comment("수수료 금액")
    private BigDecimal feeAmount;

    @Column(name = "refund_amount", nullable = false, precision = 15, scale = 2)
    @Comment("환불 금액")
    private BigDecimal refundAmount;

    @Column(name = "net_amount", nullable = false, precision = 15, scale = 2)
    @Comment("순 정산 금액(gross - fee - refund)")
    private BigDecimal netAmount;

    @Column(nullable = false, length = 20)
    @Comment("주문 상태(PAID, CANCELED, REFUNDED 등)")
    private String status;

    @Column(name = "paid_at", nullable = false)
    @Comment("결제 완료 시각")
    private LocalDateTime paidAt;

    @Column(name = "settled", nullable = false)
    @Comment("정산 완료 여부")
    private Boolean settled;

    @Column(name = "settlement_batch_id")
    @Comment("정산 배치 ID(UUID)")
    private UUID settlementBatchId;

    @Column(name = "reg_id", nullable = false)
    @Comment("생성자 ID(UUID)")
    private UUID regId;

    @Column(name = "reg_dt", nullable = false)
    @Comment("생성 일시")
    private LocalDateTime regDt;

    @Column(name = "modify_id", nullable = false)
    @Comment("수정자 ID(UUID)")
    private UUID modifyId;

    @Column(name = "modify_dt", nullable = false)
    @Comment("수정 일시")
    private LocalDateTime modifyDt;

    protected Order() {
    }

    private Order(String orderNo,
        UUID buyerId,
        UUID sellerId,
        UUID productId,
        Integer quantity,
        BigDecimal grossAmount,
        BigDecimal feeAmount,
        BigDecimal refundAmount,
        String status,
        LocalDateTime paidAt,
        UUID actorId) {
            this.id = UUID.randomUUID();
            this.orderNo = orderNo;
            this.buyerId = buyerId;
            this.sellerId = sellerId;
            this.productId = productId;
            this.quantity = quantity;
            this.grossAmount = BigDecimal.valueOf(0);
            this.feeAmount = BigDecimal.valueOf(0);
            this.refundAmount = BigDecimal.valueOf(0);
            this.netAmount = BigDecimal.valueOf(0);
            this.status = status;
            this.paidAt = paidAt;
            this.settled = false;
            this.regId = actorId;
            this.modifyId = actorId;
        }

    public static Order create(String orderNo,
        UUID buyerId,
        UUID sellerId,
        UUID productId,
        Integer quantity,
        BigDecimal grossAmount,
        BigDecimal feeAmount,
        BigDecimal refundAmount,
        String status,
        LocalDateTime paidAt,
        UUID actorId) {
        return new Order(
                orderNo,
                buyerId,
                sellerId,
                productId,
                quantity,
                grossAmount,
                feeAmount,
                refundAmount,
                status,
                paidAt,
                actorId
        );
    }
}
