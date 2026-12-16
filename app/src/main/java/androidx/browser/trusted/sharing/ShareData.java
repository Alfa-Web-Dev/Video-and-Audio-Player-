package androidx.browser.trusted.sharing;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ShareData {
    public static final String KEY_TEXT = "androidx.browser.trusted.sharing.KEY_TEXT";
    public static final String KEY_TITLE = "androidx.browser.trusted.sharing.KEY_TITLE";
    public static final String KEY_URIS = "androidx.browser.trusted.sharing.KEY_URIS";
    public final String text;
    public final String title;
    public final List<Uri> uris;

    public ShareData(String r3, String r4, List<Uri> r5) {
        this.title = r3;
        this.text = r4;
        this.uris = r5;
    }

    public static ShareData fromBundle(Bundle r4) {
        return new ShareData(r4.getString("androidx.browser.trusted.sharing.KEY_TITLE"), r4.getString("androidx.browser.trusted.sharing.KEY_TEXT"), r4.getParcelableArrayList(KEY_URIS));
    }

    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.title);
        r3.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.text);
        if (this.uris == null) goto L5;
        r3.putParcelableArrayList(KEY_URIS, new ArrayList(this.uris));
    L5:
        return r3;
    }
}
