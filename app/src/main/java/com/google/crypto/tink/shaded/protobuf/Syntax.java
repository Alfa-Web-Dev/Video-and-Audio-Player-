package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public final enum Syntax extends java.lang.Enum<Syntax> implements Internal.EnumLite {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Syntax f40692b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Syntax f40693c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Syntax f40694d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Syntax f40695e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Internal.EnumLiteMap f40696f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ Syntax[] f40697g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40698a;

    private static final class SyntaxVerifier implements Internal.EnumVerifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Internal.EnumVerifier f40699a = null;

        static {
            f40699a = new SyntaxVerifier();
        }

        private SyntaxVerifier() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumVerifier
        public boolean isInRange(int r3) {
            if (Syntax.f(r3) == null) goto L6;
            return true;
        L6:
            return false;
        }
    }

    static {
        f40692b = new Syntax("SYNTAX_PROTO2", 0, 0);
        f40693c = new Syntax("SYNTAX_PROTO3", 1, 1);
        f40694d = new Syntax("SYNTAX_EDITIONS", 2, 2);
        f40695e = new Syntax("UNRECOGNIZED", 3, -1);
        f40697g = d();
        f40696f = new AnonymousClass1();
    }

    private Syntax(String r3, int r4, int r5) {
        super(r3, r4);
        this.f40698a = r5;
    }

    private static /* synthetic */ Syntax[] d() {
        return new Syntax[]{f40692b, f40693c, f40694d, f40695e};
    }

    public static Syntax f(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (r3 == 2) goto L10;
        return null;
    L10:
        return f40694d;
    L12:
        return f40693c;
    L14:
        return f40692b;
    }

    public static Syntax valueOf(String r3) {
        return (Syntax) java.lang.Enum.valueOf(Syntax.class, r3);
    }

    public static Syntax[] values() {
        return (Syntax[]) f40697g.clone();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this == f40695e) goto L7;
        return this.f40698a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
