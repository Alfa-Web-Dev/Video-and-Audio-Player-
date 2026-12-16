package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public interface ModuleDescriptor extends DeclarationDescriptor {

    public static final class DefaultImpls {
        public static Object a(ModuleDescriptor r3, DeclarationDescriptorVisitor r4, Object r5) {
            Intrinsics.h(r4, "visitor");
            return r4.m(r3, r5);
        }

        public static DeclarationDescriptor b(ModuleDescriptor r3) {
            return null;
        }
    }

    PackageViewDescriptor J(FqName r3);

    List M();

    Object Q(ModuleCapability r3);

    KotlinBuiltIns m();

    Collection n(FqName r3, Function1 r4);

    boolean y(ModuleDescriptor r3);
}
