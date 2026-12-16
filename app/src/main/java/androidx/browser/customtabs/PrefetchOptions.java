package androidx.browser.customtabs;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalPrefetch
public final class PrefetchOptions {
    private static final String KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN = "androidx.browser.customtabs.PrefetchOptions.KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN";
    private static final String KEY_SOURCE_ORIGIN = "androidx.browser.customtabs.PrefetchOptions.KEY_SOURCE_ORIGIN";
    public final boolean requiresAnonymousIpWhenCrossOrigin;
    public final Uri sourceOrigin;

    @ExperimentalPrefetch
    public static final class Builder {
        private boolean mRequiresAnonymousIpWhenCrossOrigin;
        private Uri mSourceOrigin;

        public Builder() {
        }

        public PrefetchOptions build() {
            return new PrefetchOptions(this.mRequiresAnonymousIpWhenCrossOrigin, this.mSourceOrigin);
        }

        public Builder setRequiresAnonymousIpWhenCrossOrigin(boolean r3) {
            this.mRequiresAnonymousIpWhenCrossOrigin = r3;
            return this;
        }

        public Builder setSourceOrigin(Uri r3) {
            this.mSourceOrigin = r3;
            return this;
        }
    }

    PrefetchOptions(boolean r3, Uri r4) {
        this.requiresAnonymousIpWhenCrossOrigin = r3;
        this.sourceOrigin = r4;
    }

    static PrefetchOptions fromBundle(Bundle r3) {
        if (Build.VERSION.SDK_INT < 33) goto L5;
        Uri r4 = (Uri) Api33Impl.getParcelable(r3, KEY_SOURCE_ORIGIN, Uri.class);
    L7:
        return new PrefetchOptions(r3.getBoolean(KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN), r4);
    L5:
        r4 = (Uri) r3.getParcelable(KEY_SOURCE_ORIGIN);
        goto L7
    }

    Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putBoolean(KEY_REQUIRES_ANONYMOUS_IP_WHEN_CROSS_ORIGIN, this.requiresAnonymousIpWhenCrossOrigin);
        Uri r4 = this.sourceOrigin;
        if (r4 == null) goto L5;
        r3.putParcelable(KEY_SOURCE_ORIGIN, r4);
    L5:
        return r3;
    }
}
