package com.google.firebase.installations.remote;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class TokenResult {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract TokenResult a();

        public abstract Builder b(ResponseCode r3);

        public abstract Builder c(String r3);

        public abstract Builder d(long r3);
    }

    public static final enum ResponseCode extends Enum<ResponseCode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ResponseCode f44165a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ResponseCode f44166b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ResponseCode f44167c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ ResponseCode[] f44168d = null;

        static {
            f44165a = new ResponseCode("OK", 0);
            f44166b = new ResponseCode("BAD_CONFIG", 1);
            f44167c = new ResponseCode("AUTH_ERROR", 2);
            f44168d = d();
        }

        private ResponseCode(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ ResponseCode[] d() {
            return new ResponseCode[]{f44165a, f44166b, f44167c};
        }

        public static ResponseCode valueOf(String r3) {
            return (ResponseCode) Enum.valueOf(ResponseCode.class, r3);
        }

        public static ResponseCode[] values() {
            return (ResponseCode[]) f44168d.clone();
        }
    }

    public TokenResult() {
    }

    public static Builder a() {
        return new AutoValue_TokenResult.Builder().d(0);
    }

    public abstract ResponseCode b();

    public abstract String c();

    public abstract long d();
}
