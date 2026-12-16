package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class AutoRolloutAssignmentEncoder implements Configurator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Configurator f42207a = null;

    private static final class RolloutAssignmentEncoder implements ObjectEncoder<RolloutAssignment> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final RolloutAssignmentEncoder f42208a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final FieldDescriptor f42209b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final FieldDescriptor f42210c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final FieldDescriptor f42211d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final FieldDescriptor f42212e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final FieldDescriptor f42213f = null;

        static {
            f42208a = new RolloutAssignmentEncoder();
            f42209b = FieldDescriptor.d("rolloutId");
            f42210c = FieldDescriptor.d("parameterKey");
            f42211d = FieldDescriptor.d("parameterValue");
            f42212e = FieldDescriptor.d("variantId");
            f42213f = FieldDescriptor.d("templateVersion");
        }

        private RolloutAssignmentEncoder() {
        }

        public void a(RolloutAssignment r4, ObjectEncoderContext r5) {
            r5.add(f42209b, r4.e());
            r5.add(f42210c, r4.c());
            r5.add(f42211d, r4.d());
            r5.add(f42212e, r4.g());
            r5.add(f42213f, r4.f());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        public /* bridge */ /* synthetic */ void encode(Object r3, Object r4) {
            a((RolloutAssignment) r3, (ObjectEncoderContext) r4);
        }
    }

    static {
        f42207a = new AutoRolloutAssignmentEncoder();
    }

    private AutoRolloutAssignmentEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig r3) {
        RolloutAssignmentEncoder r4 = RolloutAssignmentEncoder.f42208a;
        r3.registerEncoder(RolloutAssignment.class, r4);
        r3.registerEncoder(AutoValue_RolloutAssignment.class, r4);
    }
}
