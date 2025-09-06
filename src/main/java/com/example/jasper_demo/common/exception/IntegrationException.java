package com.example.jasper_demo.common.exception;

import org.terasoluna.gfw.common.exception.ResultMessagesNotificationException;
import org.terasoluna.gfw.common.message.ResultMessage;
import org.terasoluna.gfw.common.message.ResultMessages;

public class IntegrationException extends ResultMessagesNotificationException {
    private static final long serialVersionUID = 1L;

    public IntegrationException(String message) {
        super(ResultMessages.error().add(ResultMessage.fromText(message)));
    }

    public IntegrationException(ResultMessages messages) {
        super(messages);
    }

    public IntegrationException(ResultMessages messages, Throwable cause) {
        super(messages, cause);
    }
}

