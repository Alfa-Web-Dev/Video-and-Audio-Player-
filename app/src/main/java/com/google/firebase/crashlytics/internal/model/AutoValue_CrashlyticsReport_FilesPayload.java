package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_FilesPayload extends CrashlyticsReport.FilesPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f42478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42479b;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.FilesPayload.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f42480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42481b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        public CrashlyticsReport.FilesPayload a() {
            List r3 = this.f42480a;
            if (r3 == null) goto L7;
            return new AutoValue_CrashlyticsReport_FilesPayload(r3, this.f42481b, null);
        L7:
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        public CrashlyticsReport.FilesPayload.Builder b(List r3) {
            if (r3 == null) goto L6;
            this.f42480a = r3;
            return this;
        L6:
            throw new NullPointerException("Null files");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.Builder
        public CrashlyticsReport.FilesPayload.Builder c(String r3) {
            this.f42481b = r3;
            return this;
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_FilesPayload(List r3, String r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload
    public List b() {
        return this.f42478a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload
    public String c() {
        return this.f42479b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.FilesPayload) == false) goto L17;
        CrashlyticsReport.FilesPayload r6 = (CrashlyticsReport.FilesPayload) r5;
        if (this.f42478a.equals(r6.b()) == false) goto L17;
        String r3 = this.f42479b;
        if (r3 != null) goto L15;
        if (r6.c() != null) goto L17;
    L16:
        return true;
    L15:
        if (r3.equals(r6.c()) == true) goto L16;
    L17:
        return false;
    }

    public int hashCode() {
        int r3 = (this.f42478a.hashCode() ^ 1000003) * 1000003;
        String r4 = this.f42479b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 ^ r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public String toString() {
        return "FilesPayload{files=" + this.f42478a + ", orgId=" + this.f42479b + "}";
    }

    private AutoValue_CrashlyticsReport_FilesPayload(List r3, String r4) {
        this.f42478a = r3;
        this.f42479b = r4;
    }
}
