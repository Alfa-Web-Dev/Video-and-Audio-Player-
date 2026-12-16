package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;

/* JADX INFO: loaded from: classes3.dex */
@Encodable
public abstract class ProtoEncoderDoNotUse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ProtobufEncoder f33107a = null;

    static {
        f33107a = ProtobufEncoder.a().c(AutoProtoEncoderDoNotUseEncoder.f33031a).b();
    }

    public static byte[] a(Object r3) {
        return f33107a.c(r3);
    }

    public abstract ClientMetrics b();
}
