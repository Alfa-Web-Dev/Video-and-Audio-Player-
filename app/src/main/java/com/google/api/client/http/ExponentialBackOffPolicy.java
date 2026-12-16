package com.google.api.client.http;

import com.google.api.client.util.Beta;
import com.google.api.client.util.ExponentialBackOff;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@Deprecated
public class ExponentialBackOffPolicy implements BackOffPolicy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExponentialBackOff f35174a;

    @Beta
    @Deprecated
    public static class Builder {
    }

    @Override // com.google.api.client.http.BackOffPolicy
    public long a() {
        return this.f35174a.a();
    }

    @Override // com.google.api.client.http.BackOffPolicy
    public boolean b(int r3) {
        if (r3 != 500) goto L5;
        return true;
    L5:
        if (r3 == 503) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // com.google.api.client.http.BackOffPolicy
    public final void reset() {
        this.f35174a.reset();
    }
}
