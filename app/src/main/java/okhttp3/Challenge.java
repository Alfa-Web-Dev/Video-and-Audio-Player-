package okhttp3;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R%\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u00048G¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0005\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u001a\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0019¨\u0006\u001b"}, d2 = {"Lokhttp3/Challenge;", "", "", "scheme", "", "authParams", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "()Ljava/util/Map;", "realm", "Ljava/nio/charset/Charset;", "()Ljava/nio/charset/Charset;", "charset", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Challenge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f96266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f96267b;

    public Challenge(String r5, Map r6) {
        Intrinsics.h(r5, "scheme");
        Intrinsics.h(r6, "authParams");
        this.f96266a = r5;
        LinkedHashMap r7 = new LinkedHashMap();
        Iterator r8 = r6.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L10;
        Map.Entry r3 = (Map.Entry) r8.next();
        String r4 = (String) r3.getKey();
        String r9 = (String) r3.getValue();
        if (r4 == null) goto L8;
        Locale r10 = Locale.US;
        Intrinsics.g(r10, "US");
        String r11 = r4.toLowerCase(r10);
        Intrinsics.g(r11, "this as java.lang.String).toLowerCase(locale)");
    L9:
        r7.put(r11, r9);
        goto L4
    L8:
        r11 = null;
        goto L9
    L10:
        Map r12 = Collections.unmodifiableMap(r7);
        Intrinsics.g(r12, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f96267b = r12;
    }

    public final Charset a() {
        String r3 = (String) this.f96267b.get("charset");
        if (r3 != null) goto L9;
    L6:
        Charset r4 = StandardCharsets.ISO_8859_1;
        Intrinsics.g(r4, "ISO_8859_1");
        return r4;
    L9:
        Charset r5 = Charset.forName(r3);     // Catch: Exception -> L8
        Intrinsics.g(r5, "forName(charset)");     // Catch: Exception -> L8
        return r5;
    }

    public final String b() {
        return (String) this.f96267b.get("realm");
    }

    public final String c() {
        return this.f96266a;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Challenge) == false) goto L10;
        Challenge r4 = (Challenge) r3;
        if (Intrinsics.c(r4.f96266a, this.f96266a) == true) goto L7;
        return false;
    L7:
        if (Intrinsics.c(r4.f96267b, this.f96267b) == false) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    public int hashCode() {
        return ((899 + this.f96266a.hashCode()) * 31) + this.f96267b.hashCode();
    }

    public String toString() {
        return this.f96266a + " authParams=" + this.f96267b;
    }
}
