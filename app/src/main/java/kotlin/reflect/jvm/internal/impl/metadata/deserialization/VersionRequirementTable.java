package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

/* JADX INFO: loaded from: classes7.dex */
public final class VersionRequirementTable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f89162b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final VersionRequirementTable f89163c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f89164a;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final VersionRequirementTable a(ProtoBuf.VersionRequirementTable r3) {
            Intrinsics.h(r3, "table");
            if (r3.t() == 0) goto L5;
            List r4 = r3.u();
            Intrinsics.g(r4, "table.requirementList");
            return new VersionRequirementTable(r4, null);
        L5:
            return b();
        }

        public final VersionRequirementTable b() {
            return VersionRequirementTable.a();
        }

        private Companion() {
        }
    }

    static {
        f89162b = new Companion(null);
        f89163c = new VersionRequirementTable(CollectionsKt.n());
    }

    public /* synthetic */ VersionRequirementTable(List r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public static final /* synthetic */ VersionRequirementTable a() {
        return f89163c;
    }

    private VersionRequirementTable(List r3) {
        this.f89164a = r3;
    }
}
