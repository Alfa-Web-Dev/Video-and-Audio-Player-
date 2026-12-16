package marabillas.loremar.lmvideodownloader.homerecentvideo;

import androidx.recyclerview.widget.DiffUtil;
import com.malmstein.fenster.model.VideoFileInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/homerecentvideo/RecentDownloadedDiffUtil;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/malmstein/fenster/model/VideoFileInfo;", "<init>", "()V", "oldItem", "newItem", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/malmstein/fenster/model/VideoFileInfo;Lcom/malmstein/fenster/model/VideoFileInfo;)Z", "a", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentDownloadedDiffUtil extends DiffUtil.ItemCallback<VideoFileInfo> {
    public RecentDownloadedDiffUtil() {
    }

    public boolean a(VideoFileInfo r3, VideoFileInfo r4) {
        Intrinsics.h(r3, "oldItem");
        Intrinsics.h(r4, "newItem");
        return Intrinsics.c(r3, r3);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public /* bridge */ /* synthetic */ boolean areContentsTheSame(VideoFileInfo r3, VideoFileInfo r4) {
        return a(r3, r4);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public /* bridge */ /* synthetic */ boolean areItemsTheSame(VideoFileInfo r3, VideoFileInfo r4) {
        return b(r3, r4);
    }

    public boolean b(VideoFileInfo r3, VideoFileInfo r4) {
        Intrinsics.h(r3, "oldItem");
        Intrinsics.h(r4, "newItem");
        return Intrinsics.c(r3.file_path, r4.file_path);
    }
}
