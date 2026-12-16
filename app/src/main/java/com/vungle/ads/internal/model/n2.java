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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
public final class n2 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n2 f80849a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80850b = null;

    static {
        n2 r3 = new n2();
        f80849a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", r3, 6);
        r4.o("is_country_data_protected", true);
        r4.o("consent_title", true);
        r4.o("consent_message", true);
        r4.o("consent_message_version", true);
        r4.o("button_accept", true);
        r4.o("button_deny", true);
        f80850b = r4;
    }

    public n2() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        KSerializer r3 = BuiltinSerializersKt.u(BooleanSerializer.f92973a);
        StringSerializer r4 = StringSerializer.f93097a;
        return new KSerializer[]{r3, BuiltinSerializersKt.u(r4), BuiltinSerializersKt.u(r4), BuiltinSerializersKt.u(r4), BuiltinSerializersKt.u(r4), BuiltinSerializersKt.u(r4)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r17) {
        Intrinsics.h(r17, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80850b;
        CompositeDecoder r4 = r17.beginStructure(r3);
        int r5 = 5;
        Object r9 = null;
        if (r4.decodeSequentially() == false) goto L5;
        Object r6 = r4.decodeNullableSerializableElement(r3, 0, BooleanSerializer.f92973a, null);
        StringSerializer r8 = StringSerializer.f93097a;
        Object r7 = r4.decodeNullableSerializableElement(r3, 1, r8, null);
        Object r10 = r4.decodeNullableSerializableElement(r3, 2, r8, null);
        Object r11 = r4.decodeNullableSerializableElement(r3, 3, r8, null);
        Object r12 = r4.decodeNullableSerializableElement(r3, 4, r8, null);
        Object r13 = r4.decodeNullableSerializableElement(r3, 5, r8, null);
        int r14 = 63;
    L21:
        r4.endStructure(r3);
        return new p2(r14, (Boolean) r6, (String) r7, (String) r10, (String) r11, (String) r12, (String) r13);
    L5:
        boolean r15 = true;
        int r16 = 0;
        Object r18 = null;
        Object r19 = null;
        Object r110 = null;
        Object r111 = null;
        Object r112 = null;
    L6:
        if (r15 == false) goto L20;
        int r20 = r4.decodeElementIndex(r3);
        switch(r20) {
            case -1: goto L19;
            case 0: goto L17;
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L11;
            default: goto L10;
        };
    L10:
        throw new UnknownFieldException(r20);
    L17:
        r112 = r4.decodeNullableSerializableElement(r3, 0, BooleanSerializer.f92973a, r112);
        r16 = r16 | 1;
    L18:
        r5 = 5;
        goto L6
    L19:
        r15 = false;
        goto L18
    L11:
        r9 = r4.decodeNullableSerializableElement(r3, r5, StringSerializer.f93097a, r9);
        r16 = r16 | 32;
        goto L6
    L13:
        r18 = r4.decodeNullableSerializableElement(r3, 4, StringSerializer.f93097a, r18);
        r16 = r16 | 16;
        goto L6
    L14:
        r19 = r4.decodeNullableSerializableElement(r3, 3, StringSerializer.f93097a, r19);
        r16 = r16 | 8;
        goto L6
    L15:
        r110 = r4.decodeNullableSerializableElement(r3, 2, StringSerializer.f93097a, r110);
        r16 = r16 | 4;
        goto L6
    L16:
        r111 = r4.decodeNullableSerializableElement(r3, 1, StringSerializer.f93097a, r111);
        r16 = r16 | 2;
        goto L6
    L20:
        r13 = r9;
        r12 = r18;
        r11 = r19;
        r10 = r110;
        r7 = r111;
        r14 = r16;
        r6 = r112;
        goto L21
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80850b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        p2 r5 = (p2) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80850b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        p2.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
