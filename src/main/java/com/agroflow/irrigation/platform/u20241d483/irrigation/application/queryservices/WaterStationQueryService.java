package com.agroflow.irrigation.platform.u20241d483.irrigation.application.queryservices;

import com.agroflow.irrigation.platform.u20241d483.irrigation.application.queries.GetAllWaterStationQuery;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.WaterStation;

import java.util.List;

public interface WaterStationQueryService {
  List<WaterStation> handle(GetAllWaterStationQuery query);
}
