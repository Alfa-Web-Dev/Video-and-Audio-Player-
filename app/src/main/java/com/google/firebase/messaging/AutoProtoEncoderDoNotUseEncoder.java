package com.google.firebase.messaging;

import androidx.core.app.NotificationCompat;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: loaded from: classes4.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f44186a = null;

    private static final class MessagingClientEventEncoder implements ObjectEncoder<MessagingClientEvent> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final MessagingClientEventEncoder f44187a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f44188b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f44189c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f44190d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f44191e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f44192f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final FieldDescriptor f44193g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final FieldDescriptor f44194h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final FieldDescriptor f44195i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final FieldDescriptor f44196j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final FieldDescriptor f44197k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final FieldDescriptor f44198l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final FieldDescriptor f44199m = null;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final FieldDescriptor f44200n = null;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final FieldDescriptor f44201o = null;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final FieldDescriptor f44202p = null;

        static {
            f44187a = new MessagingClientEventEncoder();
            f44188b = FieldDescriptor.a("projectNumber").b(AtProtobuf.b().c(1).a()).a();
            f44189c = FieldDescriptor.a("messageId").b(AtProtobuf.b().c(2).a()).a();
            f44190d = FieldDescriptor.a("instanceId").b(AtProtobuf.b().c(3).a()).a();
            f44191e = FieldDescriptor.a("messageType").b(AtProtobuf.b().c(4).a()).a();
            f44192f = FieldDescriptor.a("sdkPlatform").b(AtProtobuf.b().c(5).a()).a();
            f44193g = FieldDescriptor.a("packageName").b(AtProtobuf.b().c(6).a()).a();
            f44194h = FieldDescriptor.a("collapseKey").b(AtProtobuf.b().c(7).a()).a();
            f44195i = FieldDescriptor.a(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY).b(AtProtobuf.b().c(8).a()).a();
            f44196j = FieldDescriptor.a("ttl").b(AtProtobuf.b().c(9).a()).a();
            f44197k = FieldDescriptor.a("topic").b(AtProtobuf.b().c(10).a()).a();
            f44198l = FieldDescriptor.a("bulkId").b(AtProtobuf.b().c(11).a()).a();
            f44199m = FieldDescriptor.a(NotificationCompat.CATEGORY_EVENT).b(AtProtobuf.b().c(12).a()).a();
            f44200n = FieldDescriptor.a("analyticsLabel").b(AtProtobuf.b().c(13).a()).a();
            f44201o = FieldDescriptor.a("campaignId").b(AtProtobuf.b().c(14).a()).a();
            f44202p = FieldDescriptor.a("composerLabel").b(AtProtobuf.b().c(15).a()).a();
        }

        private MessagingClientEventEncoder() {
        }

        public void a(MessagingClientEvent r4, ObjectEncoderContext r5) {
            r5.add(f44188b, r4.l());
            r5.add(f44189c, r4.h());
            r5.add(f44190d, r4.g());
            r5.add(f44191e, r4.i());
            r5.add(f44192f, r4.m());
            r5.add(f44193g, r4.j());
            r5.add(f44194h, r4.d());
            r5.add(f44195i, r4.k());
            r5.add(f44196j, r4.o());
            r5.add(f44197k, r4.n());
            r5.add(f44198l, r4.b());
            r5.add(f44199m, r4.f());
            r5.add(f44200n, r4.a());
            r5.add(f44201o, r4.c());
            r5.add(f44202p, r4.e());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((MessagingClientEvent) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class MessagingClientEventExtensionEncoder implements ObjectEncoder<MessagingClientEventExtension> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final MessagingClientEventExtensionEncoder f44203a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f44204b = null;

        static {
            f44203a = new MessagingClientEventExtensionEncoder();
            f44204b = FieldDescriptor.a("messagingClientEvent").b(AtProtobuf.b().c(1).a()).a();
        }

        private MessagingClientEventExtensionEncoder() {
        }

        public void a(MessagingClientEventExtension r3, ObjectEncoderContext r4) {
            r4.add(f44204b, r3.a());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((MessagingClientEventExtension) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ProtoEncoderDoNotUseEncoder f44205a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f44206b = null;

        static {
            f44205a = new ProtoEncoderDoNotUseEncoder();
            f44206b = FieldDescriptor.d("messagingClientEventExtension");
        }

        private ProtoEncoderDoNotUseEncoder() {
        }

        public void a(ProtoEncoderDoNotUse r3, ObjectEncoderContext r4) {
            r4.add(f44206b, r3.b());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((ProtoEncoderDoNotUse) r3, (ObjectEncoderContext) r4);
        }
    }

    static {
        f44186a = new AutoProtoEncoderDoNotUseEncoder();
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig r3) {
        r3.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.f44205a);
        r3.registerEncoder(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.f44203a);
        r3.registerEncoder(MessagingClientEvent.class, MessagingClientEventEncoder.f44187a);
    }
}
