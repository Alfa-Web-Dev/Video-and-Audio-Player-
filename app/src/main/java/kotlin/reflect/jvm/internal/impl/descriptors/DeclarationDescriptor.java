package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;

/* JADX INFO: loaded from: classes7.dex */
public interface DeclarationDescriptor extends Named, Annotated {
    Object T(DeclarationDescriptorVisitor r3, Object r4);

    DeclarationDescriptor a();

    DeclarationDescriptor b();
}
