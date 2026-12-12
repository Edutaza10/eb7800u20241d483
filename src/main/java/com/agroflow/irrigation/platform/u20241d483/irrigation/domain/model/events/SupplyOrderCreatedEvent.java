package com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.events;

import com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record SupplyOrderCreatedEvent(Long stationId,
                                      Long orderId,
                                      WaterVolume requestedVolume,
                                      LocalDateTime requestedAt) {
}
