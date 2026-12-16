package com.rocks.photosgallery.model;

import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class PhotoFileUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final MediaMetadataRetriever f72790a = null;

    static {
        f72790a = new MediaMetadataRetriever();
    }

    public static PhotoBaseFile.FileInfo a(File r8, int r9) {
        BitmapFactory.Options r3 = new BitmapFactory.Options();
        r3.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(r8.getAbsolutePath(), r3);
        int r4 = r3.outHeight;
        return new PhotoBaseFile.FileInfo(r3.outWidth, r4, r8.length(), r9);
    }
}
