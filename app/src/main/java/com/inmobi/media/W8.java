package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class W8 extends AbstractC2901f2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final W8 f47639c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f47640d = null;

    static {
        f47639c = new W8();
        f47640d = new AtomicBoolean(true);
    }

    public W8() {
    }

    public final JSONObject a() {
        JSONObject r3 = new JSONObject();
        AtomicBoolean r4 = f47640d;
        r3.put("a-audioBannerEnabled", String.valueOf(r4.get()));
        if (r4.get() == false) goto L16;
        long r5 = this.f48238a / 1000;
        if (r5 == 0) goto L8;
        r3.put("a-lastAudioBannerPlayedTs", String.valueOf(r5));
    L8:
        int r6 = this.f48239b;
        if (r6 <= 0) goto L11;
        r3.put("a-audioBannerFreq", String.valueOf(r6));
    L11:
        Context r7 = Ji.f46860a;
        if (r7 == null) goto L16;
        ConcurrentHashMap r8 = Ea.f46485b;
        Ea r9 = Da.a(r7, "banner_audio_pref_file");
        Intrinsics.h("user_mute_count", "key");
        int r10 = r9.f46486a.getInt("user_mute_count", -1);
        if (r10 <= 0) goto L16;
        r3.put("a-b-umc", String.valueOf(r10));
    L16:
        return r3;
    }
}
