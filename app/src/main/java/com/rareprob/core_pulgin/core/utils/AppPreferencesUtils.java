package com.rareprob.core_pulgin.core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import w0.a;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"R7\u0010(\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010#j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001`$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/rareprob/core_pulgin/core/utils/AppPreferencesUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "", "key", "", "defaultValue", "f", "(Ljava/lang/String;JLandroid/content/Context;)J", "g", "(Ljava/lang/String;Landroid/content/Context;)J", "value", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;JLandroid/content/Context;)Z", "", "e", "(Ljava/lang/String;Landroid/content/Context;)I", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;ILandroid/content/Context;)Z", "c", "(Ljava/lang/String;ZLandroid/content/Context;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Landroid/content/Context;)Z", CampaignEx.JSON_KEY_AD_K, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "n", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Z", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lkotlin/Lazy;", "d", "()Ljava/util/HashMap;", "hashmap", "core-plugin-framework_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppPreferencesUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AppPreferencesUtils f58929a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f58930b = null;

    static {
        f58929a = new AppPreferencesUtils();
        f58930b = LazyKt.b(new a());
    }

    private AppPreferencesUtils() {
    }

    public static /* synthetic */ HashMap a() {
        return j();
    }

    private final HashMap d() {
        return (HashMap) f58930b.getValue();
    }

    private final SharedPreferences h(Context r3) {
        SharedPreferences r4 = r3.getSharedPreferences("app_preferences", 0);
        Intrinsics.g(r4, "getSharedPreferences(...)");
        return r4;
    }

    private static final HashMap j() {
        return new HashMap();
    }

    public final boolean b(String r3, Context r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "context");
        SharedPreferences r5 = h(r4);
        if (d().containsKey(r3) == false) goto L6;
        Object r6 = d().get(r3);
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) r6).booleanValue();
    L6:
        boolean r7 = r5.getBoolean(r3, false);
        Boolean r8 = Boolean.valueOf(r7);
        d().put(r3, r8);
        return r7;
    }

    public final boolean c(String r3, boolean r4, Context r5) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r5, "context");
        SharedPreferences r6 = h(r5);
        if (d().containsKey(r3) == false) goto L6;
        Object r7 = d().get(r3);
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) r7).booleanValue();
    L6:
        boolean r8 = r6.getBoolean(r3, r4);
        Boolean r9 = Boolean.valueOf(r8);
        d().put(r3, r9);
        return r8;
    }

    public final int e(String r3, Context r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "context");
        return h(r4).getInt(r3, 0);
    }

    public final long f(String r3, long r4, Context r5) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r5, "context");
        return h(r5).getLong(r3, r4);
    }

    public final long g(String r3, Context r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "context");
        return h(r4).getLong(r3, 0);
    }

    public final String i(String r3, Context r4) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "context");
        String r5 = h(r4).getString(r3, "");
        if (r5 != null) goto L5;
        return "";
    L5:
        return r5;
    }

    public final boolean k(String r3, boolean r4, Context r5) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r5, "context");
        SharedPreferences r6 = h(r5);
        Boolean r7 = Boolean.valueOf(r4);
        d().put(r3, r7);
        return r6.edit().putBoolean(r3, r4).commit();
    }

    public final boolean l(String r3, int r4, Context r5) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r5, "context");
        return h(r5).edit().putInt(r3, r4).commit();
    }

    public final boolean m(String r3, long r4, Context r5) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r5, "context");
        return h(r5).edit().putLong(r3, r4).commit();
    }

    public final boolean n(String r3, String r4, Context r5) {
        Intrinsics.h(r3, "key");
        Intrinsics.h(r4, "value");
        Intrinsics.h(r5, "context");
        return h(r5).edit().putString(r3, r4).commit();
    }
}
