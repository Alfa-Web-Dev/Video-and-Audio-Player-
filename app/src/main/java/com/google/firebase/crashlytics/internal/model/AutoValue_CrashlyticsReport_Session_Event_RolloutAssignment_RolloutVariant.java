package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant extends CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42662b;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f42663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42664b;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant a() {
            String r3 = this.f42663a;
            if (r3 == null) goto L9;
            String r4 = this.f42664b;
            if (r4 == null) goto L9;
            return new AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant(r3, r4, null);
        L9:
            StringBuilder r5 = new StringBuilder();
            if (this.f42663a != null) goto L13;
            r5.append(" rolloutId");
        L13:
            if (this.f42664b != null) goto L16;
            r5.append(" variantId");
        L16:
            throw new IllegalStateException("Missing required properties:" + r5);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder b(String r3) {
            if (r3 == null) goto L6;
            this.f42663a = r3;
            return this;
        L6:
            throw new NullPointerException("Null rolloutId");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder
        public CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.Builder c(String r3) {
            if (r3 == null) goto L6;
            this.f42664b = r3;
            return this;
        L6:
            throw new NullPointerException("Null variantId");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant(String r3, String r4, AnonymousClass1 r5) {
        this(r3, r4);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant
    public String b() {
        return this.f42661a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant
    public String c() {
        return this.f42662b;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant) == false) goto L12;
        CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant r6 = (CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant) r5;
        if (this.f42661a.equals(r6.b()) == false) goto L12;
        if (this.f42662b.equals(r6.c()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return ((this.f42661a.hashCode() ^ 1000003) * 1000003) ^ this.f42662b.hashCode();
    }

    public String toString() {
        return "RolloutVariant{rolloutId=" + this.f42661a + ", variantId=" + this.f42662b + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment_RolloutVariant(String r3, String r4) {
        this.f42661a = r3;
        this.f42662b = r4;
    }
}
