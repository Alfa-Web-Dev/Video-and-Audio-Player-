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
public final class e0 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f80717a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80718b = null;

    static {
        e0 r3 = new e0();
        f80717a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.ViewAbilityInfo", r3, 2);
        r4.o("is_enabled", true);
        r4.o("extra_vast", true);
        f80718b = r4;
    }

    public e0() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.u(BooleanSerializer.f92973a), BuiltinSerializersKt.u(StringSerializer.f93097a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r10) {
        Intrinsics.h(r10, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80718b;
        CompositeDecoder r11 = r10.beginStructure(r3);
        Object r4 = null;
        if (r11.decodeSequentially() == false) goto L5;
        Object r5 = r11.decodeNullableSerializableElement(r3, 0, BooleanSerializer.f92973a, null);
        Object r6 = r11.decodeNullableSerializableElement(r3, 1, StringSerializer.f93097a, null);
        int r7 = 3;
    L17:
        r11.endStructure(r3);
        return new g0(r7, (Boolean) r5, (String) r6);
    L5:
        boolean r8 = true;
        int r9 = 0;
        Object r12 = null;
    L6:
        if (r8 == false) goto L16;
        int r13 = r11.decodeElementIndex(r3);
        if (r13 != (-1)) goto L9;
        r8 = false;
        goto L6
    L9:
        if (r13 != 0) goto L10;
        r12 = r11.decodeNullableSerializableElement(r3, 0, BooleanSerializer.f92973a, r12);
        r9 = r9 | 1;
        goto L6
    L10:
        if (r13 != 1) goto L13;
        r4 = r11.decodeNullableSerializableElement(r3, 1, StringSerializer.f93097a, r4);
        r9 = r9 | 2;
        goto L6
    L13:
        throw new UnknownFieldException(r13);
    L16:
        r7 = r9;
        r6 = r4;
        r5 = r12;
        goto L17
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80718b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        g0 r5 = (g0) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80718b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        g0.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
