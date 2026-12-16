package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;

/* JADX INFO: loaded from: classes3.dex */
public final class LogEventDropped {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final LogEventDropped f33173c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reason f33175b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f33176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Reason f33177b;

        Builder() {
            this.f33176a = 0;
            this.f33177b = Reason.f33178b;
        }

        public LogEventDropped a() {
            return new LogEventDropped(this.f33176a, this.f33177b);
        }

        public Builder b(long r3) {
            this.f33176a = r3;
            return this;
        }

        public Builder c(Reason r3) {
            this.f33177b = r3;
            return this;
        }
    }

    public static final enum Reason extends Enum<Reason> implements ProtoEnum {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Reason f33178b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Reason f33179c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Reason f33180d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Reason f33181e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Reason f33182f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Reason f33183g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Reason f33184h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final /* synthetic */ Reason[] f33185i = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33186a;

        static {
            Reason r3 = new Reason("REASON_UNKNOWN", 0, 0);
            f33178b = r3;
            Reason r4 = new Reason("MESSAGE_TOO_OLD", 1, 1);
            f33179c = r4;
            Reason r5 = new Reason("CACHE_FULL", 2, 2);
            f33180d = r5;
            Reason r6 = new Reason("PAYLOAD_TOO_BIG", 3, 3);
            f33181e = r6;
            Reason r7 = new Reason("MAX_RETRIES_REACHED", 4, 4);
            f33182f = r7;
            Reason r8 = new Reason("INVALID_PAYLOD", 5, 5);
            f33183g = r8;
            Reason r9 = new Reason("SERVER_ERROR", 6, 6);
            f33184h = r9;
            f33185i = new Reason[]{r3, r4, r5, r6, r7, r8, r9};
        }

        private Reason(String r3, int r4, int r5) {
            super(r3, r4);
            this.f33186a = r5;
        }

        public static Reason valueOf(String r3) {
            return (Reason) Enum.valueOf(Reason.class, r3);
        }

        public static Reason[] values() {
            return (Reason[]) f33185i.clone();
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.f33186a;
        }
    }

    static {
        f33173c = new Builder().a();
    }

    LogEventDropped(long r3, Reason r4) {
        this.f33174a = r3;
        this.f33175b = r4;
    }

    public static Builder c() {
        return new Builder();
    }

    public long a() {
        return this.f33174a;
    }

    public Reason b() {
        return this.f33175b;
    }
}
