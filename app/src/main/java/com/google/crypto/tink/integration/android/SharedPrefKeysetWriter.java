package com.google.crypto.tink.integration.android;

import android.content.SharedPreferences;
import com.google.crypto.tink.KeysetWriter;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.subtle.Hex;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class SharedPrefKeysetWriter implements KeysetWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences.Editor f39055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39056b;

    @Override // com.google.crypto.tink.KeysetWriter
    public void a(Keyset r3) {
        if (this.f39055a.putString(this.f39056b, Hex.b(r3.g())).commit() == false) goto L6;
        return;
    L6:
        throw new IOException("Failed to write to SharedPreferences");
    }
}
