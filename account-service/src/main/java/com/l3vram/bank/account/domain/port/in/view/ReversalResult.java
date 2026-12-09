package com.l3vram.bank.account.domain.port.in.view;

import com.l3vram.bank.account.domain.model.Movement;

public record ReversalResult(Movement original, Movement reversal) {
}
