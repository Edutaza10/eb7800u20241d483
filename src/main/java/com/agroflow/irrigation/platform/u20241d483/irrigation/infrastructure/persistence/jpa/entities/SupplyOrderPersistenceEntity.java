package com.agroflow.irrigation.platform.u20241d483.irrigation.infrastructure.persistence.jpa.entities;


import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u20241d483.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "supply_order")
@Getter
@Setter
public class SupplyOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {
  @Column (nullable = false)
  private Long stationId;
  @Column (nullable = false,length = 2)
  private String farmCode;

  @Column (nullable = false,precision = 15, scale = 2)
  private BigDecimal requestedAmount;

  @Column (nullable = false,length = 2)
  private String requestedUnit;

  @Enumerated(EnumType.STRING)
  @Column (nullable = false)
  private OrderStatus orderStatus;

  @Column(nullable = false)
  private LocalDateTime requestedAt;
}
