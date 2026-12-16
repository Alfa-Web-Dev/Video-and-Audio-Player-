package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: loaded from: classes8.dex */
final class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Type[] f100080a = null;

    private static final class GenericArrayTypeImpl implements GenericArrayType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f100081a;

        GenericArrayTypeImpl(Type r3) {
            this.f100081a = r3;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof GenericArrayType) == true) goto L5;
            return false;
        L5:
            if (Utils.d(this, (GenericArrayType) r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f100081a;
        }

        public int hashCode() {
            return this.f100081a.hashCode();
        }

        public String toString() {
            return Utils.t(this.f100081a) + "[]";
        }
    }

    static final class ParameterizedTypeImpl implements ParameterizedType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f100082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Type f100083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Type[] f100084c;

        ParameterizedTypeImpl(Type r5, Type r6, Type... r7) {
            int r3 = 0;
            if ((r6 instanceof Class) == false) goto L16;
            boolean r4 = true;
            if (r5 != null) goto L7;
            boolean r8 = true;
        L9:
            if (((Class) r6).getEnclosingClass() == null) goto L12;
            r4 = false;
        L12:
            if (r8 == r4) goto L16;
            throw new IllegalArgumentException();
        L7:
            r8 = false;
        L16:
            int r9 = r7.length;
        L17:
            if (r3 >= r9) goto L19;
            Type r10 = r7[r3];
            Objects.requireNonNull(r10, "typeArgument == null");
            Utils.b(r10);
            r3 = r3 + 1;
            goto L17
        L19:
            this.f100082a = r5;
            this.f100083b = r6;
            this.f100084c = (Type[]) r7.clone();
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof ParameterizedType) == true) goto L5;
            return false;
        L5:
            if (Utils.d(this, (ParameterizedType) r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f100084c.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f100082a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f100083b;
        }

        public int hashCode() {
            int r3 = Arrays.hashCode(this.f100084c) ^ this.f100083b.hashCode();
            Type r4 = this.f100082a;
            if (r4 == null) goto L5;
            int r5 = r4.hashCode();
        L7:
            return r3 ^ r5;
        L5:
            r5 = 0;
            goto L7
        }

        public String toString() {
            Type[] r3 = this.f100084c;
            if (r3.length == 0) goto L5;
            int r4 = 1;
            StringBuilder r5 = new StringBuilder((r3.length + 1) * 30);
            r5.append(Utils.t(this.f100083b));
            r5.append("<");
            r5.append(Utils.t(this.f100084c[0]));
        L8:
            if (r4 >= this.f100084c.length) goto L10;
            r5.append(", ");
            r5.append(Utils.t(this.f100084c[r4]));
            r4 = r4 + 1;
            goto L8
        L10:
            r5.append(">");
            return r5.toString();
        L5:
            return Utils.t(this.f100083b);
        }
    }

    private static final class WildcardTypeImpl implements WildcardType {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f100085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Type f100086b;

        WildcardTypeImpl(Type[] r4, Type[] r5) {
            if (r5.length > 1) goto L19;
            if (r4.length != 1) goto L17;
            if (r5.length != 1) goto L14;
            r5[0].getClass();
            Utils.b(r5[0]);
            if (r4[0] != Object.class) goto L13;
            this.f100086b = r5[0];
            this.f100085a = Object.class;
            return;
        L13:
            throw new IllegalArgumentException();
        L14:
            r4[0].getClass();
            Utils.b(r4[0]);
            this.f100086b = null;
            this.f100085a = r4[0];
            return;
        L17:
            throw new IllegalArgumentException();
        L19:
            throw new IllegalArgumentException();
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof WildcardType) == true) goto L5;
            return false;
        L5:
            if (Utils.d(this, (WildcardType) r3) == false) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type r3 = this.f100086b;
            if (r3 == null) goto L7;
            return new Type[]{r3};
        L7:
            return Utils.f100080a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f100085a};
        }

        public int hashCode() {
            Type r3 = this.f100086b;
            if (r3 == null) goto L5;
            int r4 = r3.hashCode() + 31;
        L7:
            return r4 ^ (this.f100085a.hashCode() + 31);
        L5:
            r4 = 1;
            goto L7
        }

        public String toString() {
            if (this.f100086b == null) goto L7;
            return "? super " + Utils.t(this.f100086b);
        L7:
            if (this.f100085a != Object.class) goto L11;
            return "?";
        L11:
            return "? extends " + Utils.t(this.f100085a);
        }
    }

    static {
        f100080a = new Type[0];
    }

    static ResponseBody a(ResponseBody r4) {
        Buffer r3 = new Buffer();
        r4.source().Y(r3);
        return ResponseBody.create(r4.contentType(), r4.contentLength(), r3);
    }

    static void b(Type r3) {
        if ((r3 instanceof Class) == true) goto L5;
        return;
    L5:
        if (((Class) r3).isPrimitive() == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException();
    }

    private static Class c(TypeVariable r3) {
        GenericDeclaration r4 = r3.getGenericDeclaration();
        if ((r4 instanceof Class) == true) goto L5;
        return null;
    L5:
        return (Class) r4;
    }

    static boolean d(Type r4, Type r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if ((r4 instanceof Class) == false) goto L10;
        return r4.equals(r5);
    L10:
        if ((r4 instanceof ParameterizedType) == false) goto L26;
        if ((r5 instanceof ParameterizedType) == true) goto L14;
        return false;
    L14:
        ParameterizedType r6 = (ParameterizedType) r4;
        ParameterizedType r7 = (ParameterizedType) r5;
        Type r3 = r6.getOwnerType();
        Type r8 = r7.getOwnerType();
        if (r3 == r8) goto L20;
        if (r3 != null) goto L18;
    L24:
        return false;
    L18:
        if (r3.equals(r8) == false) goto L24;
    L20:
        if (r6.getRawType().equals(r7.getRawType()) == false) goto L24;
        if (Arrays.equals(r6.getActualTypeArguments(), r7.getActualTypeArguments()) == false) goto L24;
        return true;
    L26:
        if ((r4 instanceof GenericArrayType) == false) goto L33;
        if ((r5 instanceof GenericArrayType) == true) goto L31;
        return false;
    L31:
        return d(((GenericArrayType) r4).getGenericComponentType(), ((GenericArrayType) r5).getGenericComponentType());
    L33:
        if ((r4 instanceof WildcardType) == false) goto L44;
        if ((r5 instanceof WildcardType) == true) goto L37;
        return false;
    L37:
        WildcardType r9 = (WildcardType) r4;
        WildcardType r10 = (WildcardType) r5;
        if (Arrays.equals(r9.getUpperBounds(), r10.getUpperBounds()) == true) goto L40;
    L42:
        return false;
    L40:
        if (Arrays.equals(r9.getLowerBounds(), r10.getLowerBounds()) == false) goto L42;
        return true;
    L44:
        if ((r4 instanceof TypeVariable) == true) goto L46;
    L53:
        return false;
    L46:
        if ((r5 instanceof TypeVariable) == true) goto L48;
        return false;
    L48:
        TypeVariable r11 = (TypeVariable) r4;
        TypeVariable r12 = (TypeVariable) r5;
        if (r11.getGenericDeclaration() != r12.getGenericDeclaration()) goto L53;
        if (r11.getName().equals(r12.getName()) == false) goto L53;
        return true;
    }

    static Type e(Type r3, Class r4, Class r5) {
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
        return e(r4.getGenericInterfaces()[r8], r6[r8], r5);
    L11:
        return r4.getGenericInterfaces()[r8];
    L18:
        if (r4.isInterface() == false) goto L20;
    L30:
        return r5;
    L20:
        if (r4 == Object.class) goto L30;
        Class<?> r10 = r4.getSuperclass();
        if (r10 == r5) goto L24;
        if (r5.isAssignableFrom(r10) == true) goto L28;
        r4 = r10;
        goto L20
    L28:
        return e(r4.getGenericSuperclass(), r10, r5);
    L24:
        return r4.getGenericSuperclass();
    }

    static Type f(int r3, ParameterizedType r4) {
        Type r5 = r4.getActualTypeArguments()[r3];
        if ((r5 instanceof WildcardType) == true) goto L5;
        return r5;
    L5:
        return ((WildcardType) r5).getLowerBounds()[0];
    }

    static Type g(int r4, ParameterizedType r5) {
        Type[] r3 = r5.getActualTypeArguments();
        if (r4 < 0) goto L11;
        if (r4 >= r3.length) goto L11;
        Type r6 = r3[r4];
        if ((r6 instanceof WildcardType) == true) goto L9;
        return r6;
    L9:
        return ((WildcardType) r6).getUpperBounds()[0];
    L11:
        throw new IllegalArgumentException("Index " + r4 + " not in range [0," + r3.length + ") for " + r5);
    }

    static Class h(Type r3) {
        Objects.requireNonNull(r3, "type == null");
        if ((r3 instanceof Class) == false) goto L7;
        return (Class) r3;
    L7:
        if ((r3 instanceof ParameterizedType) == false) goto L15;
        Type r4 = ((ParameterizedType) r3).getRawType();
        if ((r4 instanceof Class) == false) goto L13;
        return (Class) r4;
    L13:
        throw new IllegalArgumentException();
    L15:
        if ((r3 instanceof GenericArrayType) == false) goto L19;
        return Array.newInstance(h(((GenericArrayType) r3).getGenericComponentType()), 0).getClass();
    L19:
        if ((r3 instanceof TypeVariable) == false) goto L23;
        return Object.class;
    L23:
        if ((r3 instanceof WildcardType) == false) goto L27;
        return h(((WildcardType) r3).getUpperBounds()[0]);
    L27:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r3 + "> is of type " + r3.getClass().getName());
    }

    static Type i(Type r3, Class r4, Class r5) {
        if (r5.isAssignableFrom(r4) == false) goto L7;
        return q(r3, r4, e(r3, r4, r5));
    L7:
        throw new IllegalArgumentException();
    }

    static boolean j(Type r5) {
        if ((r5 instanceof Class) == false) goto L6;
        return false;
    L6:
        if ((r5 instanceof ParameterizedType) == false) goto L15;
        Type[] r6 = ((ParameterizedType) r5).getActualTypeArguments();
        int r3 = r6.length;
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L13;
        if (j(r6[r4]) == true) goto L11;
        r4 = r4 + 1;
        goto L8
    L11:
        return true;
    L13:
        return false;
    L15:
        if ((r5 instanceof GenericArrayType) == false) goto L19;
        return j(((GenericArrayType) r5).getGenericComponentType());
    L19:
        if ((r5 instanceof TypeVariable) == false) goto L22;
        return true;
    L22:
        if ((r5 instanceof WildcardType) == false) goto L24;
        return true;
    L24:
        if (r5 != null) goto L26;
        String r7 = "null";
    L28:
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + r5 + "> is of type " + r7);
    L26:
        r7 = r5.getClass().getName();
        goto L28
    }

    private static int k(Object[] r3, Object r4) {
        int r5 = 0;
    L4:
        if (r5 >= r3.length) goto L10;
        if (r4.equals(r3[r5]) == true) goto L7;
        r5 = r5 + 1;
        goto L4
    L7:
        return r5;
    L10:
        throw new NoSuchElementException();
    }

    static boolean l(Annotation[] r4, Class r5) {
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        if (r5.isInstance(r4[r6]) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    static RuntimeException m(Method r3, String r4, Object... r5) {
        return n(r3, null, r4, r5);
    }

    static RuntimeException n(Method r3, Throwable r4, String r5, Object... r6) {
        return new IllegalArgumentException(String.format(r5, r6) + "\n    for method " + r3.getDeclaringClass().getSimpleName() + "." + r3.getName(), r4);
    }

    static RuntimeException o(Method r3, int r4, String r5, Object... r6) {
        return m(r3, r5 + " (parameter #" + (r4 + 1) + ")", r6);
    }

    static RuntimeException p(Method r3, Throwable r4, int r5, String r6, Object... r7) {
        return n(r3, r4, r6 + " (parameter #" + (r5 + 1) + ")", r7);
    }

    static Type q(Type r8, Class r9, Type r10) {
    L3:
        if ((r10 instanceof TypeVariable) == false) goto L9;
        TypeVariable r11 = (TypeVariable) r10;
        Type r3 = r(r8, r9, r11);
        if (r3 == r11) goto L6;
        Type r12 = r3;
        goto L3
    L6:
        return r3;
    L9:
        if ((r12 instanceof Class) == false) goto L18;
        Class r4 = (Class) r12;
        if (r4.isArray() == false) goto L18;
        Class<?> r13 = r4.getComponentType();
        Type r14 = q(r8, r9, r13);
        if (r13 != r14) goto L16;
        return r4;
    L16:
        return new GenericArrayTypeImpl(r14);
    L18:
        if ((r12 instanceof GenericArrayType) == false) goto L24;
        GenericArrayType r15 = (GenericArrayType) r12;
        Type r5 = r15.getGenericComponentType();
        Type r16 = q(r8, r9, r5);
        if (r5 != r16) goto L23;
        return r15;
    L23:
        return new GenericArrayTypeImpl(r16);
    L24:
        int r6 = 0;
        if ((r12 instanceof ParameterizedType) == false) goto L42;
        ParameterizedType r17 = (ParameterizedType) r12;
        Type r7 = r17.getOwnerType();
        Type r18 = q(r8, r9, r7);
        if (r18 == r7) goto L29;
        boolean r19 = true;
    L30:
        Type[] r20 = r17.getActualTypeArguments();
        int r21 = r20.length;
    L31:
        if (r6 >= r21) goto L38;
        Type r22 = q(r8, r9, r20[r6]);
        if (r22 == r20[r6]) goto L37;
        if (r19 == true) goto L36;
        r20 = (Type[]) r20.clone();
        r19 = true;
    L36:
        r20[r6] = r22;
    L37:
        r6 = r6 + 1;
        goto L31
    L38:
        if (r19 == true) goto L40;
        return r17;
    L40:
        return new ParameterizedTypeImpl(r18, r17.getRawType(), r20);
    L29:
        r19 = false;
        goto L30
    L42:
        boolean r23 = r12 instanceof WildcardType;
        Type r110 = r12;
        if (r23 == false) goto L56;
        WildcardType r111 = (WildcardType) r12;
        Type[] r24 = r111.getLowerBounds();
        Type[] r25 = r111.getUpperBounds();
        if (r24.length != 1) goto L50;
        Type r26 = q(r8, r9, r24[0]);
        r110 = r111;
        if (r26 == r24[0]) goto L56;
        return new WildcardTypeImpl(new Type[]{Object.class}, new Type[]{r26});
    L50:
        r110 = r111;
        if (r25.length != 1) goto L56;
        Type r27 = q(r8, r9, r25[0]);
        r110 = r111;
        if (r27 == r25[0]) goto L56;
        return new WildcardTypeImpl(new Type[]{r27}, f100080a);
    L56:
        return r110;
    }

    private static Type r(Type r3, Class r4, TypeVariable r5) {
        Class r6 = c(r5);
        if (r6 == null) goto L9;
        Type r7 = e(r3, r4, r6);
        if ((r7 instanceof ParameterizedType) == false) goto L9;
        int r8 = k(r6.getTypeParameters(), r5);
        return ((ParameterizedType) r7).getActualTypeArguments()[r8];
    L9:
        return r5;
    }

    static void s(Throwable r3) {
        if ((r3 instanceof VirtualMachineError) == true) goto L14;
        if ((r3 instanceof ThreadDeath) == true) goto L12;
        if ((r3 instanceof LinkageError) == true) goto L10;
        return;
    L10:
        throw ((LinkageError) r3);
    L12:
        throw ((ThreadDeath) r3);
    L14:
        throw ((VirtualMachineError) r3);
    }

    static String t(Type r3) {
        if ((r3 instanceof Class) == false) goto L7;
        return ((Class) r3).getName();
    L7:
        return r3.toString();
    }
}
