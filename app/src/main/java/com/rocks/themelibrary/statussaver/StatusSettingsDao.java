package com.rocks.themelibrary.statussaver;

import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Dao
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/rocks/themelibrary/statussaver/StatusSettingsDao;", "", "", "key", "", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/rocks/themelibrary/statussaver/StatusSettingsEntity;", "setting", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/rocks/themelibrary/statussaver/StatusSettingsEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StatusSettingsDao {
    Object a(String r3, Continuation r4);

    Object b(StatusSettingsEntity r3, Continuation r4);
}
