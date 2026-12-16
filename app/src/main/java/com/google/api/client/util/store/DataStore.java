package com.google.api.client.util.store;

import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public interface DataStore<V extends Serializable> {
    DataStore a(String r3, Serializable r4);

    Serializable get(String r3);

    Set keySet();
}
