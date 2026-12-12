package com.agroflow.irrigation.platform.u20241d483.irrigation.application.internal;

import com.agroflow.irrigation.platform.u20241d483.shared.application.result.ApplicationError;

public class OrderRejectedException extends RuntimeException{
  private final ApplicationError error;
  public OrderRejectedException(ApplicationError error) {
    super(error.message());
    this.error = error;
  }

  public ApplicationError error(){
    return error;
  }
}
