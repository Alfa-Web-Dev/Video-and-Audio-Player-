package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class UrlLinkFrame extends Id3Frame {
    public static final Parcelable.Creator<UrlLinkFrame> CREATOR = null;
    public final String description;
    public final String url;

    static {
        CREATOR = new AnonymousClass1();
    }

    public UrlLinkFrame(String r3, String r4, String r5) {
        super(r3);
        this.description = r4;
        this.url = r5;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (UrlLinkFrame.class != r5.getClass()) goto L17;
        UrlLinkFrame r6 = (UrlLinkFrame) r5;
        if (this.id.equals(r6.id) == false) goto L17;
        if (Util.areEqual(this.description, r6.description) == false) goto L17;
        if (Util.areEqual(this.url, r6.url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r3 = (this.id.hashCode() + 527) * 31;
        String r4 = this.description;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        String r8 = this.url;
        if (r8 == null) goto L10;
        r5 = r8.hashCode();
    L10:
        return r7 + r5;
    L5:
        r6 = 0;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": url=" + this.url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.id);
        r3.writeString(this.description);
        r3.writeString(this.url);
    }

    UrlLinkFrame(Parcel r3) {
        super(r3.readString());
        this.description = r3.readString();
        this.url = r3.readString();
    }
}
