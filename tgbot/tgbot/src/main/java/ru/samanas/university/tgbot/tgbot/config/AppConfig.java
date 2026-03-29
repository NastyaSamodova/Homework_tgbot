package ru.samanas.university.tgbot.tgbot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import ru.samanas.university.tgbot.tgbot.dto.GetCursOnDateXml;
import ru.samanas.university.tgbot.tgbot.dto.GetCursOnDateXmlResponse;
import ru.samanas.university.tgbot.tgbot.dto.GetCursOnDateXmlResult;
import ru.samanas.university.tgbot.tgbot.dto.ValuteCursOnDate;
import ru.samanas.university.tgbot.tgbot.service.CentralRussianBankService;

import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPConstants;
import javax.xml.soap.SOAPException;

@Configuration
public class AppConfig {

    @Bean
    public CentralRussianBankService cbrService() throws SOAPException {
        CentralRussianBankService cbrService = new CentralRussianBankService();

        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setClassesToBeBound(
                GetCursOnDateXml.class,
                GetCursOnDateXmlResponse.class,
                GetCursOnDateXmlResult.class,
                ValuteCursOnDate.class
        );

        MessageFactory msgFactory = MessageFactory.newInstance(SOAPConstants.SOAP_1_2_PROTOCOL);
        SaajSoapMessageFactory messageFactory = new SaajSoapMessageFactory(msgFactory);

        cbrService.setMessageFactory(messageFactory);
        cbrService.setMarshaller(marshaller);
        cbrService.setUnmarshaller(marshaller);

        return cbrService;
    }
}