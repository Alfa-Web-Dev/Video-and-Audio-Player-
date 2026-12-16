package kotlin.uuid;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.core.fid.Constants;
import java.security.SecureRandom;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lkotlin/uuid/SecureRandomHolder;", "", "<init>", "()V", "Ljava/security/SecureRandom;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/security/SecureRandom;", Constants.GET_INSTANCE, "()Ljava/security/SecureRandom;", "instance", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class SecureRandomHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SecureRandomHolder f91042a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SecureRandom f91043b = null;

    static {
        f91042a = new SecureRandomHolder();
        f91043b = new SecureRandom();
    }

    private SecureRandomHolder() {
    }
}
