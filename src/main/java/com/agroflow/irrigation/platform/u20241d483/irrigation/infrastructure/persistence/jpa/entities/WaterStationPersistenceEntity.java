package com.agroflow.irrigation.platform.u20241d483.irrigation.infrastructure.persistence.jpa.entities;


import com.agroflow.irrigation.platform.u20241d483.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "water_station")
@Getter
@Setter
public class WaterStationPersistenceEntity extends AuditableAbstractPersistenceEntity {
  @Column (nullable = false,unique = true,length = 9)
  private String stationCode;
  @Column (nullable = false)
  private String LocationCode;
  @Column (nullable = false,precision = 15, scale = 2)
  private BigDecimal availableAmount;
  @Column (nullable = false,length =2)
  private String availableUnit;
  private Long activeOrderId;
  private Long version;
}
