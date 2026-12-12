package com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.StationStatus;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241d483.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

@Getter
public class WaterStation extends AbstractDomainAggregateRoot<WaterStation> {
  private final Long id;
  private final String stationCode;
  private final String locationCode;
  private WaterVolume availableVolume;
  private Long activeOrderId;

  private WaterStation(Long id, String stationCode, String locationCode, WaterVolume availableVolume) {
    if(stationCode == null || stationCode.matches("AF-[0-9]{6}")){
      throw new IllegalArgumentException("Invalid station code");
    }
    if(locationCode == null || locationCode.isBlank()){
      throw new IllegalArgumentException("location is required");
    }
    if(availableVolume == null){
      throw new IllegalArgumentException("available volume is required");
    }
    this.id = id;
    this.stationCode = stationCode;
    this.locationCode = locationCode;
    this.availableVolume = availableVolume;
    this.activeOrderId= activeOrderId;
  }

  public static WaterStation create(Long id, String stationCode, String locationCode, WaterVolume availableVolume) {
    return new WaterStation(id, stationCode, locationCode, availableVolume);
  }

  public StationStatus getStationStatus() {
    return availableVolume.amount().signum()>0 && activeOrderId == null ? StationStatus.AVAILABLE : StationStatus.UNAVAILABLE;
  }
  public boolean isEligibleForSupply(){
    return getStationStatus() == StationStatus.AVAILABLE;
  }
  public void reserve(Long orderID,WaterVolume requestedVolume) {
    if (orderID == null || orderID<=0) {
      throw new IllegalStateException("Invalid order ID");
    }
    if(orderID.equals(activeOrderId)){
      return;
    }
    if(!isEligibleForSupply()){
      throw new IllegalStateException("Station is unavailable");
    }
    if(requestedVolume == null || requestedVolume.amount().signum()<=0){
      throw new IllegalArgumentException("Requested volume must be positive");
    }
    availableVolume = availableVolume.subtract(requestedVolume);
    activeOrderId = orderID;
  }
}
