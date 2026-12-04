package com.currencyexchange.servlet.currency;

import com.currencyexchange.util.JsonResponseWriter;
import com.currencyexchange.util.UriParser;
import com.currencyexchange.listener.AppContextAttributes;
import com.currencyexchange.service.currency.CurrencyService;
import com.currencyexchange.validator.CurrencyValidator;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/currency/*")
public class CurrencyServlet extends HttpServlet {

    private CurrencyService currencyService;
    private CurrencyValidator currencyValidator;

    @Override
    public void init() {
        currencyService = (CurrencyService) getServletContext().getAttribute(AppContextAttributes.CURRENCY_SERVICE);
        currencyValidator = (CurrencyValidator) getServletContext().getAttribute(AppContextAttributes.CURRENCY_VALIDATOR);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String code = UriParser.parse(request.getPathInfo());

        currencyValidator.validateCode(code);

        JsonResponseWriter.writeOk(response, currencyService.getByCode(code));
    }
}
