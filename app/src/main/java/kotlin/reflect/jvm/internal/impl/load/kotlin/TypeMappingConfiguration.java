package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
public interface TypeMappingConfiguration<T> {
    Object a(ClassDescriptor r3);

    String b(ClassDescriptor r3);

    KotlinType c(KotlinType r3);

    String d(ClassDescriptor r3);

    void e(KotlinType r3, ClassDescriptor r4);

    KotlinType f(Collection r3);
}
