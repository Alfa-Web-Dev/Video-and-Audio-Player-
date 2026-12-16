package com.rocks.music.savestatuses;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.documentfile.provider.DocumentFile;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.malmstein.fenster.model.VideoFileInfo;
import com.rocks.themelibrary.DeleteProgressDialog;
import com.rocks.themelibrary.IMovedFilelistener;
import com.rocks.themelibrary.ProgressUpdateListener;
import com.rocks.themelibrary.R;
import com.rocks.themelibrary.dbstorage.StorageUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class HideStatusAsync extends AsyncTask<Void, Void, Void> implements ProgressUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f67705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f67706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IMovedFilelistener f67707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f67708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeleteProgressDialog f67709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f67710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f67711g;

    public HideStatusAsync(Activity r3, ArrayList r4, ArrayList r5, IMovedFilelistener r6) {
        this.f67710f = 0;
        this.f67711g = 0;
        this.f67705a = r3;
        this.f67708d = r5;
        this.f67706b = r4;
        this.f67707c = r6;
        DeleteProgressDialog r7 = new DeleteProgressDialog(r3);
        this.f67709e = r7;
        r7.i(this.f67705a.getString(R.string.moving));
    }

    private File c(Context r8, Uri r9, String r10, ProgressUpdateListener r11) {
        FileInputStream r3 = null;
        if (r9 != null) goto L34;
        return null;
    L34:
        ParcelFileDescriptor r12 = r8.getContentResolver().openFileDescriptor(r9, "r");     // Catch: Throwable -> L26 Exception -> L28
        if (r12 != null) goto L9;
        CommonUtils.g(null);
        CommonUtils.g(null);
        return null;
    L9:
        FileInputStream r13 = new FileInputStream(r12.getFileDescriptor());     // Catch: Throwable -> L26 Exception -> L28
    L36:
        FileOutputStream r14 = new FileOutputStream(r10);     // Catch: Throwable -> L23 Exception -> L25
    L38:
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L18 Exception -> L33
    L13:
        int r5 = r13.read(r4);     // Catch: Throwable -> L18 Exception -> L33
        if (r5 == (-1)) goto L20;
        r14.write(r4, 0, r5);     // Catch: Throwable -> L18 Exception -> L33
        long r6 = this.f67710f + ((long) r5);     // Catch: Throwable -> L18 Exception -> L33
        this.f67710f = r6;     // Catch: Throwable -> L18 Exception -> L33
        if (r11 == null) goto L13;
        r11.a((int) ((r6 * 100) / this.f67711g), 100);     // Catch: Throwable -> L18 Exception -> L33
        goto L13
    L20:
        File r15 = new File(r10);     // Catch: Throwable -> L18 Exception -> L33
        CommonUtils.g(r13);
        CommonUtils.g(r14);
        return r15;
    L18:
        th = th;
    L19:
        r3 = r13;
    L29:
        CommonUtils.g(r3);
        CommonUtils.g(r14);
        throw th;
    L31:
        CommonUtils.g(r13);
        CommonUtils.g(r14);
        return null;
    L25:
        r14 = null;
    L23:
        th = th;
        r14 = null;
    L28:
        r14 = null;
        r13 = null;
    L26:
        th = th;
        r14 = null;
        goto L29
    }

    @Override // com.rocks.themelibrary.ProgressUpdateListener
    public void a(int r3, int r4) {
        DeleteProgressDialog r5 = this.f67709e;
        if (r5 == null) goto L6;
        r5.h(r3, r4);
        return;
    }

    protected Void b(Void... r6) {
        File r7 = StorageUtils.getPrivateVideoStorageDirR();
        Iterator r3 = this.f67706b.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        this.f67711g = DocumentFile.fromSingleUri(this.f67705a, ((VideoFileInfo) r3.next()).uri).length();
        goto L4
    L6:
        int r4 = 0;
    L8:
        if (r4 >= this.f67706b.size()) goto L17;
        Uri r5 = ((VideoFileInfo) this.f67706b.get(r4)).uri;     // Catch: Exception -> L19
        String r8 = r7.getPath() + "/" + StorageUtils.newEncode(StorageUtils.getFileNameFromPath(((VideoFileInfo) this.f67706b.get(r4)).file_path));     // Catch: Exception -> L19
    L14:
        e = move-exception;
        e.printStackTrace();     // Catch: Exception -> L19
        Log.d("@ASHISH", e.toString());     // Catch: Exception -> L19
        goto L16
    L11:
        if (c(this.f67705a, r5, r8, this) == null) goto L16;
        DocumentFile.fromSingleUri(this.f67705a, r5).delete();     // Catch: Exception -> L14
        StorageUtils.scanMediaFile(this.f67705a, r8);     // Catch: Exception -> L14
    L16:
        r4 = r4 + 1;
        goto L8
    L17:
        return null;
    }

    protected void d(Void r3) {
        super.onPostExecute(r3);
        if (this.f67706b == null) goto L5;
        this.f67707c.j0(this.f67708d, false);
    L5:
        DeleteProgressDialog r4 = this.f67709e;
        if (r4 == null) goto L9;
        r4.c();
        return;
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ Void doInBackground(Void[] r3) {
        return b(r3);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(Void r3) {
        d(r3);
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
    }
}
