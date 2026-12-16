package com.google.gson;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface FieldNamingStrategy {
    default List<String> alternateNames(Field r3) {
        return Collections.EMPTY_LIST;
    }

    String translateName(Field r3);
}
