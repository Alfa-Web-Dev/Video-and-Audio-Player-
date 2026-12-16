package com.simplemobiletools.filemanager.pro;

import android.content.Context;
import android.os.AsyncTask;
import com.rocks.photosgallery.FileDeleteListener;
import com.rocks.themelibrary.DeleteProgressDialog;
import com.rocks.themelibrary.dbstorage.StorageUtils;
import com.simplemobiletools.commons.models.FileDirItem;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class DeleteFilesAsyncTask extends AsyncTask implements OnDeleteUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f78870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f78871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FileDeleteListener f78872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeleteProgressDialog f78873d;

    public DeleteFilesAsyncTask(Context r3, FileDeleteListener r4, ArrayList r5) {
        this.f78871b = r3;
        this.f78870a = r5;
        this.f78872c = r4;
        DeleteProgressDialog r6 = new DeleteProgressDialog(r3);
        this.f78873d = r6;
        r6.i(this.f78871b.getString(com.rocks.themelibrary.R.string.deleting));
    }

    private void b(ArrayList r5, OnDeleteUpdateListener r6) {
        Iterator r3 = r5.iterator();     // Catch: SecurityException -> L16
        int r4 = 0;
    L3:
        if (r3.hasNext() == false) goto L24;
        File r7 = new File(((FileDirItem) r3.next()).t());     // Catch: SecurityException -> L16
        if (r7.exists() == true) goto L8;
    L11:
        r4 = r4 + 1;     // Catch: SecurityException -> L16
        if (r6 == null) goto L3;
        r6.a(r4, r5.size());     // Catch: SecurityException -> L16
        goto L3
    L8:
        if (r7.isDirectory() == false) goto L10;
        c(r7);     // Catch: SecurityException -> L16
        goto L11
    L10:
        r7.delete();     // Catch: SecurityException -> L16
        d(r7.getPath());     // Catch: SecurityException -> L16
        goto L11
    L24:
        return;
    }

    @Override // com.simplemobiletools.filemanager.pro.OnDeleteUpdateListener
    public void a(int r3, int r4) {
        DeleteProgressDialog r5 = this.f78873d;
        if (r5 == null) goto L6;
        r5.h(r3, r4);
        return;
    }

    void c(File r5) {
        if (r5.isDirectory() == false) goto L12;
        File[] r3 = r5.listFiles();
        if (r3 != null) goto L7;
    L11:
        r5.delete();
        d(r5.getPath());
        goto L12
    L7:
        if (r3.length <= 0) goto L11;
        int r4 = r3.length;
        int r6 = 0;
    L9:
        if (r6 >= r4) goto L12;
        c(r3[r6]);
        r6 = r6 + 1;
    L12:
        r5.delete();
        d(r5.getPath());
    }

    void d(String r3) {
        StorageUtils.scanMediaFile(this.f78871b, r3);
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object[] r3) {
        ArrayList r4 = this.f78870a;
        if (r4 != null) goto L7;
    L5:
        return null;
    L7:
        b(r4, this);     // Catch: Exception -> L6
        goto L5
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object r3) {
        super.onPostExecute(r3);
        FileDeleteListener r4 = this.f78872c;
        if (r4 == null) goto L5;
        r4.r1();
    L5:
        DeleteProgressDialog r5 = this.f78873d;
        if (r5 == null) goto L9;
        r5.c();
        return;
    }
}
