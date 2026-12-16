package com.google.android.datatransport.runtime.backends;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class BackendResponse {

    public static final enum Status extends Enum<Status> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Status f33138a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Status f33139b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Status f33140c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Status f33141d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Status[] f33142e = null;

        static {
            Status r3 = new Status("OK", 0);
            f33138a = r3;
            Status r4 = new Status("TRANSIENT_ERROR", 1);
            f33139b = r4;
            Status r5 = new Status("FATAL_ERROR", 2);
            f33140c = r5;
            Status r6 = new Status("INVALID_PAYLOAD", 3);
            f33141d = r6;
            f33142e = new Status[]{r3, r4, r5, r6};
        }

        private Status(String r3, int r4) {
            super(r3, r4);
        }

        public static Status valueOf(String r3) {
            return (Status) Enum.valueOf(Status.class, r3);
        }

        public static Status[] values() {
            return (Status[]) f33142e.clone();
        }
    }

    public BackendResponse() {
    }

    public static BackendResponse a() {
        return new AutoValue_BackendResponse(Status.f33140c, -1);
    }

    public static BackendResponse d() {
        return new AutoValue_BackendResponse(Status.f33141d, -1);
    }

    public static BackendResponse e(long r3) {
        return new AutoValue_BackendResponse(Status.f33138a, r3);
    }

    public static BackendResponse f() {
        return new AutoValue_BackendResponse(Status.f33139b, -1);
    }

    public abstract long b();

    public abstract Status c();
}
