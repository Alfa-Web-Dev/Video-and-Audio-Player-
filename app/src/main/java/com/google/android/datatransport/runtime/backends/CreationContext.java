package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class CreationContext {
    public CreationContext() {
    }

    public static CreationContext a(Context r3, Clock r4, Clock r5, String r6) {
        return new AutoValue_CreationContext(r3, r4, r5, r6);
    }

    public abstract Context b();

    public abstract String c();

    public abstract Clock d();

    public abstract Clock e();
}
