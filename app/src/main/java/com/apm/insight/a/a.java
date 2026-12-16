package com.apm.insight.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.b.i;
import com.apm.insight.runtime.m;

/* JADX INFO: loaded from: classes2.dex */
public class a implements ICrashCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile a f23803d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile String f23804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile i.a f23805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile i.a f23806c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f23807e;

    private a() {
        this.f23807e = false;
    }

    public static a a() {
        if (f23803d != null) goto L16;
        monitor-enter(a.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f23803d != null) goto L11;
        f23803d = new a();     // Catch: Throwable -> L9
    L11:
        monitor-exit(a.class);     // Catch: Throwable -> L9
    L16:
        return f23803d;
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(@NonNull CrashType r3, @Nullable String r4, @Nullable Thread r5) {
        r3.equals(CrashType.NATIVE);
    }

    public final void a(String r3, i.a r4, i.a r5) {
        this.f23804a = r3;
        this.f23805b = r4;
        this.f23806c = r5;
        if (this.f23807e == true) goto L6;
        this.f23807e = true;
        m.a().a(new AnonymousClass1(this));
        return;
    }
}
