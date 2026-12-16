package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
public final enum ReportLevel extends Enum<ReportLevel> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f87989b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReportLevel f87990c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ReportLevel f87991d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ReportLevel f87992e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ ReportLevel[] f87993f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f87994a;

    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f87990c = new ReportLevel("IGNORE", 0, "ignore");
        f87991d = new ReportLevel("WARN", 1, "warn");
        f87992e = new ReportLevel("STRICT", 2, "strict");
        f87993f = d();
        f87989b = new Companion(null);
    }

    private ReportLevel(String r3, int r4, String r5) {
        super(r3, r4);
        this.f87994a = r5;
    }

    private static final /* synthetic */ ReportLevel[] d() {
        return new ReportLevel[]{f87990c, f87991d, f87992e};
    }

    public static ReportLevel valueOf(String r3) {
        return (ReportLevel) Enum.valueOf(ReportLevel.class, r3);
    }

    public static ReportLevel[] values() {
        return (ReportLevel[]) f87993f.clone();
    }

    public final String h() {
        return this.f87994a;
    }

    public final boolean i() {
        if (this != f87990c) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean k() {
        if (this != f87991d) goto L6;
        return true;
    L6:
        return false;
    }
}
