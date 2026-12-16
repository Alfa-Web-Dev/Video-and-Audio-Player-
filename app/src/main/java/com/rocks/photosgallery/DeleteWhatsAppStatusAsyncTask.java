package com.rocks.photosgallery;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.documentfile.provider.DocumentFile;
import com.rocks.themelibrary.dbstorage.MediaScanner;
import com.rocks.themelibrary.ui.AppProgressDialog;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class DeleteWhatsAppStatusAsyncTask extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f72164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f72165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private StatusDeleteListener f72166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppProgressDialog f72167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f72168e;

    public DeleteWhatsAppStatusAsyncTask(Context r3, StatusDeleteListener r4, ArrayList r5, ArrayList r6) {
        this.f72165b = r3;
        this.f72164a = r5;
        this.f72168e = r6;
        this.f72166c = r4;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object[] r6) {
        if (this.f72164a == null) goto L12;
        MediaScanner r7 = new MediaScanner(this.f72165b);
        Iterator r3 = this.f72164a.iterator();     // Catch: Exception -> L13
    L7:
        if (r3.hasNext() == false) goto L12;
        String r4 = (String) r3.next();     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r4) == true) goto L7;
        DocumentFile.fromSingleUri(this.f72165b, Uri.parse(r4)).delete();     // Catch: Exception -> L13
        r7.scan(r4);     // Catch: Exception -> L13
    L12:
        return null;
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object r3) {
        super.onPostExecute(r3);
        AppProgressDialog r4 = this.f72167d;
        if (r4 != null) goto L5;
    L7:
        StatusDeleteListener r5 = this.f72166c;
        if (r5 == null) goto L11;
        r5.x0(this.f72168e);
        return;
    L11:
        return;
    L5:
        if (r4.isShowing() == false) goto L7;
        this.f72167d.dismiss();
        goto L7
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        AppProgressDialog r3 = new AppProgressDialog(this.f72165b);
        this.f72167d = r3;
        r3.setCanceledOnTouchOutside(true);
        this.f72167d.show();
    }
}
