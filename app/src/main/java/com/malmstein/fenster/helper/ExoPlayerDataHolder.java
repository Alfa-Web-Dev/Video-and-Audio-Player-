package com.malmstein.fenster.helper;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final enum ExoPlayerDataHolder extends Enum<ExoPlayerDataHolder> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ExoPlayerDataHolder f50610c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ ExoPlayerDataHolder[] f50611d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f50612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap f50613b;

    static {
        f50610c = new ExoPlayerDataHolder("INSTANCE", 0);
        f50611d = d();
    }

    private ExoPlayerDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ ExoPlayerDataHolder[] d() {
        return new ExoPlayerDataHolder[]{f50610c};
    }

    public static HashMap h() {
        ExoPlayerDataHolder r3 = f50610c;
        HashMap r4 = r3.f50613b;
        r3.f50613b = null;
        return r4;
    }

    public static List i() {
        return f50610c.f50612a;
    }

    public static String k(String r3) {
        return r3.substring(r3.lastIndexOf(".") + 1, r3.length());
    }

    public static void o(HashMap r3) {
        f50610c.f50613b = r3;
    }

    public static void p(List r3) {
        f50610c.f50612a = r3;
    }

    public static ExoPlayerDataHolder valueOf(String r3) {
        return (ExoPlayerDataHolder) Enum.valueOf(ExoPlayerDataHolder.class, r3);
    }

    public static ExoPlayerDataHolder[] values() {
        return (ExoPlayerDataHolder[]) f50611d.clone();
    }
}
