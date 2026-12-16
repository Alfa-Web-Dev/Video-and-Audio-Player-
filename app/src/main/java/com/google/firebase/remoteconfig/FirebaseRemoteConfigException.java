package com.google.firebase.remoteconfig;

import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseRemoteConfigException extends FirebaseException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Code f44460a;

    public static final enum Code extends Enum<Code> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Code f44461b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Code f44462c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Code f44463d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Code f44464e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Code f44465f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ Code[] f44466g = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44467a;

        static {
            f44461b = new Code("UNKNOWN", 0, 0);
            f44462c = new Code("CONFIG_UPDATE_STREAM_ERROR", 1, 1);
            f44463d = new Code("CONFIG_UPDATE_MESSAGE_INVALID", 2, 2);
            f44464e = new Code("CONFIG_UPDATE_NOT_FETCHED", 3, 3);
            f44465f = new Code("CONFIG_UPDATE_UNAVAILABLE", 4, 4);
            f44466g = d();
        }

        private Code(String r3, int r4, int r5) {
            super(r3, r4);
            this.f44467a = r5;
        }

        private static /* synthetic */ Code[] d() {
            return new Code[]{f44461b, f44462c, f44463d, f44464e, f44465f};
        }

        public static Code valueOf(String r3) {
            return (Code) Enum.valueOf(Code.class, r3);
        }

        public static Code[] values() {
            return (Code[]) f44466g.clone();
        }
    }

    public FirebaseRemoteConfigException(String r3) {
        super(r3);
        this.f44460a = Code.f44461b;
    }

    public FirebaseRemoteConfigException(String r3, Throwable r4) {
        super(r3, r4);
        this.f44460a = Code.f44461b;
    }

    public FirebaseRemoteConfigException(String r3, Code r4) {
        super(r3);
        this.f44460a = r4;
    }

    public FirebaseRemoteConfigException(String r3, Throwable r4, Code r5) {
        super(r3, r4);
        this.f44460a = r5;
    }
}
