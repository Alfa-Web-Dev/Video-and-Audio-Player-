package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public class MapEntryLite<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Metadata f40569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f40570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f40571c;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.MapEntryLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f40572a = null;

        static {
            int[] r3 = new int[WireFormat.FieldType.values().length];
            f40572a = r3;
            r3[WireFormat.FieldType.f40769m.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f40572a[WireFormat.FieldType.f40772p.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f40572a[WireFormat.FieldType.f40768l.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static class Metadata<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WireFormat.FieldType f40573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f40574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WireFormat.FieldType f40575c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f40576d;

        public Metadata(WireFormat.FieldType r3, Object r4, WireFormat.FieldType r5, Object r6) {
            this.f40573a = r3;
            this.f40574b = r4;
            this.f40575c = r5;
            this.f40576d = r6;
        }
    }

    private MapEntryLite(WireFormat.FieldType r3, Object r4, WireFormat.FieldType r5, Object r6) {
        this.f40569a = new Metadata(r3, r4, r5, r6);
        this.f40570b = r4;
        this.f40571c = r6;
    }

    static int b(Metadata r3, Object r4, Object r5) {
        return FieldSet.d(r3.f40573a, 1, r4) + FieldSet.d(r3.f40575c, 2, r5);
    }

    public static MapEntryLite d(WireFormat.FieldType r3, Object r4, WireFormat.FieldType r5, Object r6) {
        return new MapEntryLite(r3, r4, r5, r6);
    }

    static void e(CodedOutputStream r3, Metadata r4, Object r5, Object r6) {
        FieldSet.A(r3, r4.f40573a, 1, r5);
        FieldSet.A(r3, r4.f40575c, 2, r6);
    }

    public int a(int r3, Object r4, Object r5) {
        return CodedOutputStream.U(r3) + CodedOutputStream.E(b(this.f40569a, r4, r5));
    }

    Metadata c() {
        return this.f40569a;
    }
}
