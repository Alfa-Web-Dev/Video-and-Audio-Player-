package com.malmstein.fenster.helper;

import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.malmstein.fenster.activity.MyApplication;
import com.rocks.themelibrary.ExtensionKt;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final enum ExoPlayerBookmarkDataHolder extends Enum<ExoPlayerBookmarkDataHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExoPlayerBookmarkDataHolder f50607b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ ExoPlayerBookmarkDataHolder[] f50608c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap f50609a;

    static {
        f50607b = new ExoPlayerBookmarkDataHolder("INSTANCE", 0);
        f50608c = d();
    }

    private ExoPlayerBookmarkDataHolder(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ ExoPlayerBookmarkDataHolder[] d() {
        return new ExoPlayerBookmarkDataHolder[]{f50607b};
    }

    public static HashMap h() {
        ExoPlayerBookmarkDataHolder r3 = f50607b;
        HashMap r4 = r3.f50609a;
        if (r4 != null) goto L5;
    L8:
        HashMap r5 = i();
        r3.f50609a = r5;
        return r5;
    L5:
        if (r4.size() <= 0) goto L8;
        return r3.f50609a;
    }

    public static HashMap i() {
        return (HashMap) new Gson().fromJson(MyApplication.d().getSharedPreferences(MyApplication.d().getPackageName(), 0).getString("RESUME_HASH_MAP", ""), new AnonymousClass1().getType());
    L4:
        e = move-exception;
        ExtensionKt.y("Fetching Error Resume hashMap From SharedPreference  " + e.getMessage());
        return new HashMap();
    }

    public static void k(HashMap r3) {
        SharedPreferences.Editor r4 = MyApplication.d().getSharedPreferences(MyApplication.d().getPackageName(), 0).edit();     // Catch: Exception -> L4
        r4.putString("RESUME_HASH_MAP", new Gson().toJson(r3));     // Catch: Exception -> L4
        r4.apply();     // Catch: Exception -> L4
        return;
    }

    public static void o(HashMap r3) {
        f50607b.f50609a = r3;
    }

    public static void p(HashMap r3) {
        k(r3);
        f50607b.f50609a = r3;
    }

    public static ExoPlayerBookmarkDataHolder valueOf(String r3) {
        return (ExoPlayerBookmarkDataHolder) Enum.valueOf(ExoPlayerBookmarkDataHolder.class, r3);
    }

    public static ExoPlayerBookmarkDataHolder[] values() {
        return (ExoPlayerBookmarkDataHolder[]) f50608c.clone();
    }
}
