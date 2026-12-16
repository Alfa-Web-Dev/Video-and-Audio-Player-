package com.apm.insight.l;

import android.annotation.TargetApi;
import android.os.Debug;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f24146a;

    /* JADX INFO: renamed from: com.apm.insight.l.c$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static Long a(Map<? super String, Long> r4, String r5, Long r6) {
            if (r5 == null) goto L11;
            if (r4 == null) goto L11;
            Long r3 = r4.get(r5);
            if (r3 == null) goto L8;
            r6 = Long.valueOf(r3.longValue() + r6.longValue());
        L8:
            r4.put(r5, r6);
            return r6;
        L11:
            return -1L;
        }

        public static Float a(Map<? super String, Float> r3) {
            Iterator<Float> r4 = r3.values().iterator();
            float r5 = 0.0f;
        L4:
            if (r4.hasNext() == false) goto L9;
            Float r6 = r4.next();
            if (r6 == null) goto L4;
            r5 = r5 + r6.floatValue();
            goto L4
        L9:
            return Float.valueOf(r5);
        }

        public static int a(Object r3, int r4) {
            if (r3 != null) goto L5;
        L12:
            return r4;
        L5:
            if ((r3 instanceof Integer) == false) goto L9;
            return ((Integer) r3).intValue();
        L9:
            if ((r3 instanceof String) == false) goto L12;
            return Integer.parseInt(String.valueOf(r3));
        }
    }

    static class a {
        private a() {
        }

        public int a(Debug.MemoryInfo r3) {
            return -1;
        }

        public int b(Debug.MemoryInfo r3) {
            return -1;
        }

        public int c(Debug.MemoryInfo r3) {
            return -1;
        }

        /* synthetic */ a(byte r3) {
            this();
        }
    }

    @TargetApi(19)
    static class b extends a {
        private b() {
            super(0);
        }

        @Override // com.apm.insight.l.c.a
        public final int a(Debug.MemoryInfo r3) {
            return r3.getTotalPrivateClean();
        }

        @Override // com.apm.insight.l.c.a
        public final int b(Debug.MemoryInfo r3) {
            return r3.getTotalSharedClean();
        }

        @Override // com.apm.insight.l.c.a
        public final int c(Debug.MemoryInfo r3) {
            return r3.getTotalSwappablePss();
        }

        /* synthetic */ b(byte r3) {
            this();
        }
    }

    static {
        f24146a = new b(0);
    }

    public static int a(Debug.MemoryInfo r3) {
        return f24146a.a(r3);
    }

    public static int b(Debug.MemoryInfo r3) {
        return f24146a.b(r3);
    }

    public static int c(Debug.MemoryInfo r3) {
        return f24146a.c(r3);
    }
}
