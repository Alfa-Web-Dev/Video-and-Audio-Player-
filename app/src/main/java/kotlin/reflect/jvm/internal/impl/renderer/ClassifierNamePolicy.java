package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

/* JADX INFO: loaded from: classes7.dex */
public interface ClassifierNamePolicy {

    public static final class FULLY_QUALIFIED implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final FULLY_QUALIFIED f89554a = null;

        static {
            f89554a = new FULLY_QUALIFIED();
        }

        private FULLY_QUALIFIED() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy
        public String a(ClassifierDescriptor r3, DescriptorRenderer r4) {
            Intrinsics.h(r3, "classifier");
            Intrinsics.h(r4, "renderer");
            if ((r3 instanceof TypeParameterDescriptor) == false) goto L6;
            Name r5 = ((TypeParameterDescriptor) r3).getName();
            Intrinsics.g(r5, "classifier.name");
            return r4.v(r5, false);
        L6:
            FqNameUnsafe r6 = DescriptorUtils.m(r3);
            Intrinsics.g(r6, "getFqName(classifier)");
            return r4.u(r6);
        }
    }

    public static final class SHORT implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SHORT f89555a = null;

        static {
            f89555a = new SHORT();
        }

        private SHORT() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor] */
        /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Named] */
        /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor] */
        @Override // kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy
        public String a(ClassifierDescriptor r3, DescriptorRenderer r4) {
            Intrinsics.h(r3, "classifier");
            Intrinsics.h(r4, "renderer");
            if ((r3 instanceof TypeParameterDescriptor) == false) goto L6;
            Name r5 = ((TypeParameterDescriptor) r3).getName();
            Intrinsics.g(r5, "classifier.name");
            return r4.v(r5, false);
        L6:
            ArrayList r6 = new ArrayList();
        L7:
            r6.add(r3.getName());
            r3 = r3.b();
            if ((r3 instanceof ClassDescriptor) == true) goto L7;
            return RenderingUtilsKt.c(CollectionsKt.U(r6));
        }
    }

    public static final class SOURCE_CODE_QUALIFIED implements ClassifierNamePolicy {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final SOURCE_CODE_QUALIFIED f89556a = null;

        static {
            f89556a = new SOURCE_CODE_QUALIFIED();
        }

        private SOURCE_CODE_QUALIFIED() {
        }

        private final String b(ClassifierDescriptor r3) {
            Name r4 = r3.getName();
            Intrinsics.g(r4, "descriptor.name");
            String r5 = RenderingUtilsKt.b(r4);
            if ((r3 instanceof TypeParameterDescriptor) == false) goto L5;
            return r5;
        L5:
            DeclarationDescriptor r6 = r3.b();
            Intrinsics.g(r6, "descriptor.containingDeclaration");
            String r7 = c(r6);
            if (r7 != null) goto L8;
        L11:
            return r5;
        L8:
            if (Intrinsics.c(r7, "") == true) goto L11;
            return r7 + '.' + r5;
        }

        private final String c(DeclarationDescriptor r3) {
            if ((r3 instanceof ClassDescriptor) == false) goto L7;
            return b((ClassifierDescriptor) r3);
        L7:
            if ((r3 instanceof PackageFragmentDescriptor) == false) goto L10;
            FqNameUnsafe r4 = ((PackageFragmentDescriptor) r3).d().j();
            Intrinsics.g(r4, "descriptor.fqName.toUnsafe()");
            return RenderingUtilsKt.a(r4);
        L10:
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.renderer.ClassifierNamePolicy
        public String a(ClassifierDescriptor r3, DescriptorRenderer r4) {
            Intrinsics.h(r3, "classifier");
            Intrinsics.h(r4, "renderer");
            return b(r3);
        }
    }

    String a(ClassifierDescriptor r3, DescriptorRenderer r4);
}
