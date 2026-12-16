package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ProtoContainer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NameResolver f89997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeTable f89998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SourceElement f89999c;

    public static final class Class extends ProtoContainer {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ProtoBuf.Class f90000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Class f90001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ClassId f90002f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ProtoBuf.Class.Kind f90003g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f90004h;

        public Class(ProtoBuf.Class r3, NameResolver r4, TypeTable r5, SourceElement r6, Class r7) {
            Intrinsics.h(r3, "classProto");
            Intrinsics.h(r4, "nameResolver");
            Intrinsics.h(r5, "typeTable");
            super(r4, r5, r6, null);
            this.f90000d = r3;
            this.f90001e = r7;
            this.f90002f = NameResolverUtilKt.a(r4, r3.C0());
            ProtoBuf.Class.Kind r8 = (ProtoBuf.Class.Kind) Flags.f89134f.d(r3.B0());
            if (r8 != null) goto L5;
            r8 = ProtoBuf.Class.Kind.f88677b;
        L5:
            this.f90003g = r8;
            Boolean r9 = Flags.f89135g.f(r3.B0());
            Intrinsics.g(r9, "IS_INNER.get(classProto.flags)");
            this.f90004h = r9.booleanValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        public FqName a() {
            FqName r3 = this.f90002f.b();
            Intrinsics.g(r3, "classId.asSingleFqName()");
            return r3;
        }

        public final ClassId e() {
            return this.f90002f;
        }

        public final ProtoBuf.Class f() {
            return this.f90000d;
        }

        public final ProtoBuf.Class.Kind g() {
            return this.f90003g;
        }

        public final Class h() {
            return this.f90001e;
        }

        public final boolean i() {
            return this.f90004h;
        }
    }

    public static final class Package extends ProtoContainer {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FqName f90005d;

        public Package(FqName r3, NameResolver r4, TypeTable r5, SourceElement r6) {
            Intrinsics.h(r3, "fqName");
            Intrinsics.h(r4, "nameResolver");
            Intrinsics.h(r5, "typeTable");
            super(r4, r5, r6, null);
            this.f90005d = r3;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        public FqName a() {
            return this.f90005d;
        }
    }

    public /* synthetic */ ProtoContainer(NameResolver r3, TypeTable r4, SourceElement r5, DefaultConstructorMarker r6) {
        this(r3, r4, r5);
    }

    public abstract FqName a();

    public final NameResolver b() {
        return this.f89997a;
    }

    public final SourceElement c() {
        return this.f89999c;
    }

    public final TypeTable d() {
        return this.f89998b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + a();
    }

    private ProtoContainer(NameResolver r3, TypeTable r4, SourceElement r5) {
        this.f89997a = r3;
        this.f89998b = r4;
        this.f89999c = r5;
    }
}
