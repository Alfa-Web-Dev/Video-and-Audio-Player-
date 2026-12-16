package com.apm.insight.k;

import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConcurrentLinkedQueue<c> f24092a;

    /* JADX INFO: renamed from: com.apm.insight.k.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f24093a = null;

        static {
            int[] r3 = new int[CrashType.values().length];
            f24093a = r3;
            r3[CrashType.JAVA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f24093a[CrashType.LAUNCH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f24093a[CrashType.NATIVE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f24094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONObject f24095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CrashType f24096c;

        a(JSONObject r3, CrashType r4) {
            this.f24096c = r4;
            if (r4 != CrashType.LAUNCH) goto L5;
            this.f24094a = ((JSONArray) r3.opt("data")).optJSONObject(0);
        L6:
            this.f24095b = r3.optJSONObject("header");
            return;
        L5:
            this.f24094a = r3;
            goto L6
        }

        @Nullable
        public final String a() {
            return this.f24094a.optString("crash_thread_name", null);
        }

        public final long b() {
            return this.f24094a.optInt("app_start_time", -1);
        }

        @Nullable
        public final String c() {
            int r3 = AnonymousClass1.f24093a[this.f24096c.ordinal()];
            if (r3 == 1) goto L14;
            if (r3 == 2) goto L12;
            if (r3 == 3) goto L10;
            return null;
        L10:
            return this.f24094a.optString("data", null);
        L12:
            return this.f24094a.optString("stack", null);
        L14:
            return this.f24094a.optString("data", null);
        }
    }

    static {
        f24092a = new ConcurrentLinkedQueue();
    }

    static void a(CrashType r3, JSONObject r4) {
        ConcurrentLinkedQueue<c> r5 = f24092a;
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isEmpty() == true) goto L15;
        new a(r4, r3);
    L9:
        if (f24092a.isEmpty() == true) goto L11;
        f24092a.poll();
        goto L9
    L11:
        f24092a = null;
        return;
    }
}
