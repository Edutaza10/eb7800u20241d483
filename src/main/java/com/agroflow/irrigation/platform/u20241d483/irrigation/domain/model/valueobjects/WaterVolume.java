package com.agroflow.irrigation.platform.u20241d483.irrigation.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record WaterVolume(BigDecimal amount, String unit) {
  private static final BigDecimal MAX_AMOUNT = new BigDecimal("99999999999.99");

  public WaterVolume {
    if (amount == null || amount.signum() < 0 || amount.compareTo(MAX_AMOUNT) > 0 || amount.stripTrailingZeros().scale()> 2) {
      throw new IllegalArgumentException("Invalid water amount");
    }
    if (!"L".equals(unit) && !"m3".equals(unit)) {
      throw new IllegalArgumentException("Amount Water unit ");
    }
    amount = amount.setScale(2, RoundingMode.UNNECESSARY);
  }

  public WaterVolume subtract(WaterVolume other) {
    if (other == null || unit .equals(other.unit)) {
      throw new IllegalArgumentException("Water Units do not watch ");
    }
    if(amount.compareTo(other.amount())<0){
      throw new IllegalArgumentException("Insufficient water volume");
    }
    return new WaterVolume(amount.subtract(other.amount()), unit);
  }
}
