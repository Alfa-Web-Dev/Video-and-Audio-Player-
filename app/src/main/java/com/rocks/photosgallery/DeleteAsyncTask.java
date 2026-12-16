package com.rocks.photosgallery;

import android.content.Context;
import android.os.AsyncTask;
import com.rocks.photosgallery.utils.Utils;
import com.rocks.themelibrary.ui.AppProgressDialog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DeleteAsyncTask extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f72160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f72161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FileDeleteListener f72162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppProgressDialog f72163d;

    public DeleteAsyncTask(Context r3, FileDeleteListener r4, ArrayList r5) {
        this.f72161b = r3;
        this.f72160a = r5;
        this.f72162c = r4;
    }

    private void a() {
        AppProgressDialog r3 = this.f72163d;     // Catch: Exception -> L8
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isShowing() == false) goto L12;
        this.f72163d.dismiss();     // Catch: Exception -> L8
        return;
    L12:
        return;
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object[] r3) {
        ArrayList r4 = this.f72160a;
        if (r4 != null) goto L7;
    L5:
        return null;
    L7:
        Utils.f(this.f72161b, r4);     // Catch: Exception -> L6
        goto L5
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object r3) {
        super.onPostExecute(r3);
        a();
        FileDeleteListener r4 = this.f72162c;
        if (r4 == null) goto L6;
        r4.r1();
        return;
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        AppProgressDialog r3 = new AppProgressDialog(this.f72161b);
        this.f72163d = r3;
        r3.setCanceledOnTouchOutside(true);
        this.f72163d.show();
    }
}
