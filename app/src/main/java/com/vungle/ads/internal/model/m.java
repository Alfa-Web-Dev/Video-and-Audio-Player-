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
public final class m implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f80829a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80830b = null;

    static {
        m r3 = new m();
        f80829a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.CacheableReplacement", r3, 2);
        r4.o("url", true);
        r4.o("extension", true);
        f80830b = r4;
    }

    public m() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r10) {
        Intrinsics.h(r10, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80830b;
        CompositeDecoder r11 = r10.beginStructure(r3);
        Object r4 = null;
        if (r11.decodeSequentially() == false) goto L5;
        StringSerializer r5 = StringSerializer.f93097a;
        Object r6 = r11.decodeNullableSerializableElement(r3, 0, r5, null);
        Object r7 = r11.decodeNullableSerializableElement(r3, 1, r5, null);
        int r8 = 3;
    L17:
        r11.endStructure(r3);
        return new o(r8, (String) r6, (String) r7);
    L5:
        boolean r9 = true;
        int r12 = 0;
        Object r13 = null;
    L6:
        if (r9 == false) goto L16;
        int r14 = r11.decodeElementIndex(r3);
        if (r14 != (-1)) goto L9;
        r9 = false;
        goto L6
    L9:
        if (r14 != 0) goto L10;
        r13 = r11.decodeNullableSerializableElement(r3, 0, StringSerializer.f93097a, r13);
        r12 = r12 | 1;
        goto L6
    L10:
        if (r14 != 1) goto L13;
        r4 = r11.decodeNullableSerializableElement(r3, 1, StringSerializer.f93097a, r4);
        r12 = r12 | 2;
        goto L6
    L13:
        throw new UnknownFieldException(r14);
    L16:
        r8 = r12;
        r7 = r4;
        r6 = r13;
        goto L17
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80830b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        o r5 = (o) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80830b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        o.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
