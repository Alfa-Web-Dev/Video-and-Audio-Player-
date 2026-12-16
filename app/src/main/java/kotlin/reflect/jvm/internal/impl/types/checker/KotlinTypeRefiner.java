package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class KotlinTypeRefiner extends AbstractTypeRefiner {

    public static final class Default extends KotlinTypeRefiner {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Default f90382a = null;

        static {
            f90382a = new Default();
        }

        private Default() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeRefiner
        public /* bridge */ /* synthetic */ KotlinTypeMarker a(KotlinTypeMarker r3) {
            return h(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        public ClassDescriptor b(ClassId r3) {
            Intrinsics.h(r3, "classId");
            return null;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        public MemberScope c(ClassDescriptor r3, Function0 r4) {
            Intrinsics.h(r3, "classDescriptor");
            Intrinsics.h(r4, "compute");
            return (MemberScope) r4.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        public boolean d(ModuleDescriptor r3) {
            Intrinsics.h(r3, "moduleDescriptor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        public boolean e(TypeConstructor r3) {
            Intrinsics.h(r3, "typeConstructor");
            return false;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        public /* bridge */ /* synthetic */ ClassifierDescriptor f(DeclarationDescriptor r3) {
            return i(r3);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        public Collection g(ClassDescriptor r3) {
            Intrinsics.h(r3, "classDescriptor");
            Collection r4 = r3.k().h();
            Intrinsics.g(r4, "classDescriptor.typeConstructor.supertypes");
            return r4;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner
        public KotlinType h(KotlinTypeMarker r3) {
            Intrinsics.h(r3, "type");
            return (KotlinType) r3;
        }

        public ClassDescriptor i(DeclarationDescriptor r3) {
            Intrinsics.h(r3, "descriptor");
            return null;
        }
    }

    public KotlinTypeRefiner() {
    }

    public abstract ClassDescriptor b(ClassId r3);

    public abstract MemberScope c(ClassDescriptor r3, Function0 r4);

    public abstract boolean d(ModuleDescriptor r3);

    public abstract boolean e(TypeConstructor r3);

    public abstract ClassifierDescriptor f(DeclarationDescriptor r3);

    public abstract Collection g(ClassDescriptor r3);

    public abstract KotlinType h(KotlinTypeMarker r3);
}
