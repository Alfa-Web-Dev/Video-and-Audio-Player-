package com.google.api.client.testing.http;

import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockHttpTransport extends HttpTransport {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f35462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MockLowLevelHttpRequest f35463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MockLowLevelHttpResponse f35464e;

    @Beta
    public static class Builder {
    }

    @Override // com.google.api.client.http.HttpTransport
    public LowLevelHttpRequest b(String r3, String r4) {
        Preconditions.c(e(r3), "HTTP method %s not supported", new Object[]{r3});
        MockLowLevelHttpRequest r5 = this.f35463d;
        if (r5 == null) goto L5;
        return r5;
    L5:
        MockLowLevelHttpRequest r6 = new MockLowLevelHttpRequest(r4);
        MockLowLevelHttpResponse r7 = this.f35464e;
        if (r7 == null) goto L8;
        r6.n(r7);
    L8:
        return r6;
    }

    @Override // com.google.api.client.http.HttpTransport
    public boolean e(String r3) {
        Set r4 = this.f35462c;
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.contains(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
