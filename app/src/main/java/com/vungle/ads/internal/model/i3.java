package com.vungle.ads.internal.model;

import com.facebook.internal.NativeProtocol;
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
public final class i3 implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i3 f80804a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80805b = null;

    static {
        i3 r3 = new i3();
        f80804a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.OmSdkData", r3, 3);
        r4.o(NativeProtocol.WEB_DIALOG_PARAMS, true);
        r4.o("vendorKey", true);
        r4.o("vendorURL", true);
        f80805b = r4;
    }

    public i3() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r12) {
        Intrinsics.h(r12, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80805b;
        CompositeDecoder r13 = r12.beginStructure(r3);
        Object r5 = null;
        if (r13.decodeSequentially() == false) goto L5;
        StringSerializer r4 = StringSerializer.f93097a;
        Object r6 = r13.decodeNullableSerializableElement(r3, 0, r4, null);
        Object r7 = r13.decodeNullableSerializableElement(r3, 1, r4, null);
        Object r8 = r13.decodeNullableSerializableElement(r3, 2, r4, null);
        int r9 = 7;
    L19:
        r13.endStructure(r3);
        return new k3(r9, (String) r6, (String) r7, (String) r8);
    L5:
        boolean r10 = true;
        int r11 = 0;
        Object r14 = null;
        Object r15 = null;
    L6:
        if (r10 == false) goto L18;
        int r16 = r13.decodeElementIndex(r3);
        if (r16 != (-1)) goto L9;
        r10 = false;
        goto L6
    L9:
        if (r16 != 0) goto L10;
        r15 = r13.decodeNullableSerializableElement(r3, 0, StringSerializer.f93097a, r15);
        r11 = r11 | 1;
        goto L6
    L10:
        if (r16 != 1) goto L11;
        r14 = r13.decodeNullableSerializableElement(r3, 1, StringSerializer.f93097a, r14);
        r11 = r11 | 2;
        goto L6
    L11:
        if (r16 != 2) goto L14;
        r5 = r13.decodeNullableSerializableElement(r3, 2, StringSerializer.f93097a, r5);
        r11 = r11 | 4;
        goto L6
    L14:
        throw new UnknownFieldException(r16);
    L18:
        r9 = r11;
        r8 = r5;
        r7 = r14;
        r6 = r15;
        goto L19
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80805b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        k3 r5 = (k3) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80805b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        k3.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
