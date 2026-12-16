package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final enum Modality extends Enum<Modality> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f87385a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Modality f87386b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Modality f87387c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Modality f87388d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Modality f87389e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ Modality[] f87390f = null;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Modality a(boolean r3, boolean r4, boolean r5) {
            if (r3 == true) goto L4;
            if (r4 == true) goto L7;
            if (r5 == false) goto L12;
            return Modality.f87388d;
        L12:
            return Modality.f87386b;
        L7:
            return Modality.f87389e;
        L4:
            return Modality.f87387c;
        }

        private Companion() {
        }
    }

    static {
        f87386b = new Modality("FINAL", 0);
        f87387c = new Modality("SEALED", 1);
        f87388d = new Modality("OPEN", 2);
        f87389e = new Modality("ABSTRACT", 3);
        f87390f = d();
        f87385a = new Companion(null);
    }

    private Modality(String r3, int r4) {
        super(r3, r4);
    }

    private static final /* synthetic */ Modality[] d() {
        return new Modality[]{f87386b, f87387c, f87388d, f87389e};
    }

    public static Modality valueOf(String r3) {
        return (Modality) Enum.valueOf(Modality.class, r3);
    }

    public static Modality[] values() {
        return (Modality[]) f87390f.clone();
    }
}
