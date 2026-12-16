package com.google.firebase.platforminfo;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
abstract class LibraryVersion {
    LibraryVersion() {
    }

    static LibraryVersion a(String r3, String r4) {
        return new AutoValue_LibraryVersion(r3, r4);
    }

    public abstract String b();

    public abstract String c();
}
