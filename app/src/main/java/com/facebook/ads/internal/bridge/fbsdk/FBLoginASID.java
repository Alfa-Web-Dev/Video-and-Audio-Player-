package com.facebook.ads.internal.bridge.fbsdk;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.facebook.AccessToken;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class FBLoginASID {
    public FBLoginASID() {
    }

    @Nullable
    @SuppressLint({"CatchGeneralException"})
    public static String getFBLoginASID() {
        AccessToken.Companion r3 = AccessToken.Companion;     // Catch: Throwable -> L8
        Object r4 = AccessToken.class.getDeclaredMethod("getCurrentAccessToken", null).invoke(null, null);     // Catch: Throwable -> L8
        if (r4 == null) goto L7;
        return (String) AccessToken.class.getDeclaredMethod("getUserId", null).invoke(r4, null);
    L7:
        return null;
    }
}
