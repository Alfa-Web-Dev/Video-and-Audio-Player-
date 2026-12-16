package com.google.gson.internal;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;

/* JADX INFO: loaded from: classes4.dex */
public final class GsonTypes {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final Type[] EMPTY_TYPE_ARRAY = null;

    private static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type componentType;

        GenericArrayTypeImpl(Type r3) {
            Objects.requireNonNull(r3);
            this.componentType = GsonTypes.canonicalize(r3);
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof GenericArrayType) == true) goto L5;
            return false;
        L5:
            if (GsonTypes.equals(this, (GenericArrayType) r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            return GsonTypes.typeToString(this.componentType) + "[]";
        }
    }

    private static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type ownerType;
        private final Type rawType;
        private final Type[] typeArguments;

        ParameterizedTypeImpl(Type r3, Class<?> r4, Type... r5) {
            Objects.requireNonNull(r4);
            if (r3 == null) goto L5;
        L9:
            if (r3 != null) goto L11;
            Type r6 = null;
        L12:
            this.ownerType = r6;
            this.rawType = GsonTypes.canonicalize(r4);
            Type[] r7 = (Type[]) r5.clone();
            this.typeArguments = r7;
            int r8 = r7.length;
            int r9 = 0;
        L13:
            if (r9 >= r8) goto L15;
            Objects.requireNonNull(this.typeArguments[r9]);
            GsonTypes.checkNotPrimitive(this.typeArguments[r9]);
            Type[] r10 = this.typeArguments;
            r10[r9] = GsonTypes.canonicalize(r10[r9]);
            r9 = r9 + 1;
            goto L13
        L15:
            return;
        L11:
            r6 = GsonTypes.canonicalize(r3);
            goto L12
        L5:
            if (GsonTypes.requiresOwnerType(r4) == false) goto L9;
            throw new IllegalArgumentException("Must specify owner type for " + r4);
        }

        private static int hashCodeOrZero(Object r3) {
            if (r3 != null) goto L4;
            return 0;
        L4:
            return r3.hashCode();
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof ParameterizedType) == true) goto L5;
            return false;
        L5:
            if (GsonTypes.equals(this, (ParameterizedType) r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.typeArguments.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode()) ^ hashCodeOrZero(this.ownerType);
        }

        public String toString() {
            int r3 = this.typeArguments.length;
            if (r3 == 0) goto L5;
            StringBuilder r4 = new StringBuilder((r3 + 1) * 30);
            r4.append(GsonTypes.typeToString(this.rawType));
            r4.append("<");
            r4.append(GsonTypes.typeToString(this.typeArguments[0]));
            int r5 = 1;
        L7:
            if (r5 >= r3) goto L9;
            r4.append(", ");
            r4.append(GsonTypes.typeToString(this.typeArguments[r5]));
            r5 = r5 + 1;
            goto L7
        L9:
            r4.append(">");
            return r4.toString();
        L5:
            return GsonTypes.typeToString(this.rawType);
        }
    }

    private static final class WildcardTypeImpl implements WildcardType, Serializable {
        private static final long serialVersionUID = 0;
        private final Type lowerBound;
        private final Type upperBound;

        WildcardTypeImpl(Type[] r4, Type[] r5) {
            if (r5.length > 1) goto L19;
            if (r4.length != 1) goto L17;
            if (r5.length != 1) goto L14;
            Objects.requireNonNull(r5[0]);
            GsonTypes.checkNotPrimitive(r5[0]);
            if (r4[0] != Object.class) goto L13;
            this.lowerBound = GsonTypes.canonicalize(r5[0]);
            this.upperBound = Object.class;
            return;
        L13:
            throw new IllegalArgumentException("When lower bound is specified, upper bound must be Object");
        L14:
            Objects.requireNonNull(r4[0]);
            GsonTypes.checkNotPrimitive(r4[0]);
            this.lowerBound = null;
            this.upperBound = GsonTypes.canonicalize(r4[0]);
            return;
        L17:
            throw new IllegalArgumentException("Exactly one upper bound must be specified");
        L19:
            throw new IllegalArgumentException("At most one lower bound is supported");
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof WildcardType) == true) goto L5;
            return false;
        L5:
            if (GsonTypes.equals(this, (WildcardType) r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type r3 = this.lowerBound;
            if (r3 == null) goto L7;
            return new Type[]{r3};
        L7:
            return GsonTypes.EMPTY_TYPE_ARRAY;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.upperBound};
        }

        public int hashCode() {
            Type r3 = this.lowerBound;
            if (r3 == null) goto L5;
            int r4 = r3.hashCode() + 31;
        L7:
            return r4 ^ (this.upperBound.hashCode() + 31);
        L5:
            r4 = 1;
            goto L7
        }

        public String toString() {
            if (this.lowerBound == null) goto L7;
            return "? super " + GsonTypes.typeToString(this.lowerBound);
        L7:
            if (this.upperBound != Object.class) goto L11;
            return "?";
        L11:
            return "? extends " + GsonTypes.typeToString(this.upperBound);
        }
    }

    static {
        EMPTY_TYPE_ARRAY = new Type[0];
    }

    private GsonTypes() {
        throw new UnsupportedOperationException();
    }

    public static GenericArrayType arrayOf(Type r3) {
        return new GenericArrayTypeImpl(r3);
    }

    public static Type canonicalize(Type r3) {
        if ((r3 instanceof Class) == false) goto L10;
        Class r4 = (Class) r3;
        if (r4.isArray() == true) goto L7;
        return r4;
    L7:
        return new GenericArrayTypeImpl(canonicalize(r4.getComponentType()));
    L10:
        if ((r3 instanceof ParameterizedType) == false) goto L14;
        ParameterizedType r5 = (ParameterizedType) r3;
        return new ParameterizedTypeImpl(r5.getOwnerType(), (Class) r5.getRawType(), r5.getActualTypeArguments());
    L14:
        if ((r3 instanceof GenericArrayType) == false) goto L18;
        return new GenericArrayTypeImpl(((GenericArrayType) r3).getGenericComponentType());
    L18:
        if ((r3 instanceof WildcardType) == false) goto L21;
        WildcardType r6 = (WildcardType) r3;
        return new WildcardTypeImpl(r6.getUpperBounds(), r6.getLowerBounds());
    L21:
        return r3;
    }

    static void checkNotPrimitive(Type r3) {
        if ((r3 instanceof Class) == true) goto L5;
        return;
    L5:
        if (((Class) r3).isPrimitive() == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("Primitive type is not allowed");
    }

    private static Class<?> declaringClassOf(TypeVariable<?> r3) {
        GenericDeclaration r4 = r3.getGenericDeclaration();
        if ((r4 instanceof Class) == true) goto L5;
        return null;
    L5:
        return (Class) r4;
    }

    private static boolean equal(Object r3, Object r4) {
        return Objects.equals(r3, r4);
    }

    public static boolean equals(Type r4, Type r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r4 instanceof Class) == false) goto L10;
        return r4.equals(r5);
    L10:
        if ((r4 instanceof ParameterizedType) == false) goto L23;
        if ((r5 instanceof ParameterizedType) == true) goto L14;
        return false;
    L14:
        ParameterizedType r6 = (ParameterizedType) r4;
        ParameterizedType r7 = (ParameterizedType) r5;
        if (equal(r6.getOwnerType(), r7.getOwnerType()) == true) goto L17;
    L21:
        return false;
    L17:
        if (r6.getRawType().equals(r7.getRawType()) == false) goto L21;
        if (Arrays.equals(r6.getActualTypeArguments(), r7.getActualTypeArguments()) == false) goto L21;
        return true;
    L23:
        if ((r4 instanceof GenericArrayType) == false) goto L30;
        if ((r5 instanceof GenericArrayType) == true) goto L28;
        return false;
    L28:
        return equals(((GenericArrayType) r4).getGenericComponentType(), ((GenericArrayType) r5).getGenericComponentType());
    L30:
        if ((r4 instanceof WildcardType) == false) goto L41;
        if ((r5 instanceof WildcardType) == true) goto L34;
        return false;
    L34:
        WildcardType r8 = (WildcardType) r4;
        WildcardType r9 = (WildcardType) r5;
        if (Arrays.equals(r8.getUpperBounds(), r9.getUpperBounds()) == true) goto L37;
    L39:
        return false;
    L37:
        if (Arrays.equals(r8.getLowerBounds(), r9.getLowerBounds()) == false) goto L39;
        return true;
    L41:
        if ((r4 instanceof TypeVariable) == true) goto L43;
    L50:
        return false;
    L43:
        if ((r5 instanceof TypeVariable) == true) goto L45;
        return false;
    L45:
        TypeVariable r10 = (TypeVariable) r4;
        TypeVariable r11 = (TypeVariable) r5;
        if (Objects.equals(r10.getGenericDeclaration(), r11.getGenericDeclaration()) == false) goto L50;
        if (r10.getName().equals(r11.getName()) == false) goto L50;
        return true;
    }

    public static Type getArrayComponentType(Type r3) {
        if ((r3 instanceof GenericArrayType) == false) goto L7;
        return ((GenericArrayType) r3).getGenericComponentType();
    L7:
        return ((Class) r3).getComponentType();
    }

    public static Type getCollectionElementType(Type r3, Class<?> r4) {
        Type r5 = getSupertype(r3, r4, Collection.class);
        if ((r5 instanceof ParameterizedType) == true) goto L5;
        return Object.class;
    L5:
        return ((ParameterizedType) r5).getActualTypeArguments()[0];
    }

    private static Type getGenericSupertype(Type r3, Class<?> r4, Class<?> r5) {
        if (r5 != r4) goto L5;
        return r3;
    L5:
        if (r5.isInterface() == false) goto L18;
        Class<?>[] r6 = r4.getInterfaces();
        int r7 = r6.length;
        int r8 = 0;
    L7:
        if (r8 >= r7) goto L18;
        Class<?> r9 = r6[r8];
        if (r9 == r5) goto L11;
        if (r5.isAssignableFrom(r9) == true) goto L15;
        r8 = r8 + 1;
        goto L7
    L15:
        return getGenericSupertype(r4.getGenericInterfaces()[r8], r6[r8], r5);
    L11:
        return r4.getGenericInterfaces()[r8];
    L18:
        if (r4.isInterface() == false) goto L20;
    L30:
        return r5;
    L20:
        if (r4 == Object.class) goto L30;
        Class<? super Object> r10 = r4.getSuperclass();
        if (r10 == r5) goto L24;
        if (r5.isAssignableFrom(r10) == true) goto L28;
        r4 = r10;
        goto L20
    L28:
        return getGenericSupertype(r4.getGenericSuperclass(), r10, r5);
    L24:
        return r4.getGenericSuperclass();
    }

    public static Type[] getMapKeyAndValueTypes(Type r4, Class<?> r5) {
        if (Properties.class.isAssignableFrom(r5) == true) goto L5;
        Type r6 = getSupertype(r4, r5, Map.class);
        if ((r6 instanceof ParameterizedType) == false) goto L11;
        return ((ParameterizedType) r6).getActualTypeArguments();
    L11:
        return new Type[]{Object.class, Object.class};
    L5:
        return new Type[]{String.class, String.class};
    }

    public static Class<?> getRawType(Type r4) {
        if ((r4 instanceof Class) == false) goto L7;
        return (Class) r4;
    L7:
        if ((r4 instanceof ParameterizedType) == false) goto L11;
        return (Class) ((ParameterizedType) r4).getRawType();
    L11:
        if ((r4 instanceof GenericArrayType) == false) goto L15;
        return Array.newInstance(getRawType(((GenericArrayType) r4).getGenericComponentType()), 0).getClass();
    L15:
        if ((r4 instanceof TypeVariable) == false) goto L19;
        return Object.class;
    L19:
        if ((r4 instanceof WildcardType) == true) goto L21;
        if (r4 != null) goto L24;
        String r3 = "null";
    L26:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r4 + "> is of type " + r3);
    L24:
        r3 = r4.getClass().getName();
        goto L26
    L21:
        return getRawType(((WildcardType) r4).getUpperBounds()[0]);
    }

    private static Type getSupertype(Type r3, Class<?> r4, Class<?> r5) {
        if ((r3 instanceof WildcardType) == false) goto L6;
        r3 = ((WildcardType) r3).getUpperBounds()[0];
    L6:
        if (r5.isAssignableFrom(r4) == false) goto L10;
        return resolve(r3, r4, getGenericSupertype(r3, r4, r5));
    L10:
        throw new IllegalArgumentException(r4 + " is not the same as or a subtype of " + r5);
    }

    private static int indexOf(Object[] r3, Object r4) {
        int r5 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L9;
        if (r4.equals(r3[r6]) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r6;
    L9:
        throw new NoSuchElementException();
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type r3, Class<?> r4, Type... r5) {
        return new ParameterizedTypeImpl(r3, r4, r5);
    }

    public static boolean requiresOwnerType(Type r3) {
        if ((r3 instanceof Class) == false) goto L10;
        Class r4 = (Class) r3;
        if (Modifier.isStatic(r4.getModifiers()) == true) goto L10;
        if (r4.getDeclaringClass() == null) goto L10;
        return true;
    L10:
        return false;
    }

    public static Type resolve(Type r3, Class<?> r4, Type r5) {
        return resolve(r3, r4, r5, new HashMap());
    }

    private static Type resolveTypeVariable(Type r3, Class<?> r4, TypeVariable<?> r5) {
        Class<?> r6 = declaringClassOf(r5);
        if (r6 == null) goto L9;
        Type r7 = getGenericSupertype(r3, r4, r6);
        if ((r7 instanceof ParameterizedType) == false) goto L9;
        int r8 = indexOf(r6.getTypeParameters(), r5);
        return ((ParameterizedType) r7).getActualTypeArguments()[r8];
    L9:
        return r5;
    }

    public static WildcardType subtypeOf(Type r3) {
        if ((r3 instanceof WildcardType) == false) goto L5;
        Type[] r4 = ((WildcardType) r3).getUpperBounds();
    L7:
        return new WildcardTypeImpl(r4, EMPTY_TYPE_ARRAY);
    L5:
        r4 = new Type[]{r3};
        goto L7
    }

    public static WildcardType supertypeOf(Type r4) {
        if ((r4 instanceof WildcardType) == false) goto L5;
        Type[] r5 = ((WildcardType) r4).getLowerBounds();
    L7:
        return new WildcardTypeImpl(new Type[]{Object.class}, r5);
    L5:
        r5 = new Type[]{r4};
        goto L7
    }

    public static String typeToString(Type r3) {
        if ((r3 instanceof Class) == false) goto L7;
        return ((Class) r3).getName();
    L7:
        return r3.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.Map, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type>] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    private static Type resolve(Type r10, Class<?> r11, Type r12, Map<TypeVariable<?>, Type> r13) {
        TypeVariable r3 = null;
    L4:
        if ((r12 instanceof TypeVariable) == false) goto L17;
        TypeVariable r4 = (TypeVariable) r12;
        Type r5 = (Type) r13.get(r4);
        Class r6 = Void.TYPE;
        if (r5 != null) goto L7;
        r13.put(r4, r6);
        if (r3 != null) goto L13;
        r3 = r4;
    L13:
        r12 = resolveTypeVariable(r10, r11, r4);
        if (r12 != r4) goto L4;
    L56:
        if (r3 == null) goto L58;
        r13.put(r3, r12);
    L58:
        return r12;
    L7:
        if (r5 != r6) goto L9;
        return r12;
    L9:
        return r5;
    L17:
        if ((r12 instanceof Class) == false) goto L26;
        Class r7 = (Class) r12;
        if (r7.isArray() == false) goto L26;
        Class<?> r14 = r7.getComponentType();
        Type r15 = resolve(r10, r11, r14, r13);
        if (equal(r14, r15) == false) goto L23;
        r12 = r7;
        goto L56
    L23:
        Type r16 = arrayOf(r15);
    L24:
        r12 = r16;
    L26:
        if ((r12 instanceof GenericArrayType) == false) goto L31;
        r12 = (GenericArrayType) r12;
        Type r8 = r12.getGenericComponentType();
        Type r17 = resolve(r10, r11, r8, r13);
        if (equal(r8, r17) == true) goto L56;
        r16 = arrayOf(r17);
        goto L24
    L31:
        int r9 = 0;
        if ((r12 instanceof ParameterizedType) == false) goto L45;
        r12 = (ParameterizedType) r12;
        Type r18 = r12.getOwnerType();
        Type r19 = resolve(r10, r11, r18, r13);
        boolean r20 = equal(r19, r18);
        Type[] r21 = r12.getActualTypeArguments();
        int r22 = r21.length;
        Type[] r23 = r21;
        boolean r24 = false;
    L34:
        if (r9 >= r22) goto L41;
        Type r25 = resolve(r10, r11, r23[r9], r13);
        if (equal(r25, r23[r9]) == true) goto L40;
        if (r24 == true) goto L39;
        r23 = (Type[]) r23.clone();
        r24 = true;
    L39:
        r23[r9] = r25;
    L40:
        r9 = r9 + 1;
        goto L34
    L41:
        if (r20 == false) goto L43;
        if (r24 == false) goto L56;
    L43:
        r16 = newParameterizedTypeWithOwner(r19, (Class) r12.getRawType(), r23);
        goto L24
    L45:
        if ((r12 instanceof WildcardType) == false) goto L56;
        r12 = (WildcardType) r12;
        Type[] r26 = r12.getLowerBounds();
        Type[] r27 = r12.getUpperBounds();
        if (r26.length != 1) goto L52;
        Type r110 = resolve(r10, r11, r26[0], r13);
        if (r110 == r26[0]) goto L56;
        r12 = supertypeOf(r110);
        goto L56
    L52:
        if (r27.length != 1) goto L56;
        Type r111 = resolve(r10, r11, r27[0], r13);
        if (r111 == r27[0]) goto L56;
        r12 = subtypeOf(r111);
        goto L56
    }
}
