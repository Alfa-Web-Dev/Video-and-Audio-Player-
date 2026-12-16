package com.google.api.client.http;

import com.google.api.client.util.Beta;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@Deprecated
public interface BackOffPolicy {
    long a();

    boolean b(int r3);

    void reset();
}
