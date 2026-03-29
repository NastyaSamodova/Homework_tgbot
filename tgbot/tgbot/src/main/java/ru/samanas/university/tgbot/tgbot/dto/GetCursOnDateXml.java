package ru.samanas.university.tgbot.tgbot.dto;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;

@XmlRootElement(name = "GetCursOnDateXML", namespace = "http://web.cbr.ru/")
@XmlAccessorType(XmlAccessType.FIELD)
public class GetCursOnDateXml {

    @XmlElement(name = "On_date", required = true, namespace = "http://web.cbr.ru/")
    private XMLGregorianCalendar onDate;

    public XMLGregorianCalendar getOnDate() {
        return onDate;
    }

    public void setOnDate(XMLGregorianCalendar onDate) {
        this.onDate = onDate;
    }
}