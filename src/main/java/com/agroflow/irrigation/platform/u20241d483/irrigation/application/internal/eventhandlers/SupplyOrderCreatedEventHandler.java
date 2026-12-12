package com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal.OrderRejectedException;
import com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal.OrderRules;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.events.SupplyOrderCreatedEvent;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u20241d483.shared.application.result.ApplicationError;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.context.event.EventListener;

public class SupplyOrderCreatedEventHandler {
  private final WaterStationRepository stationRepository;

  @EventListener
  @Transactional(propagation = Propagation.MANDATORY)
  public void on(SupplyOrderCreatedEvent event) {
    var station = stationRepository.findById(event.stationId().orElseThrow(() -> new OrderRejectedException(new ApplicationError("STATION_NOT_FOUND", "Water station not found"))));
    if(event.orderId().equals(station.getActiveOrderId())){
      return;
    }
    OrderRules.validate(station, event.requestedVolume()).ifPresent(error -> {
      throw new OrderRejectedException(error);
    });
    station.reserve(event.orderId(),event.requestedVolume());
    stationRepository.save(station);
  }
}
