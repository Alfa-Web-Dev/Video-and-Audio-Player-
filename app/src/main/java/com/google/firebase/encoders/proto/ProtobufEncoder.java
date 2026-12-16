package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ProtobufEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f43841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f43842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ObjectEncoder f43843c;

    public static final class Builder implements EncoderConfig<Builder> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ObjectEncoder f43844d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f43845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f43846b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ObjectEncoder f43847c;

        static {
            f43844d = new b();
        }

        public Builder() {
            this.f43845a = new HashMap();
            this.f43846b = new HashMap();
            this.f43847c = f43844d;
        }

        public static /* synthetic */ void a(Object r3, ObjectEncoderContext r4) {
            throw new EncodingException("Couldn't find encoder for type " + r3.getClass().getCanonicalName());
        }

        public ProtobufEncoder b() {
            return new ProtobufEncoder(new HashMap(this.f43845a), new HashMap(this.f43846b), this.f43847c);
        }

        public Builder c(Configurator r3) {
            r3.configure(this);
            return this;
        }

        public Builder d(Class r3, ObjectEncoder r4) {
            this.f43845a.put(r3, r4);
            this.f43846b.remove(r3);
            return this;
        }

        @Override // com.google.firebase.encoders.config.EncoderConfig
        public /* bridge */ /* synthetic */ EncoderConfig registerEncoder(Class r3, ObjectEncoder r4) {
            return d(r3, r4);
        }
    }

    ProtobufEncoder(Map r3, Map r4, ObjectEncoder r5) {
        this.f43841a = r3;
        this.f43842b = r4;
        this.f43843c = r5;
    }

    public static Builder a() {
        return new Builder();
    }

    public void b(Object r5, OutputStream r6) {
        new ProtobufDataEncoderContext(r6, this.f43841a, this.f43842b, this.f43843c).o(r5);
    }

    public byte[] c(Object r3) {
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();
        b(r3, r4);     // Catch: IOException -> L6
    L5:
        return r4.toByteArray();
    }
}
