package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.time.Clock;
import com.google.firebase.installations.time.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class Utils {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f44098b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f44099c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Utils f44100d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Clock f44101a;

    static {
        f44098b = TimeUnit.HOURS.toSeconds(1);
        f44099c = Pattern.compile("\\AA[\\w-]{38}\\z");
    }

    private Utils(Clock r3) {
        this.f44101a = r3;
    }

    public static Utils c() {
        return d(SystemClock.a());
    }

    public static Utils d(Clock r3) {
        if (f44100d != null) goto L6;
        f44100d = new Utils(r3);
    L6:
        return f44100d;
    }

    static boolean g(String r3) {
        return f44099c.matcher(r3).matches();
    }

    static boolean h(String r3) {
        return r3.contains(":");
    }

    public long a() {
        return this.f44101a.currentTimeMillis();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(PersistedInstallationEntry r9) {
        if (TextUtils.isEmpty(r9.b()) == false) goto L6;
        return true;
    L6:
        if ((r9.h() + r9.c()) >= (b() + f44098b)) goto L8;
        return true;
    L8:
        return false;
    }
}
