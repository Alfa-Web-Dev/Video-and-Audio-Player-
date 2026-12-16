package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

/* JADX INFO: loaded from: classes7.dex */
public interface TypeSystemCommonBackendContext extends TypeSystemContext {
    boolean P(KotlinTypeMarker r3, FqName r4);

    KotlinTypeMarker R(KotlinTypeMarker r3);

    boolean c0(TypeConstructorMarker r3);

    PrimitiveType g0(TypeConstructorMarker r3);

    boolean h(TypeConstructorMarker r3);

    PrimitiveType m0(TypeConstructorMarker r3);

    FqNameUnsafe u0(TypeConstructorMarker r3);

    KotlinTypeMarker w0(KotlinTypeMarker r3);

    KotlinTypeMarker y(TypeParameterMarker r3);
}
