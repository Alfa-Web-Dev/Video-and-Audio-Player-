package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

/* JADX INFO: loaded from: classes7.dex */
public interface TypeAttributeTranslator {

    public static final class DefaultImpls {
        public static /* synthetic */ TypeAttributes a(TypeAttributeTranslator r3, Annotations r4, TypeConstructor r5, DeclarationDescriptor r6, int r7, Object r8) {
            if (r8 != null) goto L12;
            if ((r7 & 2) == 0) goto L7;
            r5 = null;
        L7:
            if ((r7 & 4) == 0) goto L10;
            r6 = null;
        L10:
            return r3.a(r4, r5, r6);
        L12:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
        }
    }

    TypeAttributes a(Annotations r3, TypeConstructor r4, DeclarationDescriptor r5);
}
