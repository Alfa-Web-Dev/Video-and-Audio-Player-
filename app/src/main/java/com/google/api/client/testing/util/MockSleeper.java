package com.google.api.client.testing.util;

import com.google.api.client.util.Beta;
import com.google.api.client.util.Sleeper;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockSleeper implements Sleeper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f35501c;

    @Override // com.google.api.client.util.Sleeper
    public void sleep(long r3) {
        this.f35500b++;
        this.f35501c = r3;
    }
}
