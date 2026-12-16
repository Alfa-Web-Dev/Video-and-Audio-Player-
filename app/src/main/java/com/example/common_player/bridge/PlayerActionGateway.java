package com.example.common_player.bridge;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.malmstein.fenster.model.VideoFileInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJB\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/example/common_player/bridge/PlayerActionGateway;", "", "Landroid/content/Context;", "context", "Lcom/malmstein/fenster/model/VideoFileInfo;", "videoFileInfo", "", "c", "(Landroid/content/Context;Lcom/malmstein/fenster/model/VideoFileInfo;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isFav", "", "onResult", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Lcom/malmstein/fenster/model/VideoFileInfo;Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/FragmentActivity;", "activity", "a", "(Landroidx/fragment/app/FragmentActivity;Lcom/malmstein/fenster/model/VideoFileInfo;)V", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PlayerActionGateway {
    void a(FragmentActivity r3, VideoFileInfo r4);

    void b(Context r3, VideoFileInfo r4, Function1 r5);

    boolean c(Context r3, VideoFileInfo r4);
}
