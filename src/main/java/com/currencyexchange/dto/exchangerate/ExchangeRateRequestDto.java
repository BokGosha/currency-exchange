package com.currencyexchange.dto.exchangerate;

import com.currencyexchange.dto.currency.CurrencyCodePair;

public record ExchangeRateRequestDto(CurrencyCodePair currencyCodePair, String rate) {
}
