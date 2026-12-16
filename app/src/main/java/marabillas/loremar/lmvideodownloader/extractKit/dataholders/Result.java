package marabillas.loremar.lmvideodownloader.extractKit.dataholders;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import com.inmobi.unification.sdk.InitializationStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result;", "", "<init>", "()V", InitializationStatus.SUCCESS, "Progress", AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED, "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result$Failed;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result$Progress;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result$Success;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Result {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result$Failed;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "error", "<init>", "(Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "getError", "()Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Error;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failed extends Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Error f95392a;

        public Failed(Error r3) {
            Intrinsics.h(r3, "error");
            super(null);
            this.f95392a = r3;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Failed) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f95392a, ((Failed) r4).f95392a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.f95392a.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.f95392a + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result$Progress;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;", "progressState", "<init>", "(Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;", "()Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/ProgressState;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Progress extends Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ProgressState f95393a;

        public Progress(ProgressState r3) {
            super(null);
            this.f95393a = r3;
        }

        public final ProgressState a() {
            return this.f95393a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Progress) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f95393a, ((Progress) r4).f95393a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            ProgressState r3 = this.f95393a;
            if (r3 != null) goto L7;
            return 0;
        L7:
            return r3.hashCode();
        }

        public String toString() {
            return "Progress(progressState=" + this.f95393a + ")";
        }

        public /* synthetic */ Progress(ProgressState r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L5;
            r3 = null;
        L5:
            this(r3);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result$Success;", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Result;", "", "Lmarabillas/loremar/lmvideodownloader/extractKit/dataholders/Formats;", "formats", "<init>", "(Ljava/util/List;)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Success extends Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f95394a;

        public Success(List r3) {
            Intrinsics.h(r3, "formats");
            super(null);
            this.f95394a = r3;
        }

        public final List a() {
            return this.f95394a;
        }

        public boolean equals(Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof Success) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.f95394a, ((Success) r4).f95394a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.f95394a.hashCode();
        }

        public String toString() {
            return "Success(formats=" + this.f95394a + ")";
        }
    }

    public /* synthetic */ Result(DefaultConstructorMarker r3) {
        this();
    }

    private Result() {
    }
}
