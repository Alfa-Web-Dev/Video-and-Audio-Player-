package marabillas.loremar.lmvideodownloader.extractKit.dataholders;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0011\u0012\u0013\u0014\u0015\u0016\u0017B'\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0007\u0018\u0019\u001a\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "", "", PglCryptUtils.KEY_MESSAGE, "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Exception;", "getE", "()Ljava/lang/Exception;", "InvalidUrl", "LoginRequired", "InvalidCookies", "InternalError", "NonFatalError", "Instagram404Error", "MethodMissingLogic", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$Instagram404Error;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$InternalError;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$InvalidCookies;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$InvalidUrl;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$LoginRequired;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$MethodMissingLogic;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$NonFatalError;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Error {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Exception f95373b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\b¨\u0006\t"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$Instagram404Error;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "", "isCookiesUsed", "<init>", "(Z)V", "c", "Z", "()Z", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Instagram404Error extends Error {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f95374c;

        /* JADX WARN: Multi-variable type inference failed */
        public Instagram404Error(boolean r3) {
            Object[] r4 = 0 == true ? 1 : 0;
            super(null, r4, 3, 0 == true ? 1 : 0);
            this.f95374c = r3;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$InternalError;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", PglCryptUtils.KEY_MESSAGE, "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InternalError extends Error {
        public InternalError(String r3, Exception r4) {
            Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
            super(r3, r4, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$InvalidCookies;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InvalidCookies extends Error {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final InvalidCookies f95375c = null;

        static {
            f95375c = new InvalidCookies();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private InvalidCookies() {
            Object[] r3 = 0 == true ? 1 : 0;
            super(null, r3, 3, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$InvalidUrl;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InvalidUrl extends Error {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final InvalidUrl f95376c = null;

        static {
            f95376c = new InvalidUrl();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private InvalidUrl() {
            Object[] r3 = 0 == true ? 1 : 0;
            super(null, r3, 3, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$LoginRequired;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class LoginRequired extends Error {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final LoginRequired f95377c = null;

        static {
            f95377c = new LoginRequired();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private LoginRequired() {
            Object[] r3 = 0 == true ? 1 : 0;
            super(null, r3, 3, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$MethodMissingLogic;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "<init>", "()V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MethodMissingLogic extends Error {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MethodMissingLogic f95378c = null;

        static {
            f95378c = new MethodMissingLogic();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private MethodMissingLogic() {
            String r3 = "Missing implementation logic";
            super(r3, null, 2, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error$NonFatalError;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", PglCryptUtils.KEY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NonFatalError extends Error {
        /* JADX WARN: Multi-variable type inference failed */
        public NonFatalError(String r3) {
            Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
            super(r3, null, 2, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ Error(String r3, Exception r4, DefaultConstructorMarker r5) {
        this(r3, r4);
    }

    private Error(String r3, Exception r4) {
        this.f95372a = r3;
        this.f95373b = r4;
    }

    public /* synthetic */ Error(String r3, Exception r4, int r5, DefaultConstructorMarker r6) {
        DefaultConstructorMarker r7 = null;
        if ((r5 & 1) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = null;
    L8:
        this(r3, r4, r7);
    }
}
