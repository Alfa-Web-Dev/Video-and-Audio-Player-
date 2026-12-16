package io.ktor.util;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00012\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00028\u00018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019\"\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, d2 = {"Lio/ktor/util/Entry;", "Key", "Value", "", "key", "value", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getValue", "(Ljava/lang/Object;)V", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
final class Entry<Key, Value> implements Map.Entry<Key, Value>, KMutableMap.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f83901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f83902b;

    public Entry(Object r3, Object r4) {
        this.f83901a = r3;
        this.f83902b = r4;
    }

    public void a(Object r3) {
        this.f83902b = r3;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if ((r4 instanceof Map.Entry) == false) goto L13;
        Map.Entry r5 = (Map.Entry) r4;
        if (Intrinsics.c(r5.getKey(), getKey()) == false) goto L13;
        if (Intrinsics.c(r5.getValue(), getValue()) == false) goto L13;
        return true;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f83901a;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f83902b;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        Object r3 = getKey();
        Intrinsics.e(r3);
        int r4 = r3.hashCode() + 527;
        Object r5 = getValue();
        Intrinsics.e(r5);
        return r4 + r5.hashCode();
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object r3) {
        a(r3);
        return getValue();
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(getKey());
        r3.append('=');
        r3.append(getValue());
        return r3.toString();
    }
}
