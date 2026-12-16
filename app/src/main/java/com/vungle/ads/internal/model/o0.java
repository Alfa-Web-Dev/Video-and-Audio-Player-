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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f80856a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80857b = null;

    static {
        o0 r3 = new o0();
        f80856a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AppNode", r3, 3);
        r4.o("bundle", false);
        r4.o("ver", false);
        r4.o("id", false);
        f80857b = r4;
    }

    public o0() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{r3, r3, r3};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r12) {
        Intrinsics.h(r12, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80857b;
        CompositeDecoder r13 = r12.beginStructure(r3);
        if (r13.decodeSequentially() == false) goto L5;
        String r4 = r13.decodeStringElement(r3, 0);
        String r5 = r13.decodeStringElement(r3, 1);
        String r6 = r13.decodeStringElement(r3, 2);
        int r7 = 7;
    L19:
        r13.endStructure(r3);
        return new q0(r7, r4, r5, r6);
    L5:
        r4 = null;
        String r8 = null;
        String r9 = null;
        boolean r10 = true;
        int r11 = 0;
    L6:
        if (r10 == false) goto L18;
        int r14 = r13.decodeElementIndex(r3);
        if (r14 != (-1)) goto L9;
        r10 = false;
        goto L6
    L9:
        if (r14 != 0) goto L10;
        r4 = r13.decodeStringElement(r3, 0);
        r11 = r11 | 1;
        goto L6
    L10:
        if (r14 != 1) goto L11;
        r9 = r13.decodeStringElement(r3, 1);
        r11 = r11 | 2;
        goto L6
    L11:
        if (r14 != 2) goto L14;
        r8 = r13.decodeStringElement(r3, 2);
        r11 = r11 | 4;
        goto L6
    L14:
        throw new UnknownFieldException(r14);
    L18:
        r6 = r8;
        r5 = r9;
        r7 = r11;
        goto L19
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80857b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        q0 r5 = (q0) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80857b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        q0.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
