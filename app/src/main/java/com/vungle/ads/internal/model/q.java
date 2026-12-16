package com.vungle.ads.internal.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements GeneratedSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f80869a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ PluginGeneratedSerialDescriptor f80870b = null;

    static {
        q r3 = new q();
        f80869a = r3;
        PluginGeneratedSerialDescriptor r4 = new PluginGeneratedSerialDescriptor("com.vungle.ads.internal.model.AdPayload.EmbeddedBrowserConfig", r3, 4);
        r4.o("store_view_pattern", true);
        r4.o("ii_url", true);
        r4.o("scheme_whitelist", true);
        r4.o("appstore_url_pattern", true);
        f80870b = r4;
    }

    public q() {
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] childSerializers() {
        StringSerializer r3 = StringSerializer.f93097a;
        return new KSerializer[]{BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(r3), BuiltinSerializersKt.u(new ArrayListSerializer(r3)), BuiltinSerializersKt.u(r3)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder r15) {
        Intrinsics.h(r15, "decoder");
        PluginGeneratedSerialDescriptor r3 = f80870b;
        CompositeDecoder r16 = r15.beginStructure(r3);
        Object r6 = null;
        if (r16.decodeSequentially() == false) goto L5;
        StringSerializer r4 = StringSerializer.f93097a;
        Object r5 = r16.decodeNullableSerializableElement(r3, 0, r4, null);
        Object r7 = r16.decodeNullableSerializableElement(r3, 1, r4, null);
        Object r8 = r16.decodeNullableSerializableElement(r3, 2, new ArrayListSerializer(r4), null);
        Object r9 = r16.decodeNullableSerializableElement(r3, 3, r4, null);
        Object r10 = r8;
        int r11 = 15;
    L21:
        r16.endStructure(r3);
        return new s(r11, (String) r5, (String) r7, (List) r10, (String) r9);
    L5:
        boolean r12 = true;
        int r13 = 0;
        r10 = null;
        Object r14 = null;
        Object r17 = null;
    L6:
        if (r12 == false) goto L20;
        int r18 = r16.decodeElementIndex(r3);
        if (r18 != (-1)) goto L9;
        r12 = false;
        goto L6
    L9:
        if (r18 != 0) goto L10;
        r17 = r16.decodeNullableSerializableElement(r3, 0, StringSerializer.f93097a, r17);
        r13 = r13 | 1;
        goto L6
    L10:
        if (r18 != 1) goto L11;
        r14 = r16.decodeNullableSerializableElement(r3, 1, StringSerializer.f93097a, r14);
        r13 = r13 | 2;
        goto L6
    L11:
        if (r18 != 2) goto L12;
        r10 = r16.decodeNullableSerializableElement(r3, 2, new ArrayListSerializer(StringSerializer.f93097a), r10);
        r13 = r13 | 4;
        goto L6
    L12:
        if (r18 != 3) goto L15;
        r6 = r16.decodeNullableSerializableElement(r3, 3, StringSerializer.f93097a, r6);
        r13 = r13 | 8;
        goto L6
    L15:
        throw new UnknownFieldException(r18);
    L20:
        r11 = r13;
        r9 = r6;
        r7 = r14;
        r5 = r17;
        goto L21
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return f80870b;
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder r3, Object r4) {
        s r5 = (s) r4;
        Intrinsics.h(r3, "encoder");
        Intrinsics.h(r5, "value");
        PluginGeneratedSerialDescriptor r6 = f80870b;
        CompositeEncoder r7 = r3.beginStructure(r6);
        s.a(r5, r7, r6);
        r7.endStructure(r6);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.a(this);
    }
}
