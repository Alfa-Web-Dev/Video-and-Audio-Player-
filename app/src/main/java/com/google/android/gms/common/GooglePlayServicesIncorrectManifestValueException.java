package com.google.android.gms.common;

import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    public GooglePlayServicesIncorrectManifestValueException(int r4) {
        int r3 = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        int r5 = String.valueOf(r3).length();
        int r6 = r5 + 104;
        StringBuilder r7 = new StringBuilder((r6 + String.valueOf(r4).length()) + 194);
        r7.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
        r7.append(r3);
        r7.append(" but found ");
        r7.append(r4);
        r7.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
        super(r4, r7.toString());
    }
}
