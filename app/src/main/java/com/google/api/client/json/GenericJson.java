package com.google.api.client.json;

import com.google.api.client.util.GenericData;
import com.google.api.client.util.Throwables;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class GenericJson extends GenericData implements Cloneable {
    private JsonFactory jsonFactory;

    public GenericJson() {
    }

    @Override // com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericData clone() {
        return clone();
    }

    public final JsonFactory getFactory() {
        return this.jsonFactory;
    }

    @Override // com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return set(r3, r4);
    }

    public final void setFactory(JsonFactory r3) {
        this.jsonFactory = r3;
    }

    public String toPrettyString() throws IOException {
        JsonFactory r3 = this.jsonFactory;
        if (r3 == null) goto L7;
        return r3.toPrettyString(this);
    L7:
        return super.toString();
    }

    @Override // java.util.AbstractMap
    public String toString() {
        JsonFactory r3 = this.jsonFactory;
        if (r3 == null) goto L10;
        return r3.toString(this);
    L6:
        e = move-exception;
        throw Throwables.a(e);
    L10:
        return super.toString();
    }

    @Override // com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() {
        return clone();
    }

    @Override // com.google.api.client.util.GenericData
    public GenericJson set(String r3, Object r4) {
        return (GenericJson) super.set(r3, r4);
    }

    @Override // com.google.api.client.util.GenericData, java.util.AbstractMap
    public GenericJson clone() {
        return (GenericJson) super.clone();
    }
}
