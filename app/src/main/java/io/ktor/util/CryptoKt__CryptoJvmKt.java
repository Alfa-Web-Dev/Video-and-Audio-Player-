package io.ktor.util;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\u001a3\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"", "text", "algorithm", "Lkotlin/Function1;", "salt", "", "d", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)[B", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "c", "ktor-utils"}, k = 5, mv = {1, 6, 0}, xi = 48, xs = "io/ktor/util/CryptoKt")
final /* synthetic */ class CryptoKt__CryptoJvmKt {
    public static final /* synthetic */ byte[] a(String r3, String r4, Function1 r5) {
        return d(r3, r4, r5);
    }

    public static final String b() {
        String r3 = (String) ChannelResult.f(NonceKt.e().mo2tryReceivePtdJZtk());
        if (r3 == null) goto L6;
        return r3;
    L6:
        return c();
    }

    private static final String c() {
        NonceKt.b();
        return (String) BuildersKt.f(null, new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(null), 1, null);
    }

    private static final byte[] d(String r3, String r4, Function1 r5) {
        MessageDigest r6 = MessageDigest.getInstance(r4);
        String r7 = (String) r5.invoke(r3);
        Charset r8 = Charsets.f90872b;
        byte[] r9 = r7.getBytes(r8);
        Intrinsics.g(r9, "this as java.lang.String).getBytes(charset)");
        r6.update(r9);
        byte[] r10 = r3.getBytes(r8);
        Intrinsics.g(r10, "this as java.lang.String).getBytes(charset)");
        byte[] r11 = r6.digest(r10);
        Intrinsics.g(r11, "with(MessageDigest.getIn…text.toByteArray())\n    }");
        return r11;
    }
}
