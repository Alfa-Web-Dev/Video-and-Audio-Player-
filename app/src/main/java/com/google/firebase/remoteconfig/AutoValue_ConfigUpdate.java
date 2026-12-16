package com.google.firebase.remoteconfig;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class AutoValue_ConfigUpdate extends ConfigUpdate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f44445a;

    AutoValue_ConfigUpdate(Set r3) {
        if (r3 == null) goto L7;
        this.f44445a = r3;
        return;
    L7:
        throw new NullPointerException("Null updatedKeys");
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdate
    public Set b() {
        return this.f44445a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L6;
        return true;
    L6:
        if ((r3 instanceof ConfigUpdate) == true) goto L8;
        return false;
    L8:
        return this.f44445a.equals(((ConfigUpdate) r3).b());
    }

    public int hashCode() {
        return this.f44445a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ConfigUpdate{updatedKeys=" + this.f44445a + "}";
    }
}
