package com.yalantis.ucrop.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class AspectRatio implements Parcelable {
    public static final Parcelable.Creator<AspectRatio> CREATOR = null;

    @Nullable
    private final String mAspectRatioTitle;
    private final float mAspectRatioX;
    private final float mAspectRatioY;

    static {
        CREATOR = new AnonymousClass1();
    }

    public AspectRatio(@Nullable String r3, float r4, float r5) {
        this.mAspectRatioTitle = r3;
        this.mAspectRatioX = r4;
        this.mAspectRatioY = r5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public String getAspectRatioTitle() {
        return this.mAspectRatioTitle;
    }

    public float getAspectRatioX() {
        return this.mAspectRatioX;
    }

    public float getAspectRatioY() {
        return this.mAspectRatioY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.mAspectRatioTitle);
        r3.writeFloat(this.mAspectRatioX);
        r3.writeFloat(this.mAspectRatioY);
    }

    protected AspectRatio(Parcel r3) {
        this.mAspectRatioTitle = r3.readString();
        this.mAspectRatioX = r3.readFloat();
        this.mAspectRatioY = r3.readFloat();
    }
}
