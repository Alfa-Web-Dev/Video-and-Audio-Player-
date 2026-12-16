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

/* JADX INFO: loaded from: classes6.dex */
public final class c1 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1 f80706a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80707b = null;

    static {
        c1 r3 = new c1();
        f80706a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.COPPA", r3, 1);
        r4.o("is_coppa", false);
        f80707b = r4;
    }

    public c1() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.u(BooleanSerializer.f92973a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r9) {
        Intrinsics.h(r9, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80707b;
        CompositeDecoder r10 = r9.beginStructure(r3);
        int r4 = 1;
        Object r5 = null;
        if (r10.decodeSequentially() == false) goto L5;
        Object r6 = r10.decodeNullableSerializableElement(r3, 0, BooleanSerializer.f92973a, null);
    L15:
        r10.endStructure(r3);
        return new e1(r4, (Boolean) r6);
    L5:
        boolean r7 = true;
        int r8 = 0;
    L6:
        if (r7 == false) goto L14;
        int r11 = r10.decodeElementIndex(r3);
        if (r11 != (-1)) goto L9;
        r7 = false;
        goto L6
    L9:
        if (r11 != 0) goto L12;
        r5 = r10.decodeNullableSerializableElement(r3, 0, BooleanSerializer.f92973a, r5);
        r8 = 1;
        goto L6
    L12:
        throw new UnknownFieldException(r11);
    L14:
        r6 = r5;
        r4 = r8;
        goto L15
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80707b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        e1 r5 = (e1) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80707b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        e1.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
