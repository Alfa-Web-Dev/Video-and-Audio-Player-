package com.kotlin.trivialdrive.billingrepo.localdb;

import androidx.room.Dao;
import com.android.billingclient.api.Purchase;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.music.paid.billingstorage.CachedPurchase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Dao
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\bW\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\u00042\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\bH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/kotlin/trivialdrive/billingrepo/localdb/PurchaseDao;", "", "Lcom/rocks/music/paid/billingstorage/CachedPurchase;", "purchase", "", "a", "(Lcom/rocks/music/paid/billingstorage/CachedPurchase;)V", "", "Lcom/android/billingclient/api/Purchase;", "purchases", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([Lcom/android/billingclient/api/Purchase;)V", "c", "(Lcom/android/billingclient/api/Purchase;)V", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PurchaseDao {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class DefaultImpls {
        public static void a(PurchaseDao r4, Purchase... r5) {
            Intrinsics.h(r5, "purchases");
            int r3 = r5.length;
            int r6 = 0;
        L3:
            if (r6 >= r3) goto L5;
            r4.a(new CachedPurchase(r5[r6]));
            r6 = r6 + 1;
            goto L3
        }
    }

    void a(CachedPurchase r3);

    void b(Purchase... r3);

    void c(Purchase r3);
}
