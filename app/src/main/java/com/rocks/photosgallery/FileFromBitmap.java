package com.rocks.photosgallery;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import com.rocks.themelibrary.CoroutineThread;
import com.rocks.themelibrary.dbstorage.MediaScanner;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class FileFromBitmap extends CoroutineThread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f72169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Bitmap f72170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    File f72171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PhotoCaptureListener f72172d;

    public interface PhotoCaptureListener {
        void M(File r3);
    }

    public FileFromBitmap(Bitmap r3, Context r4, PhotoCaptureListener r5) {
        this.f72170b = r3;
        this.f72169a = r4;
        this.f72172d = r5;
    }

    @Override // com.rocks.themelibrary.CoroutineThread
    public void doInBackground() {
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        this.f72170b.compress(Bitmap.CompressFormat.JPEG, 100, r3);
        this.f72171c = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + File.separator + "IMG_" + System.currentTimeMillis() + ".jpg");
        FileOutputStream r4 = new FileOutputStream(this.f72171c);     // Catch: IOException -> L5
        r4.write(r3.toByteArray());     // Catch: IOException -> L5
        r4.flush();     // Catch: IOException -> L5
        r4.close();     // Catch: IOException -> L5
        new MediaScanner(this.f72169a).scan(this.f72171c.getAbsolutePath());     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.rocks.themelibrary.CoroutineThread
    public void onPostExecute() {
        if (this.f72169a == null) goto L10;
        File r3 = this.f72171c;
        if (r3 == null) goto L11;
        PhotoCaptureListener r4 = this.f72172d;
        if (r4 == null) goto L12;
        r4.M(r3);
        return;
    L12:
        return;
    L11:
        return;
    }
}
