package com.fasterxml.jackson.core.util;

/* JADX INFO: loaded from: classes3.dex */
public class BufferRecycler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final byte[][] f32047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final char[][] f32048b;

    public static final enum ByteBufferType extends Enum<ByteBufferType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ByteBufferType f32049b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ByteBufferType f32050c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ByteBufferType f32051d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ByteBufferType f32052e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ ByteBufferType[] f32053f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final int f32054a;

        static {
            ByteBufferType r3 = new ByteBufferType("READ_IO_BUFFER", 0, 4000);
            f32049b = r3;
            ByteBufferType r4 = new ByteBufferType("WRITE_ENCODING_BUFFER", 1, 4000);
            f32050c = r4;
            ByteBufferType r5 = new ByteBufferType("WRITE_CONCAT_BUFFER", 2, 2000);
            f32051d = r5;
            ByteBufferType r6 = new ByteBufferType("BASE64_CODEC_BUFFER", 3, 2000);
            f32052e = r6;
            f32053f = new ByteBufferType[]{r3, r4, r5, r6};
        }

        private ByteBufferType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f32054a = r5;
        }

        public static ByteBufferType valueOf(String r3) {
            return (ByteBufferType) Enum.valueOf(ByteBufferType.class, r3);
        }

        public static ByteBufferType[] values() {
            return (ByteBufferType[]) f32053f.clone();
        }
    }

    public static final enum CharBufferType extends Enum<CharBufferType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CharBufferType f32055b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CharBufferType f32056c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final CharBufferType f32057d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final CharBufferType f32058e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ CharBufferType[] f32059f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final int f32060a;

        static {
            CharBufferType r3 = new CharBufferType("TOKEN_BUFFER", 0, 2000);
            f32055b = r3;
            CharBufferType r4 = new CharBufferType("CONCAT_BUFFER", 1, 2000);
            f32056c = r4;
            CharBufferType r5 = new CharBufferType("TEXT_BUFFER", 2, 200);
            f32057d = r5;
            CharBufferType r6 = new CharBufferType("NAME_COPY_BUFFER", 3, 200);
            f32058e = r6;
            f32059f = new CharBufferType[]{r3, r4, r5, r6};
        }

        private CharBufferType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f32060a = r5;
        }

        public static CharBufferType valueOf(String r3) {
            return (CharBufferType) Enum.valueOf(CharBufferType.class, r3);
        }

        public static CharBufferType[] values() {
            return (CharBufferType[]) f32059f.clone();
        }
    }

    public BufferRecycler() {
        this.f32047a = new byte[ByteBufferType.values().length][];
        this.f32048b = new char[CharBufferType.values().length][];
    }

    private byte[] d(int r3) {
        return new byte[r3];
    }

    private char[] e(int r3) {
        return new char[r3];
    }

    public final byte[] a(ByteBufferType r4) {
        int r3 = r4.ordinal();
        byte[][] r5 = this.f32047a;
        byte[] r6 = r5[r3];
        if (r6 == null) goto L5;
        r5[r3] = null;
        return r6;
    L5:
        return d(r4.f32054a);
    }

    public final char[] b(CharBufferType r3) {
        return c(r3, 0);
    }

    public final char[] c(CharBufferType r4, int r5) {
        int r3 = r4.f32060a;
        if (r3 <= r5) goto L5;
        r5 = r3;
    L5:
        int r6 = r4.ordinal();
        char[][] r7 = this.f32048b;
        char[] r8 = r7[r6];
        if (r8 == null) goto L13;
        if (r8.length < r5) goto L13;
        r7[r6] = null;
        return r8;
    L13:
        return e(r5);
    }

    public final void f(ByteBufferType r3, byte[] r4) {
        this.f32047a[r3.ordinal()] = r4;
    }

    public final void g(CharBufferType r3, char[] r4) {
        this.f32048b[r3.ordinal()] = r4;
    }
}
