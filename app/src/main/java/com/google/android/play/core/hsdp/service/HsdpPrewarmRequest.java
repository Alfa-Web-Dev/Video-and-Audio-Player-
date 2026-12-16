package com.google.android.play.core.hsdp.service;

import android.os.IBinder;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HsdpPrewarmRequest {

    public static abstract class Builder {
        public Builder() {
        }

        public abstract HsdpPrewarmRequest a();

        public abstract Builder b(Map r3);

        public abstract Builder c(String r3);

        public abstract Builder d(String r3);

        public abstract Builder e(IBinder r3);
    }

    public HsdpPrewarmRequest() {
    }

    public static Builder a() {
        zzb r3 = new zzb();
        r3.b(Collections.EMPTY_MAP);
        return r3;
    }

    public abstract Map b();

    public abstract String c();

    public abstract String d();

    public abstract IBinder e();
}
