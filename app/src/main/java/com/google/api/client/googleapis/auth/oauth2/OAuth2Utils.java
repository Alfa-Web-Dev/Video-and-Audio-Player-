package com.google.api.client.googleapis.auth.oauth2;

import com.google.api.client.util.Beta;
import java.nio.charset.Charset;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class OAuth2Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f35049a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f35050b = null;

    static {
        f35049a = Charset.forName("UTF-8");
        f35050b = Logger.getLogger(OAuth2Utils.class.getName());
    }

    public static String a() {
        return b(SystemEnvironmentProvider.f35051a);
    }

    static String b(SystemEnvironmentProvider r3) {
        String r4 = r3.a("GCE_METADATA_HOST");
        if (r4 != null) goto L5;
        return "http://169.254.169.254";
    L5:
        if (r4.length() == 0) goto L9;
        return "http://".concat(r4);
    L9:
        return new String("http://");
    }
}
