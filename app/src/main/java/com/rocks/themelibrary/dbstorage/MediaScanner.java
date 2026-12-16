package com.rocks.themelibrary.dbstorage;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MediaScanner implements MediaScannerConnection.MediaScannerConnectionClient {
    private String[] mCurrentScanPaths;
    private LinkedList<String[]> mLinkedList;
    private MediaScannerConnection mMediaScanConn;
    private int mScanCount;
    private ScannerListener mScannerListener;

    public MediaScanner(Context r3) {
        this.mLinkedList = new LinkedList();
        this.mScanCount = 0;
        this.mMediaScanConn = new MediaScannerConnection(r3.getApplicationContext(), this);
    }

    private void executeOnce() {
        if (isRunning() == false) goto L5;
        return;
    L5:
        if (this.mLinkedList.size() <= 0) goto L9;
        this.mCurrentScanPaths = this.mLinkedList.remove(0);
        this.mMediaScanConn.connect();
        return;
    }

    public boolean isRunning() {
        return this.mMediaScanConn.isConnected();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        String[] r3 = this.mCurrentScanPaths;
        if (r3 == null) goto L11;
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L15;
        String r6 = r3[r5];
        if (TextUtils.isEmpty(r6) == true) goto L10;
        String r7 = MimeTypeMap.getFileExtensionFromUrl(r6);
        String r8 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(r7);
        this.mMediaScanConn.scanFile(r6, r8);
    L10:
        r5 = r5 + 1;
        goto L6
    L15:
        return;
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String r3, Uri r4) {
        ScannerListener r5 = this.mScannerListener;
        if (r5 == null) goto L5;
        r5.oneComplete(r3, r4);
    L5:
        int r6 = this.mScanCount + 1;
        this.mScanCount = r6;
        if (r6 != this.mCurrentScanPaths.length) goto L12;
        this.mMediaScanConn.disconnect();
        ScannerListener r7 = this.mScannerListener;
        if (r7 == null) goto L10;
        r7.allComplete(this.mCurrentScanPaths);
    L10:
        this.mScanCount = 0;
        this.mCurrentScanPaths = null;
        executeOnce();
        return;
    }

    public void scan(String r3) {
        scan(new String[]{r3});
    }

    public void scan(List<String> r3) {
        scan((String[]) r3.toArray(new String[r3.size()]));
    }

    public void scan(String[] r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length <= 0) goto L8;
        this.mLinkedList.add(r3);
        executeOnce();
        return;
    }

    @Deprecated
    public MediaScanner(Context r3, ScannerListener r4) {
        this(r3);
        this.mScannerListener = r4;
    }
}
