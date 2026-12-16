package com.google.gson.reflect;

import com.google.gson.internal.GsonTypes;
import com.google.gson.internal.TroubleshootingGuide;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class TypeToken<T> {
    private final int hashCode;
    private final Class<? super T> rawType;
    private final Type type;

    protected TypeToken() {
        Type r3 = getTypeTokenTypeArgument();
        this.type = r3;
        this.rawType = (Class<? super T>) GsonTypes.getRawType(r3);
        this.hashCode = r3.hashCode();
    }

    private static IllegalArgumentException buildUnsupportedTypeException(Type r4, Class<?>... r5) {
        StringBuilder r3 = new StringBuilder("Unsupported type, expected one of: ");
        int r6 = r5.length;
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L5;
        r3.append(r5[r7].getName());
        r3.append(", ");
        r7 = r7 + 1;
        goto L3
    L5:
        r3.append("but got: ");
        r3.append(r4.getClass().getName());
        r3.append(", for type token: ");
        r3.append(r4.toString());
        return new IllegalArgumentException(r3.toString());
    }

    public static TypeToken<?> get(Type r3) {
        return new TypeToken(r3);
    }

    public static TypeToken<?> getArray(Type r3) {
        return new TypeToken(GsonTypes.arrayOf(r3));
    }

    public static TypeToken<?> getParameterized(Type r12, Type... r13) {
        Objects.requireNonNull(r12);
        Objects.requireNonNull(r13);
        if ((r12 instanceof Class) == false) goto L29;
        Class r3 = (Class) r12;
        TypeVariable<Class<T>>[] r4 = r3.getTypeParameters();
        int r5 = r4.length;
        int r6 = r13.length;
        if (r6 != r5) goto L27;
        if (r13.length != 0) goto L11;
        return get(r3);
    L11:
        if (GsonTypes.requiresOwnerType(r12) == true) goto L25;
        int r7 = 0;
    L13:
        if (r7 >= r5) goto L23;
        Type r8 = r13[r7];
        Objects.requireNonNull(r8, "Type argument must not be null");
        Type r9 = r8;
        Class<?> r10 = GsonTypes.getRawType(r9);
        TypeVariable<Class<T>> r11 = r4[r7];
        Type[] r14 = r11.getBounds();
        int r15 = r14.length;
        int r16 = 0;
    L15:
        if (r16 >= r15) goto L21;
        if (GsonTypes.getRawType(r14[r16]).isAssignableFrom(r10) == false) goto L20;
        r16 = r16 + 1;
        goto L15
    L20:
        throw new IllegalArgumentException("Type argument " + r9 + " does not satisfy bounds for type variable " + r11 + " declared by " + r12);
    L21:
        r7 = r7 + 1;
        goto L13
    L23:
        return new TypeToken(GsonTypes.newParameterizedTypeWithOwner(null, r3, r13));
    L25:
        throw new IllegalArgumentException("Raw type " + r3.getName() + " is not supported because it requires specifying an owner type");
    L27:
        throw new IllegalArgumentException(r3.getName() + " requires " + r5 + " type arguments, but got " + r6);
    L29:
        throw new IllegalArgumentException("rawType must be of type Class, but was " + r12);
    }

    private Type getTypeTokenTypeArgument() {
        Type r3 = getClass().getGenericSuperclass();
        if ((r3 instanceof ParameterizedType) == false) goto L10;
        ParameterizedType r4 = (ParameterizedType) r3;
        if (r4.getRawType() != TypeToken.class) goto L14;
        Type r5 = GsonTypes.canonicalize(r4.getActualTypeArguments()[0]);
        if (isCapturingTypeVariablesForbidden() == false) goto L9;
        verifyNoTypeVariable(r5);
    L9:
        return r5;
    L14:
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    L10:
        if (r3 != TypeToken.class) goto L14;
        throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.\nSee " + TroubleshootingGuide.createUrl("type-token-raw"));
    }

    private static boolean isCapturingTypeVariablesForbidden() {
        return !Objects.equals(System.getProperty("gson.allowCapturingTypeVariables"), "true");
    }

    private static boolean matches(Type r3, Type r4, Map<String, Type> r5) {
        if (r4.equals(r3) == false) goto L5;
        return true;
    L5:
        if ((r3 instanceof TypeVariable) == true) goto L7;
        return false;
    L7:
        if (r4.equals(r5.get(((TypeVariable) r3).getName())) == true) goto L14;
        return false;
    L14:
        return true;
    }

    private static boolean typeEquals(ParameterizedType r4, ParameterizedType r5, Map<String, Type> r6) {
        if (r4.getRawType().equals(r5.getRawType()) == false) goto L13;
        Type[] r7 = r4.getActualTypeArguments();
        Type[] r8 = r5.getActualTypeArguments();
        int r3 = 0;
    L6:
        if (r3 >= r7.length) goto L11;
        if (matches(r7[r3], r8[r3], r6) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    L13:
        return false;
    }

    private static void verifyNoTypeVariable(Type r5) {
        if ((r5 instanceof TypeVariable) == false) goto L5;
        TypeVariable r6 = (TypeVariable) r5;
        throw new IllegalArgumentException("TypeToken type argument must not contain a type variable; captured type variable " + r6.getName() + " declared by " + r6.getGenericDeclaration() + "\nSee " + TroubleshootingGuide.createUrl("typetoken-type-variable"));
    L5:
        if ((r5 instanceof GenericArrayType) == false) goto L8;
        verifyNoTypeVariable(((GenericArrayType) r5).getGenericComponentType());
        return;
    L8:
        int r3 = 0;
        if ((r5 instanceof ParameterizedType) == false) goto L17;
        ParameterizedType r7 = (ParameterizedType) r5;
        Type r4 = r7.getOwnerType();
        if (r4 == null) goto L13;
        verifyNoTypeVariable(r4);
    L13:
        Type[] r8 = r7.getActualTypeArguments();
        int r9 = r8.length;
    L14:
        if (r3 >= r9) goto L24;
        verifyNoTypeVariable(r8[r3]);
        r3 = r3 + 1;
        goto L14
    L24:
        return;
    L17:
        if ((r5 instanceof WildcardType) == false) goto L25;
        WildcardType r10 = (WildcardType) r5;
        Type[] r11 = r10.getLowerBounds();
        int r12 = r11.length;
        int r13 = 0;
    L19:
        if (r13 >= r12) goto L21;
        verifyNoTypeVariable(r11[r13]);
        r13 = r13 + 1;
        goto L19
    L21:
        Type[] r14 = r10.getUpperBounds();
        int r15 = r14.length;
    L22:
        if (r3 >= r15) goto L34;
        verifyNoTypeVariable(r14[r3]);
        r3 = r3 + 1;
        goto L22
    L34:
        return;
    L25:
        if (r5 == null) goto L28;
        return;
    L28:
        throw new IllegalArgumentException("TypeToken captured `null` as type argument; probably a compiler / runtime bug");
    }

    public final boolean equals(Object r3) {
        if ((r3 instanceof TypeToken) == true) goto L5;
        return false;
    L5:
        if (GsonTypes.equals(this.type, ((TypeToken) r3).type) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final Class<? super T> getRawType() {
        return this.rawType;
    }

    public final Type getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.hashCode;
    }

    @Deprecated
    public boolean isAssignableFrom(Class<?> r3) {
        return isAssignableFrom(r3);
    }

    public final String toString() {
        return GsonTypes.typeToString(this.type);
    }

    public static <T> TypeToken<T> get(Class<T> r3) {
        return new TypeToken(r3);
    }

    @Deprecated
    public boolean isAssignableFrom(Type r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this.type.equals(r5) == false) goto L8;
        return true;
    L8:
        Type r3 = this.type;
        if ((r3 instanceof Class) == false) goto L13;
        return this.rawType.isAssignableFrom(GsonTypes.getRawType(r5));
    L13:
        if ((r3 instanceof ParameterizedType) == false) goto L17;
        return isAssignableFrom(r5, (ParameterizedType) r3, new HashMap());
    L17:
        if ((r3 instanceof GenericArrayType) == false) goto L25;
        if (this.rawType.isAssignableFrom(GsonTypes.getRawType(r5)) == true) goto L21;
    L23:
        return false;
    L21:
        if (isAssignableFrom(r5, (GenericArrayType) this.type) == false) goto L23;
        return true;
    L25:
        throw buildUnsupportedTypeException(r3, new Class[]{Class.class, ParameterizedType.class, GenericArrayType.class});
    }

    private TypeToken(Type r3) {
        Objects.requireNonNull(r3);
        Type r4 = GsonTypes.canonicalize(r3);
        this.type = r4;
        this.rawType = (Class<? super T>) GsonTypes.getRawType(r4);
        this.hashCode = r4.hashCode();
    }

    @Deprecated
    public boolean isAssignableFrom(TypeToken<?> r3) {
        return isAssignableFrom(r3.getType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static boolean isAssignableFrom(Type r3, GenericArrayType r4) {
        Type r5 = r4.getGenericComponentType();
        if ((r5 instanceof ParameterizedType) == true) goto L5;
        return true;
    L5:
        if ((r3 instanceof GenericArrayType) == false) goto L8;
        r3 = ((GenericArrayType) r3).getGenericComponentType();
    L14:
        return isAssignableFrom(r3, (ParameterizedType) r5, new HashMap());
    L8:
        if ((r3 instanceof Class) == false) goto L14;
        r3 = (Class) r3;
    L11:
        if (r3.isArray() == false) goto L14;
        r3 = r3.getComponentType();
        goto L11
    }

    private static boolean isAssignableFrom(Type r9, ParameterizedType r10, Map<String, Type> r11) {
        int r3 = 0;
        if (r9 != null) goto L6;
        return false;
    L6:
        if (r10.equals(r9) == false) goto L8;
        return true;
    L8:
        Class<?> r4 = GsonTypes.getRawType(r9);
        if ((r9 instanceof ParameterizedType) == false) goto L11;
        ParameterizedType r12 = (ParameterizedType) r9;
    L12:
        if (r12 == null) goto L24;
        Type[] r5 = r12.getActualTypeArguments();
        TypeVariable<Class<?>>[] r6 = r4.getTypeParameters();
        int r7 = 0;
    L15:
        if (r7 >= r5.length) goto L22;
        Type r8 = r5[r7];
        TypeVariable<Class<?>> r13 = r6[r7];
    L18:
        if ((r8 instanceof TypeVariable) == false) goto L20;
        r8 = r11.get(((TypeVariable) r8).getName());
        goto L18
    L20:
        r11.put(r13.getName(), r8);
        r7 = r7 + 1;
        goto L15
    L22:
        if (typeEquals(r12, r10, r11) == false) goto L24;
        return true;
    L24:
        Type[] r14 = r4.getGenericInterfaces();
        int r15 = r14.length;
    L25:
        if (r3 >= r15) goto L31;
        if (isAssignableFrom(r14[r3], r10, new HashMap(r11)) == true) goto L28;
        r3 = r3 + 1;
        goto L25
    L28:
        return true;
    L31:
        return isAssignableFrom(r4.getGenericSuperclass(), r10, new HashMap(r11));
    L11:
        r12 = null;
        goto L12
    }
}
