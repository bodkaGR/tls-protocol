package net.bodkasoft.client.service;

import net.bodkasoft.common.model.MessageType;

import java.util.ArrayList;
import java.util.List;

public class MessageQueue {

    private final List<QueuedMessage> messages = new ArrayList<>();

    private record QueuedMessage(MessageType type, String text) {}

    public MessageQueue enqueue(MessageType type, String text) {
        messages.add(new QueuedMessage(type, text));
        return this;
    }

    public MessageQueue ready(String text) {
        return enqueue(MessageType.READY, text);
    }

    public MessageQueue data(String text) {
        return enqueue(MessageType.DATA, text);
    }

    public MessageQueue exit() {
        return enqueue(MessageType.EXIT, "");
    }

    public void flushTo(MessageService service) throws Exception {
        for (QueuedMessage msg : messages) {
            service.send(msg.type(), msg.text());
        }
        messages.clear();
    }

    public int size() {
        return messages.size();
    }

}
