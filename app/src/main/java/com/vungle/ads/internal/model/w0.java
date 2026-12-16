package com.vungle.ads.internal.model;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f80932a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80933b = null;

    static {
        w0 r3 = new w0();
        f80932a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", r3, 2);
        r4.o("w", false);
        r4.o(CmcdData.STREAMING_FORMAT_HLS, false);
        f80933b = r4;
    }

    public w0() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        IntSerializer r3 = IntSerializer.f93029a;
        return new KSerializer[]{r3, r3};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r10) {
        Intrinsics.h(r10, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80933b;
        CompositeDecoder r11 = r10.beginStructure(r3);
        if (r11.decodeSequentially() == false) goto L5;
        int r4 = r11.decodeIntElement(r3, 0);
        int r5 = r11.decodeIntElement(r3, 1);
        int r6 = 3;
    L17:
        r11.endStructure(r3);
        return new y0(r6, r4, r5);
    L5:
        boolean r7 = true;
        r4 = 0;
        int r8 = 0;
        int r9 = 0;
    L6:
        if (r7 == false) goto L16;
        int r12 = r11.decodeElementIndex(r3);
        if (r12 != (-1)) goto L9;
        r7 = false;
        goto L6
    L9:
        if (r12 != 0) goto L10;
        r4 = r11.decodeIntElement(r3, 0);
        r9 = r9 | 1;
        goto L6
    L10:
        if (r12 != 1) goto L13;
        r8 = r11.decodeIntElement(r3, 1);
        r9 = r9 | 2;
        goto L6
    L13:
        throw new UnknownFieldException(r12);
    L16:
        r5 = r8;
        r6 = r9;
        goto L17
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80933b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        y0 r5 = (y0) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80933b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        y0.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
