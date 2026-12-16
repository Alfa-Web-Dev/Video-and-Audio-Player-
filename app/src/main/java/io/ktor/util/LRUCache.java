package io.ktor.util;

import androidx.exifinterface.media.ExifInterface;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00028\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00100\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lio/ktor/util/LRUCache;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Ljava/util/LinkedHashMap;", "", "eldest", "", "removeEldestEntry", "(Ljava/util/Map$Entry;)Z", "key", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlin/Function1;", "a", "Lkotlin/jvm/functions/Function1;", "supplier", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "c", "I", "maxSize", "ktor-utils"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LRUCache<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f83909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f83910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f83911c;

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set entrySet() {
        return g();
    }

    public /* bridge */ Set g() {
        return super.entrySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object get(Object r3) {
        if (this.f83911c == 0) goto L5;
        monitor-enter(this);
        Object r4 = super.get(r3);     // Catch: Throwable -> L14
        if (r4 == null) goto L11;
        monitor-exit(this);
        return r4;
    L11:
        Object r5 = this.f83909a.invoke(r3);     // Catch: Throwable -> L14
        put(r3, r5);     // Catch: Throwable -> L14
        monitor-exit(this);
        return r5;
    L14:
        th = move-exception;
        throw th;
    L5:
        return this.f83909a.invoke(r3);
    }

    public /* bridge */ Set i() {
        return super.keySet();
    }

    public /* bridge */ int j() {
        return super.size();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set keySet() {
        return i();
    }

    public /* bridge */ Collection m() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry r3) {
        Intrinsics.h(r3, "eldest");
        if (size() <= this.f83911c) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L8;
        this.f83910b.invoke(r3.getValue());
    L8:
        return r4;
    L5:
        r4 = false;
        goto L6
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return j();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection values() {
        return m();
    }
}
