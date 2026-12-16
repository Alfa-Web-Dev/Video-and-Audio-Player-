package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

/* JADX INFO: loaded from: classes7.dex */
public interface FunctionDescriptor extends CallableMemberDescriptor {

    public interface CopyBuilder<D extends FunctionDescriptor> {
        CopyBuilder a(ReceiverParameterDescriptor r3);

        CopyBuilder b(ReceiverParameterDescriptor r3);

        FunctionDescriptor build();

        CopyBuilder c(TypeSubstitution r3);

        CopyBuilder d(CallableDescriptor.UserDataKey r3, Object r4);

        CopyBuilder e();

        CopyBuilder f(Name r3);

        CopyBuilder g();

        CopyBuilder h(KotlinType r3);

        CopyBuilder i(CallableMemberDescriptor r3);

        CopyBuilder j(boolean r3);

        CopyBuilder k(List r3);

        CopyBuilder l(Annotations r3);

        CopyBuilder m();

        CopyBuilder n(List r3);

        CopyBuilder o();

        CopyBuilder p(DescriptorVisibility r3);

        CopyBuilder q(Modality r3);

        CopyBuilder r(DeclarationDescriptor r3);

        CopyBuilder s(CallableMemberDescriptor.Kind r3);

        CopyBuilder t();
    }

    boolean B0();

    boolean P();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    FunctionDescriptor a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    DeclarationDescriptor b();

    FunctionDescriptor c(TypeSubstitutor r3);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    Collection e();

    boolean isInfix();

    boolean isInline();

    boolean isOperator();

    boolean isSuspend();

    CopyBuilder j();

    boolean v();

    FunctionDescriptor v0();
}
