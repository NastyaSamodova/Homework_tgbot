package ru.samanas.university.tgbot.tgbot.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.samanas.university.tgbot.tgbot.dto.ValuteCursOnDate;
import ru.samanas.university.tgbot.tgbot.service.CentralRussianBankService;

import java.util.List;

@RestController
public class CurrencyController {

    private final CentralRussianBankService centralRussianBankService;

    // Добавляем конструктор
    public CurrencyController(CentralRussianBankService centralRussianBankService) {
        this.centralRussianBankService = centralRussianBankService;
    }

    @GetMapping("/getCurrencies")
    public List<ValuteCursOnDate> getValuteCursOnDate() throws Exception {
        return centralRussianBankService.getCurrenciesFromCbr();
    }
}