package com.vungle.ads.internal.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.ads.mediation.mintegral.MintegralConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f80722a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80723b = null;

    static {
        f1 r3 = new f1();
        f80722a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.CommonRequestBody.CSBParam", r3, 7);
        r4.o("bidfloor", false);
        r4.o(TypedValues.CycleType.S_WAVE_PHASE, false);
        r4.o("is_vx_winner", false);
        r4.o("parent_auction_id", false);
        r4.o(CampaignEx.JSON_KEY_CREATIVE_ID, false);
        r4.o(MintegralConstants.AD_UNIT_ID, false);
        r4.o("ext", true);
        f80723b = r4;
    }

    public f1() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{DoubleSerializer.f93002a, IntSerializer.f93029a, BooleanSerializer.f92973a, r3, r3, r3, BuiltinSerializersKt.u(r3)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r30) {
        Intrinsics.h(r30, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80723b;
        CompositeDecoder r4 = r30.beginStructure(r3);
        if (r4.decodeSequentially() == false) goto L6;
        double r11 = r4.decodeDoubleElement(r3, 0);
        int r5 = r4.decodeIntElement(r3, 1);
        boolean r7 = r4.decodeBooleanElement(r3, 2);
        String r6 = r4.decodeStringElement(r3, 3);
        String r8 = r4.decodeStringElement(r3, 4);
        String r9 = r4.decodeStringElement(r3, 5);
        Object r10 = r4.decodeNullableSerializableElement(r3, 6, StringSerializer.f93097a, null);
        String r27 = r9;
        String r25 = r6;
        String r26 = r8;
        boolean r24 = r7;
        int r20 = 127;
        double r21 = r11;
    L5:
        int r23 = r5;
        r4.endStructure(r3);
        return new h1(r20, r21, r23, r24, r25, r26, r27, (String) r10);
    L6:
        boolean r18 = true;
        r5 = 0;
        String r13 = null;
        String r14 = null;
        String r15 = null;
        double r16 = 0.0d;
        boolean r12 = false;
        int r17 = 0;
        Object r19 = null;
    L7:
        if (r18 == false) goto L21;
        int r22 = r4.decodeElementIndex(r3);
        switch(r22) {
            case -1: goto L20;
            case 0: goto L19;
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L12;
            default: goto L11;
        };
    L11:
        throw new UnknownFieldException(r22);
    L19:
        r16 = r4.decodeDoubleElement(r3, 0);
        r17 = r17 | 1;
        goto L7
    L20:
        r18 = false;
        goto L7
    L12:
        r19 = r4.decodeNullableSerializableElement(r3, 6, StringSerializer.f93097a, r19);
        r17 = r17 | 64;
        goto L7
    L14:
        r15 = r4.decodeStringElement(r3, 5);
        r17 = r17 | 32;
        goto L7
    L15:
        r14 = r4.decodeStringElement(r3, 4);
        r17 = r17 | 16;
        goto L7
    L16:
        r13 = r4.decodeStringElement(r3, 3);
        r17 = r17 | 8;
        goto L7
    L17:
        r12 = r4.decodeBooleanElement(r3, 2);
        r17 = r17 | 4;
        goto L7
    L18:
        r5 = r4.decodeIntElement(r3, 1);
        r17 = r17 | 2;
        goto L7
    L21:
        r24 = r12;
        r20 = r17;
        r10 = r19;
        r25 = r13;
        r26 = r14;
        r27 = r15;
        r21 = r16;
        goto L5
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80723b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        h1 r5 = (h1) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80723b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        h1.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
