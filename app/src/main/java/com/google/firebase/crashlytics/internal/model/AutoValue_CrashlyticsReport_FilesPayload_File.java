package com.google.firebase.crashlytics.internal.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_FilesPayload_File extends CrashlyticsReport.FilesPayload.File {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f42483b;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_FilesPayload_File$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.FilesPayload.File.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f42485b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        public CrashlyticsReport.FilesPayload.File a() {
            String r3 = this.f42484a;
            if (r3 == null) goto L9;
            byte[] r4 = this.f42485b;
            if (r4 == null) goto L9;
            return new AutoValue_CrashlyticsReport_FilesPayload_File(r3, r4, null);
        L9:
            StringBuilder r5 = new StringBuilder();
            if (this.f42484a != null) goto L13;
            r5.append(" filename");
        L13:
            if (this.f42485b != null) goto L16;
            r5.append(" contents");
        L16:
            throw new IllegalStateException("Missing required properties:" + r5);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        public CrashlyticsReport.FilesPayload.File.Builder b(byte[] r3) {
            if (r3 == null) goto L6;
            this.f42485b = r3;
            return this;
        L6:
            throw new NullPointerException("Null contents");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File.Builder
        public CrashlyticsReport.FilesPayload.File.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f42484a = r3;
            return this;
        L6:
            throw new NullPointerException("Null filename");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_FilesPayload_File(String r3, byte[] r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    public byte[] b() {
        return this.f42483b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.FilesPayload.File
    public String c() {
        return this.f42482a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.FilesPayload.File) == false) goto L16;
        CrashlyticsReport.FilesPayload.File r6 = (CrashlyticsReport.FilesPayload.File) r5;
        if (this.f42482a.equals(r6.c()) == false) goto L16;
        byte[] r3 = this.f42483b;
        if ((r6 instanceof AutoValue_CrashlyticsReport_FilesPayload_File) == false) goto L12;
        byte[] r7 = ((AutoValue_CrashlyticsReport_FilesPayload_File) r6).f42483b;
    L14:
        if (Arrays.equals(r3, r7) == false) goto L16;
        return true;
    L12:
        r7 = r6.b();
    L16:
        return false;
    }

    public int hashCode() {
        return ((this.f42482a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f42483b);
    }

    public String toString() {
        return "File{filename=" + this.f42482a + ", contents=" + Arrays.toString(this.f42483b) + "}";
    }

    private AutoValue_CrashlyticsReport_FilesPayload_File(String r3, byte[] r4) {
        this.f42482a = r3;
        this.f42483b = r4;
    }
}
