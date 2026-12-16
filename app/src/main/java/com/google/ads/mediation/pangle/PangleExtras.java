package com.google.ads.mediation.pangle;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public class PangleExtras {

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f32603a;

        public Builder() {
        }

        public Bundle build() {
            Bundle r3 = new Bundle();
            r3.putString("user_data", this.f32603a);
            return r3;
        }

        public Builder setUserData(String r3) {
            this.f32603a = r3;
            return this;
        }
    }

    static class Keys {
    }

    public PangleExtras() {
    }
}
