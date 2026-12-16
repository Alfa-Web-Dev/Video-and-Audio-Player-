package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class UtcTimingElement {
    public final String schemeIdUri;
    public final String value;

    public UtcTimingElement(String r3, String r4) {
        this.schemeIdUri = r3;
        this.value = r4;
    }

    public String toString() {
        return this.schemeIdUri + ", " + this.value;
    }
}
