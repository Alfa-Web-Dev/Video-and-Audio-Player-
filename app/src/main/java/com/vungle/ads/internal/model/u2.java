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
public final class u2 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u2 f80921a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80922b = null;

    static {
        u2 r3 = new u2();
        f80921a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.LogMetricsSettings", r3, 2);
        r4.o("error_log_level", true);
        r4.o("metrics_is_enabled", true);
        f80922b = r4;
    }

    public u2() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.u(IntSerializer.f93029a), BuiltinSerializersKt.u(BooleanSerializer.f92973a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r10) {
        Intrinsics.h(r10, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80922b;
        CompositeDecoder r11 = r10.beginStructure(r3);
        Object r4 = null;
        if (r11.decodeSequentially() == false) goto L5;
        Object r5 = r11.decodeNullableSerializableElement(r3, 0, IntSerializer.f93029a, null);
        Object r6 = r11.decodeNullableSerializableElement(r3, 1, BooleanSerializer.f92973a, null);
        int r7 = 3;
    L17:
        r11.endStructure(r3);
        return new w2(r7, (Integer) r5, (Boolean) r6);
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
        r12 = r11.decodeNullableSerializableElement(r3, 0, IntSerializer.f93029a, r12);
        r9 = r9 | 1;
        goto L6
    L10:
        if (r13 != 1) goto L13;
        r4 = r11.decodeNullableSerializableElement(r3, 1, BooleanSerializer.f92973a, r4);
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
        return f80922b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        w2 r5 = (w2) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80922b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        w2.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
