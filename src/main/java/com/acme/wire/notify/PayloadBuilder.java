package com.acme.wire.notify;

import jakarta.enterprise.context.ApplicationScoped;
import org.json.JSONArray;
import org.json.JSONObject;

@ApplicationScoped
public class PayloadBuilder {

    public JSONObject buildEmailPayload(Notification n) {
        JSONObject payload = new JSONObject();
        payload.put("type", "email");
        payload.put("to", n.getRecipient());
        payload.put("subject", n.getSubject());

        JSONObject content = new JSONObject();
        content.put("text", n.getBody());
        content.put("html", "<p>" + n.getBody() + "</p>");
        payload.put("content", content);

        JSONObject headers = new JSONObject();
        headers.put("X-Wire-Transfer-Id", n.getId());
        headers.put("X-Priority", "high");
        payload.put("headers", headers);

        return payload;
    }

    public JSONObject buildSmsPayload(Notification n) {
        JSONObject payload = new JSONObject();
        payload.put("type", "sms");
        payload.put("phone", n.getRecipient());
        payload.put("message", n.getSubject() + ": " + n.getBody());
        payload.put("priority", "normal");
        return payload;
    }

    public JSONObject buildWebhookPayload(Notification n) {
        JSONObject payload = new JSONObject();
        payload.put("type", "webhook");
        payload.put("url", n.getRecipient());

        JSONObject event = new JSONObject();
        event.put("id", n.getId());
        event.put("subject", n.getSubject());
        event.put("detail", n.getBody());
        event.put("timestamp", n.getTimestamp());
        payload.put("event", event);

        JSONArray tags = new JSONArray();
        tags.put("wire-transfer");
        tags.put("notification");
        payload.put("tags", tags);

        return payload;
    }

    public JSONObject buildPayload(Notification n) {
        if (n.getChannel() == null) {
            return buildEmailPayload(n);
        }
        return switch (n.getChannel()) {
            case EMAIL -> buildEmailPayload(n);
            case SMS -> buildSmsPayload(n);
            case WEBHOOK -> buildWebhookPayload(n);
        };
    }
}
