package com.google.android.gms.common.data;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@KeepForSdk
@SafeParcelable.Class(creator = "BitmapTeleporterCreator")
public class BitmapTeleporter extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<BitmapTeleporter> CREATOR = null;

    @SafeParcelable.VersionField(id = 1)
    final int zaa;

    @Nullable
    @SafeParcelable.Field(id = 2)
    ParcelFileDescriptor zab;

    @SafeParcelable.Field(id = 3)
    final int zac;

    @Nullable
    private Bitmap zad;
    private boolean zae;
    private File zaf;

    static {
        CREATOR = new zaa();
    }

    @SafeParcelable.Constructor
    BitmapTeleporter(@SafeParcelable.Param(id = 1) int r3, @SafeParcelable.Param(id = 2) ParcelFileDescriptor r4, @SafeParcelable.Param(id = 3) int r5) {
        this.zaa = r3;
        this.zab = r4;
        this.zac = r5;
        this.zad = null;
        this.zae = false;
    }

    private static final void zaa(Closeable r3) {
        r3.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Log.w("BitmapTeleporter", "Could not close stream", e);
    }

    @Nullable
    @KeepForSdk
    public Bitmap get() {
        if (this.zae == true) goto L15;
        DataInputStream r3 = new DataInputStream(new ParcelFileDescriptor.AutoCloseInputStream((ParcelFileDescriptor) Preconditions.checkNotNull(this.zab)));
        byte[] r4 = new byte[r3.readInt()];     // Catch: Throwable -> L7 IOException -> L9
        int r5 = r3.readInt();     // Catch: Throwable -> L7 IOException -> L9
        int r6 = r3.readInt();     // Catch: Throwable -> L7 IOException -> L9
        Bitmap.Config r7 = Bitmap.Config.valueOf(r3.readUTF());     // Catch: Throwable -> L7 IOException -> L9
        r3.read(r4);     // Catch: Throwable -> L7 IOException -> L9
        zaa(r3);
        ByteBuffer r8 = ByteBuffer.wrap(r4);
        Bitmap r9 = Bitmap.createBitmap(r5, r6, r7);
        r9.copyPixelsFromBuffer(r8);
        this.zad = r9;
        this.zae = true;
        goto L15
    L7:
        th = move-exception;
        zaa(r3);
        throw th;
    L9:
        e = move-exception;
        throw new IllegalStateException("Could not read from parcel file descriptor", e);     // Catch: Throwable -> L7
    L15:
        return this.zad;
    }

    @KeepForSdk
    public void release() {
        if (this.zae == true) goto L11;
        ((ParcelFileDescriptor) Preconditions.checkNotNull(this.zab)).close();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        Log.w("BitmapTeleporter", "Could not close PFD", e);
        return;
    }

    @KeepForSdk
    public void setTempDir(@NonNull File r3) {
        if (r3 == null) goto L6;
        this.zaf = r3;
        return;
    L6:
        throw new NullPointerException("Cannot set null temp directory");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r7, int r8) {
        if (this.zab != null) goto L25;
        Bitmap r3 = (Bitmap) Preconditions.checkNotNull(this.zad);
        ByteBuffer r4 = ByteBuffer.allocate(r3.getRowBytes() * r3.getHeight());
        r3.copyPixelsToBuffer(r4);
        byte[] r5 = r4.array();
        File r6 = this.zaf;
        if (r6 == null) goto L24;
        File r9 = File.createTempFile("teleporter", ".tmp", r6);     // Catch: IOException -> L20
        FileOutputStream r10 = new FileOutputStream(r9);     // Catch: FileNotFoundException -> L18
        this.zab = ParcelFileDescriptor.open(r9, 268435456);     // Catch: FileNotFoundException -> L18
        r9.delete();
        DataOutputStream r11 = new DataOutputStream(new BufferedOutputStream(r10));
        r11.writeInt(r5.length);     // Catch: Throwable -> L11 IOException -> L13
        r11.writeInt(r3.getWidth());     // Catch: Throwable -> L11 IOException -> L13
        r11.writeInt(r3.getHeight());     // Catch: Throwable -> L11 IOException -> L13
        r11.writeUTF(r3.getConfig().toString());     // Catch: Throwable -> L11 IOException -> L13
        r11.write(r5);     // Catch: Throwable -> L11 IOException -> L13
        zaa(r11);
        goto L25
    L11:
        th = move-exception;
        zaa(r11);
        throw th;
    L13:
        e = move-exception;
        throw new IllegalStateException("Could not write into unlinked file", e);     // Catch: Throwable -> L11
    L19:
        throw new IllegalStateException("Temporary file is somehow already deleted");
    L20:
        e = move-exception;
        throw new IllegalStateException("Could not create temporary file", e);
    L24:
        throw new IllegalStateException("setTempDir() must be called before writing this object to a parcel");
    L25:
        int r12 = SafeParcelWriter.beginObjectHeader(r7);
        SafeParcelWriter.writeInt(r7, 1, this.zaa);
        ParcelFileDescriptor r13 = this.zab;
        SafeParcelWriter.writeParcelable(r7, 2, r13, r8 | 1, false);
        SafeParcelWriter.writeInt(r7, 3, this.zac);
        SafeParcelWriter.finishObjectHeader(r7, r12);
        this.zab = null;
    }

    @KeepForSdk
    public BitmapTeleporter(@NonNull Bitmap r3) {
        this.zaa = 1;
        this.zab = null;
        this.zac = 0;
        this.zad = r3;
        this.zae = true;
    }
}
