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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d2 f80713a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80714b = null;

    static {
        d2 r3 = new d2();
        f80713a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.ConfigPayload.CleverCache", r3, 2);
        r4.o("disk_size", true);
        r4.o("disk_percentage", true);
        f80714b = r4;
    }

    public d2() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{BuiltinSerializersKt.u(LongSerializer.f93042a), BuiltinSerializersKt.u(IntSerializer.f93029a)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r10) {
        Intrinsics.h(r10, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80714b;
        CompositeDecoder r11 = r10.beginStructure(r3);
        Object r4 = null;
        if (r11.decodeSequentially() == false) goto L5;
        Object r5 = r11.decodeNullableSerializableElement(r3, 0, LongSerializer.f93042a, null);
        Object r6 = r11.decodeNullableSerializableElement(r3, 1, IntSerializer.f93029a, null);
        int r7 = 3;
    L17:
        r11.endStructure(r3);
        return new f2(r7, (Long) r5, (Integer) r6);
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
        r12 = r11.decodeNullableSerializableElement(r3, 0, LongSerializer.f93042a, r12);
        r9 = r9 | 1;
        goto L6
    L10:
        if (r13 != 1) goto L13;
        r4 = r11.decodeNullableSerializableElement(r3, 1, IntSerializer.f93029a, r4);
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
        return f80714b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        f2 r5 = (f2) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80714b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        f2.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
