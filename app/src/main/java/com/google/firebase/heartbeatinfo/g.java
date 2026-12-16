package com.google.firebase.heartbeatinfo;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ OffsetDateTime a(Instant r3, ZoneOffset r4) {
        return r3.atOffset(r4);
    }
}
