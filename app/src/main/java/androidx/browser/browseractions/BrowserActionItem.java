package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class BrowserActionItem {
    private final PendingIntent mAction;

    @DrawableRes
    private int mIconId;
    private Uri mIconUri;
    private Runnable mRunnableAction;
    private final String mTitle;

    public BrowserActionItem(String r3, PendingIntent r4, @DrawableRes int r5) {
        this.mTitle = r3;
        this.mAction = r4;
        this.mIconId = r5;
    }

    public PendingIntent getAction() {
        PendingIntent r3 = this.mAction;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Can't call getAction on BrowserActionItem with null action.");
    }

    public int getIconId() {
        return this.mIconId;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Uri getIconUri() {
        return this.mIconUri;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    Runnable getRunnableAction() {
        return this.mRunnableAction;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public BrowserActionItem(String r3, PendingIntent r4, Uri r5) {
        this.mTitle = r3;
        this.mAction = r4;
        this.mIconUri = r5;
    }

    BrowserActionItem(String r3, Runnable r4) {
        this.mTitle = r3;
        this.mAction = null;
        this.mRunnableAction = r4;
    }

    public BrowserActionItem(String r3, PendingIntent r4) {
        this(r3, r4, 0);
    }
}
