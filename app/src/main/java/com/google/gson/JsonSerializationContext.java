package com.google.gson;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public interface JsonSerializationContext {
    JsonElement serialize(Object r3);

    JsonElement serialize(Object r3, Type r4);
}
