package com.github.kittinunf.fuel.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/github/kittinunf/fuel/core/Environment;", "a", "()Lcom/github/kittinunf/fuel/core/Environment;", "fuel"}, k = 2, mv = {1, 4, 0})
public final class EnvironmentKt {
    public static final Environment a() {
        Object r3 = Class.forName("com.github.kittinunf.fuel.android.util.AndroidEnvironment").newInstance();     // Catch: ClassNotFoundException -> L8
        if (r3 == null) goto L7;
        return (Environment) r3;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type com.github.kittinunf.fuel.core.Environment");     // Catch: ClassNotFoundException -> L8
    L9:
        return new DefaultEnvironment();
    }
}
