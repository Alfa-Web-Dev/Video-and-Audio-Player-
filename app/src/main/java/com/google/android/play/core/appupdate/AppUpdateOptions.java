package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AppUpdateOptions {

    public static abstract class Builder {
        public Builder() {
        }

        public abstract AppUpdateOptions a();

        public abstract Builder b(boolean r3);
    }

    public AppUpdateOptions() {
    }

    public static AppUpdateOptions c(int r3) {
        return d(r3).a();
    }

    public static Builder d(int r3) {
        zzv r4 = new zzv();
        r4.c(r3);
        r4.b(false);
        return r4;
    }

    public abstract boolean a();

    public abstract int b();
}
