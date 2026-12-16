package com.isseiaoki.simplecropview.callback;

import android.graphics.Bitmap;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/isseiaoki/simplecropview/callback/CropCallback;", "Lcom/isseiaoki/simplecropview/callback/Callback;", "Landroid/graphics/Bitmap;", "cropped", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap;)V", "cropLibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CropCallback extends Callback {
    void b(Bitmap r3);
}
