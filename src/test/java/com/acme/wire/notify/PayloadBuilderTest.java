package com.acme.wire.notify;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PayloadBuilderTest {

    private PayloadBuilder builder;

    @BeforeEach
    void setUp() {
        builder = new PayloadBuilder();
    }

    @Test
    void emailPayloadHasRequiredFields() {
        Notification n = new Notification();
        n.setChannel(Notification.Channel.EMAIL);
        n.setRecipient("ops@acme.com");
        n.setSubject("Wire WT-1001 completed");
        n.setBody("Transfer of $50,000 to account 9876 succeeded.");

        JSONObject payload = builder.buildEmailPayload(n);

        assertEquals("email", payload.getString("type"));
        assertEquals("ops@acme.com", payload.getString("to"));
        assertTrue(payload.has("content"));
        assertTrue(payload.getJSONObject("content").has("text"));
        assertTrue(payload.getJSONObject("content").has("html"));
        assertTrue(payload.has("headers"));
    }

    @Test
    void smsPayloadContainsMessage() {
        Notification n = new Notification();
        n.setChannel(Notification.Channel.SMS);
        n.setRecipient("+15551234567");
        n.setSubject("Wire WT-1002 flagged");
        n.setBody("Review required.");

        JSONObject payload = builder.buildSmsPayload(n);

        assertEquals("sms", payload.getString("type"));
        assertEquals("+15551234567", payload.getString("phone"));
        assertTrue(payload.getString("message").contains("Wire WT-1002 flagged"));
    }

    @Test
    void webhookPayloadIncludesEventAndTags() {
        Notification n = new Notification();
        n.setChannel(Notification.Channel.WEBHOOK);
        n.setRecipient("https://hooks.acme.com/wires");
        n.setSubject("Wire completed");
        n.setBody("All clear.");

        JSONObject payload = builder.buildWebhookPayload(n);

        assertEquals("webhook", payload.getString("type"));
        assertTrue(payload.has("event"));
        assertEquals(2, payload.getJSONArray("tags").length());
    }

    @Test
    void buildPayloadDispatchesByChannel() {
        Notification email = new Notification();
        email.setChannel(Notification.Channel.EMAIL);
        email.setRecipient("a@b.com");
        email.setSubject("s");
        email.setBody("b");

        assertEquals("email", builder.buildPayload(email).getString("type"));

        Notification sms = new Notification();
        sms.setChannel(Notification.Channel.SMS);
        sms.setRecipient("+1");
        sms.setSubject("s");
        sms.setBody("b");

        assertEquals("sms", builder.buildPayload(sms).getString("type"));
    }
}
