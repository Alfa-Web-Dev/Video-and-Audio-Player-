package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MoreObjects {

    /* JADX INFO: renamed from: com.google.common.base.MoreObjects$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class ToStringHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f35736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ValueHolder f35737b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ValueHolder f35738c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f35739d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f35740e;

        private static final class UnconditionalValueHolder extends ValueHolder {
            private UnconditionalValueHolder() {
                super(null);
            }

            /* synthetic */ UnconditionalValueHolder(AnonymousClass1 r3) {
                this();
            }
        }

        private static class ValueHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            String f35741a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f35742b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            ValueHolder f35743c;

            private ValueHolder() {
            }

            /* synthetic */ ValueHolder(AnonymousClass1 r3) {
                this();
            }
        }

        /* synthetic */ ToStringHelper(String r3, AnonymousClass1 r4) {
            this(r3);
        }

        private ValueHolder e() {
            ValueHolder r3 = new ValueHolder(null);
            this.f35738c.f35743c = r3;
            this.f35738c = r3;
            return r3;
        }

        private ToStringHelper f(Object r3) {
            e().f35742b = r3;
            return this;
        }

        private ToStringHelper g(String r3, Object r4) {
            ValueHolder r5 = e();
            r5.f35742b = r4;
            r5.f35741a = (String) Preconditions.t(r3);
            return this;
        }

        private UnconditionalValueHolder h() {
            UnconditionalValueHolder r3 = new UnconditionalValueHolder(null);
            this.f35738c.f35743c = r3;
            this.f35738c = r3;
            return r3;
        }

        private ToStringHelper i(String r3, Object r4) {
            UnconditionalValueHolder r5 = h();
            r5.f35742b = r4;
            r5.f35741a = (String) Preconditions.t(r3);
            return this;
        }

        private static boolean k(Object r3) {
            if ((r3 instanceof CharSequence) == false) goto L9;
            if (((CharSequence) r3).length() != 0) goto L7;
            return true;
        L7:
            return false;
        L9:
            if ((r3 instanceof Collection) == false) goto L13;
            return ((Collection) r3).isEmpty();
        L13:
            if ((r3 instanceof Map) == false) goto L17;
            return ((Map) r3).isEmpty();
        L17:
            if ((r3 instanceof Optional) == false) goto L21;
            return !((Optional) r3).h();
        L21:
            if (r3.getClass().isArray() == true) goto L23;
        L25:
            return false;
        L23:
            if (Array.getLength(r3) != 0) goto L25;
            return true;
        }

        public ToStringHelper a(String r3, double r4) {
            return i(r3, String.valueOf(r4));
        }

        public ToStringHelper b(String r3, int r4) {
            return i(r3, String.valueOf(r4));
        }

        public ToStringHelper c(String r3, long r4) {
            return i(r3, String.valueOf(r4));
        }

        public ToStringHelper d(String r3, Object r4) {
            return g(r3, r4);
        }

        public ToStringHelper j(Object r3) {
            return f(r3);
        }

        public String toString() {
            boolean r3 = this.f35739d;
            boolean r4 = this.f35740e;
            StringBuilder r5 = new StringBuilder(32);
            r5.append(this.f35736a);
            r5.append('{');
            ValueHolder r6 = this.f35737b.f35743c;
            String r7 = "";
        L3:
            if (r6 == null) goto L22;
            Object r8 = r6.f35742b;
            if ((r6 instanceof UnconditionalValueHolder) == true) goto L12;
            if (r8 != null) goto L9;
            if (r3 == false) goto L12;
        L21:
            r6 = r6.f35743c;
            goto L3
        L9:
            if (r4 == false) goto L12;
            if (k(r8) == true) goto L21;
        L12:
            r5.append(r7);
            String r9 = r6.f35741a;
            if (r9 == null) goto L15;
            r5.append(r9);
            r5.append('=');
        L15:
            if (r8 != null) goto L17;
        L19:
            r5.append(r8);
        L20:
            r7 = ", ";
            goto L21
        L17:
            if (r8.getClass().isArray() == false) goto L19;
            String r10 = Arrays.deepToString(new Object[]{r8});
            r5.append(r10, 1, r10.length() - 1);
            goto L20
        L22:
            r5.append('}');
            return r5.toString();
        }

        private ToStringHelper(String r3) {
            ValueHolder r4 = new ValueHolder(null);
            this.f35737b = r4;
            this.f35738c = r4;
            this.f35739d = false;
            this.f35740e = false;
            this.f35736a = (String) Preconditions.t(r3);
        }
    }

    public static Object a(Object r3, Object r4) {
        if (r3 == null) goto L4;
        return r3;
    L4:
        if (r4 == null) goto L7;
        return r4;
    L7:
        throw new NullPointerException("Both parameters are null");
    }

    public static ToStringHelper b(Class r3) {
        return new ToStringHelper(r3.getSimpleName(), null);
    }

    public static ToStringHelper c(Object r3) {
        return new ToStringHelper(r3.getClass().getSimpleName(), null);
    }
}
