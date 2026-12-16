package org.chromium.net;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes7.dex */
public final class GURLUtils {

    @VisibleForTesting(otherwise = 3)
    public interface Natives {
        String getOrigin(String r3);
    }

    public GURLUtils() {
    }

    public static String getOrigin(String r3) {
        return GURLUtilsJni.get().getOrigin(r3);
    }
}
