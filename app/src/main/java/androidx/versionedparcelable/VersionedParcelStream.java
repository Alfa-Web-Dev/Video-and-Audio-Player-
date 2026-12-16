package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
class VersionedParcelStream extends VersionedParcel {
    private static final int TYPE_BOOLEAN = 5;
    private static final int TYPE_BOOLEAN_ARRAY = 6;
    private static final int TYPE_DOUBLE = 7;
    private static final int TYPE_DOUBLE_ARRAY = 8;
    private static final int TYPE_FLOAT = 13;
    private static final int TYPE_FLOAT_ARRAY = 14;
    private static final int TYPE_INT = 9;
    private static final int TYPE_INT_ARRAY = 10;
    private static final int TYPE_LONG = 11;
    private static final int TYPE_LONG_ARRAY = 12;
    private static final int TYPE_NULL = 0;
    private static final int TYPE_STRING = 3;
    private static final int TYPE_STRING_ARRAY = 4;
    private static final int TYPE_SUB_BUNDLE = 1;
    private static final int TYPE_SUB_PERSISTABLE_BUNDLE = 2;
    private static final Charset UTF_16 = null;
    int mCount;
    private DataInputStream mCurrentInput;
    private DataOutputStream mCurrentOutput;
    private FieldBuffer mFieldBuffer;
    private int mFieldId;
    int mFieldSize;
    private boolean mIgnoreParcelables;
    private final DataInputStream mMasterInput;
    private final DataOutputStream mMasterOutput;

    private static class FieldBuffer {
        final DataOutputStream mDataStream;
        private final int mFieldId;
        final ByteArrayOutputStream mOutput;
        private final DataOutputStream mTarget;

        FieldBuffer(int r3, DataOutputStream r4) {
            ByteArrayOutputStream r5 = new ByteArrayOutputStream();
            this.mOutput = r5;
            this.mDataStream = new DataOutputStream(r5);
            this.mFieldId = r3;
            this.mTarget = r4;
        }

        void flushField() throws IOException {
            this.mDataStream.flush();
            int r3 = this.mOutput.size();
            int r4 = this.mFieldId << 16;
            if (r3 < 65535) goto L5;
            int r5 = 65535;
        L6:
            this.mTarget.writeInt(r4 | r5);
            if (r3 < 65535) goto L9;
            this.mTarget.writeInt(r3);
        L9:
            this.mOutput.writeTo(this.mTarget);
            return;
        L5:
            r5 = r3;
            goto L6
        }
    }

    static {
        UTF_16 = Charset.forName("UTF-16");
    }

