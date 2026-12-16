package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
class CrashlyticsFileMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileStore f42108b;

    public CrashlyticsFileMarker(String r3, FileStore r4) {
        this.f42107a = r3;
        this.f42108b = r4;
    }

    private File b() {
        return this.f42108b.g(this.f42107a);
    }

    public boolean a() {
        return b().createNewFile();
    L4:
        e = move-exception;
        Logger.f().e("Error creating marker: " + this.f42107a, e);
        return false;
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
