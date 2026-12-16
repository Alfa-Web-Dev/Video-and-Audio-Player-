package com.apm.insight.l;

import android.annotation.TargetApi;
import android.app.ActivityManager;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f24167a;

    static class a {
        private a() {
        }

        public long a(ActivityManager.MemoryInfo r3) {
            return 0;
        }

        /* synthetic */ a(byte r3) {
            this();
        }
    }

    @TargetApi(16)
    static class b extends a {
        private b() {
            super(0);
        }

        @Override // com.apm.insight.l.i.a
        public final long a(ActivityManager.MemoryInfo r3) {
            return r3.totalMem;
        }

        /* synthetic */ b(byte r3) {
            this();
        }
    }

    static {
        f24167a = new b(0);
    }

    public static long a(ActivityManager.MemoryInfo r3) {
        return f24167a.a(r3);
    }
}
