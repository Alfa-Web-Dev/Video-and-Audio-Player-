package com.rocks.mycustomthemelibrary.customtheme.Utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ljava/io/File;", "Landroid/graphics/Bitmap;", "a", "(Ljava/io/File;)Landroid/graphics/Bitmap;", "customthemelib_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FileExtensionUtilsFnKt {
    public static final Bitmap a(File r3) {
        Intrinsics.h(r3, "<this>");
        if (r3.getAbsolutePath() != null) goto L5;
        return null;
    L5:
        return BitmapFactory.decodeFile(r3.getAbsolutePath());
    }
}
