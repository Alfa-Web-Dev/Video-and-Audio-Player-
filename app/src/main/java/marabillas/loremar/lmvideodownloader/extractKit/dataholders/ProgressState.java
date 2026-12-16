package marabillas.loremar.lmvideodownloader.extractKit.dataholders;

import androidx.media3.effect.DebugTraceUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;", "", "<init>", "()V", DebugTraceUtil.EVENT_START, "Middle", "End", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState$End;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState$Middle;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState$Start;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ProgressState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState$End;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class End extends ProgressState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final End f95389a = null;

        static {
            f95389a = new End();
        }

        private End() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState$Middle;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Middle extends ProgressState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Middle f95390a = null;

        static {
            f95390a = new Middle();
        }

        private Middle() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState$Start;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Start extends ProgressState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Start f95391a = null;

        static {
            f95391a = new Start();
        }

        private Start() {
            super(null);
        }
    }

    public /* synthetic */ ProgressState(DefaultConstructorMarker r3) {
        this();
    }

    private ProgressState() {
    }
}
