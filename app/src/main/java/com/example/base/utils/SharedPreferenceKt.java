package com.example.base.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.example.game_lib.GameContextImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0016\u001a!\u0010\u0004\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0010\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001a\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001d\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010 \u001a\u00020\u00172\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b \u0010!\u001a)\u0010\"\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u0017¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010$\u001a\u00020\u00172\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b$\u0010%\u001a!\u0010&\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b&\u0010'\u001a)\u0010(\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b(\u0010)\u001a\r\u0010*\u001a\u00020\u0012¢\u0006\u0004\b*\u0010+\u001a\u000f\u0010,\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010.\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0017¢\u0006\u0004\b.\u0010\u0019\u001a\u0017\u0010/\u001a\u00020\u00172\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b/\u0010%\u001a\u0017\u00100\u001a\u00020\u00172\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"", "Key", "Value", "", "t", "(Ljava/lang/String;Ljava/lang/String;)V", "", "n", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "context", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Ljava/lang/String;Z)V", "defaultvalue", "c", "(Ljava/lang/String;Z)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/lang/String;Z)Z", "", "r", "(Ljava/lang/String;Ljava/lang/Long;)V", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/lang/String;", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;I)V", "p", "(Landroid/content/Context;Ljava/lang/String;I)V", "", "o", "(Ljava/lang/String;F)V", "defaultValue", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;I)I", "g", "(Landroid/content/Context;Ljava/lang/String;I)I", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)I", "f", "(Landroid/content/Context;Ljava/lang/String;)I", "e", "(Landroid/content/Context;Ljava/lang/String;F)F", "d", "()J", "a", "()Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "j", CmcdData.STREAM_TYPE_LIVE, "(Landroid/content/Context;)I", "base_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SharedPreferenceKt {
    public static final String a() {
        GameContextImpl.Companion r3 = GameContextImpl.f30840a;     // Catch: PackageManager.NameNotFoundException -> L4
        Context r4 = r3.a();     // Catch: PackageManager.NameNotFoundException -> L4
        Intrinsics.e(r4);     // Catch: PackageManager.NameNotFoundException -> L4
        PackageManager r5 = r4.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L4
        Context r6 = r3.a();     // Catch: PackageManager.NameNotFoundException -> L4
        Intrinsics.e(r6);     // Catch: PackageManager.NameNotFoundException -> L4
        return r5.getPackageInfo(r6.getPackageName(), 0).versionName;
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static final boolean b(Context r3, String r4, boolean r5) {
        if (r3 == null) goto L7;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == false) goto L7;
        return r6.getBoolean(r4, r5);
    L7:
        return r5;
    }

    public static final boolean c(String r3, boolean r4) {
        GameContextImpl.Companion r5 = GameContextImpl.f30840a;     // Catch: Exception -> L14
        if (r5.a() == null) goto L13;
        Context r6 = r5.a();     // Catch: Exception -> L14
        if (r6 == null) goto L7;
        SharedPreferences r7 = r6.getSharedPreferences("com.music.rockes", 0);     // Catch: Exception -> L14
    L8:
        if (r7 == null) goto L13;
        if (r7.contains(r3) != true) goto L13;
        return r7.getBoolean(r3, r4);
    L7:
        r7 = null;
    L13:
        return r4;
    }

    public static final long d() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static final float e(Context r3, String r4, float r5) {
        if (r3 == null) goto L7;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == false) goto L7;
        return r6.getFloat(r4, r5);
    L7:
        return r5;
    }

    public static final int f(Context r3, String r4) {
        if (r3 == null) goto L8;
        SharedPreferences r5 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r5.contains(r4) == false) goto L8;
        return r5.getInt(r4, 0);
    L8:
        return 0;
    }

    public static final int g(Context r3, String r4, int r5) {
        if (r3 == null) goto L12;
        Context r6 = GameContextImpl.f30840a.a();
        if (r6 == null) goto L6;
        SharedPreferences r7 = r6.getSharedPreferences("com.music.rockes", 0);
    L7:
        if (r7 == null) goto L12;
        if (r7.contains(r4) != true) goto L12;
        return r7.getInt(r4, r5);
    L6:
        r7 = null;
    L12:
        return r5;
    }

    public static final int h(String r4) {
        Context r3 = GameContextImpl.f30840a.a();
        if (r3 == null) goto L5;
        SharedPreferences r5 = r3.getSharedPreferences("com.music.rockes", 0);
    L6:
        if (r5 != null) goto L8;
    L11:
        return 0;
    L8:
        if (r5.contains(r4) != true) goto L11;
        return r5.getInt(r4, 0);
    L5:
        r5 = null;
        goto L6
    }

    public static final int i(String r3, int r4) {
        Context r5 = GameContextImpl.f30840a.a();
        if (r5 == null) goto L5;
        SharedPreferences r6 = r5.getSharedPreferences("com.music.rockes", 0);
    L6:
        if (r6 != null) goto L8;
    L11:
        return r4;
    L8:
        if (r6.contains(r3) != true) goto L11;
        return r6.getInt(r3, r4);
    L5:
        r6 = null;
        goto L6
    }

    public static final int j(String r4) {
        GameContextImpl.Companion r3 = GameContextImpl.f30840a;     // Catch: Exception -> L13
        Context r5 = r3.a();     // Catch: Exception -> L13
        if (r5 == null) goto L6;
        Context r6 = r3.a();     // Catch: Exception -> L13
        Intrinsics.e(r6);     // Catch: Exception -> L13
        SharedPreferences r7 = r5.getSharedPreferences(r6.getPackageName(), 0);     // Catch: Exception -> L13
    L7:
        if (r7 == null) goto L12;
        if (r7.contains(r4) != true) goto L12;
        return r7.getInt(r4, 1);
    L6:
        r7 = null;
    L12:
        return 1;
    }

    public static final String k(String r4) {
        Context r3 = GameContextImpl.f30840a.a();
        if (r3 == null) goto L5;
        SharedPreferences r5 = r3.getSharedPreferences("com.music.rockes", 0);
    L6:
        if (r5 != null) goto L8;
    L11:
        return null;
    L8:
        if (r5.contains(r4) != true) goto L11;
        return r5.getString(r4, "");
    L5:
        r5 = null;
        goto L6
    }

    public static final int l(Context r5) {
        if (r5 != null) goto L15;
        return -1;
    L15:
        SharedPreferences r3 = r5.getSharedPreferences("com.music.rockes", 0);     // Catch: Throwable -> L14
        if (r3.contains("SUBTITLE_TEXT_COLOR") == true) goto L8;
        int r4 = r3.getInt("SUBTITLE_COLOR", 0);     // Catch: Throwable -> L14
        if (r4 == 0) goto L13;
        return ContextCompat.getColor(r5, r4);
    L8:
        return r3.getInt("SUBTITLE_TEXT_COLOR", -1);
    L13:
        return -1;
    }

    public static final void m(Context r3, String r4, boolean r5) {
        if (GameContextImpl.f30840a.a() == null) goto L15;
        SharedPreferences.Editor r6 = null;
        if (r3 == null) goto L7;
        SharedPreferences r7 = r3.getSharedPreferences("com.music.rockes", 0);
    L8:
        if (r7 == null) goto L10;
        r6 = r7.edit();
    L10:
        if (r6 == null) goto L12;
        r6.putBoolean(r4, r5);
    L12:
        if (r6 == null) goto L16;
        r6.apply();
        return;
    L16:
        return;
    L7:
        r7 = null;
        goto L8
    }

    public static final void n(String r4, boolean r5) {
        GameContextImpl.Companion r3 = GameContextImpl.f30840a;
        if (r3.a() == null) goto L15;
        Context r6 = r3.a();
        SharedPreferences.Editor r7 = null;
        if (r6 == null) goto L7;
        SharedPreferences r8 = r6.getSharedPreferences("com.music.rockes", 0);
    L8:
        if (r8 == null) goto L10;
        r7 = r8.edit();
    L10:
        if (r7 == null) goto L12;
        r7.putBoolean(r4, r5);
    L12:
        if (r7 == null) goto L16;
        r7.apply();
        return;
    L16:
        return;
    L7:
        r8 = null;
        goto L8
    }

    public static final void o(String r4, float r5) {
        Context r3 = GameContextImpl.f30840a.a();
        SharedPreferences.Editor r6 = null;
        if (r3 == null) goto L5;
        SharedPreferences r7 = r3.getSharedPreferences("com.music.rockes", 0);
    L6:
        if (r7 == null) goto L8;
        r6 = r7.edit();
    L8:
        if (r6 == null) goto L10;
        r6.putFloat(r4, r5);
    L10:
        if (r6 == null) goto L13;
        r6.apply();
        return;
    L13:
        return;
    L5:
        r7 = null;
        goto L6
    }

    public static final void p(Context r3, String r4, int r5) {
        if (r3 == null) goto L14;
        Context r6 = GameContextImpl.f30840a.a();
        SharedPreferences.Editor r7 = null;
        if (r6 == null) goto L6;
        SharedPreferences r8 = r6.getSharedPreferences("com.music.rockes", 0);
    L7:
        if (r8 == null) goto L9;
        r7 = r8.edit();
    L9:
        if (r7 == null) goto L11;
        r7.putInt(r4, r5);
    L11:
        if (r7 == null) goto L15;
        r7.apply();
        return;
    L15:
        return;
    L6:
        r8 = null;
        goto L7
    }

    public static final void q(String r4, int r5) {
        Context r3 = GameContextImpl.f30840a.a();
        SharedPreferences.Editor r6 = null;
        if (r3 == null) goto L5;
        SharedPreferences r7 = r3.getSharedPreferences("com.music.rockes", 0);
    L6:
        if (r7 == null) goto L8;
        r6 = r7.edit();
    L8:
        if (r6 == null) goto L10;
        r6.putInt(r4, r5);
    L10:
        if (r6 == null) goto L13;
        r6.apply();
        return;
    L13:
        return;
    L5:
        r7 = null;
        goto L6
    }

    public static final void r(String r4, Long r5) {
        Context r3 = GameContextImpl.f30840a.a();
        SharedPreferences.Editor r6 = null;
        if (r3 == null) goto L5;
        SharedPreferences r7 = r3.getSharedPreferences("com.music.rockes", 0);
    L6:
        if (r7 == null) goto L8;
        r6 = r7.edit();
    L8:
        if (r6 == null) goto L10;
        Intrinsics.e(r5);
        r6.putLong(r4, r5.longValue());
    L10:
        if (r6 == null) goto L13;
        r6.apply();
        return;
    L13:
        return;
    L5:
        r7 = null;
        goto L6
    }

    public static final void s(String r4, int r5) {
        GameContextImpl.Companion r3 = GameContextImpl.f30840a;     // Catch: Exception -> L13
        Context r6 = r3.a();     // Catch: Exception -> L13
        SharedPreferences.Editor r7 = null;
        if (r6 == null) goto L5;
        Context r8 = r3.a();     // Catch: Exception -> L13
        Intrinsics.e(r8);     // Catch: Exception -> L13
        SharedPreferences r9 = r6.getSharedPreferences(r8.getPackageName(), 0);     // Catch: Exception -> L13
    L6:
        if (r9 == null) goto L8;
        r7 = r9.edit();     // Catch: Exception -> L13
    L8:
        if (r7 == null) goto L10;
        r7.putInt(r4, r5);     // Catch: Exception -> L13
    L10:
        if (r7 == null) goto L16;
        r7.apply();     // Catch: Exception -> L13
        return;
    L16:
        return;
    L5:
        r9 = null;
    }

    public static final void t(String r4, String r5) {
        GameContextImpl.Companion r3 = GameContextImpl.f30840a;
        if (r3.a() == null) goto L15;
        Context r6 = r3.a();
        SharedPreferences.Editor r7 = null;
        if (r6 == null) goto L7;
        SharedPreferences r8 = r6.getSharedPreferences("com.music.rockes", 0);
    L8:
        if (r8 == null) goto L10;
        r7 = r8.edit();
    L10:
        if (r7 == null) goto L12;
        r7.putString(r4, r5);
    L12:
        if (r7 == null) goto L16;
        r7.apply();
        return;
    L16:
        return;
    L7:
        r8 = null;
        goto L8
    }
}
