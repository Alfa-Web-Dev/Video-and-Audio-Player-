package com.mbridge.msdk.dycreator.subjectfactory;

import com.mbridge.msdk.dycreator.viewobserver.c;
import com.mbridge.msdk.dycreator.viewobserver.d;
import com.mbridge.msdk.dycreator.viewobserver.f;
import com.mbridge.msdk.dycreator.viewobserver.h;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f53314a;

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.subjectfactory.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0246a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f53315a = null;

        static {
            int[] r3 = new int[b.values().length];
            f53315a = r3;
            r3[b.f53316a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            f53315a[b.f53317b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            f53315a[b.f53318c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            f53315a[b.f53319d.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static final enum b extends Enum<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f53316a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f53317b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f53318c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f53319d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ b[] f53320e = null;

        static {
            f53316a = new b("VIEW_OBSERVER", 0);
            f53317b = new b("CLICK_OBSERVER", 1);
            f53318c = new b("EFFECT_OBSERVER", 2);
            f53319d = new b("REPORT_OBSERVER", 3);
            f53320e = d();
        }

        private b(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ b[] d() {
            return new b[]{f53316a, f53317b, f53318c, f53319d};
        }

        public static b valueOf(String r3) {
            return (b) Enum.valueOf(b.class, r3);
        }

        public static b[] values() {
            return (b[]) f53320e.clone();
        }
    }

    private a() {
    }

    public static a a() {
        if (f53314a != null) goto L16;
        monitor-enter(a.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53314a != null) goto L11;
        f53314a = new a();     // Catch: Throwable -> L9
    L11:
        monitor-exit(a.class);     // Catch: Throwable -> L9
    L16:
        return f53314a;
    }

    public <T extends com.mbridge.msdk.dycreator.viewobserver.a> T a(b r3) {
        int r4 = C0246a.f53315a[r3.ordinal()];
        if (r4 == 1) goto L19;
        if (r4 == 2) goto L17;
        if (r4 == 3) goto L15;
        if (r4 == 4) goto L13;
        return null;
    L13:
        return new h();
    L15:
        return new f();
    L17:
        return new c();
    L19:
        return new d();
    }
}
