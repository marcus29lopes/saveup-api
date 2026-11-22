package com.saveup.api.transaction.dto;

import java.math.BigDecimal;

public record FinancialSummaryResponse(
        BigDecimal totalDeposits,
        BigDecimal totalWithdrawals,
        BigDecimal netAmount
) {
}