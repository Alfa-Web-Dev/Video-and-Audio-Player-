package com.bytedance.sdk.openadsdk.bb.qam;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.muxer.WebmConstants;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class qam implements Cursor {
    int lej;
    String[] nf;
    Map<String, List<String>> qam;

    public qam(Map<String, List<String>> r5) {
        this.lej = 0;
        if (r5 != null) goto L5;
    L13:
        this.qam = new HashMap();
        return;
    L5:
        if (r5.keySet() == null) goto L13;
        this.qam = r5;
        this.nf = (String[]) r5.keySet().toArray(new String[r5.keySet().size()]);     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "B+cjnBfi", 27);
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int r3, CharArrayBuffer r4) {
    }

    @Override // android.database.Cursor
    public void deactivate() {
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int r3) {
        return new byte[0];
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        String[] r3 = this.nf;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.length;
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String r5) {
        String[] r3 = this.nf;
        if (r3 != null) goto L5;
        return -1;
    L5:
        if (r3.length == 0) goto L19;
        int r4 = 0;
    L8:
        String[] r6 = this.nf;
        if (r4 >= r6.length) goto L14;
        if (r5.equals(r6[r4]) == true) goto L12;
        r4 = r4 + 1;
        goto L8
    L12:
        return r4;
    L14:
        return 0;
    L19:
        return -1;
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String r3) throws IllegalArgumentException {
        return 0;
    }

    @Override // android.database.Cursor
    public String getColumnName(int r3) {
        if (r3 < 0) goto L7;
        String[] r4 = this.nf;
        if (r3 < r4.length) goto L6;
        return "";
    L6:
        return r4[r3];
    L7:
        return "";
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.nf;
    }

    @Override // android.database.Cursor
    public int getCount() {
        String[] r3 = this.nf;     // Catch: Exception -> L10
        if (r3 != null) goto L6;
    L12:
        return 0;
    L6:
        if (r3.length == 0) goto L12;
        return this.qam.get(r3[0]).size();
    L10:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5tgypZ9M=", 39);
        return 0;
    }

    @Override // android.database.Cursor
    public double getDouble(int r5) {
        return Double.parseDouble(getString(r5));
    L4:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5sQypa8uF", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
        return 0.0d;
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return null;
    }

    @Override // android.database.Cursor
    public float getFloat(int r5) {
        return Float.parseFloat(getString(r5));
    L4:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5sw+zaNM=", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
        return 0.0f;
    }

    @Override // android.database.Cursor
    public int getInt(int r5) {
        return Integer.parseInt(getString(r5));
    L4:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5vA2o", 195);
        return 0;
    }

    @Override // android.database.Cursor
    public long getLong(int r5) {
        return Long.parseLong(getString(r5));
    L4:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5uQyybg==", 205);
        return 0;
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return null;
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.lej;
    }

    @Override // android.database.Cursor
    public short getShort(int r5) {
        return Short.parseShort(getString(r5));
    L4:
        e = move-exception;
        lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4EErDxS/j+aTb1gw4w=", "du89thauesiS", "XOs5pguze9M=", WebmConstants.MkvEbmlElement.PIXEL_HEIGHT);
        return 0;
    }

    @Override // android.database.Cursor
    public String getString(int r3) {
        if (r3 >= 0) goto L4;
        return "";
    L4:
        if (r3 < getColumnCount()) goto L7;
        return "";
    L7:
        return this.qam.get(this.nf[r3]).get(getPosition());
    }

    @Override // android.database.Cursor
    public int getType(int r3) {
        return 0;
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return false;
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        if (this.lej != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        if (this.lej != (getCount() - 1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.database.Cursor
    public boolean isNull(int r3) {
        if (getString(r3) != null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.database.Cursor
    public boolean move(int r3) {
        if ((this.lej + r3) < getCount()) goto L6;
        return false;
    L6:
        this.lej += r3;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        if (getCount() > 0) goto L5;
        return false;
    L5:
        this.lej = 0;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        if (getCount() > 0) goto L5;
        return false;
    L5:
        this.lej = this.qam.get(this.nf[0]).size() - 1;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        if ((this.lej + 1) < getCount()) goto L6;
        return false;
    L6:
        this.lej++;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int r3) {
        if (r3 < getCount()) goto L6;
        return false;
    L6:
        this.lej = r3;
        return true;
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        int r3 = this.lej;
        if ((r3 - 1) >= 0) goto L6;
        return false;
    L6:
        this.lej = r3 - 1;
        return true;
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver r3) {
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver r3) {
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return false;
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle r3) {
        return null;
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle r3) {
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver r3, Uri r4) {
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver r3) {
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver r3) {
    }
}
