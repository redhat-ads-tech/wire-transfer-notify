package com.acme.wire.notify;

import java.time.Instant;
import java.util.UUID;

public class Notification {

    public enum Channel { EMAIL, SMS, WEBHOOK }
    public enum Status { PENDING, SENT, FAILED }

    private String id;
    private String timestamp;
    private Channel channel;
    private String recipient;
    private String subject;
    private String body;
    private Status status;

    public Notification() {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.timestamp = Instant.now().toString();
        this.status = Status.PENDING;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    public Channel getChannel() { return channel; }
    public void setChannel(Channel channel) { this.channel = channel; }
    public String getRecipient() { return recipient; }
    public void setRecipient(String recipient) { this.recipient = recipient; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}
