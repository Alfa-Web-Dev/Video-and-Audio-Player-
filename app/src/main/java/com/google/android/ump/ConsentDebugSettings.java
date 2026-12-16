package com.google.android.ump;

import android.content.Context;
import com.google.android.gms.internal.consent_sdk.zzct;
import com.google.android.gms.internal.consent_sdk.zzdb;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ConsentDebugSettings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34944b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f34945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f34946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f34947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f34948d;

        public Builder(Context r3) {
            this.f34945a = new ArrayList();
            this.f34947c = 0;
            this.f34946b = r3.getApplicationContext();
        }

        static /* bridge */ /* synthetic */ int b(Builder r3) {
            return r3.f34947c;
        }

        public ConsentDebugSettings a() {
            boolean r3 = true;
            if (zzdb.zza(true) == true) goto L12;
            if (this.f34945a.contains(zzct.zza(this.f34946b)) == true) goto L12;
            if (this.f34948d == true) goto L12;
            r3 = false;
        L12:
            return new ConsentDebugSettings(r3, this, null);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DebugGeography {
    }

    /* synthetic */ ConsentDebugSettings(boolean r3, Builder r4, zza r5) {
        this.f34943a = r3;
        this.f34944b = Builder.b(r4);
    }

    public int a() {
        return this.f34944b;
    }

    public boolean b() {
        return this.f34943a;
    }
}
