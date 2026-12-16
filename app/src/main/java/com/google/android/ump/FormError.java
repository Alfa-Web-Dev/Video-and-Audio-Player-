package com.google.android.ump;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class FormError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f34962b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ErrorCode {
    }

    public FormError(int r3, String r4) {
        this.f34961a = r3;
        this.f34962b = r4;
    }

    public String a() {
        return this.f34962b;
    }
}
