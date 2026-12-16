package com.google.firebase.remoteconfig;

import com.google.auto.value.AutoValue;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class ConfigUpdate {
    public ConfigUpdate() {
    }

    public static ConfigUpdate a(Set r3) {
        return new AutoValue_ConfigUpdate(r3);
    }

    public abstract Set b();
}
