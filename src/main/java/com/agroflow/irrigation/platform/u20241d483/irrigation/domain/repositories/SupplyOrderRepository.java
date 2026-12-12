package com.agroflow.irrigation.platform.u20241d483.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.SupplyOrder;

public interface SupplyOrderRepository {
  SupplyOrder save(SupplyOrder supplyOrder);
}
