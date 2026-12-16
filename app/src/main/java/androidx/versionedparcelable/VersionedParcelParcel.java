package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class VersionedParcelParcel extends VersionedParcel {
    private static final boolean DEBUG = false;
    private static final String TAG = "VersionedParcelParcel";
    private int mCurrentField;
    private final int mEnd;
    private int mFieldId;
    private int mNextRead;
    private final int mOffset;
    private final Parcel mParcel;
    private final SparseIntArray mPositionLookup;
    private final String mPrefix;

    VersionedParcelParcel(Parcel r9) {
        this(r9, r9.dataPosition(), r9.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void closeField() {
        int r3 = this.mCurrentField;
        if (r3 < 0) goto L6;
        int r4 = this.mPositionLookup.get(r3);
        int r5 = this.mParcel.dataPosition();
        int r6 = r5 - r4;
        this.mParcel.setDataPosition(r4);
        this.mParcel.writeInt(r6);
        this.mParcel.setDataPosition(r5);
        return;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel createSubParcel() {
        Parcel r3 = this.mParcel;
        int r4 = r3.dataPosition();
        int r5 = this.mNextRead;
        if (r5 != this.mOffset) goto L6;
        r5 = this.mEnd;
    L6:
        return new VersionedParcelParcel(r3, r4, r5, this.mPrefix + "  ", this.mReadCache, this.mWriteCache, this.mParcelizerCache);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readBoolean() {
        if (this.mParcel.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Bundle readBundle() {
        return this.mParcel.readBundle(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] readByteArray() {
        int r3 = this.mParcel.readInt();
        if (r3 >= 0) goto L6;
        return null;
    L6:
        byte[] r4 = new byte[r3];
        this.mParcel.readByteArray(r4);
        return r4;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence readCharSequence() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.mParcel);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public double readDouble() {
        return this.mParcel.readDouble();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readField(int r5) {
    L3:
        if (this.mNextRead >= this.mEnd) goto L12;
        int r3 = this.mFieldId;
        if (r3 == r5) goto L6;
        if (String.valueOf(r3).compareTo(String.valueOf(r5)) > 0) goto L9;
        this.mParcel.setDataPosition(this.mNextRead);
        int r4 = this.mParcel.readInt();
        this.mFieldId = this.mParcel.readInt();
        this.mNextRead += r4;
        goto L3
    L9:
        return false;
    L6:
        return true;
    L12:
        if (this.mFieldId != r5) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public float readFloat() {
        return this.mParcel.readFloat();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int readInt() {
        return this.mParcel.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public long readLong() {
        return this.mParcel.readLong();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T readParcelable() {
        return (T) this.mParcel.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String readString() {
        return this.mParcel.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public IBinder readStrongBinder() {
        return this.mParcel.readStrongBinder();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void setOutputField(int r3) {
        closeField();
        this.mCurrentField = r3;
        this.mPositionLookup.put(r3, this.mParcel.dataPosition());
        writeInt(0);
        writeInt(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBoolean(boolean r3) {
        this.mParcel.writeInt(r3 ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBundle(Bundle r3) {
        this.mParcel.writeBundle(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] r3) {
        if (r3 == null) goto L5;
        this.mParcel.writeInt(r3.length);
        this.mParcel.writeByteArray(r3);
        return;
    L5:
        this.mParcel.writeInt(-1);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void writeCharSequence(CharSequence r3) {
        TextUtils.writeToParcel(r3, this.mParcel, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeDouble(double r3) {
        this.mParcel.writeDouble(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeFloat(float r3) {
        this.mParcel.writeFloat(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeInt(int r3) {
        this.mParcel.writeInt(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeLong(long r3) {
        this.mParcel.writeLong(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeParcelable(Parcelable r3) {
        this.mParcel.writeParcelable(r3, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeString(String r3) {
        this.mParcel.writeString(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongBinder(IBinder r3) {
        this.mParcel.writeStrongBinder(r3);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongInterface(IInterface r3) {
        this.mParcel.writeStrongInterface(r3);
    }

    private VersionedParcelParcel(Parcel r3, int r4, int r5, String r6, ArrayMap<String, Method> r7, ArrayMap<String, Method> r8, ArrayMap<String, Class> r9) {
        super(r7, r8, r9);
        this.mPositionLookup = new SparseIntArray();
        this.mCurrentField = -1;
        this.mFieldId = -1;
        this.mParcel = r3;
        this.mOffset = r4;
        this.mEnd = r5;
        this.mNextRead = r4;
        this.mPrefix = r6;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] r3, int r4, int r5) {
        if (r3 == null) goto L5;
        this.mParcel.writeInt(r3.length);
        this.mParcel.writeByteArray(r3, r4, r5);
        return;
    L5:
        this.mParcel.writeInt(-1);
    }
}
