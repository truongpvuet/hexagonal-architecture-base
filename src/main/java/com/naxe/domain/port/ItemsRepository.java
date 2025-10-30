package com.naxe.domain.port;

import com.naxe.application.usecase.PlaceOrderUseCase;
import com.naxe.application.usecase.CancelOrderUseCase;

public interface ItemsRepository extends PlaceOrderUseCase, CancelOrderUseCase {

}
