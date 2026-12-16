package androidx.media3.exoplayer.dash.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.UriUtil;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class RangedUri {
    private int hashCode;
    public final long length;
    private final String referenceUri;
    public final long start;

    public RangedUri(@Nullable String r3, long r4, long r5) {
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        this.referenceUri = r3;
        this.start = r4;
        this.length = r5;
    }

    @Nullable
    public RangedUri attemptMerge(@Nullable RangedUri r13, String r14) {
        String r3 = resolveUriString(r14);
        RangedUri r4 = null;
        if (r13 != null) goto L5;
    L26:
        return r4;
    L5:
        if (r3.equals(r13.resolveUriString(r14)) == false) goto L26;
        long r5 = this.length;
        long r6 = -1;
        if (r5 == (-1)) goto L17;
        long r7 = this.start;
        if ((r7 + r5) != r13.start) goto L17;
        long r15 = r13.length;
        if (r15 == (-1)) goto L16;
        r6 = r5 + r15;
    L16:
        return new RangedUri(r3, r7, r6);
    L17:
        long r8 = r13.length;
        if (r8 == (-1)) goto L26;
        long r16 = r13.start;
        if ((r16 + r8) != this.start) goto L26;
        if (r5 == (-1)) goto L25;
        r6 = r8 + r5;
    L25:
        r4 = new RangedUri(r3, r16, r6);
        goto L26
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L17:
        return false;
    L8:
        if (RangedUri.class != r7.getClass()) goto L17;
        RangedUri r8 = (RangedUri) r7;
        if (this.start != r8.start) goto L17;
        if (this.length != r8.length) goto L17;
        if (this.referenceUri.equals(r8.referenceUri) == false) goto L17;
        return true;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = ((((527 + ((int) this.start)) * 31) + ((int) this.length)) * 31) + this.referenceUri.hashCode();
    L6:
        return this.hashCode;
    }

    public Uri resolveUri(String r3) {
        return UriUtil.resolveToUri(r3, this.referenceUri);
    }

    public String resolveUriString(String r3) {
        return UriUtil.resolve(r3, this.referenceUri);
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.referenceUri + ", start=" + this.start + ", length=" + this.length + ")";
    }
}
