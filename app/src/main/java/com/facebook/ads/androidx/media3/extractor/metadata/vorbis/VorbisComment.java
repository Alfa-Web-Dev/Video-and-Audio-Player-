package com.facebook.ads.androidx.media3.extractor.metadata.vorbis;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1441aQ;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class VorbisComment extends com.facebook.ads.androidx.media3.extractor.metadata.flac.VorbisComment {
    public static final Parcelable.Creator<VorbisComment> CREATOR = null;

    static {
        CREATOR = new C1441aQ();
    }

    public VorbisComment(Parcel r3) {
        super(r3);
    }

    public VorbisComment(String r3, String r4) {
        super(r3, r4);
    }
}
