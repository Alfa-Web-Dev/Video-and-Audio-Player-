package com.google.firebase.remoteconfig.interop.rollouts;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class AutoRolloutAssignmentEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f44665a = null;

    private static final class RolloutAssignmentEncoder implements ObjectEncoder<RolloutAssignment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final RolloutAssignmentEncoder f44666a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f44667b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f44668c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f44669d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f44670e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f44671f = null;

        static {
            f44666a = new RolloutAssignmentEncoder();
            f44667b = FieldDescriptor.d("rolloutId");
            f44668c = FieldDescriptor.d("variantId");
            f44669d = FieldDescriptor.d("parameterKey");
            f44670e = FieldDescriptor.d("parameterValue");
            f44671f = FieldDescriptor.d("templateVersion");
        }

        private RolloutAssignmentEncoder() {
        }

        public void a(RolloutAssignment r4, ObjectEncoderContext r5) {
            r5.add(f44667b, r4.d());
            r5.add(f44668c, r4.f());
            r5.add(f44669d, r4.b());
            r5.add(f44670e, r4.c());
            r5.add(f44671f, r4.e());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((RolloutAssignment) r3, (ObjectEncoderContext) r4);
        }
    }

    static {
        f44665a = new AutoRolloutAssignmentEncoder();
    }

    private AutoRolloutAssignmentEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig r3) {
        RolloutAssignmentEncoder r4 = RolloutAssignmentEncoder.f44666a;
        r3.registerEncoder(RolloutAssignment.class, r4);
        r3.registerEncoder(AutoValue_RolloutAssignment.class, r4);
    }
}
