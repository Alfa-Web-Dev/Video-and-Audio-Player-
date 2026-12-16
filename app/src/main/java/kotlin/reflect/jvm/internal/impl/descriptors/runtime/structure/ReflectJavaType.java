package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ReflectJavaType implements JavaType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Factory f87819a = null;

    public static final class Factory {
        public /* synthetic */ Factory(DefaultConstructorMarker r3) {
            this();
        }

        public final ReflectJavaType a(Type r4) {
            Intrinsics.h(r4, "type");
            boolean r3 = r4 instanceof Class;
            if (r3 == false) goto L9;
            Class r5 = (Class) r4;
            if (r5.isPrimitive() == false) goto L9;
            return new ReflectJavaPrimitiveType(r5);
        L9:
            if ((r4 instanceof GenericArrayType) == true) goto L21;
            if (r3 == false) goto L15;
            if (((Class) r4).isArray() == true) goto L21;
        L15:
            if ((r4 instanceof WildcardType) == false) goto L19;
            return new ReflectJavaWildcardType((WildcardType) r4);
        L19:
            return new ReflectJavaClassifierType(r4);
        L21:
            return new ReflectJavaArrayType(r4);
        }

        private Factory() {
        }
    }

    static {
        f87819a = new Factory(null);
    }

    public ReflectJavaType() {
    }

    protected abstract Type P();

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public JavaAnnotation b(FqName r5) {
        Intrinsics.h(r5, "fqName");
        Iterator r3 = getAnnotations().iterator();
    L3:
        Object r4 = null;
        if (r3.hasNext() == false) goto L12;
        Object r6 = r3.next();
        ClassId r7 = ((JavaAnnotation) r6).a();
        if (r7 == null) goto L9;
        r4 = r7.b();
    L9:
        if (Intrinsics.c(r4, r5) == false) goto L3;
        r4 = r6;
    L12:
        return (JavaAnnotation) r4;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof ReflectJavaType) == true) goto L5;
        return false;
    L5:
        if (Intrinsics.c(P(), ((ReflectJavaType) r3).P()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return P().hashCode();
    }

    public String toString() {
        return getClass().getName() + ": " + P();
    }
}
