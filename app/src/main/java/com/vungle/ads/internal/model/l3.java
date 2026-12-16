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
public final class l3 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l3 f80827a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80828b = null;

    static {
        l3 r3 = new l3();
        f80827a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.Placement", r3, 3);
        r4.o("placement_ref_id", false);
        r4.o("is_hb", true);
        r4.o("type", true);
        f80828b = r4;
    }

    public l3() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{r3, BooleanSerializer.f92973a, BuiltinSerializersKt.u(r3)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r12) {
        Intrinsics.h(r12, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80828b;
        CompositeDecoder r13 = r12.beginStructure(r3);
        if (r13.decodeSequentially() == false) goto L5;
        String r4 = r13.decodeStringElement(r3, 0);
        boolean r5 = r13.decodeBooleanElement(r3, 1);
        Object r6 = r13.decodeNullableSerializableElement(r3, 2, StringSerializer.f93097a, null);
        int r7 = 7;
    L19:
        r13.endStructure(r3);
        return new n3(r7, r4, r5, (String) r6);
    L5:
        boolean r8 = true;
        boolean r9 = false;
        Object r10 = null;
        String r11 = null;
        int r14 = 0;
    L6:
        if (r8 == false) goto L18;
        int r15 = r13.decodeElementIndex(r3);
        if (r15 != (-1)) goto L9;
        r8 = false;
        goto L6
    L9:
        if (r15 != 0) goto L10;
        r11 = r13.decodeStringElement(r3, 0);
        r14 = r14 | 1;
        goto L6
    L10:
        if (r15 != 1) goto L11;
        r9 = r13.decodeBooleanElement(r3, 1);
        r14 = r14 | 2;
        goto L6
    L11:
        if (r15 != 2) goto L14;
        r10 = r13.decodeNullableSerializableElement(r3, 2, StringSerializer.f93097a, r10);
        r14 = r14 | 4;
        goto L6
    L14:
        throw new UnknownFieldException(r15);
    L18:
        r5 = r9;
        r7 = r14;
        r6 = r10;
        r4 = r11;
        goto L19
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80828b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        n3 r5 = (n3) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80828b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        n3.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
