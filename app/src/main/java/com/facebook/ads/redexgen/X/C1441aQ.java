package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.vorbis.VorbisComment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1441aQ implements Parcelable.Creator<VorbisComment> {
    public C1441aQ() {
    }

    private final VorbisComment A00(Parcel r3) {
        return new VorbisComment(r3);
    }

    private final VorbisComment[] A01(int r3) {
        return new VorbisComment[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ VorbisComment createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ VorbisComment[] newArray(int r3) {
        return A01(r3);
    }
}
