package com.google.firebase.installations;

import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes4.dex */
public class FirebaseInstallationsException extends FirebaseException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Status f44088a;

    public static final enum Status extends Enum<Status> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Status f44089a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Status f44090b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Status f44091c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Status[] f44092d = null;

        static {
            f44089a = new Status("BAD_CONFIG", 0);
            f44090b = new Status("UNAVAILABLE", 1);
            f44091c = new Status("TOO_MANY_REQUESTS", 2);
            f44092d = d();
        }

        private Status(String r3, int r4) {
            super(r3, r4);
        }

        private static /* synthetic */ Status[] d() {
            return new Status[]{f44089a, f44090b, f44091c};
        }

        public static Status valueOf(String r3) {
            return (Status) Enum.valueOf(Status.class, r3);
        }

        public static Status[] values() {
            return (Status[]) f44092d.clone();
        }
    }

    public FirebaseInstallationsException(Status r3) {
        this.f44088a = r3;
    }

    public FirebaseInstallationsException(String r3, Status r4) {
        super(r3);
        this.f44088a = r4;
    }
}
