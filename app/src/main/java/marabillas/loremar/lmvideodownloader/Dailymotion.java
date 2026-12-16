package marabillas.loremar.lmvideodownloader;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/Dailymotion;", "Lmarabillas/loremar/lmvideodownloader/UrlType;", "", "url", "<init>", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Dailymotion extends UrlType {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f93668b;

    public Dailymotion(String r3) {
        Intrinsics.h(r3, "url");
        super(r3, null);
        this.f93668b = r3;
    }

    @Override // marabillas.loremar.lmvideodownloader.UrlType
    public String a() {
        return this.f93668b;
    }
}
