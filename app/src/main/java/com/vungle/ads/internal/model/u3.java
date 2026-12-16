package com.vungle.ads.internal.model;

import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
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
public final class u3 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3 f80923a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80924b = null;

    static {
        u3 r3 = new u3();
        f80923a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.UnclosedAd", r3, 2);
        r4.o("107", false);
        r4.o(StatisticData.ERROR_CODE_IO_ERROR, true);
        f80924b = r4;
    }

    public u3() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{r3, r3};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r10) {
        Intrinsics.h(r10, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80924b;
        CompositeDecoder r11 = r10.beginStructure(r3);
        if (r11.decodeSequentially() == false) goto L5;
        String r4 = r11.decodeStringElement(r3, 0);
        String r5 = r11.decodeStringElement(r3, 1);
        int r6 = 3;
    L17:
        r11.endStructure(r3);
        return new w3(r6, r4, r5);
    L5:
        r4 = null;
        String r7 = null;
        boolean r8 = true;
        int r9 = 0;
    L6:
        if (r8 == false) goto L16;
        int r12 = r11.decodeElementIndex(r3);
        if (r12 != (-1)) goto L9;
        r8 = false;
        goto L6
    L9:
        if (r12 != 0) goto L10;
        r4 = r11.decodeStringElement(r3, 0);
        r9 = r9 | 1;
        goto L6
    L10:
        if (r12 != 1) goto L13;
        r7 = r11.decodeStringElement(r3, 1);
        r9 = r9 | 2;
        goto L6
    L13:
        throw new UnknownFieldException(r12);
    L16:
        r5 = r7;
        r6 = r9;
        goto L17
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80924b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        w3 r5 = (w3) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80924b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        w3.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
