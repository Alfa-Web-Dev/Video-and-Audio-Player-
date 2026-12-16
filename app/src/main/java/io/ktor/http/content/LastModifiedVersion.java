package io.ktor.http.content;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import io.ktor.util.date.GMTDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lio/ktor/http/content/LastModifiedVersion;", "Lio/ktor/http/content/Version;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lio/ktor/util/date/GMTDate;", "a", "Lio/ktor/util/date/GMTDate;", "getLastModified", "()Lio/ktor/util/date/GMTDate;", "lastModified", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LastModifiedVersion implements Version {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final GMTDate f83735a;

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof LastModifiedVersion) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.f83735a, ((LastModifiedVersion) r4).f83735a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.f83735a.hashCode();
    }

    public String toString() {
        return "LastModifiedVersion(lastModified=" + this.f83735a + ')';
    }
}
