package com.agroflow.irrigation.platform.u20241d483.irrigation.application.commands;

import java.math.BigDecimal;

public record CreateSupplyOrderCommand(Long stationId, String farmCode, BigDecimal amount, String unit, String requestedAt) {
}
