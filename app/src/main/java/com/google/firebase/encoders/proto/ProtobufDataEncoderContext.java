package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.ValueEncoder;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ProtobufDataEncoderContext implements ObjectEncoderContext {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f43831f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final FieldDescriptor f43832g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final FieldDescriptor f43833h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ObjectEncoder f43834i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f43835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f43837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ObjectEncoder f43838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ProtobufValueEncoderContext f43839e;

    /* JADX INFO: renamed from: com.google.firebase.encoders.proto.ProtobufDataEncoderContext$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f43840a = null;

        static {
            int[] r3 = new int[Protobuf.IntEncoding.values().length];
            f43840a = r3;
            r3[Protobuf.IntEncoding.f43827a.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            f43840a[Protobuf.IntEncoding.f43828b.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            f43840a[Protobuf.IntEncoding.f43829c.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        f43831f = Charset.forName("UTF-8");
        f43832g = FieldDescriptor.a("key").b(AtProtobuf.b().c(1).a()).a();
        f43833h = FieldDescriptor.a("value").b(AtProtobuf.b().c(2).a()).a();
        f43834i = new a();
    }

    ProtobufDataEncoderContext(OutputStream r3, Map r4, Map r5, ObjectEncoder r6) {
        this.f43839e = new ProtobufValueEncoderContext(this);
        this.f43835a = r3;
        this.f43836b = r4;
        this.f43837c = r5;
        this.f43838d = r6;
    }

    public static /* synthetic */ void a(Map.Entry r3, ObjectEncoderContext r4) {
        r4.add(f43832g, r3.getKey());
        r4.add(f43833h, r3.getValue());
    }

    private static ByteBuffer k(int r3) {
        return ByteBuffer.allocate(r3).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long l(ObjectEncoder r3, Object r4) {
        LengthCountingOutputStream r5 = new LengthCountingOutputStream();
        OutputStream r6 = this.f43835a;     // Catch: Throwable -> L8
        this.f43835a = r5;     // Catch: Throwable -> L8
        r3.encode(r4, this);     // Catch: Throwable -> L10
        this.f43835a = r6;     // Catch: Throwable -> L8
        long r7 = r5.d();     // Catch: Throwable -> L8
        r5.close();
        return r7;
    L10:
        th = move-exception;
        this.f43835a = r6;     // Catch: Throwable -> L8
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r5.close();     // Catch: Throwable -> L15
    L17:
        throw th;
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    }

    private ProtobufDataEncoderContext m(ObjectEncoder r5, FieldDescriptor r6, Object r7, boolean r8) {
        long r3 = l(r5, r7);
        if (r8 == true) goto L5;
    L7:
        r((q(r6) << 3) | 2);
        s(r3);
        r5.encode(r7, this);
        return this;
    L5:
        if (r3 != 0) goto L7;
        return this;
    }

    private ProtobufDataEncoderContext n(ValueEncoder r3, FieldDescriptor r4, Object r5, boolean r6) {
        this.f43839e.b(r4, r6);
        r3.encode(r5, this.f43839e);
        return this;
    }

    private static Protobuf p(FieldDescriptor r3) {
        Protobuf r4 = (Protobuf) r3.c(Protobuf.class);
        if (r4 == null) goto L6;
        return r4;
    L6:
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int q(FieldDescriptor r3) {
        Protobuf r4 = (Protobuf) r3.c(Protobuf.class);
        if (r4 == null) goto L7;
        return r4.tag();
    L7:
        throw new EncodingException("Field has no @Protobuf config");
    }

    private void r(int r5) {
    L3:
        if ((r5 & (-128)) == 0) goto L5;
        this.f43835a.write((r5 & 127) | 128);
        r5 = r5 >>> 7;
        goto L3
    L5:
        this.f43835a.write(r5 & 127);
    }

    private void s(long r5) {
    L3:
        if (((-128) & r5) == 0) goto L5;
        this.f43835a.write((((int) r5) & 127) | 128);
        r5 = r5 >>> 7;
        goto L3
    L5:
        this.f43835a.write(((int) r5) & 127);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(FieldDescriptor r3, int r4) {
        return e(r3, r4);
    }

    ObjectEncoderContext b(FieldDescriptor r3, double r4, boolean r6) {
        if (r6 == true) goto L4;
    L6:
        r((q(r3) << 3) | 1);
        this.f43835a.write(k(8).putDouble(r4).array());
        return this;
    L4:
        if (r4 != 0.0d) goto L6;
        return this;
    }

    ObjectEncoderContext c(FieldDescriptor r3, float r4, boolean r5) {
        if (r5 == true) goto L4;
    L6:
        r((q(r3) << 3) | 5);
        this.f43835a.write(k(4).putFloat(r4).array());
        return this;
    L4:
        if (r4 != 0.0f) goto L6;
        return this;
    }

    ObjectEncoderContext d(FieldDescriptor r3, Object r4, boolean r5) {
        if (r4 != null) goto L5;
    L47:
        return this;
    L5:
        if ((r4 instanceof CharSequence) == false) goto L14;
        CharSequence r6 = (CharSequence) r4;
        if (r5 == true) goto L9;
    L11:
        r((q(r3) << 3) | 2);
        byte[] r7 = r6.toString().getBytes(f43831f);
        r(r7.length);
        this.f43835a.write(r7);
        return this;
    L9:
        if (r6.length() != 0) goto L11;
    L14:
        if ((r4 instanceof Collection) == false) goto L20;
        Iterator r8 = ((Collection) r4).iterator();
    L17:
        if (r8.hasNext() == false) goto L47;
        d(r3, r8.next(), false);
        goto L17
    L20:
        if ((r4 instanceof Map) == false) goto L26;
        Iterator r9 = ((Map) r4).entrySet().iterator();
    L23:
        if (r9.hasNext() == false) goto L47;
        Map.Entry r10 = (Map.Entry) r9.next();
        m(f43834i, r3, r10, false);
        goto L23
    L26:
        if ((r4 instanceof Double) == false) goto L30;
        return b(r3, ((Double) r4).doubleValue(), r5);
    L30:
        if ((r4 instanceof Float) == false) goto L34;
        return c(r3, ((Float) r4).floatValue(), r5);
    L34:
        if ((r4 instanceof Number) == false) goto L38;
        return h(r3, ((Number) r4).longValue(), r5);
    L38:
        if ((r4 instanceof Boolean) == false) goto L42;
        return j(r3, ((Boolean) r4).booleanValue(), r5);
    L42:
        if ((r4 instanceof byte[]) == false) goto L50;
        byte[] r11 = (byte[]) r4;
        if (r5 == true) goto L46;
    L48:
        r((q(r3) << 3) | 2);
        r(r11.length);
        this.f43835a.write(r11);
        return this;
    L46:
        if (r11.length != 0) goto L48;
    L50:
        ObjectEncoder r12 = (ObjectEncoder) this.f43836b.get(r4.getClass());
        if (r12 != null) goto L53;
        ValueEncoder r13 = (ValueEncoder) this.f43837c.get(r4.getClass());
        if (r13 == null) goto L59;
        return n(r13, r3, r4, r5);
    L59:
        if ((r4 instanceof ProtoEnum) == false) goto L63;
        return e(r3, ((ProtoEnum) r4).getNumber());
    L63:
        if ((r4 instanceof Enum) == false) goto L67;
        return e(r3, ((Enum) r4).ordinal());
    L67:
        return m(this.f43838d, r3, r4, r5);
    L53:
        return m(r12, r3, r4, r5);
    }

    public ProtobufDataEncoderContext e(FieldDescriptor r3, int r4) {
        return f(r3, r4, true);
    }

    ProtobufDataEncoderContext f(FieldDescriptor r3, int r4, boolean r5) {
        if (r5 == false) goto L5;
        if (r4 != 0) goto L5;
    L10:
        return this;
    L5:
        Protobuf r6 = p(r3);
        int r7 = AnonymousClass1.f43840a[r6.intEncoding().ordinal()];
        if (r7 != 1) goto L8;
        r(r6.tag() << 3);
        r(r4);
        return this;
    L8:
        if (r7 == 2) goto L13;
        if (r7 != 3) goto L10;
        r((r6.tag() << 3) | 5);
        this.f43835a.write(k(4).putInt(r4).array());
        return this;
    L13:
        r(r6.tag() << 3);
        r((r4 << 1) ^ (r4 >> 31));
        return this;
    }

    public ProtobufDataEncoderContext g(FieldDescriptor r3, long r4) {
        return h(r3, r4, true);
    }

    ProtobufDataEncoderContext h(FieldDescriptor r4, long r5, boolean r7) {
        if (r7 == true) goto L4;
    L6:
        Protobuf r6 = p(r4);
        int r8 = AnonymousClass1.f43840a[r6.intEncoding().ordinal()];
        if (r8 != 1) goto L9;
        r(r6.tag() << 3);
        s(r5);
        return this;
    L9:
        if (r8 == 2) goto L14;
        if (r8 == 3) goto L12;
    L11:
        return this;
    L12:
        r((r6.tag() << 3) | 1);
        this.f43835a.write(k(8).putLong(r5).array());
        return this;
    L14:
        r(r6.tag() << 3);
        long r9 = r5 >> 63;
        s(r9 ^ (r5 << 1));
        return this;
    L4:
        if (r5 != 0) goto L6;
        goto L6
    }

    public ProtobufDataEncoderContext i(FieldDescriptor r3, boolean r4) {
        return j(r3, r4, true);
    }

    ProtobufDataEncoderContext j(FieldDescriptor r3, boolean r4, boolean r5) {
        return f(r3, r4 ? 1 : 0, r5);
    }

    ProtobufDataEncoderContext o(Object r4) {
        if (r4 != null) goto L4;
        return this;
    L4:
        ObjectEncoder r3 = (ObjectEncoder) this.f43836b.get(r4.getClass());
        if (r3 == null) goto L9;
        r3.encode(r4, this);
        return this;
    L9:
        throw new EncodingException("No encoder for " + r4.getClass());
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(FieldDescriptor r3, long r4) {
        return g(r3, r4);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public /* bridge */ /* synthetic */ ObjectEncoderContext add(FieldDescriptor r3, boolean r4) {
        return i(r3, r4);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor r3, Object r4) {
        return d(r3, r4, true);
    }

    @Override // com.google.firebase.encoders.ObjectEncoderContext
    public ObjectEncoderContext add(FieldDescriptor r3, double r4) {
        return b(r3, r4, true);
    }
}
