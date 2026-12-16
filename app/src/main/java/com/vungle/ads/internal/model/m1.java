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
public final class m1 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m1 f80840a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80841b = null;

    static {
        m1 r3 = new m1();
        f80840a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.IAB", r3, 1);
        r4.o("tcf", false);
        f80841b = r4;
    }

    public m1() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{StringSerializer.f93097a};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r9) {
        Intrinsics.h(r9, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80841b;
        CompositeDecoder r10 = r9.beginStructure(r3);
        int r4 = 1;
        if (r10.decodeSequentially() == false) goto L5;
        String r5 = r10.decodeStringElement(r3, 0);
    L15:
        r10.endStructure(r3);
        return new o1(r4, r5);
    L5:
        r5 = null;
        boolean r6 = true;
        int r7 = 0;
    L6:
        if (r6 == false) goto L14;
        int r8 = r10.decodeElementIndex(r3);
        if (r8 != (-1)) goto L9;
        r6 = false;
        goto L6
    L9:
        if (r8 != 0) goto L12;
        r5 = r10.decodeStringElement(r3, 0);
        r7 = 1;
        goto L6
    L12:
        throw new UnknownFieldException(r8);
    L14:
        r4 = r7;
        goto L15
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80841b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        o1 r5 = (o1) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80841b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        o1.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
