package com.agroflow.irrigation.platform.u20241d483.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;
import java.util.Optional;

public interface WaterStationRepository {
  Optional<WaterStation> findById(Long id);

  List<WaterStation> findAll();

  WaterStation save(WaterStation waterStation);
}
