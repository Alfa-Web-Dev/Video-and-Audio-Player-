package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public final class zzcm extends RuntimeException {
    public zzcm(zzbs r3) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzbe d() {
        return new zzbe(getMessage());
    }
}
