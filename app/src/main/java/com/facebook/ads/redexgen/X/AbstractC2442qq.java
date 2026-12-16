package com.facebook.ads.redexgen.X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2442qq {
    public static final int A00 = 0;
    public static final ExecutorService A01 = null;
    public static volatile boolean A02;

    static {
        A00 = Runtime.getRuntime().availableProcessors();
        A01 = Executors.newFixedThreadPool(A00);
        A02 = true;
    }
}
