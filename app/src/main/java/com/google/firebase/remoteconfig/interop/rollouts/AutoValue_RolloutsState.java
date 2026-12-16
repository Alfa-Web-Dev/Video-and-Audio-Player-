package com.google.firebase.remoteconfig.interop.rollouts;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_RolloutsState extends RolloutsState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f44683a;

    AutoValue_RolloutsState(Set r3) {
        if (r3 == null) goto L7;
        this.f44683a = r3;
        return;
    L7:
        throw new NullPointerException("Null rolloutAssignments");
    }

    @Override // com.google.firebase.remoteconfig.interop.rollouts.RolloutsState
    public Set b() {
        return this.f44683a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof RolloutsState) == true) goto L8;
        return false;
    L8:
        return this.f44683a.equals(((RolloutsState) r3).b());
    }

    public int hashCode() {
        return this.f44683a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f44683a + "}";
    }
}
