package org.example.dummydatagenerator.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class Order {

    private final String orderId;
    private final String sampleId;
    private final OrderStatus status;
    private final int quantity;
    private final LocalDateTime createdAt;

    @JsonCreator
    public Order(
            @JsonProperty("orderId")   String orderId,
            @JsonProperty("sampleId")  String sampleId,
            @JsonProperty("status")    OrderStatus status,
            @JsonProperty("quantity")  int quantity,
            @JsonProperty("createdAt") LocalDateTime createdAt) {
        if (orderId == null || orderId.isBlank())   throw new IllegalArgumentException("orderId는 null이거나 공백일 수 없습니다.");
        if (sampleId == null || sampleId.isBlank()) throw new IllegalArgumentException("sampleId는 null이거나 공백일 수 없습니다.");
        if (status == null)                          throw new IllegalArgumentException("status는 null일 수 없습니다.");
        if (quantity <= 0)                           throw new IllegalArgumentException("quantity는 1 이상이어야 합니다.");
        if (createdAt == null)                       throw new IllegalArgumentException("createdAt은 null일 수 없습니다.");
        this.orderId   = orderId;
        this.sampleId  = sampleId;
        this.status    = status;
        this.quantity  = quantity;
        this.createdAt = createdAt;
    }

    public String        getOrderId()  { return orderId; }
    public String        getSampleId() { return sampleId; }
    public OrderStatus   getStatus()   { return status; }
    public int           getQuantity() { return quantity; }
    public LocalDateTime getCreatedAt(){ return createdAt; }

    @Override
    public String toString() {
        return "Order{orderId='" + orderId + "', sampleId='" + sampleId +
                "', status=" + status + ", quantity=" + quantity +
                ", createdAt=" + createdAt + "}";
    }
}
