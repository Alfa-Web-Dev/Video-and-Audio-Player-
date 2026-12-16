package com.google.firebase.installations.remote;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class InstallationResponse {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract InstallationResponse a();

        public abstract Builder b(TokenResult r3);

        public abstract Builder c(String r3);

        public abstract Builder d(String r3);

        public abstract Builder e(ResponseCode r3);

        public abstract Builder f(String r3);
    }

    public static final enum ResponseCode extends Enum<ResponseCode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ResponseCode f44157a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ResponseCode f44158b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ ResponseCode[] f44159c = null;

        static {
            f44157a = new ResponseCode("OK", 0);
            f44158b = new ResponseCode("BAD_CONFIG", 1);
            f44159c = d();
        }

        private ResponseCode(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ ResponseCode[] d() {
            return new ResponseCode[]{f44157a, f44158b};
        }

        public static ResponseCode valueOf(String r3) {
            return (ResponseCode) Enum.valueOf(ResponseCode.class, r3);
        }

        public static ResponseCode[] values() {
            return (ResponseCode[]) f44159c.clone();
        }
    }

    public InstallationResponse() {
    }

    public static Builder a() {
        return new AutoValue_InstallationResponse.Builder();
    }

    public abstract TokenResult b();

    public abstract String c();

    public abstract String d();

    public abstract ResponseCode e();

    public abstract String f();
}
