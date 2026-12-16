package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.time.Clock;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class AutoValue_SchedulerConfig extends SchedulerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Clock f33223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f33224b;

    AutoValue_SchedulerConfig(Clock r3, Map r4) {
        if (r3 == null) goto L11;
        this.f33223a = r3;
        if (r4 == null) goto L9;
        this.f33224b = r4;
        return;
    L9:
        throw new NullPointerException("Null values");
    L11:
        throw new NullPointerException("Null clock");
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Clock e() {
        return this.f33223a;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SchedulerConfig) == false) goto L12;
        SchedulerConfig r6 = (SchedulerConfig) r5;
        if (this.f33223a.equals(r6.e()) == false) goto L12;
        if (this.f33224b.equals(r6.h()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig
    Map h() {
        return this.f33224b;
    }

    public int hashCode() {
        return ((this.f33223a.hashCode() ^ 1000003) * 1000003) ^ this.f33224b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f33223a + ", values=" + this.f33224b + "}";
    }
}
