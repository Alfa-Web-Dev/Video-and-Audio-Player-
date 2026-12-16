package com.google.firebase.heartbeatinfo;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class HeartBeatResult {
    public HeartBeatResult() {
    }

    public static HeartBeatResult a(String r3, List r4) {
        return new AutoValue_HeartBeatResult(r3, r4);
    }

    public abstract List b();

    public abstract String c();
}
