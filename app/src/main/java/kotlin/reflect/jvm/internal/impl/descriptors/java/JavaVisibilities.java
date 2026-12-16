package kotlin.reflect.jvm.internal.impl.descriptors.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaVisibilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JavaVisibilities f87745a = null;

    public static final class PackageVisibility extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PackageVisibility f87746c = null;

        static {
            f87746c = new PackageVisibility();
        }

        private PackageVisibility() {
            super("package", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Integer a(Visibility r3) {
            Intrinsics.h(r3, "visibility");
            if (this != r3) goto L7;
            return 0;
        L7:
            if (Visibilities.f87426a.b(r3) == false) goto L11;
            return 1;
        L11:
            return -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "public/*package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Visibility d() {
            return Visibilities.Protected.f87435c;
        }
    }

    public static final class ProtectedAndPackage extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ProtectedAndPackage f87747c = null;

        static {
            f87747c = new ProtectedAndPackage();
        }

        private ProtectedAndPackage() {
            super("protected_and_package", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Integer a(Visibility r3) {
            Intrinsics.h(r3, "visibility");
            if (Intrinsics.c(this, r3) == false) goto L7;
            return 0;
        L7:
            if (r3 != Visibilities.Internal.f87430c) goto L11;
            return null;
        L11:
            if (Visibilities.f87426a.b(r3) == false) goto L15;
            return 1;
        L15:
            return -1;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "protected/*protected and package*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Visibility d() {
            return Visibilities.Protected.f87435c;
        }
    }

    public static final class ProtectedStaticVisibility extends Visibility {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ProtectedStaticVisibility f87748c = null;

        static {
            f87748c = new ProtectedStaticVisibility();
        }

        private ProtectedStaticVisibility() {
            super("protected_static", true);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public String b() {
            return "protected/*protected static*/";
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        public Visibility d() {
            return Visibilities.Protected.f87435c;
        }
    }

    static {
        f87745a = new JavaVisibilities();
    }

    private JavaVisibilities() {
    }
}
