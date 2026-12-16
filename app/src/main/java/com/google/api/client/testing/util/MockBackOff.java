package com.google.api.client.testing.util;

import com.google.api.client.util.BackOff;
import com.google.api.client.util.Beta;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockBackOff implements BackOff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f35497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35499c;

    @Override // com.google.api.client.util.BackOff
    public long a() {
        int r3 = this.f35499c;
        if (r3 >= this.f35498b) goto L9;
        long r4 = this.f35497a;
        if (r4 == (-1)) goto L9;
        this.f35499c = r3 + 1;
        return r4;
    L9:
        return -1;
    }

    @Override // com.google.api.client.util.BackOff
    public void reset() {
        this.f35499c = 0;
    }
}
