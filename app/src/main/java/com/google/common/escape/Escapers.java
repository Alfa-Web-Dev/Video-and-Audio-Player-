package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Escapers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Escaper f37262a = null;

    /* JADX INFO: renamed from: com.google.common.escape.Escapers$2, reason: invalid class name */
    class AnonymousClass2 extends UnicodeEscaper {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharEscaper f37263b;

        @Override // com.google.common.escape.UnicodeEscaper
        protected char[] c(int r9) {
            if (r9 < 65536) goto L5;
            char[] r3 = new char[2];
            int r4 = 0;
            Character.toChars(r9, r3, 0);
            char[] r10 = this.f37263b.b(r3[0]);
            char[] r5 = this.f37263b.b(r3[1]);
            if (r10 != null) goto L11;
            if (r5 != null) goto L11;
            return null;
        L11:
            if (r10 == null) goto L13;
            int r6 = r10.length;
        L14:
            if (r5 == null) goto L16;
            int r7 = r5.length;
        L17:
            char[] r8 = new char[r7 + r6];
            if (r10 == null) goto L23;
            int r11 = 0;
        L21:
            if (r11 >= r10.length) goto L24;
            r8[r11] = r10[r11];
            r11 = r11 + 1;
        L24:
            if (r5 != null) goto L26;
            r8[r6] = r3[1];
            return r8;
        L26:
            if (r4 >= r5.length) goto L28;
            r8[r6 + r4] = r5[r4];
            r4 = r4 + 1;
            goto L26
        L28:
            return r8;
        L23:
            r8[0] = r3[0];
            goto L24
        L16:
            r7 = 1;
            goto L17
        L13:
            r6 = 1;
            goto L14
        L5:
            return this.f37263b.b((char) r9);
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f37264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private char f37265b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private char f37266c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f37267d;

        /* synthetic */ Builder(AnonymousClass1 r3) {
            this();
        }

        static /* synthetic */ String a(Builder r3) {
            return r3.f37267d;
        }

        public Builder b(char r3, String r4) {
            Preconditions.t(r4);
            this.f37264a.put(Character.valueOf(r3), r4);
            return this;
        }

        public Escaper c() {
            final Map r3 = this.f37264a;
            final char r4 = this.f37265b;
            final char r5 = this.f37266c;
            return new AnonymousClass1(this, r3, r4, r5);
        }

        public Builder d(char r3, char r4) {
            this.f37265b = r3;
            this.f37266c = r4;
            return this;
        }

        public Builder e(String r3) {
            this.f37267d = r3;
            return this;
        }

        private Builder() {
            this.f37264a = new HashMap();
            this.f37265b = 0;
            this.f37266c = 65535;
            this.f37267d = null;
        }
    }

    static {
        f37262a = new AnonymousClass1();
    }

    public static Builder a() {
        return new Builder(null);
    }
}
