package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
public final class Objects {

    /* JADX INFO: renamed from: com.google.api.client.repackaged.com.google.common.base.Objects$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class ToStringHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ValueHolder f35404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f35405c;

        private static final class ValueHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f35406a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f35407b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            ValueHolder f35408c;
        }

        public String toString() {
            boolean r3 = this.f35405c;
            StringBuilder r4 = new StringBuilder(32);
            r4.append(this.f35403a);
            r4.append('{');
            ValueHolder r5 = this.f35404b.f35408c;
            String r6 = "";
        L3:
            if (r5 == null) goto L12;
            if (r3 == true) goto L6;
        L7:
            r4.append(r6);
            String r7 = r5.f35406a;
            if (r7 == null) goto L10;
            r4.append(r7);
            r4.append('=');
        L10:
            r4.append(r5.f35407b);
            r6 = ", ";
        L11:
            r5 = r5.f35408c;
            goto L3
        L6:
            if (r5.f35407b == null) goto L11;
        L12:
            r4.append('}');
            return r4.toString();
        }
    }

    public static boolean a(Object r3, Object r4) {
        if (r3 == r4) goto L9;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.equals(r4) == true) goto L12;
        return false;
    L12:
        return true;
    L9:
        return true;
    }
}
