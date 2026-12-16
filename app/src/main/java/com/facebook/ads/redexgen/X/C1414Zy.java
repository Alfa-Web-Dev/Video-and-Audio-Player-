package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.CommentFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1414Zy implements Parcelable.Creator<CommentFrame> {
    public C1414Zy() {
    }

    private final CommentFrame A00(Parcel r3) {
        return new CommentFrame(r3);
    }

    private final CommentFrame[] A01(int r3) {
        return new CommentFrame[r3];
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ CommentFrame createFromParcel(Parcel r3) {
        return A00(r3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ CommentFrame[] newArray(int r3) {
        return A01(r3);
    }
}
