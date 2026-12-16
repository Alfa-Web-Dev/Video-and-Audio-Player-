package com.rocks.music.notification.inbox;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Dao
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH'¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H'¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH'¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0012H'¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H'¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0004H'¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u0004H'¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u0012H'¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/rocks/music/notification/inbox/InboxDao;", "", "Lcom/rocks/music/notification/inbox/InboxNotification;", "item", "", "j", "(Lcom/rocks/music/notification/inbox/InboxNotification;)J", "", "key", "d", "(Ljava/lang/String;)Lcom/rocks/music/notification/inbox/InboxNotification;", "", "getAll", "()Ljava/util/List;", "category", "g", "(Ljava/lang/String;)Ljava/util/List;", "e", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", "f", "id", "", "read", "", "c", "(JZ)V", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)I", "delete", "(J)V", "olderThan", "a", "keep", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)V", "videoplayer_freeRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InboxDao {
    void a(long r3);

    void b(int r3);

    void c(long r3, boolean r4);

    InboxNotification d(String r3);

    void delete(long r3);

    List e();

    int f();

    List g(String r3);

    List getAll();

    int h(String r3);

    int i();

    long j(InboxNotification r3);
}