    public VersionedParcelStream(InputStream r7, OutputStream r8) {
        this(r7, r8, new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private void readObject(int r3, String r4, Bundle r5) {
        switch(r3) {
            case 0: goto L33;
            case 1: goto L31;
            case 2: goto L29;
            case 3: goto L27;
            case 4: goto L25;
            case 5: goto L23;
            case 6: goto L21;
            case 7: goto L19;
            case 8: goto L17;
            case 9: goto L15;
            case 10: goto L13;
            case 11: goto L11;
            case 12: goto L9;
            case 13: goto L7;
            case 14: goto L5;
            default: goto L4;
        };
    L5:
        r5.putFloatArray(r4, readFloatArray());
        return;
    L7:
        r5.putFloat(r4, readFloat());
        return;
    L9:
        r5.putLongArray(r4, readLongArray());
        return;
    L11:
        r5.putLong(r4, readLong());
        return;
    L13:
        r5.putIntArray(r4, readIntArray());
        return;
    L15:
        r5.putInt(r4, readInt());
        return;
    L17:
        r5.putDoubleArray(r4, readDoubleArray());
        return;
    L19:
        r5.putDouble(r4, readDouble());
        return;
    L21:
        r5.putBooleanArray(r4, readBooleanArray());
        return;
    L23:
        r5.putBoolean(r4, readBoolean());
        return;
    L25:
        r5.putStringArray(r4, (String[]) readArray(new String[0]));
        return;
    L27:
        r5.putString(r4, readString());
        return;
    L29:
        r5.putBundle(r4, readBundle());
        return;
    L31:
        r5.putBundle(r4, readBundle());
        return;
    L33:
        r5.putParcelable(r4, null);
        return;
    L4:
        throw new RuntimeException("Unknown type " + r3);
    }

    private void writeObject(Object r4) {
        if (r4 != null) goto L6;
        writeInt(0);
        return;
    L6:
        if ((r4 instanceof Bundle) == false) goto L10;
        writeInt(1);
        writeBundle((Bundle) r4);
        return;
    L10:
        if ((r4 instanceof String) == false) goto L14;
        writeInt(3);
        writeString((String) r4);
        return;
    L14:
        if ((r4 instanceof String[]) == false) goto L18;
        writeInt(4);
        writeArray((String[]) r4);
        return;
    L18:
        if ((r4 instanceof Boolean) == false) goto L22;
        writeInt(5);
        writeBoolean(((Boolean) r4).booleanValue());
        return;
    L22:
        if ((r4 instanceof boolean[]) == false) goto L26;
        writeInt(6);
        writeBooleanArray((boolean[]) r4);
        return;
    L26:
        if ((r4 instanceof Double) == false) goto L30;
        writeInt(7);
        writeDouble(((Double) r4).doubleValue());
        return;
    L30:
        if ((r4 instanceof double[]) == false) goto L34;
        writeInt(8);
        writeDoubleArray((double[]) r4);
        return;
    L34:
        if ((r4 instanceof Integer) == false) goto L38;
        writeInt(9);
        writeInt(((Integer) r4).intValue());
        return;
    L38:
        if ((r4 instanceof int[]) == false) goto L42;
        writeInt(10);
        writeIntArray((int[]) r4);
        return;
    L42:
        if ((r4 instanceof Long) == false) goto L46;
        writeInt(11);
        writeLong(((Long) r4).longValue());
        return;
    L46:
        if ((r4 instanceof long[]) == false) goto L50;
        writeInt(12);
        writeLongArray((long[]) r4);
        return;
    L50:
        if ((r4 instanceof Float) == false) goto L54;
        writeInt(13);
        writeFloat(((Float) r4).floatValue());
        return;
    L54:
        if ((r4 instanceof float[]) == false) goto L58;
        writeInt(14);
        writeFloatArray((float[]) r4);
        return;
    L58:
        throw new IllegalArgumentException("Unsupported type " + r4.getClass());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void closeField() {
        FieldBuffer r3 = this.mFieldBuffer;
        if (r3 != null) goto L15;
        return;
    L15:
    L8:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    L5:
        if (r3.mOutput.size() == 0) goto L10;
        this.mFieldBuffer.flushField();     // Catch: IOException -> L8
    L10:
        this.mFieldBuffer = null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected VersionedParcel createSubParcel() {
        return new VersionedParcelStream(this.mCurrentInput, this.mCurrentOutput, this.mReadCache, this.mWriteCache, this.mParcelizerCache);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean isStream() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readBoolean() {
        return this.mCurrentInput.readBoolean();
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public Bundle readBundle() {
        int r3 = readInt();
        if (r3 >= 0) goto L6;
        return null;
    L6:
        Bundle r4 = new Bundle();
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L9;
        String r6 = readString();
        readObject(readInt(), r6, r4);
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public byte[] readByteArray() {
        int r3 = this.mCurrentInput.readInt();     // Catch: IOException -> L6
        if (r3 <= 0) goto L8;
        byte[] r4 = new byte[r3];     // Catch: IOException -> L6
        this.mCurrentInput.readFully(r4);     // Catch: IOException -> L6
        return r4;
    L8:
        return null;
    L6:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected CharSequence readCharSequence() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public double readDouble() {
        return this.mCurrentInput.readDouble();
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public boolean readField(int r5) {
    L19:
        int r3 = this.mFieldId;     // Catch: IOException -> L18
        if (r3 == r5) goto L5;
        if (String.valueOf(r3).compareTo(String.valueOf(r5)) > 0) goto L9;
        int r4 = this.mCount;     // Catch: IOException -> L18
        int r6 = this.mFieldSize;     // Catch: IOException -> L18
        if (r4 >= r6) goto L13;
        this.mMasterInput.skip(r6 - r4);     // Catch: IOException -> L18
    L13:
        this.mFieldSize = -1;     // Catch: IOException -> L18
        int r7 = this.mMasterInput.readInt();     // Catch: IOException -> L18
        this.mCount = 0;     // Catch: IOException -> L18
        int r8 = r7 & 65535;     // Catch: IOException -> L18
        if (r8 != 65535) goto L16;
        r8 = this.mMasterInput.readInt();     // Catch: IOException -> L18
    L16:
        this.mFieldId = (r7 >> 16) & 65535;     // Catch: IOException -> L18
        this.mFieldSize = r8;     // Catch: IOException -> L18
        goto L19
    L9:
        return false;
    L5:
        return true;
    L18:
        return false;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public float readFloat() {
        return this.mCurrentInput.readFloat();
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public int readInt() {
        return this.mCurrentInput.readInt();
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public long readLong() {
        return this.mCurrentInput.readLong();
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public <T extends Parcelable> T readParcelable() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public String readString() {
        int r3 = this.mCurrentInput.readInt();     // Catch: IOException -> L6
        if (r3 <= 0) goto L8;
        byte[] r4 = new byte[r3];     // Catch: IOException -> L6
        this.mCurrentInput.readFully(r4);     // Catch: IOException -> L6
        return new String(r4, UTF_16);
    L8:
        return null;
    L6:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public IBinder readStrongBinder() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void setOutputField(int r3) {
        closeField();
        FieldBuffer r4 = new FieldBuffer(r3, this.mMasterOutput);
        this.mFieldBuffer = r4;
        this.mCurrentOutput = r4.mDataStream;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void setSerializationFlags(boolean r3, boolean r4) {
        if (r3 == false) goto L6;
        this.mIgnoreParcelables = r4;
        return;
    L6:
        throw new RuntimeException("Serialization of this object is not allowed");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBoolean(boolean r3) {
        this.mCurrentOutput.writeBoolean(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeBundle(Bundle r4) {
        if (r4 == null) goto L10;
        Set<String> r3 = r4.keySet();     // Catch: IOException -> L7
        this.mCurrentOutput.writeInt(r3.size());     // Catch: IOException -> L7
        Iterator<String> r5 = r3.iterator();     // Catch: IOException -> L7
    L5:
        if (r5.hasNext() == false) goto L9;
        String r6 = r5.next();     // Catch: IOException -> L7
        writeString(r6);     // Catch: IOException -> L7
        writeObject(r4.get(r6));     // Catch: IOException -> L7
        goto L5
    L9:
        return;
    L10:
        this.mCurrentOutput.writeInt(-1);     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] r3) {
        if (r3 == null) goto L7;
        this.mCurrentOutput.writeInt(r3.length);     // Catch: IOException -> L5
        this.mCurrentOutput.write(r3);     // Catch: IOException -> L5
        return;
    L7:
        this.mCurrentOutput.writeInt(-1);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected void writeCharSequence(CharSequence r3) {
        if (this.mIgnoreParcelables == false) goto L6;
        return;
    L6:
        throw new RuntimeException("CharSequence cannot be written to an OutputStream");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeDouble(double r3) {
        this.mCurrentOutput.writeDouble(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeFloat(float r3) {
        this.mCurrentOutput.writeFloat(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeInt(int r3) {
        this.mCurrentOutput.writeInt(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeLong(long r3) {
        this.mCurrentOutput.writeLong(r3);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeParcelable(Parcelable r3) {
        if (this.mIgnoreParcelables == false) goto L6;
        return;
    L6:
        throw new RuntimeException("Parcelables cannot be written to an OutputStream");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeString(String r3) {
        if (r3 == null) goto L7;
        byte[] r4 = r3.getBytes(UTF_16);     // Catch: IOException -> L5
        this.mCurrentOutput.writeInt(r4.length);     // Catch: IOException -> L5
        this.mCurrentOutput.write(r4);     // Catch: IOException -> L5
        return;
    L7:
        this.mCurrentOutput.writeInt(-1);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongBinder(IBinder r3) {
        if (this.mIgnoreParcelables == false) goto L6;
        return;
    L6:
        throw new RuntimeException("Binders cannot be written to an OutputStream");
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeStrongInterface(IInterface r3) {
        if (this.mIgnoreParcelables == false) goto L6;
        return;
    L6:
        throw new RuntimeException("Binders cannot be written to an OutputStream");
    }

    private VersionedParcelStream(final InputStream r3, OutputStream r4, ArrayMap<String, Method> r5, ArrayMap<String, Method> r6, ArrayMap<String, Class> r7) {
        super(r5, r6, r7);
        this.mCount = 0;
        this.mFieldId = -1;
        this.mFieldSize = -1;
        DataOutputStream r8 = null;
        if (r3 == null) goto L5;
        DataInputStream r9 = new DataInputStream(new AnonymousClass1(this, r3));
    L6:
        this.mMasterInput = r9;
        if (r4 == null) goto L9;
        r8 = new DataOutputStream(r4);
    L9:
        this.mMasterOutput = r8;
        this.mCurrentInput = r9;
        this.mCurrentOutput = r8;
        return;
    L5:
        r9 = null;
        goto L6
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public void writeByteArray(byte[] r3, int r4, int r5) {
        if (r3 == null) goto L7;
        this.mCurrentOutput.writeInt(r5);     // Catch: IOException -> L5
        this.mCurrentOutput.write(r3, r4, r5);     // Catch: IOException -> L5
        return;
    L7:
        this.mCurrentOutput.writeInt(-1);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        throw new VersionedParcel.ParcelException(e);
    }
}
