package marabillas.loremar.lmvideodownloader.browsing_feature;

import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Dao
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\nH'¢\u0006\u0004\b\u000b\u0010\fJG\u0010\u0014\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H'¢\u0006\u0004\b\u0018\u0010\t¨\u0006\u0019"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/browsing_feature/BrowsersTabDao;", "", "Lmarabillas/loremar/lmvideodownloader/browsing_feature/BrowserTabEntity;", "browserTab", "", "f", "(Lmarabillas/loremar/lmvideodownloader/browsing_feature/BrowserTabEntity;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "", "d", "()Ljava/util/List;", "itemId", "", "newPath", "uri", "favicon", "titleWeb", "urlWeb", "e", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I", "a", "(I)I", "c", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BrowsersTabDao {
    int a(int r3);

    int b();

    int c();

    List d();

    int e(int r3, String r4, String r5, String r6, String r7, String r8);

    void f(BrowserTabEntity r3);
}
