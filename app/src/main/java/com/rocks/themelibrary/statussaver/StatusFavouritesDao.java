package com.rocks.themelibrary.statussaver;

import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Dao
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH§@¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u000f\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/rocks/themelibrary/statussaver/StatusFavouritesDao;", "", "Lcom/rocks/themelibrary/statussaver/StatusFavouriteEntity;", "entity", "", "c", "(Lcom/rocks/themelibrary/statussaver/StatusFavouriteEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "path", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paths", "d", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StatusFavouritesDao {
    Object a(Continuation r3);

    Object b(String r3, Continuation r4);

    Object c(StatusFavouriteEntity r3, Continuation r4);

    Object d(List r3, Continuation r4);
}
