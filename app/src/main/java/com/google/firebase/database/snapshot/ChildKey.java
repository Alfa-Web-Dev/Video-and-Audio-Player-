package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

/* JADX INFO: loaded from: classes4.dex */
public class ChildKey implements Comparable<ChildKey> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ChildKey f43623b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ChildKey f43624c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ChildKey f43625d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ChildKey f43626e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f43627a;

    /* JADX INFO: renamed from: com.google.firebase.database.snapshot.ChildKey$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class IntegerChildKey extends ChildKey {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f43628f;

        IntegerChildKey(String r3, int r4) {
            super(r3, null);
            this.f43628f = r4;
        }

        @Override // com.google.firebase.database.snapshot.ChildKey, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(ChildKey r3) {
            return super.e(r3);
        }

        @Override // com.google.firebase.database.snapshot.ChildKey
        protected int o() {
            return this.f43628f;
        }

        @Override // com.google.firebase.database.snapshot.ChildKey
        protected boolean p() {
            return true;
        }

        @Override // com.google.firebase.database.snapshot.ChildKey
        public String toString() {
            return "IntegerChildName(\"" + ChildKey.a(this) + "\")";
        }
    }

    static {
        f43623b = new ChildKey("[MIN_NAME]");
        f43624c = new ChildKey("[MAX_KEY]");
        f43625d = new ChildKey(".priority");
        f43626e = new ChildKey(".info");
    }

    /* synthetic */ ChildKey(String r3, AnonymousClass1 r4) {
        this(r3);
    }

    static /* synthetic */ String a(ChildKey r3) {
        return r3.f43627a;
    }

    public static ChildKey f(String r3) {
        Integer r4 = Utilities.k(r3);
        if (r4 == null) goto L7;
        return new IntegerChildKey(r3, r4.intValue());
    L7:
        if (r3.equals(".priority") == true) goto L9;
        Utilities.f(!r3.contains("/"));
        return new ChildKey(r3);
    L9:
        return f43625d;
    }

    public static ChildKey h() {
        return f43626e;
    }

    public static ChildKey i() {
        return f43624c;
    }

    public static ChildKey k() {
        return f43623b;
    }

    public static ChildKey l() {
        return f43625d;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ChildKey r3) {
        return e(r3);
    }

    public String d() {
        return this.f43627a;
    }

    public int e(ChildKey r5) {
        if (this != r5) goto L6;
        return 0;
    L6:
        if (this.f43627a.equals("[MIN_NAME]") == false) goto L8;
    L31:
        return -1;
    L8:
        if (r5.f43627a.equals("[MAX_KEY]") == true) goto L31;
        if (r5.f43627a.equals("[MIN_NAME]") == false) goto L13;
    L30:
        return 1;
    L13:
        if (this.f43627a.equals("[MAX_KEY]") == true) goto L30;
        if (p() == false) goto L26;
        if (r5.p() == false) goto L24;
        int r3 = Utilities.a(o(), r5.o());
        if (r3 == 0) goto L22;
        return r3;
    L22:
        return Utilities.a(this.f43627a.length(), r5.f43627a.length());
    L24:
        return -1;
    L26:
        if (r5.p() == false) goto L29;
        return 1;
    L29:
        return this.f43627a.compareTo(r5.f43627a);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof ChildKey) == true) goto L6;
        return false;
    L6:
        if (this != r3) goto L10;
        return true;
    L10:
        return this.f43627a.equals(((ChildKey) r3).f43627a);
    }

    public int hashCode() {
        return this.f43627a.hashCode();
    }

    protected int o() {
        return 0;
    }

    protected boolean p() {
        return false;
    }

    public boolean s() {
        return equals(f43625d);
    }

    public String toString() {
        return "ChildKey(\"" + this.f43627a + "\")";
    }

    private ChildKey(String r3) {
        this.f43627a = r3;
    }
}
