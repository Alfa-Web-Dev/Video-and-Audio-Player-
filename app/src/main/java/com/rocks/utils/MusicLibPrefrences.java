package com.rocks.utils;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/rocks/utils/MusicLibPrefrences;", "", "<init>", "()V", "Landroid/content/Context;", "ctx", "", "Key", "a", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicLibPrefrences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MusicLibPrefrences f76777a = null;

    static {
        f76777a = new MusicLibPrefrences();
    }

    private MusicLibPrefrences() {
    }

    public final String a(Context r3, String r4) {
        Intrinsics.h(r3, "ctx");
        SharedPreferences r5 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r5.contains(r4) == true) goto L5;
        return null;
    L5:
        return r5.getString(r4, "");
    }
}
