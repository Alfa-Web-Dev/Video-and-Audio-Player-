package com.google.crypto.tink;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class KeyStatus {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final KeyStatus f38391b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KeyStatus f38392c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KeyStatus f38393d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f38394a;

    static {
        f38391b = new KeyStatus("ENABLED");
        f38392c = new KeyStatus("DISABLED");
        f38393d = new KeyStatus("DESTROYED");
    }

    private KeyStatus(String r3) {
        this.f38394a = r3;
    }

    public String toString() {
        return this.f38394a;
    }
}
