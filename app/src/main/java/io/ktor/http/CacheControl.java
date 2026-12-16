package io.ktor.http;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import cz.msebera.android.httpclient.client.cache.HeaderConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lio/ktor/http/CacheControl;", "", "Lio/ktor/http/CacheControl$Visibility;", "a", "Lio/ktor/http/CacheControl$Visibility;", "()Lio/ktor/http/CacheControl$Visibility;", "visibility", "MaxAge", "NoCache", "NoStore", "Visibility", "Lio/ktor/http/CacheControl$NoCache;", "Lio/ktor/http/CacheControl$NoStore;", "Lio/ktor/http/CacheControl$MaxAge;", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class CacheControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Visibility f83343a;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001d\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Lio/ktor/http/CacheControl$MaxAge;", "Lio/ktor/http/CacheControl;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getMaxAgeSeconds", "maxAgeSeconds", "c", "Ljava/lang/Integer;", "getProxyMaxAgeSeconds", "()Ljava/lang/Integer;", "proxyMaxAgeSeconds", "d", "Z", "getMustRevalidate", "()Z", "mustRevalidate", "e", "getProxyRevalidate", "proxyRevalidate", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class MaxAge extends CacheControl {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f83344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Integer f83345c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f83346d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f83347e;

        public boolean equals(Object r3) {
            if (r3 != this) goto L4;
            return true;
        L4:
            if ((r3 instanceof MaxAge) == false) goto L16;
            MaxAge r4 = (MaxAge) r3;
            if (r4.f83344b == this.f83344b) goto L8;
            return false;
        L8:
            if (Intrinsics.c(r4.f83345c, this.f83345c) == true) goto L10;
            return false;
        L10:
            if (r4.f83346d == this.f83346d) goto L12;
            return false;
        L12:
            if (r4.f83347e == this.f83347e) goto L14;
            return false;
        L14:
            if (r4.a() == a()) goto L25;
            return false;
        L25:
            return true;
        L16:
            return false;
        }

        public int hashCode() {
            int r3 = this.f83344b * 31;
            Integer r4 = this.f83345c;
            int r5 = 0;
            if (r4 == null) goto L5;
            int r6 = r4.intValue();
        L6:
            int r7 = (((((r3 + r6) * 31) + Boolean.hashCode(this.f83346d)) * 31) + Boolean.hashCode(this.f83347e)) * 31;
            Visibility r8 = a();
            if (r8 == null) goto L10;
            r5 = r8.hashCode();
        L10:
            return r7 + r5;
        L5:
            r6 = 0;
            goto L6
        }

        public String toString() {
            ArrayList r3 = new ArrayList(5);
            r3.add("max-age=" + this.f83344b);
            if (this.f83345c == null) goto L6;
            r3.add("s-maxage=" + this.f83345c);
        L6:
            if (this.f83346d == false) goto L9;
            r3.add(HeaderConstants.CACHE_CONTROL_MUST_REVALIDATE);
        L9:
            if (this.f83347e == false) goto L12;
            r3.add(HeaderConstants.CACHE_CONTROL_PROXY_REVALIDATE);
        L12:
            if (a() == null) goto L15;
            r3.add(a().h());
        L15:
            return CollectionsKt.B0(r3, ", ", null, null, 0, null, null, 62, null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/http/CacheControl$NoCache;", "Lio/ktor/http/CacheControl;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class NoCache extends CacheControl {
        public boolean equals(Object r3) {
            if ((r3 instanceof NoCache) == true) goto L5;
            return false;
        L5:
            if (a() != ((NoCache) r3).a()) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            Visibility r3 = a();
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.hashCode();
        }

        public String toString() {
            if (a() != null) goto L7;
            return HeaderConstants.CACHE_CONTROL_NO_CACHE;
        L7:
            return "no-cache, " + a().h();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/http/CacheControl$NoStore;", "Lio/ktor/http/CacheControl;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class NoStore extends CacheControl {
        public boolean equals(Object r3) {
            if ((r3 instanceof NoStore) == true) goto L5;
            return false;
        L5:
            if (((NoStore) r3).a() != a()) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            Visibility r3 = a();
            if (r3 != null) goto L5;
            return 0;
        L5:
            return r3.hashCode();
        }

        public String toString() {
            if (a() != null) goto L7;
            return HeaderConstants.CACHE_CONTROL_NO_STORE;
        L7:
            return "no-store, " + a().h();
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lio/ktor/http/CacheControl$Visibility;", "", "", "headerValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "a", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "ktor-http"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final enum Visibility extends Enum<Visibility> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Visibility f83348b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Visibility f83349c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Visibility[] f83350d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f83351a;

        static {
            f83348b = new Visibility("Public", 0, HeaderConstants.PUBLIC);
            f83349c = new Visibility("Private", 1, HeaderConstants.PRIVATE);
            f83350d = d();
        }

        private Visibility(String r3, int r4, String r5) {
            super(r3, r4);
            this.f83351a = r5;
        }

        private static final /* synthetic */ Visibility[] d() {
            return new Visibility[]{f83348b, f83349c};
        }

        public static Visibility valueOf(String r3) {
            return (Visibility) Enum.valueOf(Visibility.class, r3);
        }

        public static Visibility[] values() {
            return (Visibility[]) f83350d.clone();
        }

        public final String h() {
            return this.f83351a;
        }
    }

    public final Visibility a() {
        return this.f83343a;
    }
}
