package com.iab.omid.library.mmadbridge.adsession;

import com.iab.omid.library.mmadbridge.utils.c;
import com.iab.omid.library.mmadbridge.utils.g;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class VerificationScriptResource {
    private final URL resourceUrl;
    private final String vendorKey;
    private final String verificationParameters;

    private VerificationScriptResource(String r3, URL r4, String r5) {
        this.vendorKey = r3;
        this.resourceUrl = r4;
        this.verificationParameters = r5;
    }

    public static VerificationScriptResource createVerificationScriptResourceWithParameters(String r3, URL r4, String r5) {
        g.a(r3, "VendorKey is null or empty");
        g.a(r4, "ResourceURL is null");
        g.a(r5, "VerificationParameters is null or empty");
        return new VerificationScriptResource(r3, r4, r5);
    }

    public static VerificationScriptResource createVerificationScriptResourceWithoutParameters(URL r3) {
        g.a(r3, "ResourceURL is null");
        return new VerificationScriptResource(null, r3, null);
    }

    public URL getResourceUrl() {
        return this.resourceUrl;
    }

    public String getVendorKey() {
        return this.vendorKey;
    }

    public String getVerificationParameters() {
        return this.verificationParameters;
    }

    public JSONObject toJsonObject() {
        JSONObject r3 = new JSONObject();
        c.a(r3, "vendorKey", this.vendorKey);
        c.a(r3, "resourceUrl", this.resourceUrl.toString());
        c.a(r3, "verificationParameters", this.verificationParameters);
        return r3;
    }
}
