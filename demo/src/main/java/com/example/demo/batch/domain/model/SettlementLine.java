package com.example.demo.batch.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Comment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "\"settlementLine\"", schema = "public")
public class SettlementLine {
    @Id
    @Column(nullable = false)
    @Comment("정산 라인 ID(UUID)")
    private UUID id;

    @Column(name = "settlement_date", nullable = false)
    @Comment("정산 기준 일자")
    private LocalDate settlementDate;

    @Column(name = "order_id", nullable = false)
    @Comment("주문 ID(UUID)")
    private UUID orderId;

    @Column(name = "order_no", nullable = false, length = 50)
    @Comment("주문 번호")
    private String orderNo;

    @Column(name = "seller_id", nullable = false)
    @Comment("판매자 회원 ID(UUID)")
    private UUID sellerId;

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
    @Comment("순 정산 금액")
    private BigDecimal netAmount;

    @Column(name = "paid_at", nullable = false)
    @Comment("결제 완료 시각")
    private LocalDateTime paidAt;

    @Column(name = "created_at", nullable = false)
    @Comment("정산 라인 생성 시각")
    private LocalDateTime createdAt;

    protected SettlementLine(){

    }

    private SettlementLine(UUID orderId, String orderNo, UUID sellerId, BigDecimal grossAmount, BigDecimal feeAmount, BigDecimal refundAmount, BigDecimal netAmount, LocalDateTime paidAt){
        this.id = UUID.randomUUID();
        this.orderId = orderId;
        this.orderNo = orderNo;
        this.sellerId = sellerId;
        this.grossAmount = grossAmount;
        this.feeAmount = feeAmount;
        this.refundAmount = refundAmount;
        this.netAmount = netAmount;
        this.paidAt = paidAt;
    }

    public static SettlementLine create(UUID orderId, String orderNo, UUID sellerId, BigDecimal grossAmount, BigDecimal feeAmount, BigDecimal refundAmount, BigDecimal netAmount, LocalDateTime paidAt){
        return new SettlementLine(orderId, orderNo, sellerId, grossAmount, feeAmount, refundAmount, netAmount, paidAt);
    }
}
