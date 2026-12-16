package com.google.android.datatransport.runtime;

import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class TransportContext {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract TransportContext a();

        public abstract Builder b(String r3);

        public abstract Builder c(byte[] r3);

        public abstract Builder d(Priority r3);
    }

    public TransportContext() {
    }

    public static Builder a() {
        return new AutoValue_TransportContext.Builder().d(Priority.f32813a);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract Priority d();

    public boolean e() {
        if (c() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public TransportContext f(Priority r3) {
        return a().b(b()).d(r3).c(c()).a();
    }

    public final String toString() {
        String r3 = b();
        Priority r4 = d();
        if (c() != null) goto L5;
        String r5 = "";
    L7:
        return String.format("TransportContext(%s, %s, %s)", new Object[]{r3, r4, r5});
    L5:
        r5 = Base64.encodeToString(c(), 2);
        goto L7
    }
}
