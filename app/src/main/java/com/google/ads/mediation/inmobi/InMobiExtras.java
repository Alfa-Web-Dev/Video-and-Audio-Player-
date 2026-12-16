package com.google.ads.mediation.inmobi;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class InMobiExtras {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f32545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f32546b;

    public InMobiExtras(@NonNull HashMap<String, String> r3, @NonNull String r4) {
        this.f32545a = r3;
        this.f32546b = r4;
    }

    public String getKeywords() {
        return this.f32546b;
    }

    public HashMap<String, String> getParameterMap() {
        return this.f32545a;
    }
}
