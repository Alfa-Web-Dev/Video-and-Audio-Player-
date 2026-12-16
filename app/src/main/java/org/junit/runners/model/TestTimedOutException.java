package org.junit.runners.model;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class TestTimedOutException extends Exception {
    private static final long serialVersionUID = 31935685163547539L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeUnit f99546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f99547b;

    public TestTimedOutException(long r3, TimeUnit r5) {
        super(String.format("test timed out after %d %s", new Object[]{Long.valueOf(r3), r5.name().toLowerCase()}));
        this.f99546a = r5;
        this.f99547b = r3;
    }
}
