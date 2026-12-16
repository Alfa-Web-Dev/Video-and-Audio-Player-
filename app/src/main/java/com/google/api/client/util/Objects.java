package com.google.api.client.util;

/* JADX INFO: loaded from: classes4.dex */
public final class Objects {

    /* JADX INFO: renamed from: com.google.api.client.util.Objects$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class ToStringHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ValueHolder f35598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ValueHolder f35599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f35600d;

        private static final class ValueHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f35601a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f35602b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            ValueHolder f35603c;

            private ValueHolder() {
            }

            /* synthetic */ ValueHolder(AnonymousClass1 r3) {
                this();
            }
        }

        ToStringHelper(String r3) {
            ValueHolder r4 = new ValueHolder(null);
            this.f35598b = r4;
            this.f35599c = r4;
            this.f35597a = r3;
        }

        private ValueHolder b() {
            ValueHolder r3 = new ValueHolder(null);
            this.f35599c.f35603c = r3;
            this.f35599c = r3;
            return r3;
        }

        private ToStringHelper c(String r3, Object r4) {
            ValueHolder r5 = b();
            r5.f35602b = r4;
            r5.f35601a = (String) Preconditions.d(r3);
            return this;
        }

        public ToStringHelper a(String r3, Object r4) {
            return c(r3, r4);
        }

        public String toString() {
            boolean r3 = this.f35600d;
            StringBuilder r4 = new StringBuilder(32);
            r4.append(this.f35597a);
            r4.append('{');
            ValueHolder r5 = this.f35598b.f35603c;
            String r6 = "";
        L3:
            if (r5 == null) goto L12;
            if (r3 == true) goto L6;
        L7:
            r4.append(r6);
            String r7 = r5.f35601a;
            if (r7 == null) goto L10;
            r4.append(r7);
            r4.append('=');
        L10:
            r4.append(r5.f35602b);
            r6 = ", ";
        L11:
            r5 = r5.f35603c;
            goto L3
        L6:
            if (r5.f35602b == null) goto L11;
        L12:
            r4.append('}');
            return r4.toString();
        }
    }

    public static boolean a(Object r3, Object r4) {
        return com.google.api.client.repackaged.com.google.common.base.Objects.a(r3, r4);
    }

    public static ToStringHelper b(Object r3) {
        return new ToStringHelper(r3.getClass().getSimpleName());
    }
}
