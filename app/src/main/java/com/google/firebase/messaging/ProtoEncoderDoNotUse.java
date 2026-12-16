package com.google.firebase.messaging;

import com.google.firebase.encoders.annotations.Encodable;
import com.google.firebase.encoders.proto.ProtobufEncoder;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;

/* JADX INFO: loaded from: classes4.dex */
@Encodable
public abstract class ProtoEncoderDoNotUse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ProtobufEncoder f44266a = null;

    static {
        f44266a = ProtobufEncoder.a().c(AutoProtoEncoderDoNotUseEncoder.f44186a).b();
    }

    public static byte[] a(Object r3) {
        return f44266a.c(r3);
    }

    public abstract MessagingClientEventExtension b();
}
