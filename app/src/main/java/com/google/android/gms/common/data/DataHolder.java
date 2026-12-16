package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorIndexOutOfBoundsException;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.sqlite.CursorWrapper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
@KeepName
@SafeParcelable.Class(creator = "DataHolderCreator", validate = true)
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<DataHolder> CREATOR = null;
    private static final Builder zak = null;

    @SafeParcelable.VersionField(id = 1000)
    final int zaa;
    Bundle zab;
    int[] zac;
    int zad;
    boolean zae;

    @SafeParcelable.Field(getter = "getColumns", id = 1)
    private final String[] zaf;

    @SafeParcelable.Field(getter = "getWindows", id = 2)
    private final CursorWindow[] zag;

    @SafeParcelable.Field(getter = "getStatusCode", id = 3)
    private final int zah;

    @Nullable
    @SafeParcelable.Field(getter = "getMetadata", id = 4)
    private final Bundle zai;
    private boolean zaj;

    @KeepForSdk
    public static class Builder {
        private final String[] zaa;
        private final ArrayList zab;
        private final HashMap zac;

        /* synthetic */ Builder(String[] r3, String r4, byte[] r5) {
            this.zaa = (String[]) Preconditions.checkNotNull(r3);
            this.zab = new ArrayList();
            this.zac = new HashMap();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NonNull
        @KeepForSdk
        public DataHolder build(int r3) {
            return new DataHolder(this, r3, null, 0 == true ? 1 : 0);
        }

        @NonNull
        @KeepForSdk
        public Builder withRow(@NonNull ContentValues r4) {
            Asserts.checkNotNull(r4);
            HashMap r3 = new HashMap(r4.size());
            Iterator<Map.Entry<String, Object>> r5 = r4.valueSet().iterator();
        L4:
            if (r5.hasNext() == false) goto L7;
            Map.Entry<String, Object> r6 = r5.next();
            r3.put(r6.getKey(), r6.getValue());
            goto L4
        L7:
            return zaa(r3);
        }

        @NonNull
        public Builder zaa(@NonNull HashMap r3) {
            Asserts.checkNotNull(r3);
            this.zab.add(r3);
            return this;
        }

        final /* synthetic */ String[] zab() {
            return this.zaa;
        }

        final /* synthetic */ ArrayList zac() {
            return this.zab;
        }

        @NonNull
        @KeepForSdk
        public DataHolder build(int r7, @NonNull Bundle r8) {
            return new DataHolder(this, r7, r8, -1, null);
        }
    }

    static {
        CREATOR = new zad();
        zak = new zab(new String[0], null);
    }

    /* synthetic */ DataHolder(Builder r3, int r4, Bundle r5, byte[] r6) {
        this(r3, r4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    @KeepForSdk
    public static Builder builder(@NonNull String[] r3) {
        return new Builder(r3, null, 0 == true ? 1 : 0);
    }

    @NonNull
    @KeepForSdk
    public static DataHolder empty(int r3) {
        return new DataHolder(zak, r3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int] */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.CursorWindow] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2, types: [android.database.CursorWindow] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    private static CursorWindow[] zae(Builder r21, int r22) {
        String r5 = ")";
        String r6 = "Allocating additional cursor window for large data set (row ";
        boolean r7 = false;
        if (r21.zab().length == 0) goto L5;
        ArrayList r3 = r21.zac();
        int r8 = r3.size();
        CursorWindow r9 = new CursorWindow(false);
        ?? r10 = new ArrayList();
        r10.add(r9);
        r9.setNumColumns(r21.zab().length);
        int r11 = 0;
        boolean r12 = false;
        ?? r13 = r9;
    L7:
        if (r11 >= r8) goto L76;
        boolean r14 = r13.allocRow();     // Catch: RuntimeException -> L15
        ?? r15 = r13;
        if (r14 == true) goto L17;
        StringBuilder r16 = new StringBuilder(String.valueOf(r11).length() + 61);     // Catch: RuntimeException -> L15
        r16.append(r6);     // Catch: RuntimeException -> L15
        r16.append(r11);     // Catch: RuntimeException -> L15
        r16.append(r5);     // Catch: RuntimeException -> L15
        Log.d("DataHolder", r16.toString());     // Catch: RuntimeException -> L15
        CursorWindow r17 = new CursorWindow(r7);     // Catch: RuntimeException -> L15
        r17.setStartPosition(r11);     // Catch: RuntimeException -> L15
        r17.setNumColumns(r21.zab().length);     // Catch: RuntimeException -> L15
        r10.add(r17);     // Catch: RuntimeException -> L15
        boolean r18 = r17.allocRow();     // Catch: RuntimeException -> L15
        r15 = r17;
        if (r18 == true) goto L17;
        Log.e("DataHolder", "Unable to allocate row to hold data.");     // Catch: RuntimeException -> L15
        r10.remove(r17);     // Catch: RuntimeException -> L15
        return (CursorWindow[]) r10.toArray(new CursorWindow[r10.size()]);
    L17:
        Map r19 = (Map) r3.get(r11);     // Catch: RuntimeException -> L15
        boolean r110 = true;
        ?? r20 = r7;
    L81:
    L26:
        e = e;
        boolean r23 = false;
    L71:
        int r4 = r10.size();
        ?? r24 = r23;
    L72:
        if (r24 >= r4) goto L74;
        ((CursorWindow) r10.get(r24)).close();
        r24 = r24 + 1;
        goto L72
    L74:
        throw e;
    L20:
        if (r20 >= r21.zab().length) goto L58;
        if (r110 == false) goto L57;
        String r111 = r21.zab()[r20];     // Catch: RuntimeException -> L26
        ArrayList r112 = r3;
        Object r25 = r19.get(r111);     // Catch: RuntimeException -> L26
        if (r25 != null) goto L28;
        r110 = r15.putNull(r11, r20);     // Catch: RuntimeException -> L26
        String r113 = r5;
    L25:
        String r26 = r6;
    L54:
        r3 = r112;
        r5 = r113;
        r6 = r26;
        r20 = r20 + 1;     // Catch: RuntimeException -> L26
        goto L81
    L28:
        r113 = r5;
        if ((r25 instanceof String) == false) goto L32;
        r110 = r15.putString((String) r25, r11, r20);     // Catch: RuntimeException -> L26
        goto L25
    L32:
        if ((r25 instanceof Long) == false) goto L35;
        r26 = r6;
        boolean r27 = r15.putLong(((Long) r25).longValue(), r11, r20);     // Catch: RuntimeException -> L26
    L34:
        r110 = r27;
        goto L54
    L35:
        r26 = r6;
        if ((r25 instanceof Integer) == false) goto L39;
        r27 = r15.putLong(((Integer) r25).intValue(), r11, r20);     // Catch: RuntimeException -> L26
        goto L34
    L39:
        if ((r25 instanceof Boolean) == false) goto L46;
        if (true == ((Boolean) r25).booleanValue()) goto L43;
        long r28 = 0;
    L44:
        r27 = r15.putLong(r28, r11, r20);     // Catch: RuntimeException -> L26
        goto L34
    L43:
        r28 = 1;
        goto L44
    L46:
        if ((r25 instanceof byte[]) == false) goto L49;
        r27 = r15.putBlob((byte[]) r25, r11, r20);     // Catch: RuntimeException -> L26
        goto L34
    L49:
        if ((r25 instanceof Double) == false) goto L52;
        r27 = r15.putDouble(((Double) r25).doubleValue(), r11, r20);     // Catch: RuntimeException -> L26
        goto L34
    L52:
        if ((r25 instanceof Float) == false) goto L55;
        r27 = r15.putDouble(((Float) r25).floatValue(), r11, r20);     // Catch: RuntimeException -> L26
        goto L34
    L55:
        String r29 = r25.toString();     // Catch: RuntimeException -> L26
        StringBuilder r30 = new StringBuilder((String.valueOf(r111).length() + 32) + r29.length());     // Catch: RuntimeException -> L26
        r30.append("Unsupported object for column ");     // Catch: RuntimeException -> L26
        r30.append(r111);     // Catch: RuntimeException -> L26
        r30.append(": ");     // Catch: RuntimeException -> L26
        r30.append(r29);     // Catch: RuntimeException -> L26
        throw new IllegalArgumentException(r30.toString());     // Catch: RuntimeException -> L26
    L57:
        ArrayList r114 = r3;
        String r115 = r5;
        String r210 = r6;
    L62:
        if (r12 == true) goto L69;
        StringBuilder r31 = new StringBuilder(String.valueOf(r11).length() + 63);     // Catch: RuntimeException -> L26
        r31.append("Couldn't populate window data for row ");     // Catch: RuntimeException -> L26
        r31.append(r11);     // Catch: RuntimeException -> L26
        r31.append(" - allocating new window.");     // Catch: RuntimeException -> L26
        Log.d("DataHolder", r31.toString());     // Catch: RuntimeException -> L26
        r15.freeLastRow();     // Catch: RuntimeException -> L26
        boolean r32 = false;
        boolean r33 = false;
        CursorWindow r34 = new CursorWindow(false);     // Catch: RuntimeException -> L67
        r34.setStartPosition(r11);     // Catch: RuntimeException -> L67
        r34.setNumColumns(r21.zab().length);     // Catch: RuntimeException -> L67
        r10.add(r34);     // Catch: RuntimeException -> L67
        r11 = r11 - 1;     // Catch: RuntimeException -> L67
        ?? r35 = r34;
        r12 = true;
    L66:
        r11 = r11 + 1;     // Catch: RuntimeException -> L67
        r7 = r33;
        r3 = r114;
        r5 = r115;
        r6 = r210;
        r13 = r35;
    L67:
        e = e;
        r23 = r32;
        goto L71
    L69:
        r32 = false;
        throw new zac("Could not add the value to a new CursorWindow. The size of value may be larger than what a CursorWindow can handle.");     // Catch: RuntimeException -> L67
    L58:
        r114 = r3;
        r115 = r5;
        r210 = r6;
        if (r110 == false) goto L62;
        r33 = false;
        r12 = false;
        r35 = r15;
    L15:
        e = e;
        r23 = r7;
        goto L71
    L76:
        return (CursorWindow[]) r10.toArray(new CursorWindow[r10.size()]);
    L5:
        return new CursorWindow[0];
    }

    private final void zaf(String r3, int r4) {
        Bundle r5 = this.zab;
        if (r5 == null) goto L17;
        if (r5.containsKey(r3) == false) goto L17;
        if (isClosed() == true) goto L15;
        if (r4 < 0) goto L13;
        if (r4 >= this.zad) goto L13;
        return;
    L13:
        throw new CursorIndexOutOfBoundsException(r4, this.zad);
    L15:
        throw new IllegalArgumentException("Buffer is closed.");
    L17:
        throw new IllegalArgumentException("No such column: ".concat(String.valueOf(r3)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    public void close() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zae == true) goto L11;
        this.zae = true;     // Catch: Throwable -> L9
        int r3 = 0;
    L6:
        CursorWindow[] r4 = this.zag;     // Catch: Throwable -> L9
        if (r3 >= r4.length) goto L11;
        r4[r3].close();     // Catch: Throwable -> L9
        r3 = r3 + 1;     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);     // Catch: Throwable -> L9
    }

    protected final void finalize() throws Throwable {
    L11:
        th = move-exception;
        super.finalize();
        throw th;
    L4:
        if (this.zaj == true) goto L6;
    L13:
        super.finalize();
        return;
    L6:
        if (this.zag.length <= 0) goto L13;
        if (isClosed() == true) goto L13;
        close();     // Catch: Throwable -> L11
        String r3 = toString();     // Catch: Throwable -> L11
        StringBuilder r5 = new StringBuilder(String.valueOf(r3).length() + 178);     // Catch: Throwable -> L11
        r5.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");     // Catch: Throwable -> L11
        r5.append(r3);     // Catch: Throwable -> L11
        r5.append(")");     // Catch: Throwable -> L11
        Log.e("DataBuffer", r5.toString());     // Catch: Throwable -> L11
        goto L13
    }

    @KeepForSdk
    public boolean getBoolean(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        if (this.zag[r5].getLong(r4, this.zab.getInt(r3)) != 1) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    @KeepForSdk
    public byte[] getByteArray(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        return this.zag[r5].getBlob(r4, this.zab.getInt(r3));
    }

    @KeepForSdk
    public int getCount() {
        return this.zad;
    }

    @KeepForSdk
    public int getInteger(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        return this.zag[r5].getInt(r4, this.zab.getInt(r3));
    }

    @KeepForSdk
    public long getLong(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        return this.zag[r5].getLong(r4, this.zab.getInt(r3));
    }

    @Nullable
    @KeepForSdk
    public Bundle getMetadata() {
        return this.zai;
    }

    @KeepForSdk
    public int getStatusCode() {
        return this.zah;
    }

    @NonNull
    @KeepForSdk
    public String getString(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        return this.zag[r5].getString(r4, this.zab.getInt(r3));
    }

    @KeepForSdk
    public int getWindowIndex(int r4) {
        int r3 = 0;
        if (r4 >= 0) goto L5;
    L7:
        boolean r5 = false;
    L8:
        Preconditions.checkState(r5);
    L9:
        int[] r6 = this.zac;
        int r7 = r6.length;
        if (r3 >= r7) goto L15;
        if (r4 < r6[r3]) goto L13;
        r3 = r3 + 1;
        goto L9
    L13:
        r3 = r3 - 1;
    L15:
        if (r3 == r7) goto L17;
        return r3;
    L17:
        return r3 - 1;
    L5:
        if (r4 >= this.zad) goto L7;
        r5 = true;
        goto L8
    }

    @KeepForSdk
    public boolean hasColumn(@NonNull String r3) {
        return this.zab.containsKey(r3);
    }

    @KeepForSdk
    public boolean hasNull(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        return this.zag[r5].isNull(r4, this.zab.getInt(r3));
    }

    @KeepForSdk
    public boolean isClosed() {
        monitor-enter(this);
        boolean r3 = this.zae;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel r6, int r7) {
        String[] r3 = this.zaf;
        int r4 = SafeParcelWriter.beginObjectHeader(r6);
        SafeParcelWriter.writeStringArray(r6, 1, r3, false);
        SafeParcelWriter.writeTypedArray(r6, 2, this.zag, r7, false);
        SafeParcelWriter.writeInt(r6, 3, getStatusCode());
        SafeParcelWriter.writeBundle(r6, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(r6, 1000, this.zaa);
        SafeParcelWriter.finishObjectHeader(r6, r4);
        if ((r7 & 1) == 0) goto L6;
        close();
        return;
    }

    public final void zaa() {
        this.zab = new Bundle();
        int r3 = 0;
        int r4 = 0;
    L3:
        String[] r5 = this.zaf;
        if (r4 >= r5.length) goto L6;
        this.zab.putInt(r5[r4], r4);
        r4 = r4 + 1;
        goto L3
    L6:
        CursorWindow[] r6 = this.zag;
        this.zac = new int[r6.length];
        int r7 = 0;
    L8:
        if (r3 >= r6.length) goto L10;
        this.zac[r3] = r7;
        r7 = r7 + (r6[r3].getNumRows() - (r7 - r6[r3].getStartPosition()));
        r3 = r3 + 1;
        goto L8
    L10:
        this.zad = r7;
    }

    public final float zab(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        return this.zag[r5].getFloat(r4, this.zab.getInt(r3));
    }

    public final double zac(@NonNull String r3, int r4, int r5) {
        zaf(r3, r4);
        return this.zag[r5].getDouble(r4, this.zab.getInt(r3));
    }

    public final void zad(@NonNull String r3, int r4, int r5, @NonNull CharArrayBuffer r6) {
        zaf(r3, r4);
        this.zag[r5].copyStringToBuffer(r4, this.zab.getInt(r3), r6);
    }

    @SafeParcelable.Constructor
    DataHolder(@SafeParcelable.Param(id = 1000) int r3, @SafeParcelable.Param(id = 1) String[] r4, @SafeParcelable.Param(id = 2) CursorWindow[] r5, @SafeParcelable.Param(id = 3) int r6, @Nullable @SafeParcelable.Param(id = 4) Bundle r7) {
        this.zae = false;
        this.zaj = true;
        this.zaa = r3;
        this.zaf = r4;
        this.zag = r5;
        this.zah = r6;
        this.zai = r7;
    }

    @KeepForSdk
    public DataHolder(@NonNull String[] r3, @NonNull CursorWindow[] r4, int r5, @Nullable Bundle r6) {
        this.zae = false;
        this.zaj = true;
        this.zaa = 1;
        this.zaf = (String[]) Preconditions.checkNotNull(r3);
        this.zag = (CursorWindow[]) Preconditions.checkNotNull(r4);
        this.zah = r5;
        this.zai = r6;
        zaa();
    }

    public DataHolder(@NonNull Cursor r8, int r9, @Nullable Bundle r10) {
        CursorWrapper r3 = new CursorWrapper(r8);
        String[] r11 = r3.getColumnNames();
        ArrayList r4 = new ArrayList();
        int r5 = r3.getCount();     // Catch: Throwable -> L8
        CursorWindow r6 = r3.getWindow();     // Catch: Throwable -> L8
        if (r6 != null) goto L6;
    L10:
        int r7 = 0;
    L11:
        if (r7 >= r5) goto L23;
        if (r3.moveToPosition(r7) == false) goto L23;
        CursorWindow r12 = r3.getWindow();     // Catch: Throwable -> L8
        if (r12 == null) goto L17;
        r12.acquireReference();     // Catch: Throwable -> L8
        r3.setWindow(null);     // Catch: Throwable -> L8
    L19:
        if (r12.getNumRows() == 0) goto L23;
        r4.add(r12);     // Catch: Throwable -> L8
        r7 = r12.getStartPosition() + r12.getNumRows();
        goto L11
    L17:
        r12 = new CursorWindow(false);     // Catch: Throwable -> L8
        r12.setStartPosition(r7);     // Catch: Throwable -> L8
        r3.fillWindow(r7, r12);     // Catch: Throwable -> L8
    L23:
        r3.close();
        this(r11, (CursorWindow[]) r4.toArray(new CursorWindow[r4.size()]), r9, r10);
        return;
    L6:
        if (r6.getStartPosition() != 0) goto L10;
        r6.acquireReference();     // Catch: Throwable -> L8
        r3.setWindow(null);     // Catch: Throwable -> L8
        r4.add(r6);     // Catch: Throwable -> L8
        r7 = r6.getNumRows();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        r3.close();
        throw th;
    }

    private DataHolder(Builder r3, int r4, @Nullable Bundle r5) {
        this(r3.zab(), zae(r3, -1), r4, null);
    }

    /* synthetic */ DataHolder(Builder r3, int r4, Bundle r5, int r6, byte[] r7) {
        this(r3.zab(), zae(r3, -1), r4, r5);
    }
}
