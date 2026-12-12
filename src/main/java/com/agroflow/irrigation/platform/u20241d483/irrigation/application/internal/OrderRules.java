package com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal;

import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241d483.shared.application.result.ApplicationError;

import java.util.Optional;

public class OrderRules {
  private OrderRules() {}

  public static Optional<ApplicationError> validate (WaterStation station, WaterVolume requested) {
    if(!station.isEligibleForSupply()){
    return Optional.of(new ApplicationError("Station Conflit", "Water station is unavailble"));
    }
    if(!station.getAvailableVolume().unit().equals(requested.unit())){
      return Optional.of(new ApplicationError("UNIT_MISMATCH", "Water units do not match"));
    }
    if(station.getAvailableVolume().amount().compareTo(requested.amount()) < 0){
      return Optional.of(new ApplicationError("INSUFFICIENT_VOLUME", "Requested volume exceeds available volume"));
    }
    return Optional.empty();
  }
}
