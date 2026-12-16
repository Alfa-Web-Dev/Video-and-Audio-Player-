package marabillas.loremar.lmvideodownloader;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/UrlType;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "Lmarabillas/loremar/lmvideodownloader/Browser;", "Lmarabillas/loremar/lmvideodownloader/Dailymotion;", "Lmarabillas/loremar/lmvideodownloader/Facebook;", "Lmarabillas/loremar/lmvideodownloader/Instagram;", "Lmarabillas/loremar/lmvideodownloader/SnapChat;", "Lmarabillas/loremar/lmvideodownloader/TikTok;", "Lmarabillas/loremar/lmvideodownloader/Twitter;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class UrlType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93938a;

    public /* synthetic */ UrlType(String r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public String a() {
        return this.f93938a;
    }

    private UrlType(String r3) {
        this.f93938a = r3;
    }
}
