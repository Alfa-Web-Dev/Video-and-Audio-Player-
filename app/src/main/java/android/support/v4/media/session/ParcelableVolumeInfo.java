package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = null;
    public int audioStream;
    public int controlType;
    public int currentVolume;
    public int maxVolume;
    public int volumeType;

    static {
        CREATOR = new AnonymousClass1();
    }

    public ParcelableVolumeInfo(int r3, int r4, int r5, int r6, int r7) {
        this.volumeType = r3;
        this.audioStream = r4;
        this.controlType = r5;
        this.maxVolume = r6;
        this.currentVolume = r7;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        r3.writeInt(this.volumeType);
        r3.writeInt(this.controlType);
        r3.writeInt(this.maxVolume);
        r3.writeInt(this.currentVolume);
        r3.writeInt(this.audioStream);
    }

    public ParcelableVolumeInfo(Parcel r3) {
        this.volumeType = r3.readInt();
        this.controlType = r3.readInt();
        this.maxVolume = r3.readInt();
        this.currentVolume = r3.readInt();
        this.audioStream = r3.readInt();
    }
}
