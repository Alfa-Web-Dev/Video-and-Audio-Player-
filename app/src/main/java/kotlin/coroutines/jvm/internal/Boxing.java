package kotlin.coroutines.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"", "primitive", "Ljava/lang/Boolean;", "a", "(Z)Ljava/lang/Boolean;", "", "Ljava/lang/Byte;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(B)Ljava/lang/Byte;", "", "Ljava/lang/Short;", "g", "(S)Ljava/lang/Short;", "", "Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "", "Ljava/lang/Long;", "f", "(J)Ljava/lang/Long;", "", "Ljava/lang/Float;", "d", "(F)Ljava/lang/Float;", "", "Ljava/lang/Double;", "c", "(D)Ljava/lang/Double;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName
public final class Boxing {
    public static final Boolean a(boolean r3) {
        return Boolean.valueOf(r3);
    }

    public static final Byte b(byte r3) {
        return Byte.valueOf(r3);
    }

    public static final Double c(double r3) {
        return new Double(r3);
    }

    public static final Float d(float r3) {
        return new Float(r3);
    }

    public static final Integer e(int r3) {
        return new Integer(r3);
    }

    public static final Long f(long r3) {
        return new Long(r3);
    }

    public static final Short g(short r3) {
        return new Short(r3);
    }
}
