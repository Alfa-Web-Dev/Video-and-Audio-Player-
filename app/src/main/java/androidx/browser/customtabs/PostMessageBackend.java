package androidx.browser.customtabs;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface PostMessageBackend {
    void onDisconnectChannel(Context r3);

    boolean onNotifyMessageChannelReady(Bundle r3);

    boolean onPostMessage(String r3, Bundle r4);
}
