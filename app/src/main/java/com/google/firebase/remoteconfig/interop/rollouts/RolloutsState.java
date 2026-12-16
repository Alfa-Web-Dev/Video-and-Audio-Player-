package com.google.firebase.remoteconfig.interop.rollouts;

import com.google.auto.value.AutoValue;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class RolloutsState {
    public RolloutsState() {
    }

    public static RolloutsState a(Set r3) {
        return new AutoValue_RolloutsState(r3);
    }

    public abstract Set b();
}
