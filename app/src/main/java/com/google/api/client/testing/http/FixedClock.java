package com.google.api.client.testing.http;

import com.google.api.client.util.Beta;
import com.google.api.client.util.Clock;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class FixedClock implements Clock {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicLong f35457a;

    @Override // com.google.api.client.util.Clock
    public long currentTimeMillis() {
        return this.f35457a.get();
    }
}
