package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(33)
class Api33Impl {
    private Api33Impl() {
    }

    static <T> T getParcelable(Bundle r3, String r4, Class<T> r5) {
        return (T) r3.getParcelable(r4, r5);
    }
}
