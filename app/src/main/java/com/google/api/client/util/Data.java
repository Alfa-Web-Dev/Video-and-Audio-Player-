package com.google.api.client.util;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class Data {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Boolean f35534a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f35535b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Character f35536c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Byte f35537d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Short f35538e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f35539f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Float f35540g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Long f35541h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Double f35542i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigInteger f35543j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BigDecimal f35544k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final DateTime f35545l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ConcurrentHashMap f35546m = null;

    static {
        Boolean r3 = new Boolean(true);
        f35534a = r3;
        String r4 = new String();
        f35535b = r4;
        Character r5 = new Character(0);
        f35536c = r5;
        Byte r6 = new Byte((byte) 0);
        f35537d = r6;
        Short r7 = new Short(0);
        f35538e = r7;
        Integer r8 = new Integer(0);
        f35539f = r8;
        Float r9 = new Float(0.0f);
        f35540g = r9;
        Long r10 = new Long(0);
        f35541h = r10;
        Double r11 = new Double(0.0d);
        f35542i = r11;
        BigInteger r12 = new BigInteger("0");
        f35543j = r12;
        BigDecimal r13 = new BigDecimal("0");
        f35544k = r13;
        DateTime r14 = new DateTime(0);
        f35545l = r14;
        ConcurrentHashMap r15 = new ConcurrentHashMap();
        f35546m = r15;
        r15.put(Boolean.class, r3);
        r15.put(String.class, r4);
        r15.put(Character.class, r5);
        r15.put(Byte.class, r6);
        r15.put(Short.class, r7);
        r15.put(Integer.class, r8);
        r15.put(Float.class, r9);
        r15.put(Long.class, r10);
        r15.put(Double.class, r11);
        r15.put(BigInteger.class, r12);
        r15.put(BigDecimal.class, r13);
        r15.put(DateTime.class, r14);
    }

    public static Object a(Object r3) {
        if (r3 != null) goto L4;
    L23:
        return r3;
    L4:
        if (d(r3.getClass()) == true) goto L23;
        if ((r3 instanceof GenericData) == true) goto L9;
        Class<?> r4 = r3.getClass();
        if (r4.isArray() == false) goto L14;
        Object r5 = Array.newInstance(r4.getComponentType(), Array.getLength(r3));
    L21:
        b(r3, r5);
        return r5;
    L14:
        if ((r3 instanceof ArrayMap) == false) goto L17;
        r5 = ((ArrayMap) r3).b();
        goto L21
    L17:
        if ("java.util.Arrays$ArrayList".equals(r4.getName()) == false) goto L20;
        Object[] r6 = ((List) r3).toArray();
        b(r6, r6);
        return Arrays.asList(r6);
    L20:
        r5 = Types.m(r4);
        goto L21
    L9:
        return ((GenericData) r3).clone();
    }

    public static void b(Object r5, Object r6) {
        Class<?> r3 = r5.getClass();
        int r4 = 0;
        boolean r7 = true;
        if (r3 != r6.getClass()) goto L5;
        boolean r8 = true;
    L6:
        Preconditions.a(r8);
        if (r3.isArray() == false) goto L17;
        if (Array.getLength(r5) == Array.getLength(r6)) goto L12;
        r7 = false;
    L12:
        Preconditions.a(r7);
        Iterator r9 = Types.l(r5).iterator();
    L14:
        if (r9.hasNext() == false) goto L53;
        Array.set(r6, r4, a(r9.next()));
        r4 = r4 + 1;
        goto L14
    L53:
        return;
    L17:
        if (Collection.class.isAssignableFrom(r3) == false) goto L25;
        Collection r10 = (Collection) r5;
        if (ArrayList.class.isAssignableFrom(r3) == false) goto L21;
        ((ArrayList) r6).ensureCapacity(r10.size());
    L21:
        Collection r11 = (Collection) r6;
        Iterator r12 = r10.iterator();
    L23:
        if (r12.hasNext() == false) goto L68;
        r11.add(a(r12.next()));
        goto L23
    L68:
        return;
    L25:
        boolean r13 = GenericData.class.isAssignableFrom(r3);
        if (r13 == false) goto L28;
    L39:
        if (r13 == false) goto L41;
        ClassInfo r14 = ((GenericData) r5).classInfo;
    L42:
        Iterator r15 = r14.f35532d.iterator();
    L44:
        if (r15.hasNext() == false) goto L71;
        FieldInfo r16 = r14.b((String) r15.next());
        if (r16.h() == true) goto L44;
        if (r13 == false) goto L50;
        if (r16.i() == true) goto L44;
    L50:
        Object r17 = r16.g(r5);
        if (r17 == null) goto L44;
        r16.m(r6, a(r17));
        goto L44
    L71:
        return;
    L41:
        r14 = ClassInfo.f(r3);
        goto L42
    L28:
        if (Map.class.isAssignableFrom(r3) == false) goto L39;
        if (ArrayMap.class.isAssignableFrom(r3) == false) goto L35;
        ArrayMap r18 = (ArrayMap) r6;
        ArrayMap r19 = (ArrayMap) r5;
        int r20 = r19.size();
    L33:
        if (r4 >= r20) goto L69;
        r18.m(r4, a(r19.i(r4)));
        r4 = r4 + 1;
        goto L33
    L69:
        return;
    L35:
        Map r21 = (Map) r6;
        Iterator r22 = ((Map) r5).entrySet().iterator();
    L37:
        if (r22.hasNext() == false) goto L70;
        Map.Entry r23 = (Map.Entry) r22.next();
        r21.put(r23.getKey(), a(r23.getValue()));
        goto L37
    L70:
        return;
    L5:
        r8 = false;
        goto L6
    }

    public static boolean c(Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3 != f35546m.get(r3.getClass())) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean d(Type r3) {
        if ((r3 instanceof WildcardType) == false) goto L6;
        r3 = Types.c((WildcardType) r3);
    L6:
        if ((r3 instanceof Class) == true) goto L8;
        return false;
    L8:
        Class r4 = (Class) r3;
        if (r4.isPrimitive() == false) goto L11;
        return true;
    L11:
        if (r4 != Character.class) goto L13;
        return true;
    L13:
        if (r4 != String.class) goto L15;
        return true;
    L15:
        if (r4 != Integer.class) goto L17;
        return true;
    L17:
        if (r4 != Long.class) goto L19;
        return true;
    L19:
        if (r4 != Short.class) goto L21;
        return true;
    L21:
        if (r4 != Byte.class) goto L23;
        return true;
    L23:
        if (r4 != Float.class) goto L25;
        return true;
    L25:
        if (r4 != Double.class) goto L27;
        return true;
    L27:
        if (r4 != BigInteger.class) goto L29;
        return true;
    L29:
        if (r4 != BigDecimal.class) goto L31;
        return true;
    L31:
        if (r4 != DateTime.class) goto L33;
        return true;
    L33:
        if (r4 == Boolean.class) goto L49;
        return false;
    L49:
        return true;
    }

    public static boolean e(Object r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (d(r3.getClass()) == true) goto L10;
        return false;
    L10:
        return true;
    }

    public static Map f(Object r3) {
        if (r3 == null) goto L13;
        if (c(r3) == true) goto L13;
        if ((r3 instanceof Map) == false) goto L11;
        return (Map) r3;
    L11:
        return new DataMap(r3, false);
    L13:
        return Collections.EMPTY_MAP;
    }

    public static Collection g(Type r3) {
        if ((r3 instanceof WildcardType) == false) goto L6;
        r3 = Types.c((WildcardType) r3);
    L6:
        if ((r3 instanceof ParameterizedType) == false) goto L9;
        r3 = ((ParameterizedType) r3).getRawType();
    L9:
        if ((r3 instanceof Class) == false) goto L11;
        Class r4 = (Class) r3;
    L12:
        if (r3 == null) goto L35;
        if ((r3 instanceof GenericArrayType) == true) goto L35;
        if (r4 != null) goto L17;
    L21:
        if (r4 != null) goto L23;
        String r5 = String.valueOf(r3);
        StringBuilder r6 = new StringBuilder(r5.length() + 39);
        r6.append("unable to create new instance of type: ");
        r6.append(r5);
        throw new IllegalArgumentException(r6.toString());
    L23:
        if (r4.isAssignableFrom(HashSet.class) == false) goto L27;
        return new HashSet();
    L27:
        if (r4.isAssignableFrom(TreeSet.class) == false) goto L31;
        return new TreeSet();
    L31:
        return (Collection) Types.m(r4);
    L17:
        if (r4.isArray() == true) goto L35;
        if (r4.isAssignableFrom(ArrayList.class) == false) goto L21;
    L35:
        return new ArrayList();
    L11:
        r4 = null;
        goto L12
    }

    public static Map h(Class r3) {
        if (r3 == null) goto L13;
        if (r3.isAssignableFrom(ArrayMap.class) == true) goto L13;
        if (r3.isAssignableFrom(TreeMap.class) == false) goto L11;
        return new TreeMap();
    L11:
        return (Map) Types.m(r3);
    L13:
        return ArrayMap.c();
    }

    public static Object i(Class r4) {
        ConcurrentHashMap r3 = f35546m;
        Object r5 = r3.get(r4);
        if (r5 != null) goto L24;
        monitor-enter(r3);
        Object r6 = r3.get(r4);     // Catch: Throwable -> L13
        if (r6 == null) goto L8;
    L20:
        monitor-exit(r3);     // Catch: Throwable -> L13
        return r6;
    L8:
        if (r4.isArray() == false) goto L16;
        int r7 = 0;
        Class r8 = r4;
    L10:
        r8 = r8.getComponentType();     // Catch: Throwable -> L13
        r7 = r7 + 1;     // Catch: Throwable -> L13
        if (r8.isArray() == true) goto L10;
        r6 = Array.newInstance(r8, new int[r7]);     // Catch: Throwable -> L13
    L19:
        f35546m.put(r4, r6);     // Catch: Throwable -> L13
        goto L20
    L16:
        if (r4.isEnum() == false) goto L18;
        FieldInfo r9 = ClassInfo.f(r4).b(null);     // Catch: Throwable -> L13
        Preconditions.f(r9, "enum missing constant with @NullValue annotation: %s", new Object[]{r4});     // Catch: Throwable -> L13
        r6 = r9.a();     // Catch: Throwable -> L13
        goto L19
    L18:
        r6 = Types.m(r4);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L24:
        return r5;
    }

    public static Object j(Type r3, String r4) {
        if ((r3 instanceof Class) == false) goto L5;
        Class r5 = (Class) r3;
    L6:
        if (r3 == null) goto L9;
        if (r5 != null) goto L9;
    L72:
        String r6 = String.valueOf(r3);
        StringBuilder r7 = new StringBuilder(r6.length() + 35);
        r7.append("expected primitive class, but got: ");
        r7.append(r6);
        throw new IllegalArgumentException(r7.toString());
    L9:
        if (r5 != Void.class) goto L11;
        return null;
    L11:
        if (r4 == null) goto L94;
        if (r5 == null) goto L94;
        if (r5.isAssignableFrom(String.class) == true) goto L94;
        if (r5 == Character.class) goto L89;
        if (r5 == Character.TYPE) goto L89;
        if (r5 == Boolean.class) goto L87;
        if (r5 == Boolean.TYPE) goto L87;
        if (r5 == Byte.class) goto L85;
        if (r5 == Byte.TYPE) goto L85;
        if (r5 == Short.class) goto L83;
        if (r5 == Short.TYPE) goto L83;
        if (r5 == Integer.class) goto L81;
        if (r5 == Integer.TYPE) goto L81;
        if (r5 == Long.class) goto L79;
        if (r5 == Long.TYPE) goto L79;
        if (r5 == Float.class) goto L77;
        if (r5 == Float.TYPE) goto L77;
        if (r5 == Double.class) goto L75;
        if (r5 == Double.TYPE) goto L75;
        if (r5 != DateTime.class) goto L61;
        return DateTime.b(r4);
    L61:
        if (r5 != BigInteger.class) goto L65;
        return new BigInteger(r4);
    L65:
        if (r5 != BigDecimal.class) goto L69;
        return new BigDecimal(r4);
    L69:
        if (r5.isEnum() == false) goto L72;
        return ClassInfo.f(r5).b(r4).a();
    L75:
        return Double.valueOf(r4);
    L77:
        return Float.valueOf(r4);
    L79:
        return Long.valueOf(r4);
    L81:
        return Integer.valueOf(r4);
    L83:
        return Short.valueOf(r4);
    L85:
        return Byte.valueOf(r4);
    L87:
        return Boolean.valueOf(r4);
    L89:
        if (r4.length() == 1) goto L91;
        String r8 = String.valueOf(r5);
        StringBuilder r9 = new StringBuilder(r8.length() + 37);
        r9.append("expected type Character/char but got ");
        r9.append(r8);
        throw new IllegalArgumentException(r9.toString());
    L91:
        return Character.valueOf(r4.charAt(0));
    L94:
        return r4;
    L5:
        r5 = null;
        goto L6
    }

    public static Type k(List r3, Type r4) {
        if ((r4 instanceof WildcardType) == false) goto L6;
        r4 = Types.c((WildcardType) r4);
    L6:
        if ((r4 instanceof TypeVariable) == false) goto L13;
        Type r5 = Types.n(r3, (TypeVariable) r4);
        if (r5 == null) goto L11;
        r4 = r5;
    L11:
        if ((r4 instanceof TypeVariable) == false) goto L6;
        r4 = ((TypeVariable) r4).getBounds()[0];
        goto L6
    L13:
        return r4;
    }
}
