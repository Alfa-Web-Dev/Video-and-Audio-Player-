package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
public interface AnnotationDescriptor {

    @SourceDebugExtension
    public static final class DefaultImpls {
        public static FqName a(AnnotationDescriptor r3) {
            ClassDescriptor r4 = DescriptorUtilsKt.i(r3);
            if (r4 != null) goto L5;
        L11:
            return null;
        L5:
            if (ErrorUtils.m(r4) == false) goto L8;
            r4 = null;
        L8:
            if (r4 == null) goto L11;
            return DescriptorUtilsKt.h(r4);
        }
    }

    Map a();

    FqName d();

    SourceElement getSource();

    KotlinType getType();
}
