package com.google.firebase.encoders.json;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class JsonValueObjectEncoderContext implements ObjectEncoderContext, ValueEncoderContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JsonValueObjectEncoderContext f43815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f43816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JsonWriter f43817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f43818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f43819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ObjectEncoder f43820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f43821g;

    JsonValueObjectEncoderContext(Writer r3, Map r4, Map r5, ObjectEncoder r6, boolean r7) {
        this.f43815a = null;
        this.f43816b = true;
        this.f43817c = new JsonWriter(r3);
        this.f43818d = r4;
        this.f43819e = r5;
        this.f43820f = r6;
        this.f43821g = r7;
    }

    private boolean m(Object r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.getClass().isArray() == false) goto L6;
        return true;
    L6:
        if ((r3 instanceof Collection) == false) goto L8;
        return true;
    L8:
        if ((r3 instanceof Date) == false) goto L10;
        return true;
    L10:
        if ((r3 instanceof Enum) == false) goto L12;
        return true;
    L12:
        if ((r3 instanceof Number) == true) goto L22;
        return false;
    L22:
        return true;
    }

    private JsonValueObjectEncoderContext p(String r3, Object r4) {
        r();
        this.f43817c.name(r3);
        if (r4 != null) goto L7;
        this.f43817c.nullValue();
        return this;
    L7:
        return d(r4, false);
    }

    private JsonValueObjectEncoderContext q(String r3, Object r4) {
        if (r4 != null) goto L4;
        return this;
    L4:
        r();
        this.f43817c.name(r3);
        return d(r4, false);
    }

    private void r() {
        if (this.f43816b == false) goto L9;
        JsonValueObjectEncoderContext r3 = this.f43815a;
        if (r3 == null) goto L10;
        r3.r();
        this.f43815a.f43816b = false;
        this.f43815a = null;
        this.f43817c.endObject();
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
    }

    public JsonValueObjectEncoderContext a(double r3) {
        r();
        this.f43817c.value(r3);
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public /* bridge */ /* synthetic */ ValueEncoderContext add(String r3) {
        return e(r3);
    }

    public JsonValueObjectEncoderContext b(int r4) {
        r();
        this.f43817c.value(r4);
        return this;
    }

    public JsonValueObjectEncoderContext c(long r3) {
        r();
        this.f43817c.value(r3);
        return this;
    }

    JsonValueObjectEncoderContext d(Object r6, boolean r7) {
        if (r7 == true) goto L4;
    L11:
        if (r6 != null) goto L15;
        this.f43817c.nullValue();
        return this;
    L15:
        if ((r6 instanceof Number) == false) goto L18;
        this.f43817c.value((Number) r6);
        return this;
    L18:
        int r3 = 0;
        if (r6.getClass().isArray() == false) goto L55;
        if ((r6 instanceof byte[]) == true) goto L23;
        this.f43817c.beginArray();
        if ((r6 instanceof int[]) == false) goto L30;
        int[] r8 = (int[]) r6;
        int r9 = r8.length;
    L27:
        if (r3 >= r9) goto L52;
        this.f43817c.value(r8[r3]);
        r3 = r3 + 1;
    L52:
        this.f43817c.endArray();
        return this;
    L30:
        if ((r6 instanceof long[]) == false) goto L35;
        long[] r10 = (long[]) r6;
        int r11 = r10.length;
    L32:
        if (r3 >= r11) goto L52;
        c(r10[r3]);
        r3 = r3 + 1;
        goto L32
    L35:
        if ((r6 instanceof double[]) == false) goto L40;
        double[] r12 = (double[]) r6;
        int r13 = r12.length;
    L37:
        if (r3 >= r13) goto L52;
        this.f43817c.value(r12[r3]);
        r3 = r3 + 1;
        goto L37
    L40:
        if ((r6 instanceof boolean[]) == false) goto L45;
        boolean[] r14 = (boolean[]) r6;
        int r15 = r14.length;
    L42:
        if (r3 >= r15) goto L52;
        this.f43817c.value(r14[r3]);
        r3 = r3 + 1;
        goto L42
    L45:
        if ((r6 instanceof Number[]) == false) goto L49;
        Number[] r16 = (Number[]) r6;
        int r17 = r16.length;
        int r4 = 0;
    L47:
        if (r4 >= r17) goto L52;
        d(r16[r4], false);
        r4 = r4 + 1;
        goto L47
    L49:
        Object[] r18 = (Object[]) r6;
        int r19 = r18.length;
        int r5 = 0;
    L50:
        if (r5 >= r19) goto L52;
        d(r18[r5], false);
        r5 = r5 + 1;
        goto L50
    L23:
        return l((byte[]) r6);
    L55:
        if ((r6 instanceof Collection) == false) goto L63;
        this.f43817c.beginArray();
        Iterator r20 = ((Collection) r6).iterator();
    L58:
        if (r20.hasNext() == false) goto L60;
        d(r20.next(), false);
        goto L58
    L60:
        this.f43817c.endArray();
        return this;
    L63:
        if ((r6 instanceof Map) == false) goto L75;
        this.f43817c.beginObject();
        Iterator r21 = ((Map) r6).entrySet().iterator();
    L66:
        if (r21.hasNext() == false) goto L73;
        Map.Entry r22 = (Map.Entry) r21.next();
        Object r23 = r22.getKey();
        i((String) r23, r22.getValue());     // Catch: ClassCastException -> L70
    L70:
        e = move-exception;
        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", new Object[]{r23, r23.getClass()}), e);
    L73:
        this.f43817c.endObject();
        return this;
    L75:
        ObjectEncoder r24 = (ObjectEncoder) this.f43818d.get(r6.getClass());
        if (r24 != null) goto L78;
        ValueEncoder r25 = (ValueEncoder) this.f43819e.get(r6.getClass());
        if (r25 == null) goto L84;
        r25.encode(r6, this);
        return this;
    L84:
        if ((r6 instanceof Enum) == false) goto L92;
        if ((r6 instanceof NumberedEnum) == false) goto L89;
        b(((NumberedEnum) r6).getNumber());
        return this;
    L89:
        e(((Enum) r6).name());
        return this;
    L92:
        return o(this.f43820f, r6, r7);
    L78:
        return o(r24, r6, r7);
    L4:
        if (m(r6) == false) goto L11;
        if (r6 != null) goto L8;
        Class<?> r26 = null;
    L10:
        throw new EncodingException(String.format("%s cannot be encoded inline", new Object[]{r26}));
    L8:
        r26 = r6.getClass();
        goto L10
    }

    public JsonValueObjectEncoderContext e(String r3) {
        r();
        this.f43817c.value(r3);
        return this;
    }

    public JsonValueObjectEncoderContext f(String r3, double r4) {
        r();
        this.f43817c.name(r3);
        return a(r4);
    }

    public JsonValueObjectEncoderContext g(String r3, int r4) {
        r();
        this.f43817c.name(r3);
        return b(r4);
    }

    public JsonValueObjectEncoderContext h(String r3, long r4) {
        r();
        this.f43817c.name(r3);
        return c(r4);
    }

    public JsonValueObjectEncoderContext i(String r3, Object r4) {
        if (this.f43821g == false) goto L7;
        return q(r3, r4);
    L7:
        return p(r3, r4);
    }

    public JsonValueObjectEncoderContext j(String r3, boolean r4) {
        r();
        this.f43817c.name(r3);
        return k(r4);
    }

    public JsonValueObjectEncoderContext k(boolean r3) {
        r();
        this.f43817c.value(r3);
        return this;
    }

    public JsonValueObjectEncoderContext l(byte[] r3) {
        r();
        if (r3 != null) goto L6;
        this.f43817c.nullValue();
        return this;
    L6:
        this.f43817c.value(Base64.encodeToString(r3, 2));
        return this;
    }

    void n() {
        r();
        this.f43817c.flush();
    }

    JsonValueObjectEncoderContext o(ObjectEncoder r3, Object r4, boolean r5) {
        if (r5 == true) goto L4;
        this.f43817c.beginObject();
    L4:
        r3.encode(r4, this);
        if (r5 == true) goto L7;
        this.f43817c.endObject();
    L7:
        return this;
    }

    @Override // com.google.firebase.encoders.ValueEncoderContext
    public /* bridge */ /* synthetic */ ValueEncoderContext add(boolean r3) {
        return k(r3);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor r3, Object r4) {
        return i(r3.b(), r4);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor r3, double r4) {
        return f(r3.b(), r4);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor r3, int r4) {
        return g(r3.b(), r4);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor r3, long r4) {
        return h(r3.b(), r4);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor r3, boolean r4) {
        return j(r3.b(), r4);
    }
}
