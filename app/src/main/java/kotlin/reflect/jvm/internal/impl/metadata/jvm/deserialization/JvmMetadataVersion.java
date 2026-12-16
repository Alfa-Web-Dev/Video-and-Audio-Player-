package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmMetadataVersion extends BinaryVersion {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f89268h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JvmMetadataVersion f89269i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JvmMetadataVersion f89270j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JvmMetadataVersion f89271k = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f89272g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f89268h = new Companion(null);
        JvmMetadataVersion r3 = new JvmMetadataVersion(new int[]{1, 8, 0});
        f89269i = r3;
        f89270j = r3.m();
        f89271k = new JvmMetadataVersion(new int[0]);
    }

    public JvmMetadataVersion(int[] r3, boolean r4) {
        Intrinsics.h(r3, "versionArray");
        super(Arrays.copyOf(r3, r3.length));
        this.f89272g = r4;
    }

    private final boolean i(JvmMetadataVersion r4) {
        if (a() != 1) goto L8;
        if (b() != 0) goto L8;
        return false;
    L8:
        if (a() != 0) goto L11;
        return false;
    L11:
        return !l(r4);
    }

    private final boolean l(JvmMetadataVersion r5) {
        if (a() <= r5.a()) goto L6;
        return true;
    L6:
        if (a() >= r5.a()) goto L9;
        return false;
    L9:
        if (b() <= r5.b()) goto L11;
        return true;
    L11:
        return false;
    }

    public final boolean h(JvmMetadataVersion r4) {
        Intrinsics.h(r4, "metadataVersionFromLanguageVersion");
        if (a() != 2) goto L12;
        if (b() != 0) goto L12;
        JvmMetadataVersion r3 = f89269i;
        if (r3.a() != 1) goto L12;
        if (r3.b() != 8) goto L12;
        return true;
    L12:
        return i(r4.k(this.f89272g));
    }

    public final boolean j() {
        return this.f89272g;
    }

    public final JvmMetadataVersion k(boolean r3) {
        if (r3 == false) goto L4;
        JvmMetadataVersion r4 = f89269i;
    L6:
        if (r4.l(this) == false) goto L8;
        return r4;
    L8:
        return this;
    L4:
        r4 = f89270j;
        goto L6
    }

    public final JvmMetadataVersion m() {
        if (a() != 1) goto L9;
        if (b() != 9) goto L9;
        return new JvmMetadataVersion(new int[]{2, 0, 0});
    L9:
        return new JvmMetadataVersion(new int[]{a(), b() + 1, 0});
    }

    public JvmMetadataVersion(int... r3) {
        Intrinsics.h(r3, "numbers");
        this(r3, false);
    }
}
