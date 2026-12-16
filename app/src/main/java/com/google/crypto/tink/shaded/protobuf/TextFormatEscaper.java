package com.google.crypto.tink.shaded.protobuf;

import cz.msebera.android.httpclient.message.TokenParser;

/* JADX INFO: loaded from: classes4.dex */
final class TextFormatEscaper {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.TextFormatEscaper$2, reason: invalid class name */
    class AnonymousClass2 implements ByteSequence {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f40701a;

        @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence
        public byte byteAt(int r3) {
            return this.f40701a[r3];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.ByteSequence
        public int size() {
            return this.f40701a.length;
        }
    }

    private interface ByteSequence {
        byte byteAt(int r3);

        int size();
    }

    static String a(final ByteString r3) {
        return b(new AnonymousClass1(r3));
    }

    static String b(ByteSequence r5) {
        StringBuilder r3 = new StringBuilder(r5.size());
        int r4 = 0;
    L4:
        if (r4 >= r5.size()) goto L30;
        byte r6 = r5.byteAt(r4);
        if (r6 != 34) goto L8;
        r3.append("\\\"");
    L28:
        r4 = r4 + 1;
        goto L4
    L8:
        if (r6 != 39) goto L10;
        r3.append("\\'");
        goto L28
    L10:
        if (r6 == 92) goto L25;
        switch(r6) {
            case 7: goto L24;
            case 8: goto L23;
            case 9: goto L22;
            case 10: goto L21;
            case 11: goto L20;
            case 12: goto L19;
            case 13: goto L18;
            default: goto L13;
        };
    L18:
        r3.append("\\r");
        goto L28
    L19:
        r3.append("\\f");
        goto L28
    L20:
        r3.append("\\v");
        goto L28
    L21:
        r3.append("\\n");
        goto L28
    L22:
        r3.append("\\t");
        goto L28
    L23:
        r3.append("\\b");
        goto L28
    L24:
        r3.append("\\a");
        goto L28
    L13:
        if (r6 >= 32) goto L15;
    L17:
        r3.append(TokenParser.ESCAPE);
        r3.append((char) (((r6 >>> 6) & 3) + 48));
        r3.append((char) (((r6 >>> 3) & 7) + 48));
        r3.append((char) ((r6 & 7) + 48));
        goto L28
    L15:
        if (r6 > 126) goto L17;
        r3.append((char) r6);
        goto L28
    L25:
        r3.append("\\\\");
        goto L28
    L30:
        return r3.toString();
    }

    static String c(String r3) {
        return a(ByteString.w(r3));
    }
}
