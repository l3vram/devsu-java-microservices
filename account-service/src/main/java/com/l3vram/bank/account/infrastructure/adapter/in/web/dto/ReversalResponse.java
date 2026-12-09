package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

public record ReversalResponse(MovementResponse original, MovementResponse reverso) {
}
