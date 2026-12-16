package com.google.common.escape;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class CharEscaperBuilder {

    private static class CharArrayDecorator extends CharEscaper {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char[][] f37259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f37260c;

        @Override // com.google.common.escape.CharEscaper, com.google.common.escape.Escaper
        public String a(String r6) {
            int r3 = r6.length();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L11;
            char r5 = r6.charAt(r4);
            char[][] r7 = this.f37259b;
            if (r5 >= r7.length) goto L10;
            if (r7[r5] == null) goto L10;
            return c(r6, r4);
        L10:
            r4 = r4 + 1;
            goto L3
        L11:
            return r6;
        }

        @Override // com.google.common.escape.CharEscaper
        protected char[] b(char r3) {
            if (r3 < this.f37260c) goto L5;
            return null;
        L5:
            return this.f37259b[r3];
        }
    }
}
