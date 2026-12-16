package com.rocks.edit;

import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Dao
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/rocks/edit/ImageDao;", "", "", "Lcom/rocks/edit/ImageModal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "imageEntity", "", "a", "(Lcom/rocks/edit/ImageModal;)J", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ImageDao {
    long a(ImageModal r3);

    List b();
}
