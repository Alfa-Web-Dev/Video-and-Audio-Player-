package com.rocks.music.playlist.playlisttrackloader;

import android.database.AbstractCursor;
import android.database.Cursor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJK\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\n\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020+2\u0006\u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u00101R\u0014\u00103\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00102R.\u00106\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u0001`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R/\u0010:\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u0001`\u000f8\u0006¢\u0006\f\n\u0004\b7\u00105\u001a\u0004\b8\u00109R>\u0010>\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010;j\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u0001`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010=R.\u0010@\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\rj\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u0001`\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00105¨\u0006A"}, d2 = {"Lcom/rocks/music/playlist/playlisttrackloader/SortedCursor;", "Landroid/database/AbstractCursor;", "Landroid/database/Cursor;", "cursor", "", "order", "", "columnName", "", "", "extraData", "<init>", "(Landroid/database/Cursor;[JLjava/lang/String;Ljava/util/List;)V", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "a", "([JLjava/lang/String;Ljava/util/List;)Ljava/util/ArrayList;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "getCount", "()I", "", "getColumnNames", "()[Ljava/lang/String;", "column", "getString", "(I)Ljava/lang/String;", "", "getShort", "(I)S", "getInt", "(I)I", "getLong", "(I)J", "", "getFloat", "(I)F", "", "getDouble", "(I)D", "", "isNull", "(I)Z", "oldPosition", "newPosition", "onMove", "(II)Z", "Landroid/database/Cursor;", "mCursor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/ArrayList;", "mOrderedPositions", "c", "d", "()Ljava/util/ArrayList;", "missingIds", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "mMapCursorPositions", "e", "mExtraData", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class SortedCursor extends AbstractCursor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cursor f67589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f67590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f67591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f67592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f67593e;

    public SortedCursor(Cursor r3, long[] r4, String r5, List r6) {
        Intrinsics.h(r3, "cursor");
        this.f67589a = r3;
        this.f67591c = a(r4, r5, r6);
    }

    private final ArrayList a(long[] r7, String r8, List r9) {
        ArrayList r3 = new ArrayList();
        this.f67590b = new ArrayList(this.f67589a.getCount());
        this.f67593e = new ArrayList();
        this.f67592d = new HashMap(this.f67589a.getCount());
        int r10 = this.f67589a.getColumnIndex(r8);
        if (this.f67589a.moveToFirst() == false) goto L18;
    L4:
        HashMap r4 = this.f67592d;
        Intrinsics.e(r4);
        r4.put(Long.valueOf(this.f67589a.getLong(r10)), Integer.valueOf(this.f67589a.getPosition()));
        if (this.f67589a.moveToNext() == true) goto L4;
        int r11 = 0;
    L7:
        if (r7 == null) goto L17;
        if (r11 >= r7.length) goto L17;
        long r5 = r7[r11];
        HashMap r6 = this.f67592d;
        Intrinsics.e(r6);
        if (r6.containsKey(Long.valueOf(r5)) == false) goto L15;
        ArrayList r12 = this.f67590b;
        Intrinsics.e(r12);
        HashMap r13 = this.f67592d;
        Intrinsics.e(r13);
        r12.add(r13.get(Long.valueOf(r5)));
        HashMap r14 = this.f67592d;
        Intrinsics.e(r14);
        r14.remove(Long.valueOf(r5));
        if (r9 == null) goto L16;
        ArrayList r15 = this.f67593e;
        Intrinsics.e(r15);
        r15.add(r9.get(r11));
    L16:
        r11 = r11 + 1;
        goto L7
    L15:
        r3.add(Long.valueOf(r5));
    L17:
        this.f67589a.moveToFirst();
    L18:
        return r3;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f67589a.close();
        super.close();
    }

    public final ArrayList d() {
        return this.f67591c;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.f67589a.getColumnNames();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        ArrayList r3 = this.f67590b;
        Intrinsics.e(r3);
        return r3.size();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public double getDouble(int r3) {
        return this.f67589a.getDouble(r3);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public float getFloat(int r3) {
        return this.f67589a.getFloat(r3);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getInt(int r3) {
        return this.f67589a.getInt(r3);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public long getLong(int r3) {
        return this.f67589a.getLong(r3);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public short getShort(int r3) {
        return this.f67589a.getShort(r3);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String getString(int r3) {
        return this.f67589a.getString(r3);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean isNull(int r3) {
        return this.f67589a.isNull(r3);
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public boolean onMove(int r3, int r4) {
        if (r4 >= 0) goto L4;
        return false;
    L4:
        if (r4 >= getCount()) goto L9;
        Cursor r5 = this.f67589a;
        ArrayList r6 = this.f67590b;
        Intrinsics.e(r6);
        Object r7 = r6.get(r4);
        Intrinsics.e(r7);
        r5.moveToPosition(((Number) r7).intValue());
        return true;
    L9:
        return false;
    }
}
