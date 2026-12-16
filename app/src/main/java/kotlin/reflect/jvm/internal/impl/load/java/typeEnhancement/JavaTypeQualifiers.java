package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaTypeQualifiers {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f88320e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final JavaTypeQualifiers f88321f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NullabilityQualifier f88322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutabilityQualifier f88323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f88324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f88325d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final JavaTypeQualifiers a() {
            return JavaTypeQualifiers.a();
        }

        private Companion() {
        }
    }

    static {
        f88320e = new Companion(null);
        NullabilityQualifier r3 = null;
        MutabilityQualifier r4 = null;
        boolean r5 = false;
        boolean r6 = false;
        f88321f = new JavaTypeQualifiers(r3, r4, r5, r6, 8, null);
    }

    public JavaTypeQualifiers(NullabilityQualifier r3, MutabilityQualifier r4, boolean r5, boolean r6) {
        this.f88322a = r3;
        this.f88323b = r4;
        this.f88324c = r5;
        this.f88325d = r6;
    }

    public static final /* synthetic */ JavaTypeQualifiers a() {
        return f88321f;
    }

    public final boolean b() {
        return this.f88324c;
    }

    public final MutabilityQualifier c() {
        return this.f88323b;
    }

    public final NullabilityQualifier d() {
        return this.f88322a;
    }

    public final boolean e() {
        return this.f88325d;
    }

    public /* synthetic */ JavaTypeQualifiers(NullabilityQualifier r3, MutabilityQualifier r4, boolean r5, boolean r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 8) == 0) goto L5;
        r6 = false;
    L5:
        this(r3, r4, r5, r6);
    }
}
