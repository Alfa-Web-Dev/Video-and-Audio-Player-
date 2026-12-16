package com.google.firebase.database.core.utilities.encoding;

import android.util.Log;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.Exclude;
import com.google.firebase.database.IgnoreExtraProperties;
import com.google.firebase.database.PropertyName;
import com.google.firebase.database.ThrowOnExtraProperties;
import com.google.firebase.database.core.utilities.Utilities;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class CustomClassMapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConcurrentMap f43519a = null;

    private static class BeanMapper<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f43520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Constructor f43521b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f43522c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f43523d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map f43524e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Map f43525f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Map f43526g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Map f43527h;

        public BeanMapper(Class r12) {
            this.f43520a = r12;
            this.f43522c = r12.isAnnotationPresent(ThrowOnExtraProperties.class);
            this.f43523d = !r12.isAnnotationPresent(IgnoreExtraProperties.class);
            this.f43524e = new HashMap();
            this.f43526g = new HashMap();
            this.f43525f = new HashMap();
            this.f43527h = new HashMap();
            Constructor<T> r3 = null;
            Constructor<T> r4 = r12.getDeclaredConstructor(null);     // Catch: NoSuchMethodException -> L64
            r4.setAccessible(true);     // Catch: NoSuchMethodException -> L64
            r3 = r4;
        L5:
            this.f43521b = r3;
            Method[] r5 = r12.getMethods();
            int r6 = r5.length;
            int r7 = 0;
        L6:
            if (r7 >= r6) goto L15;
            Method r8 = r5[r7];
            if (m(r8) == false) goto L14;
            String r9 = h(r8);
            b(r9);
            r8.setAccessible(true);
            if (this.f43525f.containsKey(r9) == true) goto L13;
            this.f43525f.put(r9, r8);
            goto L14
        L13:
            throw new DatabaseException("Found conflicting getters for name: " + r8.getName());
        L14:
            r7 = r7 + 1;
            goto L6
        L15:
            Field[] r10 = r12.getFields();
            int r11 = r10.length;
            int r13 = 0;
        L16:
            if (r13 >= r11) goto L21;
            Field r14 = r10[r13];
            if (l(r14) == false) goto L20;
            b(g(r14));
        L20:
            r13 = r13 + 1;
            goto L16
        L21:
            HashMap r15 = new HashMap();
            Class r16 = r12;
        L22:
            Method[] r17 = r16.getDeclaredMethods();
            int r18 = r17.length;
            int r19 = 0;
        L23:
            if (r19 >= r18) goto L47;
            Method r20 = r17[r19];
            if (n(r20) == false) goto L46;
            String r21 = h(r20);
            String r22 = (String) this.f43524e.get(r21.toLowerCase(Locale.US));
            if (r22 == null) goto L46;
            if (r22.equals(r21) == false) goto L45;
            if (r20.isBridge() == false) goto L33;
            r15.put(r21, r20);
            goto L46
        L33:
            Method r23 = (Method) this.f43526g.get(r21);
            Method r110 = (Method) r15.get(r21);
            if (r23 != null) goto L37;
            r20.setAccessible(true);
            this.f43526g.put(r21, r20);
            goto L46
        L37:
            if (f(r20, r23) == true) goto L46;
            if (r110 == null) goto L43;
            if (f(r20, r110) == true) goto L46;
        L43:
            throw new DatabaseException("Found a conflicting setters with name: " + r20.getName() + " (conflicts with " + r23.getName() + " defined on " + r23.getDeclaringClass().getName() + ")");
        L45:
            throw new DatabaseException("Found setter with invalid case-sensitive name: " + r20.getName());
        L46:
            r19 = r19 + 1;
            goto L23
        L47:
            Field[] r24 = r16.getDeclaredFields();
            int r25 = r24.length;
            int r26 = 0;
        L48:
            if (r26 >= r25) goto L55;
            Field r27 = r24[r26];
            String r28 = g(r27);
            if (this.f43524e.containsKey(r28.toLowerCase(Locale.US)) == false) goto L54;
            if (this.f43527h.containsKey(r28) == true) goto L54;
            r27.setAccessible(true);
            this.f43527h.put(r28, r27);
        L54:
            r26 = r26 + 1;
            goto L48
        L55:
            r16 = r16.getSuperclass();
            if (r16 == null) goto L60;
            if (r16.equals(Object.class) == false) goto L22;
        L60:
            if (this.f43524e.isEmpty() == true) goto L63;
            return;
        L63:
            throw new DatabaseException("No properties to serialize found on class " + r12.getName());
        }

        static /* synthetic */ Class a(BeanMapper r3) {
            return r3.f43520a;
        }

        private void b(String r5) {
            Map r3 = this.f43524e;
            Locale r4 = Locale.US;
            String r6 = (String) r3.put(r5.toLowerCase(r4), r5);
            if (r6 != null) goto L5;
            return;
        L5:
            if (r5.equals(r6) == false) goto L8;
            return;
        L8:
            throw new DatabaseException("Found two getters or fields with conflicting case sensitivity for property: " + r5.toLowerCase(r4));
        }

        private static String c(AccessibleObject r3) {
            if (r3.isAnnotationPresent(PropertyName.class) == true) goto L5;
            return null;
        L5:
            return ((PropertyName) r3.getAnnotation(PropertyName.class)).value();
        }

        private static boolean f(Method r6, Method r7) {
            Utilities.g(r6.getDeclaringClass().isAssignableFrom(r7.getDeclaringClass()), "Expected override from a base class");
            Class<?> r3 = r6.getReturnType();
            Class r4 = Void.TYPE;
            Utilities.g(r3.equals(r4), "Expected void return type");
            Utilities.g(r7.getReturnType().equals(r4), "Expected void return type");
            Class<?>[] r5 = r6.getParameterTypes();
            Class<?>[] r8 = r7.getParameterTypes();
            if (r5.length != 1) goto L5;
            boolean r9 = true;
        L6:
            Utilities.g(r9, "Expected exactly one parameter");
            if (r8.length != 1) goto L9;
            boolean r10 = true;
        L10:
            Utilities.g(r10, "Expected exactly one parameter");
            if (r6.getName().equals(r7.getName()) == true) goto L13;
        L15:
            return false;
        L13:
            if (r5[0].equals(r8[0]) == false) goto L15;
            return true;
        L9:
            r10 = false;
            goto L10
        L5:
            r9 = false;
            goto L6
        }

        private static String g(Field r3) {
            String r4 = c(r3);
            if (r4 == null) goto L6;
            return r4;
        L6:
            return r3.getName();
        }

        private static String h(Method r3) {
            String r4 = c(r3);
            if (r4 == null) goto L6;
            return r4;
        L6:
            return k(r3.getName());
        }

        private Type i(Type r3, Map r4) {
            if ((r3 instanceof TypeVariable) == false) goto L9;
            Type r5 = (Type) r4.get(r3);
            if (r5 == null) goto L8;
            return r5;
        L8:
            throw new IllegalStateException("Could not resolve type " + r3);
        L9:
            return r3;
        }

        private static String k(String r6) {
            String[] r3 = {"get", "set", "is"};
            String r4 = null;
            int r5 = 0;
            int r7 = 0;
        L4:
            if (r7 >= 3) goto L9;
            String r8 = r3[r7];
            if (r6.startsWith(r8) == false) goto L8;
            r4 = r8;
        L8:
            r7 = r7 + 1;
            goto L4
        L9:
            if (r4 == null) goto L19;
            char[] r9 = r6.substring(r4.length()).toCharArray();
        L12:
            if (r5 >= r9.length) goto L17;
            if (Character.isUpperCase(r9[r5]) == false) goto L17;
            r9[r5] = Character.toLowerCase(r9[r5]);
            r5 = r5 + 1;
        L17:
            return new String(r9);
        L19:
            throw new IllegalArgumentException("Unknown Bean prefix for method: " + r6);
        }

        private static boolean l(Field r3) {
            if (r3.getDeclaringClass().equals(Object.class) == false) goto L6;
            return false;
        L6:
            if (Modifier.isPublic(r3.getModifiers()) == true) goto L9;
            return false;
        L9:
            if (Modifier.isStatic(r3.getModifiers()) == false) goto L12;
            return false;
        L12:
            if (Modifier.isTransient(r3.getModifiers()) == false) goto L15;
            return false;
        L15:
            if (r3.isAnnotationPresent(Exclude.class) == false) goto L17;
            return false;
        L17:
            return true;
        }

        private static boolean m(Method r3) {
            if (r3.getName().startsWith("get") == true) goto L8;
            if (r3.getName().startsWith("is") == true) goto L8;
            return false;
        L8:
            if (r3.getDeclaringClass().equals(Object.class) == false) goto L11;
            return false;
        L11:
            if (Modifier.isPublic(r3.getModifiers()) == true) goto L14;
            return false;
        L14:
            if (Modifier.isStatic(r3.getModifiers()) == false) goto L17;
            return false;
        L17:
            if (r3.getReturnType().equals(Void.TYPE) == false) goto L20;
            return false;
        L20:
            if (r3.getParameterTypes().length == 0) goto L23;
            return false;
        L23:
            if (r3.isBridge() == false) goto L26;
            return false;
        L26:
            if (r3.isAnnotationPresent(Exclude.class) == false) goto L28;
            return false;
        L28:
            return true;
        }

        private static boolean n(Method r3) {
            if (r3.getName().startsWith("set") == true) goto L6;
            return false;
        L6:
            if (r3.getDeclaringClass().equals(Object.class) == false) goto L9;
            return false;
        L9:
            if (Modifier.isStatic(r3.getModifiers()) == false) goto L12;
            return false;
        L12:
            if (r3.getReturnType().equals(Void.TYPE) == true) goto L15;
            return false;
        L15:
            if (r3.getParameterTypes().length == 1) goto L18;
            return false;
        L18:
            if (r3.isAnnotationPresent(Exclude.class) == false) goto L20;
            return false;
        L20:
            return true;
        }

        public Object d(Map r3) {
            return e(r3, Collections.EMPTY_MAP);
        }

        public Object e(Map r7, Map r8) {
            Constructor r3 = this.f43521b;
            if (r3 == null) goto L55;
            Object r4 = r3.newInstance(null);     // Catch: InvocationTargetException -> L45 IllegalAccessException -> L48 InstantiationException -> L51
            Iterator r9 = r7.entrySet().iterator();
        L8:
            if (r9.hasNext() == false) goto L44;
            Map.Entry r5 = (Map.Entry) r9.next();
            String r6 = (String) r5.getKey();
            if (this.f43526g.containsKey(r6) == true) goto L11;
            if (this.f43527h.containsKey(r6) == true) goto L28;
            String r10 = "No setter/field for " + r6 + " found on class " + this.f43520a.getName();
            if (this.f43524e.containsKey(r6.toLowerCase(Locale.US)) == false) goto L38;
            r10 = r10 + " (fields/setters are case sensitive!)";
        L38:
            if (this.f43522c == true) goto L43;
            if (this.f43523d == false) goto L8;
            Log.w("ClassMapper", r10);
            goto L8
        L43:
            throw new DatabaseException(r10);
        L28:
            Field r11 = (Field) this.f43527h.get(r6);
            r11.set(r4, CustomClassMapper.a(r5.getValue(), i(r11.getGenericType(), r8)));     // Catch: IllegalAccessException -> L31
        L31:
            e = move-exception;
            throw new RuntimeException(e);
        L11:
            Method r12 = (Method) this.f43526g.get(r6);
            Type[] r13 = r12.getGenericParameterTypes();
            if (r13.length != 1) goto L25;
            r12.invoke(r4, new Object[]{CustomClassMapper.a(r5.getValue(), i(r13[0], r8))});     // Catch: InvocationTargetException -> L16 IllegalAccessException -> L18
        L18:
            e = move-exception;
            throw new RuntimeException(e);
        L16:
            e = move-exception;
            throw new RuntimeException(e);
        L25:
            throw new IllegalStateException("Setter does not have exactly one parameter");
        L44:
            return r4;
        L48:
            e = move-exception;
            throw new RuntimeException(e);
        L51:
            e = move-exception;
            throw new RuntimeException(e);
        L45:
            e = move-exception;
            throw new RuntimeException(e);
        L55:
            throw new DatabaseException("Class " + this.f43520a.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.");
        }

        public Map j(Object r6) {
            if (this.f43520a.isAssignableFrom(r6.getClass()) == false) goto L29;
            HashMap r3 = new HashMap();
            Iterator r4 = this.f43524e.values().iterator();
        L6:
            if (r4.hasNext() == false) goto L27;
            String r5 = (String) r4.next();
            if (this.f43525f.containsKey(r5) == true) goto L32;
            Field r7 = (Field) this.f43527h.get(r5);
            if (r7 == null) goto L26;
            Object r8 = r7.get(r6);     // Catch: IllegalAccessException -> L22
        L21:
            r3.put(r5, CustomClassMapper.b(r8));
        L22:
            e = move-exception;
            throw new RuntimeException(e);
        L26:
            throw new IllegalStateException("Bean property without field or getter:" + r5);
        L32:
            r8 = ((Method) this.f43525f.get(r5)).invoke(r6, null);     // Catch: InvocationTargetException -> L12 IllegalAccessException -> L15
        L15:
            e = move-exception;
            throw new RuntimeException(e);
        L12:
            e = move-exception;
            throw new RuntimeException(e);
        L27:
            return r3;
        L29:
            throw new IllegalArgumentException("Can't serialize object of class " + r6.getClass() + " with BeanMapper for class " + this.f43520a);
        }
    }

    static {
        f43519a = new ConcurrentHashMap();
    }

    static /* synthetic */ Object a(Object r3, Type r4) {
        return o(r3, r4);
    }

    static /* synthetic */ Object b(Object r3) {
        return r(r3);
    }

    private static Object c(Object r3, Class r4) {
        BeanMapper r5 = q(r4);
        if ((r3 instanceof Map) == false) goto L7;
        return r5.d(p(r3));
    L7:
        throw new DatabaseException("Can't convert object of type " + r3.getClass().getName() + " to type " + r4.getName());
    }

    private static Boolean d(Object r3) {
        if ((r3 instanceof Boolean) == false) goto L7;
        return (Boolean) r3;
    L7:
        throw new DatabaseException("Failed to convert value of type " + r3.getClass().getName() + " to boolean");
    }

    private static Double e(Object r6) {
        if ((r6 instanceof Integer) == false) goto L7;
        return Double.valueOf(((Integer) r6).doubleValue());
    L7:
        if ((r6 instanceof Long) == false) goto L14;
        Long r3 = (Long) r6;
        Double r4 = Double.valueOf(r3.doubleValue());
        if (r4.longValue() != r3.longValue()) goto L12;
        return r4;
    L12:
        throw new DatabaseException("Loss of precision while converting number to double: " + r6 + ". Did you mean to use a 64-bit long instead?");
    L14:
        if ((r6 instanceof Double) == false) goto L18;
        return (Double) r6;
    L18:
        throw new DatabaseException("Failed to convert a value of type " + r6.getClass().getName() + " to double");
    }

    private static Integer f(Object r4) {
        if ((r4 instanceof Integer) == false) goto L7;
        return (Integer) r4;
    L7:
        if ((r4 instanceof Long) == false) goto L9;
    L13:
        Number r5 = (Number) r4;
        double r3 = r5.doubleValue();
        if (r3 < (-2.147483648E9d)) goto L20;
        if (r3 > 2.147483647E9d) goto L20;
        return Integer.valueOf(r5.intValue());
    L20:
        throw new DatabaseException("Numeric value out of 32-bit integer range: " + r3 + ". Did you mean to use a long or double instead of an int?");
    L9:
        if ((r4 instanceof Double) == true) goto L13;
        throw new DatabaseException("Failed to convert a value of type " + r4.getClass().getName() + " to int");
    }

    private static Long g(Object r4) {
        if ((r4 instanceof Integer) == false) goto L7;
        return Long.valueOf(((Integer) r4).longValue());
    L7:
        if ((r4 instanceof Long) == false) goto L11;
        return (Long) r4;
    L11:
        if ((r4 instanceof Double) == false) goto L21;
        Double r5 = (Double) r4;
        if (r5.doubleValue() < (-9.223372036854776E18d)) goto L19;
        if (r5.doubleValue() > 9.223372036854776E18d) goto L19;
        return Long.valueOf(r5.longValue());
    L19:
        throw new DatabaseException("Numeric value out of 64-bit long range: " + r5 + ". Did you mean to use a double instead of a long?");
    L21:
        throw new DatabaseException("Failed to convert a value of type " + r4.getClass().getName() + " to long");
    }

    private static String h(Object r3) {
        if ((r3 instanceof String) == false) goto L7;
        return (String) r3;
    L7:
        throw new DatabaseException("Failed to convert value of type " + r3.getClass().getName() + " to String");
    }

    public static Object i(Object r3, Class r4) {
        return k(r3, r4);
    }

    public static Object j(Object r3) {
        return r(r3);
    }

    private static Object k(Object r3, Class r4) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r4.isPrimitive() == true) goto L36;
        if (Number.class.isAssignableFrom(r4) == true) goto L36;
        if (Boolean.class.isAssignableFrom(r4) == true) goto L36;
        if (Character.class.isAssignableFrom(r4) == true) goto L36;
        if (String.class.isAssignableFrom(r4) == false) goto L19;
        return h(r3);
    L19:
        if (r4.isArray() == true) goto L34;
        if (r4.getTypeParameters().length > 0) goto L32;
        if (r4.equals(Object.class) == false) goto L26;
        return r3;
    L26:
        if (r4.isEnum() == false) goto L30;
        return l(r3, r4);
    L30:
        return c(r3, r4);
    L32:
        throw new DatabaseException("Class " + r4.getName() + " has generic type parameters, please use GenericTypeIndicator instead");
    L34:
        throw new DatabaseException("Converting to Arrays is not supported, please use Listsinstead");
    L36:
        return n(r3, r4);
    }

    private static Object l(Object r3, Class r4) {
        if ((r3 instanceof String) == false) goto L10;
        String r5 = (String) r3;
        return Enum.valueOf(r4, r5);
    L8:
        throw new DatabaseException("Could not find enum value of " + r4.getName() + " for value \"" + r5 + "\"");
    L10:
        throw new DatabaseException("Expected a String while deserializing to enum " + r4 + " but got a " + r3.getClass());
    }

    private static Object m(Object r6, ParameterizedType r7) {
        Class r3 = (Class) r7.getRawType();
        int r4 = 0;
        if (List.class.isAssignableFrom(r3) == false) goto L14;
        Type r8 = r7.getActualTypeArguments()[0];
        if ((r6 instanceof List) == false) goto L12;
        List r9 = (List) r6;
        ArrayList r5 = new ArrayList(r9.size());
        Iterator r10 = r9.iterator();
    L8:
        if (r10.hasNext() == false) goto L10;
        r5.add(o(r10.next(), r8));
        goto L8
    L10:
        return r5;
    L12:
        throw new DatabaseException("Expected a List while deserializing, but got a " + r6.getClass());
    L14:
        if (Map.class.isAssignableFrom(r3) == false) goto L25;
        Type r11 = r7.getActualTypeArguments()[0];
        Type r12 = r7.getActualTypeArguments()[1];
        if (r11.equals(String.class) == false) goto L23;
        Map r13 = p(r6);
        HashMap r14 = new HashMap();
        Iterator r15 = r13.entrySet().iterator();
    L19:
        if (r15.hasNext() == false) goto L21;
        Map.Entry r16 = (Map.Entry) r15.next();
        r14.put((String) r16.getKey(), o(r16.getValue(), r12));
        goto L19
    L21:
        return r14;
    L23:
        throw new DatabaseException("Only Maps with string keys are supported, but found Map with key type " + r11);
    L25:
        if (Collection.class.isAssignableFrom(r3) == true) goto L36;
        Map r17 = p(r6);
        BeanMapper r18 = q(r3);
        HashMap r19 = new HashMap();
        TypeVariable[] r20 = BeanMapper.a(r18).getTypeParameters();
        Type[] r21 = r7.getActualTypeArguments();
        if (r21.length != r20.length) goto L34;
    L29:
        if (r4 >= r20.length) goto L32;
        r19.put(r20[r4], r21[r4]);
        r4 = r4 + 1;
        goto L29
    L32:
        return r18.e(r17, r19);
    L34:
        throw new IllegalStateException("Mismatched lengths for type variables and actual types");
    L36:
        throw new DatabaseException("Collections are not supported, please use Lists instead");
    }

    private static Object n(Object r3, Class r4) {
        if (Integer.class.isAssignableFrom(r4) == true) goto L38;
        if (Integer.TYPE.isAssignableFrom(r4) == true) goto L38;
        if (Boolean.class.isAssignableFrom(r4) == true) goto L36;
        if (Boolean.TYPE.isAssignableFrom(r4) == true) goto L36;
        if (Double.class.isAssignableFrom(r4) == true) goto L34;
        if (Double.TYPE.isAssignableFrom(r4) == true) goto L34;
        if (Long.class.isAssignableFrom(r4) == true) goto L32;
        if (Long.TYPE.isAssignableFrom(r4) == true) goto L32;
        if (Float.class.isAssignableFrom(r4) == true) goto L30;
        if (Float.TYPE.isAssignableFrom(r4) == true) goto L30;
        throw new DatabaseException(String.format("Deserializing values to %s is not supported", new Object[]{r4.getSimpleName()}));
    L30:
        return Float.valueOf(e(r3).floatValue());
    L32:
        return g(r3);
    L34:
        return e(r3);
    L36:
        return d(r3);
    L38:
        return f(r3);
    }

    private static Object o(Object r6, Type r7) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r7 instanceof ParameterizedType) == false) goto L10;
        return m(r6, (ParameterizedType) r7);
    L10:
        if ((r7 instanceof Class) == true) goto L12;
        boolean r3 = true;
        if ((r7 instanceof WildcardType) == false) goto L26;
        WildcardType r4 = (WildcardType) r7;
        if (r4.getLowerBounds().length > 0) goto L24;
        Type[] r5 = r4.getUpperBounds();
        if (r5.length > 0) goto L21;
        r3 = false;
    L21:
        Utilities.g(r3, "Wildcard type " + r7 + " is not upper bounded.");
        return o(r6, r5[0]);
    L24:
        throw new DatabaseException("Generic lower-bounded wildcard types are not supported");
    L26:
        if ((r7 instanceof TypeVariable) == false) goto L34;
        Type[] r8 = ((TypeVariable) r7).getBounds();
        if (r8.length > 0) goto L31;
        r3 = false;
    L31:
        Utilities.g(r3, "Wildcard type " + r7 + " is not upper bounded.");
        return o(r6, r8[0]);
    L34:
        if ((r7 instanceof GenericArrayType) == false) goto L38;
        throw new DatabaseException("Generic Arrays are not supported, please use Lists instead");
    L38:
        throw new IllegalStateException("Unknown type encountered: " + r7);
    L12:
        return k(r6, (Class) r7);
    }

    private static Map p(Object r3) {
        if ((r3 instanceof Map) == false) goto L7;
        return (Map) r3;
    L7:
        throw new DatabaseException("Expected a Map while deserializing, but got a " + r3.getClass());
    }

    private static BeanMapper q(Class r3) {
        ConcurrentMap r4 = f43519a;
        BeanMapper r5 = (BeanMapper) r4.get(r3);
        if (r5 != null) goto L6;
        BeanMapper r6 = new BeanMapper(r3);
        r4.put(r3, r6);
        return r6;
    L6:
        return r5;
    }

    private static Object r(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Number) == false) goto L31;
        if ((r4 instanceof Float) == false) goto L10;
    L20:
        Number r5 = (Number) r4;
        double r3 = r5.doubleValue();
        if (r3 > 9.223372036854776E18d) goto L29;
        if (r3 < (-9.223372036854776E18d)) goto L29;
        if (Math.floor(r3) != r3) goto L29;
        return Long.valueOf(r5.longValue());
    L29:
        return Double.valueOf(r3);
    L10:
        if ((r4 instanceof Double) == true) goto L20;
        if ((r4 instanceof Long) == false) goto L15;
        return r4;
    L15:
        if ((r4 instanceof Integer) == false) goto L18;
        return r4;
    L18:
        throw new DatabaseException(String.format("Numbers of type %s are not supported, please use an int, long, float or double", new Object[]{r4.getClass().getSimpleName()}));
    L31:
        if ((r4 instanceof String) == false) goto L34;
        return r4;
    L34:
        if ((r4 instanceof Boolean) == false) goto L37;
        return r4;
    L37:
        if ((r4 instanceof Character) == true) goto L71;
        if ((r4 instanceof Map) == false) goto L50;
        HashMap r6 = new HashMap();
        Iterator r7 = ((Map) r4).entrySet().iterator();
    L42:
        if (r7.hasNext() == false) goto L48;
        Map.Entry r8 = (Map.Entry) r7.next();
        Object r9 = r8.getKey();
        if ((r9 instanceof String) == false) goto L47;
        r6.put((String) r9, r(r8.getValue()));
        goto L42
    L47:
        throw new DatabaseException("Maps with non-string keys are not supported");
    L48:
        return r6;
    L50:
        if ((r4 instanceof Collection) == false) goto L61;
        if ((r4 instanceof List) == false) goto L59;
        List r10 = (List) r4;
        ArrayList r11 = new ArrayList(r10.size());
        Iterator r12 = r10.iterator();
    L55:
        if (r12.hasNext() == false) goto L57;
        r11.add(r(r12.next()));
        goto L55
    L57:
        return r11;
    L59:
        throw new DatabaseException("Serializing Collections is not supported, please use Lists instead");
    L61:
        if (r4.getClass().isArray() == true) goto L69;
        if ((r4 instanceof Enum) == false) goto L67;
        return ((Enum) r4).name();
    L67:
        return q(r4.getClass()).j(r4);
    L69:
        throw new DatabaseException("Serializing Arrays is not supported, please use Lists instead");
    L71:
        throw new DatabaseException("Characters are not supported, please use Strings");
    }
}
