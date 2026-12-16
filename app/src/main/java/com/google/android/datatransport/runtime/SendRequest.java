package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
abstract class SendRequest {

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        public abstract SendRequest a();

        abstract Builder b(Encoding r3);

        abstract Builder c(Event r3);

        abstract Builder d(Transformer r3);

        public abstract Builder e(TransportContext r3);

        public abstract Builder f(String r3);
    }

    SendRequest() {
    }

    public static Builder a() {
        return new AutoValue_SendRequest.Builder();
    }

    public abstract Encoding b();

    abstract Event c();

    public byte[] d() {
        return (byte[]) e().apply(c().c());
    }

    abstract Transformer e();

    public abstract TransportContext f();

    public abstract String g();
}
