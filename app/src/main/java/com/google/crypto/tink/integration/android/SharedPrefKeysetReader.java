package com.google.crypto.tink.integration.android;

import android.content.SharedPreferences;
import com.google.crypto.tink.KeysetReader;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.subtle.Hex;
import java.io.CharConversionException;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public final class SharedPrefKeysetReader implements KeysetReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f39053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f39054b;

    private byte[] a() {
        String r3 = this.f39053a.getString(this.f39054b, null);     // Catch: Throwable -> L8
        if (r3 == null) goto L7;
        return Hex.a(r3);
    L7:
        throw new FileNotFoundException(String.format("can't read keyset; the pref value %s does not exist", new Object[]{this.f39054b}));     // Catch: Throwable -> L8
    L9:
        throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", new Object[]{this.f39054b}));
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() {
        return Keyset.d0(a(), ExtensionRegistryLite.b());
    }
}
