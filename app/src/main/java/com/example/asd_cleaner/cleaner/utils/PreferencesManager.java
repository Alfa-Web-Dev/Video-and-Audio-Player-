package com.example.asd_cleaner.cleaner.utils;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/example/asd_cleaner/cleaner/utils/PreferencesManager;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "c", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "key", "", "value", "", "d", "(Landroid/content/Context;Ljava/lang/String;I)V", "defaultValue", "a", "(Landroid/content/Context;Ljava/lang/String;I)I", "asd_cleaner_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreferencesManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PreferencesManager f27349a = null;

    static {
        f27349a = new PreferencesManager();
    }

    private PreferencesManager() {
    }

    public static /* synthetic */ int b(PreferencesManager r3, Context r4, String r5, int r6, int r7, Object r8) {
        if ((r7 & 4) == 0) goto L6;
        r6 = 0;
    L6:
        return r3.a(r4, r5, r6);
    }

    private final SharedPreferences c(Context r3) {
        SharedPreferences r4 = r3.getSharedPreferences("MyPrefs", 0);
        Intrinsics.g(r4, "getSharedPreferences(...)");
        return r4;
    }

    public final int a(Context r3, String r4, int r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "key");
        return c(r3).getInt(r4, r5);
    }

    public final void d(Context r3, String r4, int r5) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "key");
        c(r3).edit().putInt(r4, r5).apply();
    }
}
