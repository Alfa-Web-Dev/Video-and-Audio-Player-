package com.vungle.ads.internal.signals;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f81280a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f81281b = null;

    static {
        k r3 = new k();
        f81280a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.signals.SignaledAd", r3, 5);
        r4.o("500", true);
        r4.o("109", false);
        r4.o("107", true);
        r4.o("110", true);
        r4.o("108", true);
        f81281b = r4;
    }

    public k() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        KSerializer r4 = BuiltinSerializersKt.u(r3);
        KSerializer r5 = BuiltinSerializersKt.u(r3);
        LongSerializer r6 = LongSerializer.f93042a;
        return new KSerializer[]{r4, r6, r5, r6, IntSerializer.f93029a};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r17) {
        Intrinsics.h(r17, "decoder");
        PluginGeneratedSerialDescriptor r3 = f81281b;
        CompositeDecoder r4 = r17.beginStructure(r3);
        int r5 = 3;
        if (r4.decodeSequentially() == false) goto L5;
        StringSerializer r6 = StringSerializer.f93097a;
        Object r7 = r4.decodeNullableSerializableElement(r3, 0, r6, null);
        long r9 = r4.decodeLongElement(r3, 1);
        Object r8 = r4.decodeNullableSerializableElement(r3, 2, r6, null);
        long r10 = r4.decodeLongElement(r3, 3);
        int r11 = 31;
        int r12 = r4.decodeIntElement(r3, 4);
        long r13 = r9;
        long r14 = r10;
    L26:
        r4.endStructure(r3);
        return new m(r11, (String) r7, r13, (String) r8, r14, r12);
    L5:
        r14 = 0;
        boolean r15 = true;
        int r16 = 0;
        Object r18 = null;
        Object r19 = null;
        r13 = 0;
        int r20 = 0;
    L6:
        if (r15 == false) goto L25;
        int r21 = r4.decodeElementIndex(r3);
        if (r21 == (-1)) goto L24;
        if (r21 != 0) goto L10;
        r19 = r4.decodeNullableSerializableElement(r3, 0, StringSerializer.f93097a, r19);
        r20 = r20 | 1;
    L23:
        r5 = 3;
        goto L6
    L10:
        if (r21 != 1) goto L12;
        r13 = r4.decodeLongElement(r3, 1);
        r20 = r20 | 2;
        goto L6
    L12:
        if (r21 == 2) goto L20;
        if (r21 == r5) goto L19;
        if (r21 != 4) goto L18;
        r16 = r4.decodeIntElement(r3, 4);
        r20 = r20 | 16;
        goto L6
    L18:
        throw new UnknownFieldException(r21);
    L19:
        r14 = r4.decodeLongElement(r3, r5);
        r20 = r20 | 8;
        goto L6
    L20:
        r18 = r4.decodeNullableSerializableElement(r3, 2, StringSerializer.f93097a, r18);
        r20 = r20 | 4;
        goto L6
    L24:
        r15 = false;
        goto L23
    L25:
        Object r22 = r18;
        r12 = r16;
        r8 = r22;
        r11 = r20;
        r7 = r19;
        goto L26
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f81281b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        m r5 = (m) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f81281b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        m.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
