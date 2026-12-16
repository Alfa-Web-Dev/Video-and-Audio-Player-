package com.loopj.android.http;

import android.util.Log;
import java.security.Security;
import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: classes5.dex */
public class ConscryptSSLProvider {
    public ConscryptSSLProvider() {
    }

    public static void install() {
        Security.insertProviderAt(Conscrypt.newProviderBuilder().build(), 1);     // Catch: NoClassDefFoundError -> L4
        return;
    L4:
        Log.e(AsyncHttpClient.LOG_TAG, "java.lang.NoClassDefFoundError: org.conscrypt.Conscrypt, Please add org.conscrypt.Conscrypt to your dependency");
    }
}
