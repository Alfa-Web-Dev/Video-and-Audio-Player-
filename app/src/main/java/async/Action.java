package async;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005R\u0018\u0010\t\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lasync/Action;", "RT", "Lasync/Base;", "", "a", "()Ljava/lang/String;", InAppPurchaseConstants.METHOD_TO_STRING, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "mResult", "MusicLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class Action<RT> extends Base {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f22134b;

    public abstract String a();

    public String toString() {
        StringCompanionObject r3 = StringCompanionObject.f86636a;
        String r4 = String.format("%s: %s", Arrays.copyOf(new Object[]{a(), this.f22134b}, 2));
        Intrinsics.g(r4, "format(...)");
        return r4;
    }
}
