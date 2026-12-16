package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class ClientInfo {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract ClientInfo a();

        public abstract Builder b(AndroidClientInfo r3);

        public abstract Builder c(ClientType r3);
    }

    public static final enum ClientType extends Enum<ClientType> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ClientType f32967b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ClientType f32968c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ ClientType[] f32969d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f32970a;

        static {
            ClientType r3 = new ClientType("UNKNOWN", 0, 0);
            f32967b = r3;
            ClientType r4 = new ClientType("ANDROID_FIREBASE", 1, 23);
            f32968c = r4;
            f32969d = new ClientType[]{r3, r4};
        }

        private ClientType(String r3, int r4, int r5) {
            super(r3, r4);
            this.f32970a = r5;
        }

        public static ClientType valueOf(String r3) {
            return (ClientType) Enum.valueOf(ClientType.class, r3);
        }

        public static ClientType[] values() {
            return (ClientType[]) f32969d.clone();
        }
    }

    public ClientInfo() {
    }

    public static Builder a() {
        return new AutoValue_ClientInfo.Builder();
    }

    public abstract AndroidClientInfo b();

    public abstract ClientType c();
}
