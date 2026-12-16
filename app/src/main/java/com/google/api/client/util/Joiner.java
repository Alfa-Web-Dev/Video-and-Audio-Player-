package com.google.api.client.util;

/* JADX INFO: loaded from: classes4.dex */
public final class Joiner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.api.client.repackaged.com.google.common.base.Joiner f35585a;

    private Joiner(com.google.api.client.repackaged.com.google.common.base.Joiner r3) {
        this.f35585a = r3;
    }

    public static Joiner b(char r3) {
        return new Joiner(com.google.api.client.repackaged.com.google.common.base.Joiner.g(r3));
    }

    public final String a(Iterable r3) {
        return this.f35585a.e(r3);
    }
}
