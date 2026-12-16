package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f80811a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80812b = null;

    static {
        j1 r3 = new j1();
        f80811a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.GDPR", r3, 4);
        r4.o("consent_status", false);
        r4.o("consent_source", false);
        r4.o("consent_timestamp", false);
        r4.o("consent_message_version", false);
        f80812b = r4;
    }

    public j1() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{r3, r3, LongSerializer.f93042a, r3};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r21) {
        Intrinsics.h(r21, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80812b;
        CompositeDecoder r4 = r21.beginStructure(r3);
        if (r4.decodeSequentially() == false) goto L6;
        String r5 = r4.decodeStringElement(r3, 0);
        String r6 = r4.decodeStringElement(r3, 1);
        long r7 = r4.decodeLongElement(r3, 2);
        String r19 = r4.decodeStringElement(r3, 3);
        int r14 = 15;
        String r16 = r6;
        long r17 = r7;
    L5:
        String r15 = r5;
        r4.endStructure(r3);
        return new l1(r14, r15, r16, r17, r19);
    L6:
        r5 = null;
        String r9 = null;
        boolean r12 = true;
        long r10 = 0;
        String r8 = null;
        int r11 = 0;
    L7:
        if (r12 == false) goto L21;
        int r13 = r4.decodeElementIndex(r3);
        if (r13 != (-1)) goto L10;
        r12 = false;
        goto L7
    L10:
        if (r13 != 0) goto L11;
        r5 = r4.decodeStringElement(r3, 0);
        r11 = r11 | 1;
        goto L7
    L11:
        if (r13 != 1) goto L12;
        r9 = r4.decodeStringElement(r3, 1);
        r11 = r11 | 2;
        goto L7
    L12:
        if (r13 != 2) goto L13;
        r10 = r4.decodeLongElement(r3, 2);
        r11 = r11 | 4;
        goto L7
    L13:
        if (r13 != 3) goto L16;
        r8 = r4.decodeStringElement(r3, 3);
        r11 = r11 | 8;
        goto L7
    L16:
        throw new UnknownFieldException(r13);
    L21:
        r19 = r8;
        r14 = r11;
        r16 = r9;
        r17 = r10;
        goto L5
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80812b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        l1 r5 = (l1) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80812b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        l1.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
