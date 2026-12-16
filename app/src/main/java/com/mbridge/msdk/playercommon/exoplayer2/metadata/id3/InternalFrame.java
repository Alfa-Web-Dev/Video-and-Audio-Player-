package com.mbridge.msdk.playercommon.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = null;
    public static final String ID = "----";
    public final String description;
    public final String domain;
    public final String text;

    static {
        CREATOR = new AnonymousClass1();
    }

    public InternalFrame(String r3, String r4, String r5) {
        super("----");
        this.domain = r3;
        this.description = r4;
        this.text = r5;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (InternalFrame.class != r5.getClass()) goto L17;
        InternalFrame r6 = (InternalFrame) r5;
        if (Util.areEqual(this.description, r6.description) == false) goto L17;
        if (Util.areEqual(this.domain, r6.domain) == false) goto L17;
        if (Util.areEqual(this.text, r6.text) == false) goto L17;
        return true;
    }

    public int hashCode() {
        String r3 = this.domain;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = (r5 + 527) * 31;
        String r7 = this.description;
        if (r7 == null) goto L9;
        int r8 = r7.hashCode();
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.text;
        if (r10 == null) goto L14;
        r4 = r10.hashCode();
    L14:
        return r9 + r4;
    L9:
        r8 = 0;
        goto L10
    L5:
        r5 = 0;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.id + ": domain=" + this.domain + ", description=" + this.description;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.id);
        r3.writeString(this.domain);
        r3.writeString(this.text);
    }

    InternalFrame(Parcel r3) {
        super("----");
        this.domain = (String) Assertions.checkNotNull(r3.readString());
        this.description = (String) Assertions.checkNotNull(r3.readString());
        this.text = (String) Assertions.checkNotNull(r3.readString());
    }
}
