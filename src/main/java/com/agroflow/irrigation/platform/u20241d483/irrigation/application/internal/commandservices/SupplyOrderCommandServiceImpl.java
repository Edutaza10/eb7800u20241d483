package com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u20241d483.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u20241d483.irrigation.application.commandservices.SupplyOrderCommandServices;
import com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal.OrderRules;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.WaterVolume;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u20241d483.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u20241d483.shared.application.result.Result;
import com.agroflow.irrigation.platform.u20241d483.shared.infrastructure.events.DomainEventPublisher;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandServices {
  private final SupplyOrderRepository orderRepository;
  private final WaterStationRepository stationRepository;
  private final DomainEventPublisher eventPublisher;

  @Override
  @Transactional
  public Result<SupplyOrder, ApplicationError> handle(CreateSupplyOrderCommand command) {
    final SupplyOrder order;
    try {
      var volume = new WaterVolume(command.amount(), command.unit());
      order = new SupplyOrder(command.stationId(), command.farmCode(), volume,
          command.requestedAt());
    } catch (IllegalArgumentException e){
      return Result.failure(ApplicationError.validationError("SupplyOrder", e.getMessage()));
    }
    var station = stationRepository.findById(command.stationId());
    if(station.isEmpty()){
      return Result.failure(new ApplicationError("STATION_NOT_FOUND", "Water station not found"));
    }

    var error = OrderRules.validate(station.get(), order.getRequestedVolume());
    if(error.isPresent()){
      return Result.failure(error.get());
    }
    var saved = orderRepository.save(order);
    saved.registerCreatedEvent();
    eventPublisher.publishAndClearEvents(saved);
    return Result.success(saved);
  }
}
