package com.google.firebase.crashlytics.internal.model;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_CrashlyticsReport_Session_Event_RolloutsState extends CrashlyticsReport.Session.Event.RolloutsState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f42665a;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoValue_CrashlyticsReport_Session_Event_RolloutsState$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class Builder extends CrashlyticsReport.Session.Event.RolloutsState.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List f42666a;

        Builder() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutsState.Builder
        public CrashlyticsReport.Session.Event.RolloutsState a() {
            List r3 = this.f42666a;
            if (r3 == null) goto L7;
            return new AutoValue_CrashlyticsReport_Session_Event_RolloutsState(r3, null);
        L7:
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutsState.Builder
        public CrashlyticsReport.Session.Event.RolloutsState.Builder b(List r3) {
            if (r3 == null) goto L6;
            this.f42666a = r3;
            return this;
        L6:
            throw new NullPointerException("Null rolloutAssignments");
        }
    }

    /* synthetic */ AutoValue_CrashlyticsReport_Session_Event_RolloutsState(List r3, AnonymousClass1 r4) {
        this(r3);
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.Session.Event.RolloutsState
    public List b() {
        return this.f42665a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof CrashlyticsReport.Session.Event.RolloutsState) == true) goto L8;
        return false;
    L8:
        return this.f42665a.equals(((CrashlyticsReport.Session.Event.RolloutsState) r3).b());
    }

    public int hashCode() {
        return this.f42665a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f42665a + "}";
    }

    private AutoValue_CrashlyticsReport_Session_Event_RolloutsState(List r3) {
        this.f42665a = r3;
    }
}
