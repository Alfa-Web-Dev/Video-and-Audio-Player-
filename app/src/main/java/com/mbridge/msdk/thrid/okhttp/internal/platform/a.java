package com.mbridge.msdk.thrid.okhttp.internal.platform;

import android.annotation.SuppressLint;
import com.mbridge.msdk.thrid.okhttp.w;
import java.io.IOException;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
class a extends b {
    a(Class<?> r7) {
        super(r7, null, null, null, null);
    }

    private void c(SSLSocket r3) {
        if (j.a(r3) == false) goto L6;
        k.a(r3, true);
        return;
    }

    @Nullable
    public static g h() {
        if (g.f() == true) goto L11;
        return null;
    L11:
        if (b.i() < 29) goto L9;
        return new a(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
    L9:
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.b, com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @SuppressLint({"NewApi"})
    public void a(SSLSocket r3, String r4, List<w> r5) throws IOException {
        c(r3);     // Catch: IllegalArgumentException -> L4
        SSLParameters r6 = r3.getSSLParameters();     // Catch: IllegalArgumentException -> L4
        i.a(r6, (String[]) g.a(r5).toArray(new String[0]));     // Catch: IllegalArgumentException -> L4
        r3.setSSLParameters(r6);     // Catch: IllegalArgumentException -> L4
        return;
    L4:
        e = move-exception;
        throw new IOException("Android internal error", e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.b, com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @Nullable
    public String b(SSLSocket r3) {
        String r4 = h.a(r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.isEmpty() == true) goto L10;
        return r4;
    L10:
        return null;
    }
}
