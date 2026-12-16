package androidx.browser.trusted;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import androidx.core.content.IntentCompat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TrustedWebActivityIntent {
    private final List<Uri> mFileHandlingUris;
    private final Intent mIntent;
    private final List<Uri> mSharedFileUris;

    TrustedWebActivityIntent(Intent r3, List<Uri> r4, List<Uri> r5) {
        this.mIntent = r3;
        this.mSharedFileUris = r4;
        this.mFileHandlingUris = r5;
    }

    private void grantUriPermissionToProvider(Context r5) {
        Iterator<Uri> r3 = this.mSharedFileUris.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Uri r4 = r3.next();
        r5.grantUriPermission(this.mIntent.getPackage(), r4, 1);
        goto L4
    L6:
        Iterator<Uri> r6 = this.mFileHandlingUris.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        Uri r7 = r6.next();
        r5.grantUriPermission(this.mIntent.getPackage(), r7, 3);
        goto L8
    }

    public FileHandlingData getFileHandlingData() {
        return FileHandlingData.fromBundle(getIntent().getBundleExtra(TrustedWebActivityIntentBuilder.EXTRA_FILE_HANDLING_DATA));
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    public int getLaunchHandlerClientMode() {
        return getIntent().getIntExtra(TrustedWebActivityIntentBuilder.EXTRA_LAUNCH_HANDLER_CLIENT_MODE, 0);
    }

    public Uri getOriginalLaunchUrl() {
        return (Uri) IntentCompat.getParcelableExtra(getIntent(), TrustedWebActivityIntentBuilder.EXTRA_ORIGINAL_LAUNCH_URL, Uri.class);
    }

    public void launchTrustedWebActivity(Context r3) {
        grantUriPermissionToProvider(r3);
        ContextCompat.startActivity(r3, this.mIntent, null);
    }
}
