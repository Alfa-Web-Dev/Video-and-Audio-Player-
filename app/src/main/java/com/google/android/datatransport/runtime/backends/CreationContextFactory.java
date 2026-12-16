package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes3.dex */
class CreationContextFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f33143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Clock f33144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Clock f33145c;

    CreationContextFactory(Context r3, Clock r4, Clock r5) {
        this.f33143a = r3;
        this.f33144b = r4;
        this.f33145c = r5;
    }

    CreationContext a(String r4) {
        return CreationContext.a(this.f33143a, this.f33144b, this.f33145c, r4);
    }
}
