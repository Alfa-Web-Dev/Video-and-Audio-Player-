package com.google.api.client.testing.json;

import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonParser;
import com.google.api.client.json.JsonToken;
import com.google.api.client.util.Beta;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockJsonParser extends JsonParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f35489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JsonFactory f35490b;

    MockJsonParser(JsonFactory r3) {
        this.f35490b = r3;
    }

    @Override // com.google.api.client.json.JsonParser
    public void close() {
        this.f35489a = true;
    }

    @Override // com.google.api.client.json.JsonParser
    public BigInteger getBigIntegerValue() {
        return null;
    }

    @Override // com.google.api.client.json.JsonParser
    public byte getByteValue() {
        return 0;
    }

    @Override // com.google.api.client.json.JsonParser
    public String getCurrentName() {
        return null;
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonToken getCurrentToken() {
        return null;
    }

    @Override // com.google.api.client.json.JsonParser
    public BigDecimal getDecimalValue() {
        return null;
    }

    @Override // com.google.api.client.json.JsonParser
    public double getDoubleValue() {
        return 0.0d;
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonFactory getFactory() {
        return this.f35490b;
    }

    @Override // com.google.api.client.json.JsonParser
    public float getFloatValue() {
        return 0.0f;
    }

    @Override // com.google.api.client.json.JsonParser
    public int getIntValue() {
        return 0;
    }

    @Override // com.google.api.client.json.JsonParser
    public long getLongValue() {
        return 0;
    }

    @Override // com.google.api.client.json.JsonParser
    public short getShortValue() {
        return 0;
    }

    @Override // com.google.api.client.json.JsonParser
    public String getText() {
        return null;
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonToken nextToken() {
        return null;
    }

    @Override // com.google.api.client.json.JsonParser
    public JsonParser skipChildren() {
        return null;
    }
}
