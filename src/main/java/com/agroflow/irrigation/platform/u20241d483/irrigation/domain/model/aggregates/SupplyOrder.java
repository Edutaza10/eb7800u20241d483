package com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates;


import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241d483.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Getter
public class SupplyOrder extends AbstractDomainAggregateRoot<SupplyOrder> {
  private final Long id;
  private final Long stationId;
  private final String farmCode;
  private final WaterVolume requestedVolume;
  private final OrderStatus orderStatus;
  private final LocalDateTime requestedAt;
  private SupplyOrder(Long id , Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
    if(stationId == null || stationId<=0){
      throw new IllegalArgumentException("Invalid station ID");
    }
    if(farmCode == null || !farmCode.matches("AF-[A-Z]{3}-[0-9]{3}")){
      throw new IllegalArgumentException("Invalid farm code");
    }
    if(requestedVolume == null || requestedVolume.amount().signum()<=0){
      throw new IllegalArgumentException("Requested volume must be positive");
    }
    if(orderStatus == null){
      throw new IllegalArgumentException("Order status is required");
    }
    if(requestedAt == null || requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima")))){
      throw new IllegalArgumentException("Invalid requested date and time");
    }
    this.id = id;
    this.stationId = stationId;
    this.farmCode = farmCode;
    this.requestedVolume = requestedVolume;
    this.orderStatus = orderStatus;
    this.requestedAt = requestedAt;
  }

  public SupplyOrder(Long stationId, String farmCode, WaterVolume requestedVolume,LocalDateTime requestedAt) {
    this(null, stationId, farmCode, requestedVolume, OrderStatus.PENDING, requestedAt);
  }

  public static SupplyOrder create(Long id, Long stationId, String farmCode, WaterVolume requestedVolume, OrderStatus orderStatus, LocalDateTime requestedAt) {
    return new SupplyOrder(id, stationId, farmCode, requestedVolume, orderStatus, requestedAt);
  }

  public void registerCreatedEvent() {
    if(id == null){
      throw new IllegalStateException("Order must be persisted first");
    }
    registerDomainEvent(new SupplyOrderCreatedEvent(new SupplyOrderCreatedEventPayload(id, stationId, farmCode, requestedVolume, requestedAt)));
  }
}
