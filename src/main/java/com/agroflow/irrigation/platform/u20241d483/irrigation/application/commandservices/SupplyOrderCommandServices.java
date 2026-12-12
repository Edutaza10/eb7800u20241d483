package com.agroflow.irrigation.platform.u20241d483.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u20241d483.irrigation.application.commands.CreateSupplyOrderCommand;
import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u20241d483.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u20241d483.shared.application.result.Result;

public interface SupplyOrderCommandServices {
  Result <SupplyOrder, ApplicationError> createSupplyOrder(CreateSupplyOrderCommand command);
}
