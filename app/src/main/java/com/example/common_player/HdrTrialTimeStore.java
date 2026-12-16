package com.example.common_player;

import android.content.Context;
import android.os.SystemClock;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.themelibrary.AppThemePrefrences;
import com.rocks.themelibrary.HDRFilterConfigData;
import com.rocks.themelibrary.ThemeAppContextImpl;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/example/common_player/HdrTrialTimeStore;", "", "<init>", "()V", "", "e", "Lcom/rocks/themelibrary/HDRFilterConfigData;", "config", "", "f", "(Lcom/rocks/themelibrary/HDRFilterConfigData;)J", "d", "c", "()J", "deltaMs", "a", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "cachedUsedMs", "lastSavedAt", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HdrTrialTimeStore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HdrTrialTimeStore f28041a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f28042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f28043c;

    static {
        f28041a = new HdrTrialTimeStore();
        f28042b = -1;
    }

    private HdrTrialTimeStore() {
    }

    private final void e() {
        Context r3 = ThemeAppContextImpl.f75108a.a();
        if (r3 != null) goto L5;
        return;
    L5:
        AppThemePrefrences.v(r3, "hdr_trial_used_ms", Long.valueOf(f28042b));
    }

    public final synchronized void a(long r5) {
        monitor-enter(this);
        if (r5 > 0) goto L17;
        monitor-exit(this);
        return;
    L17:
        f28042b = c() + r5;     // Catch: Throwable -> L11
        long r6 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L11
        if ((r6 - f28043c) < 5000) goto L13;
        e();     // Catch: Throwable -> L11
        f28043c = r6;     // Catch: Throwable -> L11
    L13:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public final synchronized void b() {
        monitor-enter(this);
    L7:
        th = move-exception;
        throw th;
    L4:
        if (f28042b < 0) goto L9;
        e();     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
    }

    public final synchronized long c() {
        monitor-enter(this);
        long r3 = f28042b;     // Catch: Throwable -> L17
        long r4 = 0;
        if (r3 < 0) goto L8;
        monitor-exit(this);
        return r3;
    L8:
        Context r5 = ThemeAppContextImpl.f75108a.a();     // Catch: Throwable -> L17
        if (r5 != null) goto L12;
        monitor-exit(this);
        return 0;
    L12:
        long r6 = AppThemePrefrences.i(r5, "hdr_trial_used_ms", -1);     // Catch: Throwable -> L17
        if (r6 >= 0) goto L22;
        long r7 = AppThemePrefrences.F();     // Catch: Throwable -> L17
        if (r7 <= 0) goto L19;
        r4 = RangesKt.f(System.currentTimeMillis() - r7, 0);     // Catch: Throwable -> L17
    L19:
        if (r7 <= 0) goto L21;
        AppThemePrefrences.v(r5, "hdr_trial_used_ms", Long.valueOf(r4));     // Catch: Throwable -> L17
    L21:
        r6 = r4;
    L22:
        f28042b = r6;     // Catch: Throwable -> L17
        monitor-exit(this);
        return r6;
    L17:
        th = move-exception;
        throw th;
    }

    public final long d(HDRFilterConfigData r5) {
        return RangesKt.f(f(r5) - c(), 0);
    }

    public final long f(HDRFilterConfigData r5) {
        if (r5 == null) goto L5;
        long r3 = r5.getTrialTimeInMinutes();
    L7:
        if (r3 > 0) goto L10;
        return 0;
    L10:
        return RangesKt.i(r3, 525600) * 60000;
    L5:
        r3 = 0;
        goto L7
    }
}
