package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public class JsonParseException extends JsonProcessingException {
    static final long serialVersionUID = 123;

    public JsonParseException(String r3, JsonLocation r4) {
        super(r3, r4);
    }

    public JsonParseException(String r3, JsonLocation r4, Throwable r5) {
        super(r3, r4, r5);
    }
}
