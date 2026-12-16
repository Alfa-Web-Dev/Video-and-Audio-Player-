package com.google.api.client.json;

import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Types;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JsonGenerator {
    public JsonGenerator() {
    }

    private void a(boolean r9, Object r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        Class<?> r3 = r10.getClass();
        if (Data.c(r10) == false) goto L9;
        writeNull();
        return;
    L9:
        if ((r10 instanceof String) == false) goto L12;
        writeString((String) r10);
        return;
    L12:
        boolean r4 = false;
        if ((r10 instanceof Number) == false) goto L55;
        if (r9 == false) goto L18;
        writeString(r10.toString());
        return;
    L18:
        if ((r10 instanceof BigDecimal) == false) goto L22;
        writeNumber((BigDecimal) r10);
        return;
    L22:
        if ((r10 instanceof BigInteger) == false) goto L26;
        writeNumber((BigInteger) r10);
        return;
    L26:
        if ((r10 instanceof Long) == false) goto L30;
        writeNumber(((Long) r10).longValue());
        return;
    L30:
        if ((r10 instanceof Float) == false) goto L39;
        float r11 = ((Number) r10).floatValue();
        if (Float.isInfinite(r11) == false) goto L34;
    L36:
        Preconditions.a(r4);
        writeNumber(r11);
        return;
    L34:
        if (Float.isNaN(r11) == true) goto L36;
        r4 = true;
        goto L36
    L39:
        if ((r10 instanceof Integer) == false) goto L41;
    L52:
        writeNumber(((Number) r10).intValue());
        return;
    L41:
        if ((r10 instanceof Short) == true) goto L52;
        if ((r10 instanceof Byte) == true) goto L52;
        double r12 = ((Number) r10).doubleValue();
        if (Double.isInfinite(r12) == false) goto L48;
    L50:
        Preconditions.a(r4);
        writeNumber(r12);
        return;
    L48:
        if (Double.isNaN(r12) == true) goto L50;
        r4 = true;
        goto L50
    L55:
        if ((r10 instanceof Boolean) == false) goto L59;
        writeBoolean(((Boolean) r10).booleanValue());
        return;
    L59:
        if ((r10 instanceof DateTime) == false) goto L63;
        writeString(((DateTime) r10).d());
        return;
    L63:
        if ((r10 instanceof Iterable) == false) goto L65;
    L101:
        writeStartArray();
        Iterator r13 = Types.l(r10).iterator();
    L103:
        if (r13.hasNext() == false) goto L105;
        a(r9, r13.next());
        goto L103
    L105:
        writeEndArray();
        return;
    L65:
        if (r3.isArray() == true) goto L101;
        if (r3.isEnum() == false) goto L75;
        String r14 = FieldInfo.j((Enum) r10).e();
        if (r14 != null) goto L73;
        writeNull();
        return;
    L73:
        writeString(r14);
        return;
    L75:
        writeStartObject();
        if ((r10 instanceof Map) == true) goto L78;
    L80:
        boolean r5 = false;
    L81:
        if (r5 == false) goto L83;
        ClassInfo r6 = null;
    L84:
        Iterator r15 = Data.f(r10).entrySet().iterator();
    L86:
        if (r15.hasNext() == false) goto L99;
        Map.Entry r7 = (Map.Entry) r15.next();
        Object r8 = r7.getValue();
        if (r8 == null) goto L86;
        String r16 = (String) r7.getKey();
        if (r5 == false) goto L92;
        boolean r17 = r9;
    L98:
        writeFieldName(r16);
        a(r17, r8);
        goto L86
    L92:
        Field r18 = r6.a(r16);
        if (r18 != null) goto L95;
    L97:
        r17 = false;
        goto L98
    L95:
        if (r18.getAnnotation(JsonString.class) == null) goto L97;
        r17 = true;
        goto L98
    L99:
        writeEndObject();
        return;
    L83:
        r6 = ClassInfo.f(r3);
        goto L84
    L78:
        if ((r10 instanceof GenericData) == true) goto L80;
        r5 = true;
        goto L81
    }

    public void enablePrettyPrint() {
    }

    public abstract void flush();

    public final void serialize(Object r3) throws IOException {
        a(false, r3);
    }

    public abstract void writeBoolean(boolean r3);

    public abstract void writeEndArray();

    public abstract void writeEndObject();

    public abstract void writeFieldName(String r3);

    public abstract void writeNull();

    public abstract void writeNumber(double r3);

    public abstract void writeNumber(float r3);

    public abstract void writeNumber(int r3);

    public abstract void writeNumber(long r3);

    public abstract void writeNumber(BigDecimal r3);

    public abstract void writeNumber(BigInteger r3);

    public abstract void writeStartArray();

    public abstract void writeStartObject();

    public abstract void writeString(String r3);
}
