package com.inmobi.media;

import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3084ma {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f48726a = 0;

    public static JSONObject a(Object r10, Class r11) {
        r11.getSimpleName();     // Catch: Exception -> L8
        Class r3 = r11.getSuperclass();     // Catch: Exception -> L8
        if (r3 != null) goto L6;
    L10:
        JSONObject r4 = null;
    L11:
        if (r4 != null) goto L13;
        r4 = new JSONObject();     // Catch: Exception -> L8
    L13:
        Iterator r5 = ArrayIteratorKt.a(r11.getDeclaredFields());     // Catch: Exception -> L8
    L14:
        if (r5.hasNext() == false) goto L150;
        Field r6 = (Field) r5.next();     // Catch: Exception -> L8
        r6.setAccessible(true);     // Catch: Exception -> L8
        if (r6.get(r10) == null) goto L18;
        Class<?> r7 = r6.getType();     // Catch: Exception -> L8
        if (Modifier.isStatic(r6.getModifiers()) == true) goto L14;
        if (r6.isAnnotationPresent(A8.class) == true) goto L14;
        Intrinsics.e(r7);     // Catch: Exception -> L8
        if (Modifier.isStatic(r11.getModifiers()) == true) goto L30;
        if (Intrinsics.c(r11.getEnclosingClass(), r7) == true) goto L14;
    L30:
        String r8 = r6.getName();     // Catch: Exception -> L8
        Class r9 = Integer.TYPE;     // Catch: Exception -> L8
        if (Intrinsics.c(r9, r7) == true) goto L148;
        if (Intrinsics.c(r9, r7) == true) goto L148;
        if (Intrinsics.c(Integer.class, r7) == true) goto L148;
        Class r12 = Boolean.TYPE;     // Catch: Exception -> L8
        if (Intrinsics.c(r12, r7) == true) goto L147;
        if (Intrinsics.c(r12, r7) == true) goto L147;
        if (Intrinsics.c(Boolean.class, r7) == true) goto L147;
        Class r13 = Double.TYPE;     // Catch: Exception -> L8
        if (Intrinsics.c(r13, r7) == true) goto L146;
        if (Intrinsics.c(r13, r7) == true) goto L146;
        if (Intrinsics.c(Double.class, r7) == true) goto L146;
        Class r14 = Float.TYPE;     // Catch: Exception -> L8
        if (Intrinsics.c(r14, r7) == true) goto L145;
        if (Intrinsics.c(r14, r7) == true) goto L145;
        if (Intrinsics.c(Float.class, r7) == true) goto L145;
        Class r15 = Long.TYPE;     // Catch: Exception -> L8
        if (Intrinsics.c(r15, r7) == true) goto L144;
        if (Intrinsics.c(r15, r7) == true) goto L144;
        if (Intrinsics.c(Long.class, r7) == true) goto L144;
        Class r16 = Byte.TYPE;     // Catch: Exception -> L8
        if (Intrinsics.c(r16, r7) == true) goto L143;
        if (Intrinsics.c(r16, r7) == true) goto L143;
        if (Intrinsics.c(Byte.class, r7) == true) goto L143;
        if (Intrinsics.c(String.class, r7) == true) goto L142;
        if (Intrinsics.c(JSONObject.class, r7) == true) goto L142;
        if (Intrinsics.c(JSONArray.class, r7) == true) goto L142;
        Class r17 = Short.TYPE;     // Catch: Exception -> L8
        if (Intrinsics.c(r17, r7) == true) goto L141;
        if (Intrinsics.c(r17, r7) == true) goto L141;
        if (Intrinsics.c(Short.class, r7) == true) goto L141;
        if (Map.class.isAssignableFrom(r7) == true) goto L88;
        if (List.class.isAssignableFrom(r7) == true) goto L103;
        if (r7.isArray() == true) goto L121;
        Object r18 = r6.get(r10);     // Catch: Exception -> L8
        if (r18 != null) goto L139;
        Unit r19 = Unit.f86163a;     // Catch: Exception -> L8
        goto L14
    L139:
        r4.put(r8, a(r18, r18.getClass()));     // Catch: Exception -> L8
        goto L14
    L121:
        JSONArray r20 = new JSONArray();     // Catch: Exception -> L8
        Object r21 = r6.get(r10);     // Catch: Exception -> L8
        if (r21 == null) goto L136;
        int r22 = Array.getLength(r21);     // Catch: Exception -> L8
        int r23 = 0;
    L124:
        if (r23 >= r22) goto L136;
        Object r24 = Array.get(r21, r23);     // Catch: Exception -> L8
        if (r24 != null) goto L129;
    L135:
        r23 = r23 + 1;     // Catch: Exception -> L8
        goto L124
    L129:
        if (a(r24.getClass()) == false) goto L131;
        Object r25 = r24;
    L132:
        if (r25 != null) goto L134;
        r24.getClass().toString();     // Catch: Exception -> L8
        goto L135
    L134:
        r20.put(r25);     // Catch: Exception -> L8
        goto L135
    L131:
        r25 = a(r24, r24.getClass());     // Catch: Exception -> L8
    L136:
        r4.put(r8, r20);     // Catch: Exception -> L8
        goto L14
    L103:
        JSONArray r26 = new JSONArray();     // Catch: Exception -> L8
        Object r27 = r6.get(r10);     // Catch: Exception -> L8
        if (r27 == null) goto L118;
        Iterator r28 = ((List) r27).iterator();     // Catch: Exception -> L8
    L107:
        if (r28.hasNext() == false) goto L118;
        Object r29 = r28.next();     // Catch: Exception -> L8
        if (r29 == null) goto L107;
        if (a(r29.getClass()) == false) goto L114;
        Object r30 = r29;
    L115:
        if (r30 == null) goto L116;
        r26.put(r30);     // Catch: Exception -> L8
        goto L107
    L116:
        r29.getClass().toString();     // Catch: Exception -> L8
        goto L107
    L114:
        r30 = a(r29, r29.getClass());     // Catch: Exception -> L8
    L118:
        r4.put(r8, r26);     // Catch: Exception -> L8
        goto L14
    L88:
        JSONObject r31 = new JSONObject();     // Catch: Exception -> L8
        Object r32 = r6.get(r10);     // Catch: Exception -> L8
        if (r32 == null) goto L100;
        Map r33 = (Map) r32;     // Catch: Exception -> L8
        Iterator r34 = r33.keySet().iterator();     // Catch: Exception -> L8
    L92:
        if (r34.hasNext() == false) goto L100;
        Object r35 = r34.next();     // Catch: Exception -> L8
        Object r36 = r33.get(r35);     // Catch: Exception -> L8
        if (r36 == null) goto L92;
        if (a(r36.getClass()) == true) goto L99;
        r36 = a(r36, r36.getClass());     // Catch: Exception -> L8
    L99:
        r31.put(String.valueOf(r35), r36);     // Catch: Exception -> L8
    L100:
        r4.put(r8, r31);     // Catch: Exception -> L8
    L141:
        Object r37 = r6.get(r10);     // Catch: Exception -> L8
        Intrinsics.f(r37, "null cannot be cast to non-null type kotlin.Short");     // Catch: Exception -> L8
        r4.put(r8, (Short) r37);     // Catch: Exception -> L8
    L142:
        r4.put(r8, r6.get(r10));     // Catch: Exception -> L8
    L143:
        Object r38 = r6.get(r10);     // Catch: Exception -> L8
        Intrinsics.f(r38, "null cannot be cast to non-null type kotlin.Byte");     // Catch: Exception -> L8
        r4.put(r8, (Byte) r38);     // Catch: Exception -> L8
    L144:
        Object r39 = r6.get(r10);     // Catch: Exception -> L8
        Intrinsics.f(r39, "null cannot be cast to non-null type kotlin.Long");     // Catch: Exception -> L8
        r4.put(r8, ((Long) r39).longValue());     // Catch: Exception -> L8
    L145:
        Object r40 = r6.get(r10);     // Catch: Exception -> L8
        Intrinsics.f(r40, "null cannot be cast to non-null type kotlin.Float");     // Catch: Exception -> L8
        r4.put(r8, (Float) r40);     // Catch: Exception -> L8
    L146:
        Object r41 = r6.get(r10);     // Catch: Exception -> L8
        Intrinsics.f(r41, "null cannot be cast to non-null type kotlin.Double");     // Catch: Exception -> L8
        r4.put(r8, ((Double) r41).doubleValue());     // Catch: Exception -> L8
    L147:
        Object r42 = r6.get(r10);     // Catch: Exception -> L8
        Intrinsics.f(r42, "null cannot be cast to non-null type kotlin.Boolean");     // Catch: Exception -> L8
        r4.put(r8, ((Boolean) r42).booleanValue());     // Catch: Exception -> L8
    L148:
        Object r43 = r6.get(r10);     // Catch: Exception -> L8
        Intrinsics.f(r43, "null cannot be cast to non-null type kotlin.Int");     // Catch: Exception -> L8
        r4.put(r8, ((Integer) r43).intValue());     // Catch: Exception -> L8
        goto L14
    L18:
        r6.getName();     // Catch: Exception -> L8
        goto L14
    L150:
        return r4;
    L6:
        if (Intrinsics.c(Object.class, r3) == true) goto L10;
        Class r44 = r11.getSuperclass();     // Catch: Exception -> L8
        r44.getSimpleName();     // Catch: Exception -> L8
        Intrinsics.e(r44);     // Catch: Exception -> L8
        r4 = a(r10, r44);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.getMessage();
        return null;
    }

    public static void b(Field r3, Object r4, JSONObject r5) {
        double r6 = r5.getDouble(r3.getName());
    L7:
        e = move-exception;
        r3.getName();
        e.getMessage();
        return;
    L4:
        if (r3.getType() != Double.TYPE) goto L9;
        r3.getName();     // Catch: Exception -> L7
        r3.setDouble(r4, r6);     // Catch: Exception -> L7
        return;
    L9:
        r3.getName();     // Catch: Exception -> L7
        r3.set(r4, Double.valueOf(r6));     // Catch: Exception -> L7
    }

    public static void c(Field r3, Object r4, JSONObject r5) {
        float r6 = (float) r5.getDouble(r3.getName());
    L7:
        e = move-exception;
        r3.getName();
        e.getMessage();
        return;
    L4:
        if (r3.getType() != Float.TYPE) goto L9;
        r3.getName();     // Catch: Exception -> L7
        r3.setFloat(r4, r6);     // Catch: Exception -> L7
        return;
    L9:
        r3.getName();     // Catch: Exception -> L7
        r3.set(r4, Float.valueOf(r6));     // Catch: Exception -> L7
    }

    public static void d(Field r3, Object r4, JSONObject r5) {
        int r6 = r5.getInt(r3.getName());
    L7:
        e = move-exception;
        r3.getName();
        e.getMessage();
        return;
    L4:
        if (r3.getType() != Integer.TYPE) goto L9;
        r3.getName();     // Catch: Exception -> L7
        r3.setInt(r4, r6);     // Catch: Exception -> L7
        return;
    L9:
        r3.getName();     // Catch: Exception -> L7
        r3.set(r4, Integer.valueOf(r6));     // Catch: Exception -> L7
    }

    public static void e(Field r3, Object r4, JSONObject r5) {
        long r6 = r5.getLong(r3.getName());
    L7:
        e = move-exception;
        r3.getName();
        e.getMessage();
        return;
    L4:
        if (r3.getType() != Long.TYPE) goto L9;
        r3.getName();     // Catch: Exception -> L7
        r3.setLong(r4, r6);     // Catch: Exception -> L7
        return;
    L9:
        r3.getName();     // Catch: Exception -> L7
        r3.set(r4, Long.valueOf(r6));     // Catch: Exception -> L7
    }

    public static void f(Field r3, Object r4, JSONObject r5) {
        short r6 = (short) r5.getInt(r3.getName());
    L7:
        e = move-exception;
        r3.getName();
        e.getMessage();
        return;
    L4:
        if (r3.getType() != Short.TYPE) goto L9;
        r3.getName();     // Catch: Exception -> L7
        r3.setShort(r4, r6);     // Catch: Exception -> L7
        return;
    L9:
        r3.getName();     // Catch: Exception -> L7
        r3.set(r4, Short.valueOf(r6));     // Catch: Exception -> L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v31 */
    public static Object a(JSONObject r22, Class r23, Object r24, Object r25) {
        r23.getSimpleName();
        r23.toString();
        Objects.toString(r24);
        Class r3 = Boolean.TYPE;
        Class r4 = Float.TYPE;
        Class r5 = Double.TYPE;
        Class r6 = Long.TYPE;
        Class r7 = Integer.TYPE;
        int r8 = 0;
        Object r9 = null;
        boolean r10 = true;
        if (r25 == null) goto L220;
        Object r11 = r25;
    L47:
        if (r23.getSuperclass() == null) goto L49;
        Class r12 = r23.getSuperclass();
        r12.getSimpleName();
        Intrinsics.e(r12);
        r11 = a(r22, r12, r24, r11);
    L49:
        Iterator r13 = ArrayIteratorKt.a(r23.getDeclaredFields());
    L51:
        if (r13.hasNext() == false) goto L219;
        Field r14 = (Field) r13.next();
        r14.setAccessible(r10);
        String r15 = r14.getName();
        if (Intrinsics.c(r15, "shadow$_klass_") == true) goto L51;
        if (Modifier.isStatic(r14.getModifiers()) == true) goto L51;
        if (r14.isAnnotationPresent(A8.class) == true) goto L51;
        if (r22.has(r15) == false) goto L65;
        if (r22.isNull(r15) == true) goto L65;
        Class<?> r16 = r14.getType();
        if (Intrinsics.c(r7, r16) == true) goto L72;
        if (Intrinsics.c(r7, r16) == true) goto L72;
        if (Intrinsics.c(Integer.class, r16) == true) goto L72;
        if (Intrinsics.c(r3, r16) == true) goto L79;
        if (Intrinsics.c(r3, r16) == true) goto L79;
        if (Intrinsics.c(Boolean.class, r16) == true) goto L79;
        if (Intrinsics.c(r5, r16) == true) goto L86;
        if (Intrinsics.c(r5, r16) == true) goto L86;
        if (Intrinsics.c(Double.class, r16) == true) goto L86;
        if (Intrinsics.c(r4, r16) == true) goto L93;
        if (Intrinsics.c(r4, r16) == true) goto L93;
        if (Intrinsics.c(Float.class, r16) == true) goto L93;
        if (Intrinsics.c(r6, r16) == true) goto L100;
        if (Intrinsics.c(r6, r16) == true) goto L100;
        if (Intrinsics.c(Long.class, r16) == true) goto L100;
        Class r17 = Byte.TYPE;
        if (Intrinsics.c(r17, r16) == true) goto L107;
        if (Intrinsics.c(r17, r16) == true) goto L107;
        if (Intrinsics.c(Byte.class, r16) == true) goto L107;
        if (Intrinsics.c(String.class, r16) == true) goto L110;
        Class r18 = Short.TYPE;
        if (Intrinsics.c(r18, r16) == true) goto L206;
        if (Intrinsics.c(r18, r16) == true) goto L206;
        r8 = r8;
        if (Intrinsics.c(Short.class, r16) == true) goto L118;
        if (Intrinsics.c(JSONObject.class, r16) == true) goto L121;
        if (Intrinsics.c(JSONArray.class, r16) == false) goto L129;
        r14.set(r11, r22.getJSONArray(r15));
    L125:
        r8 = r8;
        goto L51
    L129:
        ?? r19 = r10;
        r3 = r3;
        if (Map.class.isAssignableFrom(r16) == true) goto L131;
        r4 = r4;
        r5 = r5;
        Iterator r26 = r13;
        if (List.class.isAssignableFrom(r16) == false) goto L189;
        JSONArray r20 = r22.getJSONArray(r15);
        Intrinsics.e(r14);
        if (Intrinsics.c(r14.getType(), LinkedList.class) == false) goto L171;
    L174:
        List r21 = new LinkedList();
    L175:
        int r27 = r20.length();
        int r110 = r8;
    L176:
        if (r110 >= r27) goto L187;
        Intrinsics.e(r20);
        Type r111 = r14.getGenericType();
        Intrinsics.f(r111, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type r112 = ((ParameterizedType) r111).getActualTypeArguments()[r8];
        Intrinsics.f(r112, "null cannot be cast to non-null type java.lang.Class<*>");
        Object r113 = a(r20, r110, (Class) r112);
        if (r113 != null) goto L180;
    L182:
        JSONObject r114 = r20.getJSONObject(r110);
        Intrinsics.g(r114, "getJSONObject(...)");
        Type r115 = r14.getGenericType();
        Intrinsics.f(r115, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type r116 = ((ParameterizedType) r115).getActualTypeArguments()[r8];
        Intrinsics.f(r116, "null cannot be cast to non-null type java.lang.Class<*>");
        r113 = a(r114, (Class) r116, null, null);
    L183:
        if (r113 == null) goto L186;
        r21.add(r113);
    L186:
        r110 = r110 + 1;
        goto L176
    L180:
        if (a(r113.getClass()) != true) goto L182;
    L187:
        r14.set(r11, r21);
        r13 = r26;
        r4 = r4;
        r5 = r5;
    L165:
        r9 = null;
        r10 = true;
        goto L51
    L171:
        if (Intrinsics.c(r14.getType(), LinkedList.class) == true) goto L174;
        r21 = new ArrayList();
        goto L175
    L189:
        if (r16.isArray() == false) goto L204;
        JSONArray r28 = r22.getJSONArray(r15);
        Class<?> r29 = r16.getComponentType();
        int r30 = r28.length();
        Object r31 = Array.newInstance(r29, r30);
        int r32 = r8;
    L191:
        if (r32 >= r30) goto L203;
        Intrinsics.e(r28);
        Intrinsics.e(r29);
        Object r117 = a(r28, r32, r29);
        if (r117 == null) goto L198;
        if (a(r117.getClass()) != true) goto L198;
    L199:
        if (r117 == null) goto L202;
        Array.set(r31, r32, r117);
    L202:
        r32 = r32 + 1;
    L198:
        JSONObject r118 = r28.getJSONObject(r32);
        Intrinsics.g(r118, "getJSONObject(...)");
        r117 = a(r118, r29, null, null);
        goto L199
    L203:
        r14.set(r11, r31);
        r13 = r26;
        r10 = true;
        r8 = r8;
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r9 = null;
        goto L51
    L204:
        boolean r119 = true;
        JSONObject r33 = r22.getJSONObject(r15);
        Objects.toString(r11);
        Intrinsics.e(r33);
        Intrinsics.e(r16);
        Object r34 = null;
        r14.set(r11, a(r33, r16, r11, null));
    L205:
        r13 = r26;
        r9 = r34;
        r10 = r119;
        r8 = r8;
        r3 = r3;
        r4 = r4;
        r5 = r5;
        goto L51
    L131:
        JSONObject r35 = r22.getJSONObject(r15);
        Objects.toString(r35);
        HashMap r120 = new HashMap();
        Iterator<String> r121 = r35.keys();
    L133:
        if (r121.hasNext() == false) goto L164;
        Iterator r210 = r13;
        String r122 = r121.next();
        Intrinsics.e(r35);
        Intrinsics.e(r122);
        Iterator<String> r211 = r121;
        Type r123 = r14.getGenericType();
        Intrinsics.f(r123, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type r124 = ((ParameterizedType) r123).getActualTypeArguments()[r19];
        Intrinsics.f(r124, "null cannot be cast to non-null type java.lang.Class<*>");
        Class r125 = (Class) r124;
        if (Intrinsics.c(r7, r125) == false) goto L139;
        Object r126 = Integer.valueOf(r35.getInt(r122));
    L137:
        Class r212 = r4;
        Class r213 = r5;
    L154:
        Intrinsics.e(r126);
        if (r126 == null) goto L159;
        ?? r36 = r19;
        ?? r37 = r36;
        if (a(r126.getClass()) == r36) goto L161;
    L160:
        JSONObject r38 = r35.getJSONObject(r122);
        Intrinsics.g(r38, "getJSONObject(...)");
        Type r127 = r14.getGenericType();
        Intrinsics.f(r127, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
        Type r128 = ((ParameterizedType) r127).getActualTypeArguments()[r37];
        Intrinsics.f(r128, "null cannot be cast to non-null type java.lang.Class<*>");
        r126 = a(r38, (Class) r128, null, null);
    L161:
        if (r126 == null) goto L163;
        r120.put(r122, r126);
    L163:
        r13 = r210;
        r121 = r211;
        r4 = r212;
        r5 = r213;
        r19 = 1;
        goto L133
    L159:
        r37 = r19;
        goto L160
    L139:
        if (Intrinsics.c(r5, r125) == false) goto L142;
        r126 = Double.valueOf(r35.getDouble(r122));
        goto L137
    L142:
        if (Intrinsics.c(r4, r125) == false) goto L144;
        r212 = r4;
        r213 = r5;
        r126 = Float.valueOf((float) r35.getDouble(r122));
        goto L154
    L144:
        r212 = r4;
        r213 = r5;
        if (Intrinsics.c(r6, r125) == false) goto L148;
        r126 = Long.valueOf(r35.getLong(r122));
        goto L154
    L148:
        if (Intrinsics.c(r17, r125) == false) goto L151;
        r126 = Byte.valueOf((byte) r35.getInt(r122));
        goto L154
    L151:
        if (Intrinsics.c(r18, r125) == false) goto L153;
        r126 = Short.valueOf((short) r35.getInt(r122));
        goto L154
    L153:
        r126 = r35.get(r122);
        goto L154
    L164:
        r14.set(r11, r120);
        goto L165
    L121:
        Intrinsics.e(r14);
        JSONObject r39 = r22.getJSONObject(r14.getName());
        JSONObject r129 = new JSONObject();
        Intrinsics.h(r14, "<this>");
        if (r39 != null) goto L124;
        r39 = r129;
    L124:
        r14.set(r11, r39);
    L118:
        r34 = r9;
        r119 = r10;
        r26 = r13;
        Intrinsics.e(r14);
        f(r14, r11, r22);
    L206:
        r8 = r8;
        goto L118
    L110:
        r14.set(r11, r22.getString(r15));
    L107:
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r8 = r8;
        r34 = r9;
        r119 = r10;
        r26 = r13;
        Intrinsics.e(r14);
        a(r14, r11, r22);
    L100:
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r8 = r8;
        r34 = r9;
        r119 = r10;
        r26 = r13;
        Intrinsics.e(r14);
        e(r14, r11, r22);
    L93:
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r8 = r8;
        r34 = r9;
        r119 = r10;
        r26 = r13;
        Intrinsics.e(r14);
        c(r14, r11, r22);
    L86:
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r8 = r8;
        r34 = r9;
        r119 = r10;
        r26 = r13;
        Intrinsics.e(r14);
        b(r14, r11, r22);
    L79:
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r8 = r8;
        r34 = r9;
        r119 = r10;
        r26 = r13;
        Intrinsics.e(r14);
        a(r14, r11, a(r22, r14));
    L72:
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r8 = r8;
        r34 = r9;
        r119 = r10;
        r26 = r13;
        Intrinsics.e(r14);
        d(r14, r11, r22);
    L65:
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r8 = r8;
        r34 = r9;
        r119 = r10;
        r26 = r13;
        if (r14.isAnnotationPresent(Ue.class) == false) goto L205;
        throw new JSONException("NonNullable field " + r15 + " is not present or null in the JSONObject");
    L219:
        return r11;
    L220:
        Constructor<?>[] r40 = r23.getDeclaredConstructors();     // Catch: Exception -> L7
        Intrinsics.e(r40);     // Catch: Exception -> L7
        if (r40.length != 0) goto L9;
        r11 = r23.newInstance();     // Catch: Exception -> L7
        goto L47
    L9:
        int r130 = r40.length;     // Catch: Exception -> L7
        int r131 = 0;
    L10:
        if (r131 >= r130) goto L15;
        Constructor<?> r132 = r40[r131];     // Catch: Exception -> L7
        Class<?>[] r133 = r132.getParameterTypes();     // Catch: Exception -> L7
        Intrinsics.g(r133, "getParameterTypes(...)");     // Catch: Exception -> L7
        if (r133.length == 0) goto L16;
        r131 = r131 + 1;     // Catch: Exception -> L7
    L16:
        if (r132 != null) goto L18;
        r132 = r40[0];     // Catch: Exception -> L7
    L18:
        r132.setAccessible(true);     // Catch: Exception -> L7
        int r41 = r132.getParameterTypes().length;     // Catch: Exception -> L7
        if (r41 != 0) goto L21;
        r11 = r132.newInstance(null);     // Catch: Exception -> L7
        goto L47
    L21:
        Object[] r134 = new Object[r41];     // Catch: Exception -> L7
        Iterator r135 = ArrayIteratorKt.a(r132.getParameterTypes());     // Catch: Exception -> L7
        int r136 = 0;
    L23:
        if (r135.hasNext() == false) goto L41;
        Class r137 = (Class) r135.next();     // Catch: Exception -> L7
        int r138 = r136 + 1;     // Catch: Exception -> L7
        Intrinsics.e(r137);     // Catch: Exception -> L7
        if (Intrinsics.c(r7, r137) == false) goto L27;
    L39:
        Object r139 = 0;     // Catch: Exception -> L7
    L40:
        r134[r136] = r139;     // Catch: Exception -> L7
        r136 = r138;
        goto L23
    L27:
        if (Intrinsics.c(r6, r137) == true) goto L39;
        if (Intrinsics.c(r3, r137) == false) goto L33;
        r139 = Boolean.FALSE;     // Catch: Exception -> L7
        goto L40
    L33:
        if (Intrinsics.c(r5, r137) == false) goto L35;
    L38:
        r139 = Double.valueOf(0.0d);     // Catch: Exception -> L7
        goto L40
    L35:
        if (Intrinsics.c(r4, r137) == true) goto L38;
        r139 = null;
        goto L40
    L41:
        r11 = r132.newInstance(Arrays.copyOf(r134, r41));     // Catch: Exception -> L7
        goto L47
    L15:
        r132 = null;
    L7:
        e = move-exception;
        e.getMessage();
        r23.toString();
        return null;
    }

    public static Boolean a(JSONObject r3, Field r4) {
        String r5 = r4.getName();
        boolean r6 = r3.getBoolean(r5);     // Catch: JSONException -> L5
    L10:
        return Boolean.valueOf(r6);
    L6:
        if (r3.getInt(r5) == 0) goto L8;
        r6 = true;
        goto L10
    L8:
        r6 = false;
        goto L10
    }

    public static void a(Field r3, Object r4, Boolean r5) {
    L8:
        r3.getName();
        return;
    L3:
        if (r3.getType() != Boolean.TYPE) goto L6;
        r3.setBoolean(r4, r5.booleanValue());     // Catch: Exception -> L8
        return;
    L6:
        r3.set(r4, r5);     // Catch: Exception -> L8
    }

    public static void a(Field r3, Object r4, JSONObject r5) {
        byte r6 = (byte) r5.getInt(r3.getName());
    L7:
        e = move-exception;
        r3.getName();
        e.getMessage();
        return;
    L4:
        if (r3.getType() != Byte.TYPE) goto L9;
        r3.getName();     // Catch: Exception -> L7
        r3.setByte(r4, r6);     // Catch: Exception -> L7
        return;
    L9:
        r3.getName();     // Catch: Exception -> L7
        r3.set(r4, Byte.valueOf(r6));     // Catch: Exception -> L7
    }

    public static boolean a(Class r3) {
        Class r4 = Integer.TYPE;
        if (Intrinsics.c(r4, r3) == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(r4, r3) == false) goto L7;
        return true;
    L7:
        if (Intrinsics.c(Integer.class, r3) == true) goto L52;
        Class r5 = Boolean.TYPE;
        if (Intrinsics.c(r5, r3) == false) goto L11;
        return true;
    L11:
        if (Intrinsics.c(r5, r3) == false) goto L13;
        return true;
    L13:
        if (Intrinsics.c(Boolean.class, r3) == true) goto L55;
        Class r6 = Double.TYPE;
        if (Intrinsics.c(r6, r3) == false) goto L17;
        return true;
    L17:
        if (Intrinsics.c(r6, r3) == false) goto L19;
        return true;
    L19:
        if (Intrinsics.c(Double.class, r3) == true) goto L58;
        Class r7 = Float.TYPE;
        if (Intrinsics.c(r7, r3) == false) goto L23;
        return true;
    L23:
        if (Intrinsics.c(r7, r3) == false) goto L25;
        return true;
    L25:
        if (Intrinsics.c(Float.class, r3) == true) goto L61;
        Class r8 = Long.TYPE;
        if (Intrinsics.c(r8, r3) == false) goto L29;
        return true;
    L29:
        if (Intrinsics.c(r8, r3) == false) goto L31;
        return true;
    L31:
        if (Intrinsics.c(Long.class, r3) == false) goto L33;
        return true;
    L33:
        if (Intrinsics.c(String.class, r3) == true) goto L65;
        Class r9 = Byte.TYPE;
        if (Intrinsics.c(r9, r3) == false) goto L37;
        return true;
    L37:
        if (Intrinsics.c(r9, r3) == false) goto L39;
        return true;
    L39:
        if (Intrinsics.c(Byte.class, r3) == true) goto L68;
        Class r10 = Short.TYPE;
        if (Intrinsics.c(r10, r3) == false) goto L43;
        return true;
    L43:
        if (Intrinsics.c(r10, r3) == false) goto L45;
        return true;
    L45:
        if (Intrinsics.c(Short.class, r3) == true) goto L71;
        return false;
    L71:
        return true;
    L68:
        return true;
    L65:
        return true;
    L61:
        return true;
    L58:
        return true;
    L55:
        return true;
    L52:
        return true;
    }

    public static Object a(JSONArray r3, int r4, Class r5) {
        if (Intrinsics.c(Integer.TYPE, r5) == false) goto L6;
        Object r6 = Integer.valueOf(r3.getInt(r4));
    L21:
        Intrinsics.e(r6);
        return r6;
    L6:
        if (Intrinsics.c(Double.TYPE, r5) == false) goto L9;
        r6 = Double.valueOf(r3.getDouble(r4));
        goto L21
    L9:
        if (Intrinsics.c(Float.TYPE, r5) == false) goto L12;
        r6 = Float.valueOf((float) r3.getDouble(r4));
        goto L21
    L12:
        if (Intrinsics.c(Long.TYPE, r5) == false) goto L15;
        r6 = Long.valueOf(r3.getLong(r4));
        goto L21
    L15:
        if (Intrinsics.c(Byte.TYPE, r5) == false) goto L18;
        r6 = Byte.valueOf((byte) r3.getInt(r4));
        goto L21
    L18:
        if (Intrinsics.c(Short.TYPE, r5) == false) goto L20;
        r6 = Short.valueOf((short) r3.getInt(r4));
        goto L21
    L20:
        r6 = r3.get(r4);
        goto L21
    }
}
