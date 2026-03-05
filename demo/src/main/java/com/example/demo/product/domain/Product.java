package com.example.demo.product.domain;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "\"product\"", schema = "public")
@Schema(description = "상품 정보 도메인")
public class Product {

    @Id
    @Schema(description = "상품 고유 식별자(UUID)", example = "550e8400-e29b-41d4-a716-446655440000")
    private UUID id;

    @Schema(description = "판매자 고유 식별자", requiredMode = Schema.RequiredMode.REQUIRED)
    @Column(name = "seller_id", nullable = false)
    private UUID sellerId;

    @Schema(description = "상품명", example = "프리미엄 기계식 키보드", maxLength = 100)
    @Column(nullable = false, length = 100)
    private String name;

    @Schema(description = "상품 상세 설명", example = "타건감이 뛰어난 갈축 키보드입니다.")
    @Column(columnDefinition = "text")
    private String description;

    @Schema(description = "판매 가격", example = "125000.00")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @Schema(description = "재고 수량", example = "50")
    @Column(nullable = false)
    private Integer stock;

    @Schema(description = "상품 상태 (예: ACTIVE, INACTIVE, SOLD_OUT)", example = "ACTIVE")
    @Column(nullable = false, length = 20)
    private String status;

    @Schema(description = "등록자 ID", accessMode = Schema.AccessMode.READ_ONLY)
    @Column(name = "reg_id", nullable = false)
    private UUID regId;

    @Schema(description = "등록 일시", accessMode = Schema.AccessMode.READ_ONLY)
    @Column(name = "reg_dt", nullable = false)
    private LocalDateTime regDt;

    @Schema(description = "수정자 ID", accessMode = Schema.AccessMode.READ_ONLY)
    @Column(name = "modify_id", nullable = false)
    private UUID modifyId;

    @Schema(description = "수정 일시", accessMode = Schema.AccessMode.READ_ONLY)
    @Column(name = "modify_dt", nullable = false)
    @LastModifiedDate
    private LocalDateTime modifyDt;

    protected Product(){

    }

    private Product(UUID id,
                    UUID sellerId,
                    String name,
                    String description,
                    BigDecimal price,
                    Integer stock,
                    String status){
        this.id = id;
        this.sellerId = sellerId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.status = status;
    }

    public static Product create(UUID sellerId,
                                 String name,
                                 String description,
                                 BigDecimal price,
                                 Integer stock,
                                 String status,
                                 UUID creatorId){
        Product product = new Product(UUID.randomUUID(), sellerId, name, description, price, stock, status);
        product.regId = creatorId;
        product.modifyId = creatorId;
        return product;
    }

    public void update(String name,
                       String description,
                       BigDecimal price,
                       Integer stock,
                       String status,
                       UUID modifierId) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.status = status;
        this.modifyId = modifierId;
    }

    @PrePersist
    public void onCreate() {
        if (id == null) {
            id = UUID.randomUUID();
        }
        if (regId == null) {
            regId = id;
        }
        if (modifyId == null) {
            modifyId = regId;
        }
        if (regDt == null) {
            regDt = LocalDateTime.now();
        }
        if (modifyDt == null) {
            modifyDt = regDt;
        }
        if (status == null) {
            status = "ACTIVE";
        }
        if (stock == null) {
            stock = 0;
        }
    }

    @PreUpdate
    public void onUpdate() {
        modifyDt = LocalDateTime.now();
        if (modifyId == null) {
            modifyId = id;
        }
    }
}
