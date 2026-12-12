package com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal.queryservices;


import com.agroflow.irrigation.platform.u20241d483.irrigation.application.queries.GetAllWaterStationQuery;
import com.agroflow.irrigation.platform.u20241d483.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.repositories.WaterStationRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WaterStationQueryServiceImpl implements WaterStationQueryService {
  private final WaterStationRepository stationRepository;

  @Override
  @Transactional(readOnly = true)
  public List<WaterStation> handle(GetAllWaterStationQuery query) {
    return stationRepository.findAll();
  }
}
