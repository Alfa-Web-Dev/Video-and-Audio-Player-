package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.ClientMetrics;
import com.google.android.datatransport.runtime.firebase.transport.GlobalMetrics;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.LogSourceMetrics;
import com.google.android.datatransport.runtime.firebase.transport.StorageMetrics;
import com.google.android.datatransport.runtime.firebase.transport.TimeWindow;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f33031a = null;

    private static final class ClientMetricsEncoder implements ObjectEncoder<ClientMetrics> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ClientMetricsEncoder f33032a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f33033b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f33034c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f33035d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f33036e = null;

        static {
            f33032a = new ClientMetricsEncoder();
            f33033b = FieldDescriptor.a("window").b(AtProtobuf.b().c(1).a()).a();
            f33034c = FieldDescriptor.a("logSourceMetrics").b(AtProtobuf.b().c(2).a()).a();
            f33035d = FieldDescriptor.a("globalMetrics").b(AtProtobuf.b().c(3).a()).a();
            f33036e = FieldDescriptor.a("appNamespace").b(AtProtobuf.b().c(4).a()).a();
        }

        private ClientMetricsEncoder() {
        }

        public void a(ClientMetrics r3, ObjectEncoderContext r4) {
            r4.add(f33033b, r3.d());
            r4.add(f33034c, r3.c());
            r4.add(f33035d, r3.b());
            r4.add(f33036e, r3.a());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((ClientMetrics) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class GlobalMetricsEncoder implements ObjectEncoder<GlobalMetrics> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final GlobalMetricsEncoder f33037a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f33038b = null;

        static {
            f33037a = new GlobalMetricsEncoder();
            f33038b = FieldDescriptor.a("storageMetrics").b(AtProtobuf.b().c(1).a()).a();
        }

        private GlobalMetricsEncoder() {
        }

        public void a(GlobalMetrics r3, ObjectEncoderContext r4) {
            r4.add(f33038b, r3.a());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((GlobalMetrics) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class LogEventDroppedEncoder implements ObjectEncoder<LogEventDropped> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final LogEventDroppedEncoder f33039a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f33040b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f33041c = null;

        static {
            f33039a = new LogEventDroppedEncoder();
            f33040b = FieldDescriptor.a("eventsDroppedCount").b(AtProtobuf.b().c(1).a()).a();
            f33041c = FieldDescriptor.a("reason").b(AtProtobuf.b().c(3).a()).a();
        }

        private LogEventDroppedEncoder() {
        }

        public void a(LogEventDropped r4, ObjectEncoderContext r5) {
            r5.add(f33040b, r4.a());
            r5.add(f33041c, r4.b());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((LogEventDropped) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class LogSourceMetricsEncoder implements ObjectEncoder<LogSourceMetrics> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final LogSourceMetricsEncoder f33042a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f33043b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f33044c = null;

        static {
            f33042a = new LogSourceMetricsEncoder();
            f33043b = FieldDescriptor.a("logSource").b(AtProtobuf.b().c(1).a()).a();
            f33044c = FieldDescriptor.a("logEventDropped").b(AtProtobuf.b().c(2).a()).a();
        }

        private LogSourceMetricsEncoder() {
        }

        public void a(LogSourceMetrics r3, ObjectEncoderContext r4) {
            r4.add(f33043b, r3.b());
            r4.add(f33044c, r3.a());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((LogSourceMetrics) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final ProtoEncoderDoNotUseEncoder f33045a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f33046b = null;

        static {
            f33045a = new ProtoEncoderDoNotUseEncoder();
            f33046b = FieldDescriptor.d("clientMetrics");
        }

        private ProtoEncoderDoNotUseEncoder() {
        }

        public void a(ProtoEncoderDoNotUse r3, ObjectEncoderContext r4) {
            r4.add(f33046b, r3.b());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((ProtoEncoderDoNotUse) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class StorageMetricsEncoder implements ObjectEncoder<StorageMetrics> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final StorageMetricsEncoder f33047a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f33048b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f33049c = null;

        static {
            f33047a = new StorageMetricsEncoder();
            f33048b = FieldDescriptor.a("currentCacheSizeBytes").b(AtProtobuf.b().c(1).a()).a();
            f33049c = FieldDescriptor.a("maxCacheSizeBytes").b(AtProtobuf.b().c(2).a()).a();
        }

        private StorageMetricsEncoder() {
        }

        public void a(StorageMetrics r4, ObjectEncoderContext r5) {
            r5.add(f33048b, r4.a());
            r5.add(f33049c, r4.b());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((StorageMetrics) r3, (ObjectEncoderContext) r4);
        }
    }

    private static final class TimeWindowEncoder implements ObjectEncoder<TimeWindow> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final TimeWindowEncoder f33050a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f33051b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f33052c = null;

        static {
            f33050a = new TimeWindowEncoder();
            f33051b = FieldDescriptor.a("startMs").b(AtProtobuf.b().c(1).a()).a();
            f33052c = FieldDescriptor.a("endMs").b(AtProtobuf.b().c(2).a()).a();
        }

        private TimeWindowEncoder() {
        }

        public void a(TimeWindow r4, ObjectEncoderContext r5) {
            r5.add(f33051b, r4.b());
            r5.add(f33052c, r4.a());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((TimeWindow) r3, (ObjectEncoderContext) r4);
        }
    }

    static {
        f33031a = new AutoProtoEncoderDoNotUseEncoder();
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig r3) {
        r3.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.f33045a);
        r3.registerEncoder(ClientMetrics.class, ClientMetricsEncoder.f33032a);
        r3.registerEncoder(TimeWindow.class, TimeWindowEncoder.f33050a);
        r3.registerEncoder(LogSourceMetrics.class, LogSourceMetricsEncoder.f33042a);
        r3.registerEncoder(LogEventDropped.class, LogEventDroppedEncoder.f33039a);
        r3.registerEncoder(GlobalMetrics.class, GlobalMetricsEncoder.f33037a);
        r3.registerEncoder(StorageMetrics.class, StorageMetricsEncoder.f33047a);
    }
}
