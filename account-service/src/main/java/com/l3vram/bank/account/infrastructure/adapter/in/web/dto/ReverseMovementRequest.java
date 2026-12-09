package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

public record ReverseMovementRequest(@NotNull @AssertTrue(message = "solo se admite true") Boolean reversado) {
}

