package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class AndroidClientInfo {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract AndroidClientInfo a();

        public abstract Builder b(String r3);

        public abstract Builder c(String r3);

        public abstract Builder d(String r3);

        public abstract Builder e(String r3);

        public abstract Builder f(String r3);

        public abstract Builder g(String r3);

        public abstract Builder h(String r3);

        public abstract Builder i(String r3);

        public abstract Builder j(String r3);

        public abstract Builder k(String r3);

        public abstract Builder l(String r3);

        public abstract Builder m(Integer r3);
    }

    public AndroidClientInfo() {
    }

    public static Builder a() {
        return new AutoValue_AndroidClientInfo.Builder();
    }

    public abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract String g();

    public abstract String h();

    public abstract String i();

    public abstract String j();

    public abstract String k();

    public abstract String l();

    public abstract Integer m();
}
