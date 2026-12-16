package com.google.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public interface JsonDeserializer<T> {
    T deserialize(JsonElement r3, Type r4, JsonDeserializationContext r5) throws JsonParseException;
}
