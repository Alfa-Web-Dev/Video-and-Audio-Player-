package ads_mobile_sdk;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class bu {
    public static final byte[] a(SecretKey r3, byte[] r4) {
        Mac r5 = Mac.getInstance("HmacSHA1");
        r5.init(r3);
        byte[] r6 = r5.doFinal(r4);
        Intrinsics.g(r6, "doFinal(...)");
        return r6;
    }

    public static final byte[] b(byte[] r8, byte[] r9) {
        MessageDigest r3 = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
        r3.update(new byte[]{0, 0, 0, 16});
        r3.update(r8);
        r3.update(r9);
        byte[] r10 = r3.digest();
        if (r10.length >= 4) goto L7;
        return null;
    L7:
        return new byte[]{0, r10[0], r10[1], r10[2], r10[3]};
    }
}
