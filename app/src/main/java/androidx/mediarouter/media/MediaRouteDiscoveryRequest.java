package androidx.mediarouter.media;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaRouteDiscoveryRequest {
    private static final String KEY_ACTIVE_SCAN = "activeScan";
    private static final String KEY_SELECTOR = "selector";
    private final Bundle mBundle;
    private MediaRouteSelector mSelector;

    public MediaRouteDiscoveryRequest(@NonNull MediaRouteSelector r3, boolean r4) {
        if (r3 == null) goto L7;
        Bundle r5 = new Bundle();
        this.mBundle = r5;
        this.mSelector = r3;
        r5.putBundle(KEY_SELECTOR, r3.asBundle());
        r5.putBoolean(KEY_ACTIVE_SCAN, r4);
        return;
    L7:
        throw new IllegalArgumentException("selector must not be null");
    }

    private void ensureSelector() {
        if (this.mSelector != null) goto L8;
        MediaRouteSelector r3 = MediaRouteSelector.fromBundle(this.mBundle.getBundle(KEY_SELECTOR));
        this.mSelector = r3;
        if (r3 != null) goto L9;
        this.mSelector = MediaRouteSelector.EMPTY;
        return;
    L9:
        return;
    }

    @Nullable
    public static MediaRouteDiscoveryRequest fromBundle(@Nullable Bundle r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        return new MediaRouteDiscoveryRequest(r3);
    }

    @NonNull
    public Bundle asBundle() {
        return this.mBundle;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof MediaRouteDiscoveryRequest) == false) goto L10;
        MediaRouteDiscoveryRequest r5 = (MediaRouteDiscoveryRequest) r4;
        if (getSelector().equals(r5.getSelector()) == false) goto L10;
        if (isActiveScan() != r5.isActiveScan()) goto L10;
        return true;
    L10:
        return false;
    }

    @NonNull
    public MediaRouteSelector getSelector() {
        ensureSelector();
        return this.mSelector;
    }

    public int hashCode() {
        return (getSelector().hashCode() ^ (isActiveScan() ? 1 : 0)) == true ? 1 : 0;
    }

    public boolean isActiveScan() {
        return this.mBundle.getBoolean(KEY_ACTIVE_SCAN);
    }

    public boolean isValid() {
        ensureSelector();
        return this.mSelector.isValid();
    }

    @NonNull
    public String toString() {
        return "DiscoveryRequest{ selector=" + getSelector() + ", activeScan=" + isActiveScan() + ", isValid=" + isValid() + " }";
    }

    private MediaRouteDiscoveryRequest(Bundle r3) {
        this.mBundle = r3;
    }
}
