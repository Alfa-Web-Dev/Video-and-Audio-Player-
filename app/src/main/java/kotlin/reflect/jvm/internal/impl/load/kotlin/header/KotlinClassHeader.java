package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class KotlinClassHeader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Kind f88524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JvmMetadataVersion f88525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f88526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f88527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f88528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f88529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f88530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f88531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f88532i;

    @SourceDebugExtension
    public static final enum Kind extends Enum<Kind> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Companion f88533b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Map f88534c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Kind f88535d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Kind f88536e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Kind f88537f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Kind f88538g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Kind f88539h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Kind f88540i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ Kind[] f88541j = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f88542a;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker r3) {
                this();
            }

            public final Kind a(int r3) {
                Kind r4 = (Kind) Kind.h().get(Integer.valueOf(r3));
                if (r4 == null) goto L5;
                return r4;
            L5:
                return Kind.f88535d;
            }

            private Companion() {
            }
        }

        static {
            int r3 = 0;
            f88535d = new Kind("UNKNOWN", 0, 0);
            f88536e = new Kind("CLASS", 1, 1);
            f88537f = new Kind("FILE_FACADE", 2, 2);
            f88538g = new Kind("SYNTHETIC_CLASS", 3, 3);
            f88539h = new Kind("MULTIFILE_CLASS", 4, 4);
            f88540i = new Kind("MULTIFILE_CLASS_PART", 5, 5);
            f88541j = d();
            f88533b = new Companion(null);
            Kind[] r4 = values();
            LinkedHashMap r5 = new LinkedHashMap(RangesKt.e(MapsKt.e(r4.length), 16));
            int r6 = r4.length;
        L3:
            if (r3 >= r6) goto L5;
            Kind r7 = r4[r3];
            r5.put(Integer.valueOf(r7.f88542a), r7);
            r3 = r3 + 1;
            goto L3
        L5:
            f88534c = r5;
        }

        private Kind(String r3, int r4, int r5) {
            super(r3, r4);
            this.f88542a = r5;
        }

        private static final /* synthetic */ Kind[] d() {
            return new Kind[]{f88535d, f88536e, f88537f, f88538g, f88539h, f88540i};
        }

        public static final /* synthetic */ Map h() {
            return f88534c;
        }

        public static final Kind i(int r3) {
            return f88533b.a(r3);
        }

        public static Kind valueOf(String r3) {
            return (Kind) Enum.valueOf(Kind.class, r3);
        }

        public static Kind[] values() {
            return (Kind[]) f88541j.clone();
        }
    }

    public KotlinClassHeader(Kind r3, JvmMetadataVersion r4, String[] r5, String[] r6, String[] r7, String r8, int r9, String r10, byte[] r11) {
        Intrinsics.h(r3, "kind");
        Intrinsics.h(r4, "metadataVersion");
        this.f88524a = r3;
        this.f88525b = r4;
        this.f88526c = r5;
        this.f88527d = r6;
        this.f88528e = r7;
        this.f88529f = r8;
        this.f88530g = r9;
        this.f88531h = r10;
        this.f88532i = r11;
    }

    private final boolean h(int r3, int r4) {
        if ((r3 & r4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final String[] a() {
        return this.f88526c;
    }

    public final String[] b() {
        return this.f88527d;
    }

    public final Kind c() {
        return this.f88524a;
    }

    public final JvmMetadataVersion d() {
        return this.f88525b;
    }

    public final String e() {
        String r3 = this.f88529f;
        if (this.f88524a != Kind.f88540i) goto L5;
        return r3;
    L5:
        return null;
    }

    public final List f() {
        String[] r3 = this.f88526c;
        List r4 = null;
        if (this.f88524a == Kind.f88539h) goto L6;
        r3 = null;
    L6:
        if (r3 == null) goto L8;
        r4 = ArraysKt.h(r3);
    L8:
        if (r4 == null) goto L10;
        return r4;
    L10:
        return CollectionsKt.n();
    }

    public final String[] g() {
        return this.f88528e;
    }

    public final boolean i() {
        return h(this.f88530g, 2);
    }

    public final boolean j() {
        if (h(this.f88530g, 64) == true) goto L5;
        return false;
    L5:
        if (h(this.f88530g, 32) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean k() {
        if (h(this.f88530g, 16) == true) goto L5;
        return false;
    L5:
        if (h(this.f88530g, 32) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public String toString() {
        return this.f88524a + " version=" + this.f88525b;
    }
}
