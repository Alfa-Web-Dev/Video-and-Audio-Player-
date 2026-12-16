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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f80764a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80765b = null;

    static {
        h0 r3 = new h0();
        f80764a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.WebViewSettings", r3, 3);
        r4.o("allow_file_access_from_file_urls", true);
        r4.o("allow_universal_access_from_file_urls", true);
        r4.o("layer_type", true);
        f80765b = r4;
    }

    public h0() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        BooleanSerializer r3 = BooleanSerializer.f92973a;
        return new KSerializer[]{BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(IntSerializer.f93029a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r12) {
        Intrinsics.h(r12, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80765b;
        CompositeDecoder r13 = r12.beginStructure(r3);
        Object r5 = null;
        if (r13.decodeSequentially() == false) goto L5;
        BooleanSerializer r4 = BooleanSerializer.f92973a;
        Object r6 = r13.decodeNullableSerializableElement(r3, 0, r4, null);
        Object r7 = r13.decodeNullableSerializableElement(r3, 1, r4, null);
        Object r8 = r13.decodeNullableSerializableElement(r3, 2, IntSerializer.f93029a, null);
        int r9 = 7;
    L19:
        r13.endStructure(r3);
        return new j0(r9, (Boolean) r6, (Boolean) r7, (Integer) r8);
    L5:
        boolean r10 = true;
        int r11 = 0;
        Object r14 = null;
        Object r15 = null;
    L6:
        if (r10 == false) goto L18;
        int r16 = r13.decodeElementIndex(r3);
        if (r16 != (-1)) goto L9;
        r10 = false;
        goto L6
    L9:
        if (r16 != 0) goto L10;
        r15 = r13.decodeNullableSerializableElement(r3, 0, BooleanSerializer.f92973a, r15);
        r11 = r11 | 1;
        goto L6
    L10:
        if (r16 != 1) goto L11;
        r14 = r13.decodeNullableSerializableElement(r3, 1, BooleanSerializer.f92973a, r14);
        r11 = r11 | 2;
        goto L6
    L11:
        if (r16 != 2) goto L14;
        r5 = r13.decodeNullableSerializableElement(r3, 2, IntSerializer.f93029a, r5);
        r11 = r11 | 4;
        goto L6
    L14:
        throw new UnknownFieldException(r16);
    L18:
        r9 = r11;
        r8 = r5;
        r7 = r14;
        r6 = r15;
        goto L19
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80765b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        j0 r5 = (j0) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80765b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        j0.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
