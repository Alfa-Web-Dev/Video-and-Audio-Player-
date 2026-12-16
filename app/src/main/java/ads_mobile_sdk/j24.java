package ads_mobile_sdk;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class j24 {
    public static final String a(String r4) {
        Intrinsics.h(r4, TypedValues.Custom.S_STRING);
        MessageDigest r3 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L5
        byte[] r5 = r4.getBytes(Charsets.f90872b);     // Catch: Exception -> L5
        Intrinsics.g(r5, "getBytes(...)");     // Catch: Exception -> L5
        r3.update(r5);     // Catch: Exception -> L5
        StringCompanionObject r6 = StringCompanionObject.f86636a;     // Catch: Exception -> L5
        String r7 = String.format(Locale.US, "%032X", Arrays.copyOf(new Object[]{new BigInteger(1, r3.digest())}, 1));     // Catch: Exception -> L5
        Intrinsics.g(r7, "format(...)");     // Catch: Exception -> L5
        return r7;
    L5:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Throwable b(Throwable r3) {
        if ((r3 instanceof td4) == true) goto L5;
        return r3;
    L5:
        return ((td4) r3).a();
    }
}
