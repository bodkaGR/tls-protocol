package net.bodkasoft.common.registry;

import net.bodkasoft.common.exception.UnsupportedMessageTypeException;
import net.bodkasoft.common.handler.DataMessageHandler;
import net.bodkasoft.common.handler.ExitMessageHandler;
import net.bodkasoft.common.handler.MessageHandler;
import net.bodkasoft.common.handler.ReadyMessageHandler;
import net.bodkasoft.common.model.MessageType;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class MessageHandlerRegistry {

    private final Map<MessageType, MessageHandler> handlers;

    public MessageHandlerRegistry(List<MessageHandler> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toUnmodifiableMap(
                        MessageHandler::getSupportedType,
                        Function.identity()
                ));
    }

    public MessageHandler getHandler(MessageType type) {
        MessageHandler handler = handlers.get(type);
        if (handler == null) {
            throw new UnsupportedMessageTypeException("No handler registered for: ", type);
        }
        return handler;
    }

    public static MessageHandlerRegistry withDefaultHandlers() {
        return new MessageHandlerRegistry(List.of(
                new ReadyMessageHandler(),
                new DataMessageHandler(),
                new ExitMessageHandler()
        ));
    }
}
