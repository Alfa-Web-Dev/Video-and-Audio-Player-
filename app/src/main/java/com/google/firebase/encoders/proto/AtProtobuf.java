package com.google.firebase.encoders.proto;

/* JADX INFO: loaded from: classes4.dex */
public final class AtProtobuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f43822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Protobuf.IntEncoding f43823b;

    private static final class ProtobufImpl implements Protobuf {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f43824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Protobuf.IntEncoding f43825c;

        ProtobufImpl(int r3, Protobuf.IntEncoding r4) {
            this.f43824b = r3;
            this.f43825c = r4;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Protobuf) == true) goto L8;
            return false;
        L8:
            Protobuf r6 = (Protobuf) r5;
            if (this.f43824b == r6.tag()) goto L11;
        L13:
            return false;
        L11:
            if (this.f43825c.equals(r6.intEncoding()) == false) goto L13;
            return true;
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f43824b) + (this.f43825c.hashCode() ^ 2041407134);
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public Protobuf.IntEncoding intEncoding() {
            return this.f43825c;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public int tag() {
            return this.f43824b;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f43824b + "intEncoding=" + this.f43825c + ')';
        }
    }

    public AtProtobuf() {
        this.f43823b = Protobuf.IntEncoding.f43827a;
    }

    public static AtProtobuf b() {
        return new AtProtobuf();
    }

    public Protobuf a() {
        return new ProtobufImpl(this.f43822a, this.f43823b);
    }

    public AtProtobuf c(int r3) {
        this.f43822a = r3;
        return this;
    }
}
