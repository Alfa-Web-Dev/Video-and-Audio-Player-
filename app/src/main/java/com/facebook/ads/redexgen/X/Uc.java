package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Uc {
    public static final AtomicLong A07 = null;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final Uri A04;
    public final NX A05;
    public final Map<String, List<String>> A06;

    static {
        A07 = new AtomicLong();
    }

    public Uc(long r13, NX r15, long r16) {
        if (r15 == null) goto L7;
        Uri r4 = r15.A06;
    L5:
        this(r13, r15, r4, Collections.emptyMap(), r16, 0, 0);
        return;
    L7:
        r4 = null;
        goto L5
    }

    public Uc(long r3, NX r4, Uri r5, Map<String, List<String>> responseHeaders, long r6, long r8, long r10) {
        this.A03 = r3;
        this.A05 = r4;
        this.A04 = r5;
        this.A06 = responseHeaders;
        this.A01 = r6;
        this.A02 = r8;
        this.A00 = r10;
    }

    public static long A00() {
        return A07.getAndIncrement();
    }
}
