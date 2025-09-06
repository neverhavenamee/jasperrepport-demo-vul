package com.example.jasper_demo.common.exception;

import org.terasoluna.gfw.common.exception.ResultMessagesNotificationException;
import org.terasoluna.gfw.common.message.ResultMessage;
import org.terasoluna.gfw.common.message.ResultMessages;

public class FormatReportTemplateException extends ResultMessagesNotificationException {
    private static final long serialVersionUID = 1L;

    public FormatReportTemplateException(String message) {
        super(ResultMessages.error().add(ResultMessage.fromText(message)));
    }

    public FormatReportTemplateException(ResultMessages messages) {
        super(messages);
    }

    public FormatReportTemplateException(ResultMessages messages, Throwable cause) {
        super(messages, cause);
    }
}

