package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* JADX INFO: loaded from: classes7.dex */
public interface KotlinTypeChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final KotlinTypeChecker f90380a = null;

    public interface TypeConstructorEquality {
        boolean a(TypeConstructor r3, TypeConstructor r4);
    }

    static {
        f90380a = NewKotlinTypeChecker.f90400b.a();
    }

    boolean a(KotlinType r3, KotlinType r4);

    boolean d(KotlinType r3, KotlinType r4);
}
