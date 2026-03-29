package ru.samanas.university.tgbot.tgbot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.samanas.university.tgbot.tgbot.dto.ValuteCursOnDate;

import javax.annotation.PostConstruct;
import java.util.List;

@Service
public class BotService extends TelegramLongPollingBot {

    private final CentralRussianBankService centralRussianBankService;

    @Value("${bot.name}")
    private String name;

    @Value("${bot.api.key}")
    private String token;

    public BotService(CentralRussianBankService centralRussianBankService) {
        this.centralRussianBankService = centralRussianBankService;
    }

    @Override
    public String getBotUsername() {
        return name;
    }

    @Override
    public String getBotToken() {
        return token;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            System.out.println("Получено сообщение от " + chatId + ": " + messageText);

            SendMessage message = new SendMessage();
            message.setChatId(String.valueOf(chatId));

            if (messageText.equalsIgnoreCase("/start")) {
                message.setText("Привет! Я бот для курсов валют.\n\nКоманды:\n/currentrates - курсы валют\n/start - приветствие");
            } else if (messageText.equalsIgnoreCase("/currentrates")) {
                try {
                    List<ValuteCursOnDate> currencies = centralRussianBankService.getCurrenciesFromCbr();
                    StringBuilder sb = new StringBuilder("Курсы валют:\n\n");
                    for (ValuteCursOnDate c : currencies) {
                        String code = c.getChCode();
                        if (code.equals("USD") || code.equals("EUR") || code.equals("CNY")) {
                            sb.append(c.getName()).append(" (").append(code).append("): ")
                                    .append(c.getCourse()).append(" руб.\n");
                        }
                    }
                    message.setText(sb.toString());
                } catch (Exception e) {
                    System.err.println("Ошибка получения курсов: " + e.getMessage());
                    message.setText("Ошибка получения курсов. Попробуйте позже.");
                }
            } else {
                message.setText("Неизвестная команда. Используйте /start или /currentrates");
            }

            try {
                execute(message);
            } catch (TelegramApiException e) {
                System.err.println("Ошибка отправки: " + e.getMessage());
            }
        }
    }

    @PostConstruct
    public void init() {
        System.out.println("Бот запущен: " + name);
    }
}