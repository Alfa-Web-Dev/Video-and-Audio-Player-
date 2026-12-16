package com.google.api.client.json;

import com.google.api.client.util.Beta;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sets;
import com.google.api.client.util.Types;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JsonParser {
    private static WeakHashMap<Class<?>, Field> cachedTypemapFields;
    private static final Lock lock = null;

    /* JADX INFO: renamed from: com.google.api.client.json.JsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f35312a = null;

        static {
            int[] r3 = new int[JsonToken.values().length];
            f35312a = r3;
            r3[JsonToken.f35315c.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L28:
            f35312a[JsonToken.f35313a.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L34:
            f35312a[JsonToken.f35314b.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L46:
            f35312a[JsonToken.f35317e.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L30:
            f35312a[JsonToken.f35316d.ordinal()] = 5;     // Catch: NoSuchFieldError -> L19
        L36:
            f35312a[JsonToken.f35321i.ordinal()] = 6;     // Catch: NoSuchFieldError -> L20
        L40:
            f35312a[JsonToken.f35322j.ordinal()] = 7;     // Catch: NoSuchFieldError -> L21
        L42:
            f35312a[JsonToken.f35320h.ordinal()] = 8;     // Catch: NoSuchFieldError -> L22
        L26:
            f35312a[JsonToken.f35319g.ordinal()] = 9;     // Catch: NoSuchFieldError -> L23
        L32:
            f35312a[JsonToken.f35318f.ordinal()] = 10;     // Catch: NoSuchFieldError -> L24
        L38:
            f35312a[JsonToken.f35323k.ordinal()] = 11;     // Catch: NoSuchFieldError -> L25
            return;
        }
    }

    static {
        cachedTypemapFields = new WeakHashMap();
        lock = new ReentrantLock();
    }

    public JsonParser() {
    }

    private static Field a(Class r9) {
        Field r3 = null;
        if (r9 != null) goto L5;
        return null;
    L5:
        Lock r4 = lock;
        r4.lock();
    L31:
        th = move-exception;
        lock.unlock();
        throw th;
    L7:
        if (cachedTypemapFields.containsKey(r9) == false) goto L11;
        Field r10 = cachedTypemapFields.get(r9);     // Catch: Throwable -> L31
        r4.unlock();
        return r10;
    L11:
        Iterator r5 = ClassInfo.f(r9).c().iterator();     // Catch: Throwable -> L31
    L13:
        if (r5.hasNext() == false) goto L28;
        Field r6 = ((FieldInfo) r5.next()).b();     // Catch: Throwable -> L31
        JsonPolymorphicTypeMap r7 = (JsonPolymorphicTypeMap) r6.getAnnotation(JsonPolymorphicTypeMap.class);     // Catch: Throwable -> L31
        if (r7 == null) goto L13;
        int r8 = 0;
        boolean r11 = true;
        if (r3 != null) goto L19;
        boolean r12 = true;
    L20:
        Preconditions.c(r12, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", new Object[]{r9});     // Catch: Throwable -> L31
        Preconditions.c(Data.d(r6.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", new Object[]{r9, r6.getType()});     // Catch: Throwable -> L31
        JsonPolymorphicTypeMap.TypeDef[] r13 = r7.typeDefinitions();     // Catch: Throwable -> L31
        HashSet r14 = Sets.a();     // Catch: Throwable -> L31
        if (r13.length > 0) goto L24;
        r11 = false;
    L24:
        Preconditions.b(r11, "@JsonPolymorphicTypeMap must have at least one @TypeDef");     // Catch: Throwable -> L31
        int r15 = r13.length;     // Catch: Throwable -> L31
    L25:
        if (r8 >= r15) goto L27;
        JsonPolymorphicTypeMap.TypeDef r16 = r13[r8];     // Catch: Throwable -> L31
        Preconditions.c(r14.add(r16.key()), "Class contains two @TypeDef annotations with identical key: %s", new Object[]{r16.key()});     // Catch: Throwable -> L31
        r8 = r8 + 1;     // Catch: Throwable -> L31
        goto L25
    L27:
        r3 = r6;
        goto L13
    L19:
        r12 = false;
        goto L20
    L28:
        cachedTypemapFields.put(r9, r3);     // Catch: Throwable -> L31
        lock.unlock();
        return r3;
    }

    private void b(ArrayList r12, Object r13, CustomizeJsonParser r14) {
        if ((r13 instanceof GenericJson) == false) goto L5;
        ((GenericJson) r13).setFactory(getFactory());
    L5:
        JsonToken r3 = g();
        Class<?> r4 = r13.getClass();
        ClassInfo r7 = ClassInfo.f(r4);
        boolean r8 = GenericData.class.isAssignableFrom(r4);
        if (r8 == true) goto L12;
        if (Map.class.isAssignableFrom(r4) == false) goto L12;
        d(null, (Map) r13, Types.e(r4), r12, r14);
        return;
    L12:
        if (r3 != JsonToken.f35317e) goto L34;
        String r9 = getText();
        nextToken();
        if (r14 != null) goto L16;
    L18:
        FieldInfo r10 = r7.b(r9);
        if (r10 != null) goto L21;
        if (r8 == false) goto L30;
        ((GenericData) r13).set(r9, e(null, null, r12, r13, r14, true));
    L33:
        r3 = nextToken();
        goto L12
    L30:
        if (r14 == null) goto L32;
        r14.a(r13, r9);
    L32:
        skipChildren();
        goto L33
    L21:
        if (r10.h() == true) goto L23;
    L27:
        Field r5 = r10.b();
        int r11 = r12.size();
        r12.add(r5.getGenericType());
        Object r6 = e(r5, r10.d(), r12, r13, r14, true);
        r12.remove(r11);
        r10.m(r13, r6);
        goto L33
    L23:
        if (r10.i() == true) goto L27;
        throw new IllegalArgumentException("final array/object fields are not supported");
    L16:
        if (r14.d(r13, r9) == false) goto L18;
        return;
    }

    private void c(Field r10, Collection r11, Type r12, ArrayList r13, CustomizeJsonParser r14) {
        JsonToken r3 = g();
    L4:
        if (r3 == JsonToken.f35314b) goto L6;
        Field r4 = r10;
        r11.add(e(r4, r12, r13, r11, r14, true));
        r3 = nextToken();
        r10 = r4;
        goto L4
    }

    private void d(Field r10, Map r11, Type r12, ArrayList r13, CustomizeJsonParser r14) {
        JsonToken r3 = g();
    L4:
        if (r3 != JsonToken.f35317e) goto L11;
        String r4 = getText();
        nextToken();
        if (r14 == null) goto L10;
        if (r14.d(r11, r4) == false) goto L10;
        return;
    L10:
        Field r5 = r10;
        r11.put(r4, e(r5, r12, r13, r11, r14, true));
        r3 = nextToken();
        r10 = r5;
        goto L4
    }

    private final Object e(Field r19, Type r20, ArrayList r21, Object r22, CustomizeJsonParser r23, boolean r24) {
        Field r3 = r19;
        Type r4 = Data.k(r21, r20);
        Type r5 = null;
        if ((r4 instanceof Class) == false) goto L5;
        Class r6 = (Class) r4;
    L7:
        if ((r4 instanceof ParameterizedType) == false) goto L10;
        r6 = Types.g((ParameterizedType) r4);
    L10:
        if (r6 != Void.class) goto L13;
        skipChildren();
        return null;
    L13:
        JsonToken r7 = getCurrentToken();
        int r8 = AnonymousClass1.f35312a[getCurrentToken().ordinal()];     // Catch: IllegalArgumentException -> L19
        Class r11 = Double.TYPE;
        Class r13 = Float.TYPE;
        switch(r8) {
            case 1: goto L166;
            case 2: goto L136;
            case 3: goto L136;
            case 4: goto L166;
            case 5: goto L166;
            case 6: goto L121;
            case 7: goto L121;
            case 8: goto L64;
            case 9: goto L64;
            case 10: goto L41;
            case 11: goto L21;
            default: goto L17;
        };
    L17:
        String r9 = String.valueOf(r7);     // Catch: IllegalArgumentException -> L19
        StringBuilder r10 = new StringBuilder(r9.length() + 27);     // Catch: IllegalArgumentException -> L19
        r10.append("unexpected JSON node type: ");     // Catch: IllegalArgumentException -> L19
        r10.append(r9);     // Catch: IllegalArgumentException -> L19
        throw new IllegalArgumentException(r10.toString());     // Catch: IllegalArgumentException -> L19
    L21:
        if (r6 != null) goto L23;
    L26:
        boolean r12 = true;
    L27:
        Preconditions.b(r12, "primitive number field but found a JSON null");     // Catch: IllegalArgumentException -> L19
        if (r6 == null) goto L40;
        if ((r6.getModifiers() & 1536) == 0) goto L40;
        if (Types.k(r6, Collection.class) == false) goto L36;
        return Data.i(Data.g(r4).getClass());
    L36:
        if (Types.k(r6, Map.class) == false) goto L40;
        return Data.i(Data.h(r6).getClass());
    L40:
        return Data.i(Types.f(r21, r4));
    L23:
        if (r6.isPrimitive() == false) goto L26;
        r12 = false;
        goto L27
    L41:
        String r14 = getText().trim().toLowerCase(Locale.US);     // Catch: IllegalArgumentException -> L19
        if (r6 == r13) goto L47;
        if (r6 == Float.class) goto L47;
        if (r6 == r11) goto L47;
        if (r6 == Double.class) goto L47;
    L52:
        if (r6 != null) goto L54;
    L60:
        boolean r15 = true;
    L61:
        Preconditions.b(r15, "number field formatted as a JSON string must use the @JsonString annotation");     // Catch: IllegalArgumentException -> L19
    L63:
        return Data.j(r4, getText());
    L54:
        if (Number.class.isAssignableFrom(r6) == false) goto L60;
        if (r3 != null) goto L57;
    L59:
        r15 = false;
        goto L61
    L57:
        if (r3.getAnnotation(JsonString.class) == null) goto L59;
    L47:
        if (r14.equals("nan") == true) goto L63;
        if (r14.equals("infinity") == true) goto L63;
        if (r14.equals("-infinity") == true) goto L63;
    L64:
        if (r3 != null) goto L66;
    L69:
        boolean r16 = true;
    L70:
        Preconditions.b(r16, "number type formatted as a JSON number cannot use @JsonString annotation");     // Catch: IllegalArgumentException -> L19
        if (r6 == null) goto L120;
        if (r6.isAssignableFrom(BigDecimal.class) == true) goto L120;
        if (r6 == BigInteger.class) goto L78;
        if (r6 == Double.class) goto L118;
        if (r6 == r11) goto L118;
        if (r6 == Long.class) goto L116;
        if (r6 == Long.TYPE) goto L116;
        if (r6 == Float.class) goto L114;
        if (r6 == r13) goto L114;
        if (r6 == Integer.class) goto L112;
        if (r6 == Integer.TYPE) goto L112;
        if (r6 == Short.class) goto L110;
        if (r6 == Short.TYPE) goto L110;
        if (r6 == Byte.class) goto L108;
        if (r6 == Byte.TYPE) goto L108;
        String r17 = String.valueOf(r4);     // Catch: IllegalArgumentException -> L19
        StringBuilder r18 = new StringBuilder(r17.length() + 30);     // Catch: IllegalArgumentException -> L19
        r18.append("expected numeric type but got ");     // Catch: IllegalArgumentException -> L19
        r18.append(r17);     // Catch: IllegalArgumentException -> L19
        throw new IllegalArgumentException(r18.toString());     // Catch: IllegalArgumentException -> L19
    L108:
        return Byte.valueOf(getByteValue());
    L110:
        return Short.valueOf(getShortValue());
    L112:
        return Integer.valueOf(getIntValue());
    L114:
        return Float.valueOf(getFloatValue());
    L116:
        return Long.valueOf(getLongValue());
    L118:
        return Double.valueOf(getDoubleValue());
    L78:
        return getBigIntegerValue();
    L120:
        return getDecimalValue();
    L66:
        if (r3.getAnnotation(JsonString.class) == null) goto L69;
        r16 = false;
        goto L70
    L121:
        if (r4 != null) goto L123;
    L129:
        boolean r25 = true;
    L130:
        Preconditions.c(r25, "expected type Boolean or boolean but got %s", new Object[]{r4});     // Catch: IllegalArgumentException -> L19
        if (r7 != JsonToken.f35321i) goto L135;
        return Boolean.TRUE;
    L135:
        return Boolean.FALSE;
    L123:
        if (r6 == Boolean.TYPE) goto L129;
        if (r6 != null) goto L126;
    L128:
        r25 = false;
        goto L130
    L126:
        if (r6.isAssignableFrom(Boolean.class) == false) goto L128;
    L136:
        boolean r26 = Types.j(r4);     // Catch: IllegalArgumentException -> L162
        if (r4 == null) goto L144;
        if (r26 == true) goto L144;
        if (r6 != null) goto L141;
    L143:
        boolean r27 = false;
    L145:
        Preconditions.c(r27, "expected collection or array type but got %s", new Object[]{r4});     // Catch: IllegalArgumentException -> L162
        if (r23 == null) goto L149;
        if (r3 == null) goto L149;
        Collection r28 = r23.b(r22, r3);     // Catch: IllegalArgumentException -> L19
    L150:
        if (r28 != null) goto L152;
        r28 = Data.g(r4);     // Catch: IllegalArgumentException -> L19
    L152:
        if (r26 == false) goto L154;
        r5 = Types.b(r4);     // Catch: IllegalArgumentException -> L19
    L158:
        Type r29 = Data.k(r21, r5);     // Catch: IllegalArgumentException -> L162
        Collection r30 = r28;
        c(r3, r30, r29, r21, r23);     // Catch: IllegalArgumentException -> L162
        if (r26 == true) goto L161;
        return r30;
    L161:
        return Types.o(r30, Types.f(r21, r29));
    L154:
        if (r6 == null) goto L158;
        if (Iterable.class.isAssignableFrom(r6) == false) goto L158;
        r5 = Types.d(r4);     // Catch: IllegalArgumentException -> L19
    L149:
        r28 = null;
        goto L150
    L141:
        if (Types.k(r6, Collection.class) == false) goto L143;
    L144:
        r27 = true;
        goto L145
    L166:
        Preconditions.c(!Types.j(r4), "expected object or map type but got %s", new Object[]{r4});     // Catch: IllegalArgumentException -> L162
        if (r24 == false) goto L169;
        Field r31 = a(r6);     // Catch: IllegalArgumentException -> L162
    L170:
        if (r6 == null) goto L173;
        if (r23 == null) goto L173;
        Object r32 = r23.c(r22, r6);     // Catch: IllegalArgumentException -> L162
    L174:
        if (r6 != null) goto L176;
    L178:
        boolean r33 = false;
    L179:
        if (r31 == null) goto L181;
        r32 = new GenericJson();     // Catch: IllegalArgumentException -> L162
    L187:
        int r34 = r21.size();     // Catch: IllegalArgumentException -> L162
        if (r4 == null) goto L190;
        r21.add(r4);     // Catch: IllegalArgumentException -> L162
    L190:
        if (r33 == true) goto L192;
    L200:
        JsonParser r35 = this;
        r35.b(r21, r32, r23);     // Catch: IllegalArgumentException -> L204
        if (r4 == null) goto L206;
        r21.remove(r34);     // Catch: IllegalArgumentException -> L204
    L206:
        if (r31 != null) goto L208;
        return r32;
    L208:
        Object r36 = ((GenericJson) r32).get(r31.getName());     // Catch: IllegalArgumentException -> L204
        if (r36 == null) goto L211;
        boolean r37 = true;
    L212:
        Preconditions.b(r37, "No value specified for @JsonPolymorphicTypeMap field");     // Catch: IllegalArgumentException -> L204
        String r38 = r36.toString();     // Catch: IllegalArgumentException -> L204
        JsonPolymorphicTypeMap.TypeDef[] r39 = ((JsonPolymorphicTypeMap) r31.getAnnotation(JsonPolymorphicTypeMap.class)).typeDefinitions();     // Catch: IllegalArgumentException -> L204
        int r40 = r39.length;     // Catch: IllegalArgumentException -> L204
        int r41 = 0;
    L213:
        if (r41 >= r40) goto L218;
        JsonPolymorphicTypeMap.TypeDef r42 = r39[r41];     // Catch: IllegalArgumentException -> L204
        if (r42.key().equals(r38) == true) goto L216;
        r41 = r41 + 1;     // Catch: IllegalArgumentException -> L204
        goto L213
    L216:
        Class r43 = r42.ref();     // Catch: IllegalArgumentException -> L204
    L219:
        if (r43 == null) goto L221;
        boolean r44 = true;
    L222:
        String r45 = String.valueOf(r38);     // Catch: IllegalArgumentException -> L204
        if (r45.length() == 0) goto L225;
        String r46 = "No TypeDef annotation found with key: ".concat(r45);     // Catch: IllegalArgumentException -> L204
    L226:
        Preconditions.b(r44, r46);     // Catch: IllegalArgumentException -> L204
        JsonFactory r47 = r35.getFactory();     // Catch: IllegalArgumentException -> L204
        JsonParser r48 = r47.createJsonParser(r47.toString(r32));     // Catch: IllegalArgumentException -> L204
        r48.f();     // Catch: IllegalArgumentException -> L204
        return r48.e(r19, r43, r21, null, null, false);
    L230:
        e = e;
        r3 = r19;
    L232:
        StringBuilder r49 = new StringBuilder();
        String r50 = r35.getCurrentName();
        if (r50 == null) goto L235;
        r49.append("key ");
        r49.append(r50);
    L235:
        if (r3 == null) goto L240;
        if (r50 == null) goto L238;
        r49.append(", ");
    L238:
        r49.append("field ");
        r49.append(r3);
    L240:
        throw new IllegalArgumentException(r49.toString(), e);
    L225:
        r46 = new String("No TypeDef annotation found with key: ");     // Catch: IllegalArgumentException -> L204
        goto L226
    L221:
        r44 = false;
        goto L222
    L218:
        r43 = null;
        goto L219
    L211:
        r37 = false;
    L204:
        e = e;
    L164:
        r3 = r19;
        goto L232
    L192:
        if (GenericData.class.isAssignableFrom(r6) == true) goto L200;
        if (Map.class.isAssignableFrom(r6) == false) goto L196;
        Type r51 = Types.e(r4);     // Catch: IllegalArgumentException -> L162
    L197:
        if (r51 == null) goto L200;
        d(r19, (Map) r32, r51, r21, r23);     // Catch: IllegalArgumentException -> L162
        return r32;
    L196:
        r51 = null;
        goto L197
    L181:
        if (r32 != null) goto L187;
        if (r33 == true) goto L186;
        if (r6 == null) goto L186;
        r32 = Types.m(r6);     // Catch: IllegalArgumentException -> L162
    L186:
        r32 = Data.h(r6);     // Catch: IllegalArgumentException -> L162
        goto L187
    L176:
        if (Types.k(r6, Map.class) == false) goto L178;
        r33 = true;
    L173:
        r32 = null;
        goto L174
    L169:
        r31 = null;
    L162:
        e = e;
        r35 = this;
    L19:
        e = e;
        r35 = this;
        goto L232
    L5:
        r6 = null;
        goto L7
    }

    private JsonToken f() {
        JsonToken r3 = getCurrentToken();
        if (r3 != null) goto L5;
        r3 = nextToken();
    L5:
        if (r3 == null) goto L7;
        boolean r4 = true;
    L8:
        Preconditions.b(r4, "no JSON input found");
        return r3;
    L7:
        r4 = false;
        goto L8
    }

    private JsonToken g() {
        JsonToken r3 = f();
        int r4 = AnonymousClass1.f35312a[r3.ordinal()];
        boolean r5 = true;
        if (r4 != 1) goto L5;
        JsonToken r6 = nextToken();
        if (r6 != JsonToken.f35317e) goto L12;
    L15:
        Preconditions.b(r5, r6);
        return r6;
    L12:
        if (r6 == JsonToken.f35316d) goto L15;
        r5 = false;
        goto L15
    L5:
        if (r4 == 2) goto L8;
        return r3;
    L8:
        return nextToken();
    }

    public abstract void close();

    public abstract BigInteger getBigIntegerValue();

    public abstract byte getByteValue();

    public abstract String getCurrentName();

    public abstract JsonToken getCurrentToken();

    public abstract BigDecimal getDecimalValue();

    public abstract double getDoubleValue();

    public abstract JsonFactory getFactory();

    public abstract float getFloatValue();

    public abstract int getIntValue();

    public abstract long getLongValue();

    public abstract short getShortValue();

    public abstract String getText();

    public abstract JsonToken nextToken();

    public final <T> T parse(Class<T> r3) throws IOException {
        return (T) parse(r3, null);
    }

    public final <T> T parseAndClose(Class<T> r3) throws IOException {
        return (T) parseAndClose(r3, null);
    }

    public final <T> Collection<T> parseArray(Class<?> r3, Class<T> r4) throws IOException {
        return parseArray(r3, r4, null);
    }

    public final <T> Collection<T> parseArrayAndClose(Class<?> r3, Class<T> r4) throws IOException {
        return parseArrayAndClose(r3, r4, null);
    }

    public abstract JsonParser skipChildren();

    public final void skipToKey(String r3) throws IOException {
        skipToKey(Collections.singleton(r3));
    }

    @Beta
    public final <T> T parse(Class<T> r3, CustomizeJsonParser r4) throws IOException {
        return (T) parse(r3, false, r4);
    }

    @Beta
    public final <T> T parseAndClose(Class<T> r3, CustomizeJsonParser r4) throws IOException {
        T r5 = (T) parse(r3, r4);
        close();
        return r5;
    L5:
        th = move-exception;
        close();
        throw th;
    }

    @Beta
    public final <T> Collection<T> parseArray(Class<?> r3, Class<T> r4, CustomizeJsonParser r5) throws IOException {
        Collection<T> r6 = Data.g(r3);
        parseArray(r6, r4, r5);
        return r6;
    }

    @Beta
    public final <T> Collection<T> parseArrayAndClose(Class<?> r3, Class<T> r4, CustomizeJsonParser r5) throws IOException {
        Collection<T> r6 = parseArray(r3, r4, r5);     // Catch: Throwable -> L5
        close();
        return r6;
    L5:
        th = move-exception;
        close();
        throw th;
    }

    public final String skipToKey(Set<String> r3) throws IOException {
        JsonToken r4 = g();
    L4:
        if (r4 != JsonToken.f35317e) goto L9;
        String r5 = getText();
        nextToken();
        if (r3.contains(r5) == true) goto L7;
        skipChildren();
        r4 = nextToken();
        goto L4
    L7:
        return r5;
    L9:
        return null;
    }

    public Object parse(Type r3, boolean r4) throws IOException {
        return parse(r3, r4, null);
    }

    @Beta
    public Object parse(Type r9, boolean r10, CustomizeJsonParser r11) throws IOException {
    L5:
        th = move-exception;
        if (r10 == false) goto L16;
        close();
        throw th;
    L16:
        throw th;
    L3:
        if (Void.class.equals(r9) == true) goto L7;
        f();     // Catch: Throwable -> L5
    L7:
        Object r12 = e(null, r9, new ArrayList(), null, r11, true);     // Catch: Throwable -> L5
        if (r10 == false) goto L10;
        close();
    L10:
        return r12;
    }

    public final void parseAndClose(Object r3) throws IOException {
        parseAndClose(r3, null);
    }

    public final <T> void parseArray(Collection<? super T> r3, Class<T> r4) throws IOException {
        parseArray(r3, r4, null);
    }

    public final <T> void parseArrayAndClose(Collection<? super T> r3, Class<T> r4) throws IOException {
        parseArrayAndClose(r3, r4, null);
    }

    @Beta
    public final void parseAndClose(Object r3, CustomizeJsonParser r4) throws IOException {
        parse(r3, r4);     // Catch: Throwable -> L5
        close();
        return;
    L5:
        th = move-exception;
        close();
        throw th;
    }

    @Beta
    public final <T> void parseArray(Collection<? super T> r7, Class<T> r8, CustomizeJsonParser r9) throws IOException {
        c(null, r7, r8, new ArrayList(), r9);
    }

    @Beta
    public final <T> void parseArrayAndClose(Collection<? super T> r3, Class<T> r4, CustomizeJsonParser r5) throws IOException {
        parseArray(r3, r4, r5);     // Catch: Throwable -> L5
        close();
        return;
    L5:
        th = move-exception;
        close();
        throw th;
    }

    public final void parse(Object r3) throws IOException {
        parse(r3, null);
    }

    @Beta
    public final void parse(Object r3, CustomizeJsonParser r4) throws IOException {
        ArrayList r5 = new ArrayList();
        r5.add(r3.getClass());
        b(r5, r3, r4);
    }
}
