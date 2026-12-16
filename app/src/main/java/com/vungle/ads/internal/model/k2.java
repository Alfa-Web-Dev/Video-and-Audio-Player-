package com.vungle.ads.internal.model;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
public final class k2 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k2 f80815a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80816b = null;

    static {
        k2 r3 = new k2();
        f80815a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.Endpoints", r3, 5);
        r4.o(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, true);
        r4.o("ri", true);
        r4.o("error_logs", true);
        r4.o("metrics", true);
        r4.o("csb", true);
        f80816b = r4;
    }

    public k2() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r18) {
        Intrinsics.h(r18, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80816b;
        CompositeDecoder r4 = r18.beginStructure(r3);
        Object r8 = null;
        if (r4.decodeSequentially() == false) goto L5;
        StringSerializer r5 = StringSerializer.f93097a;
        Object r7 = r4.decodeNullableSerializableElement(r3, 0, r5, null);
        Object r6 = r4.decodeNullableSerializableElement(r3, 1, r5, null);
        Object r9 = r4.decodeNullableSerializableElement(r3, 2, r5, null);
        Object r10 = r4.decodeNullableSerializableElement(r3, 3, r5, null);
        Object r11 = r4.decodeNullableSerializableElement(r3, 4, r5, null);
        Object r12 = r9;
        int r13 = 31;
    L23:
        r4.endStructure(r3);
        return new m2(r13, (String) r7, (String) r6, (String) r12, (String) r10, (String) r11);
    L5:
        boolean r14 = true;
        int r15 = 0;
        Object r16 = null;
        r12 = null;
        Object r17 = null;
        Object r19 = null;
    L6:
        if (r14 == false) goto L22;
        int r110 = r4.decodeElementIndex(r3);
        if (r110 != (-1)) goto L9;
        r14 = false;
        goto L6
    L9:
        if (r110 != 0) goto L10;
        r19 = r4.decodeNullableSerializableElement(r3, 0, StringSerializer.f93097a, r19);
        r15 = r15 | 1;
        goto L6
    L10:
        if (r110 != 1) goto L11;
        r17 = r4.decodeNullableSerializableElement(r3, 1, StringSerializer.f93097a, r17);
        r15 = r15 | 2;
        goto L6
    L11:
        if (r110 != 2) goto L12;
        r12 = r4.decodeNullableSerializableElement(r3, 2, StringSerializer.f93097a, r12);
        r15 = r15 | 4;
        goto L6
    L12:
        if (r110 != 3) goto L13;
        r16 = r4.decodeNullableSerializableElement(r3, 3, StringSerializer.f93097a, r16);
        r15 = r15 | 8;
        goto L6
    L13:
        if (r110 != 4) goto L16;
        r8 = r4.decodeNullableSerializableElement(r3, 4, StringSerializer.f93097a, r8);
        r15 = r15 | 16;
        goto L6
    L16:
        throw new UnknownFieldException(r110);
    L22:
        r13 = r15;
        r11 = r8;
        r10 = r16;
        r6 = r17;
        r7 = r19;
        goto L23
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80816b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        m2 r5 = (m2) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80816b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        m2.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
