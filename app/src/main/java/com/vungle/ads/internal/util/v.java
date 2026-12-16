package com.vungle.ads.internal.util;

import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f81488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Regex f81489b = null;

    static {
        f81489b = new Regex("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}");
    }

    public static final /* synthetic */ boolean a() {
        return f81488a;
    }

    public static final /* synthetic */ Regex b() {
        return f81489b;
    }
}
