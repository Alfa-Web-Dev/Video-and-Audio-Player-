package com.rocks.music.asynctask;

import android.os.AsyncTask;
import com.malmstein.fenster.model.RootHelper;
import com.rocks.music.listener.IFilePathLoaderListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FetchVideoPathService extends AsyncTask<Void, Void, List<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f62132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f62133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IFilePathLoaderListener f62134c;

    public FetchVideoPathService(IFilePathLoaderListener r3, String r4) {
        this.f62132a = new ArrayList();
        this.f62133b = r4;
        this.f62134c = r3;
    }

    protected List a(Void... r3) {
        List<String> r4 = RootHelper.getVideoFilesPathList(this.f62133b, false);
        this.f62132a = r4;
        return r4;
    }

    protected void b(List r3) {
        super.onPostExecute(r3);
        this.f62134c.w3(r3);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ List<String> doInBackground(Void[] r3) {
        return a(r3);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(List<String> r3) {
        b(r3);
    }
}
