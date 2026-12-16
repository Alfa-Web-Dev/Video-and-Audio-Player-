package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\b\u0018\u0000 '2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002()B\u0017\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00100\"¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0011\u0010&\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b&\u0010\u001f¨\u0006*"}, d2 = {"Lokhttp3/Headers;", "", "Lkotlin/Pair;", "", "", "namesAndValues", "<init>", "([Ljava/lang/String;)V", "name", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "d", "(I)Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Ljava/util/List;", "", "iterator", "()Ljava/util/Iterator;", "Lokhttp3/Headers$Builder;", "e", "()Lokhttp3/Headers$Builder;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "g", "()Ljava/util/Map;", "[Ljava/lang/String;", "size", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Builder", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f96400b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f96401a;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u000bJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0007J \u0010\u0012\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lokhttp3/Headers$Builder;", "", "<init>", "()V", "", "line", "c", "(Ljava/lang/String;)Lokhttp3/Headers$Builder;", "name", "value", "a", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Headers$Builder;", "Lokhttp3/Headers;", "headers", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/Headers;)Lokhttp3/Headers$Builder;", "d", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "(Ljava/lang/String;)Ljava/lang/String;", "e", "()Lokhttp3/Headers;", "", "Ljava/util/List;", "g", "()Ljava/util/List;", "namesAndValues", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f96402a;

        public Builder() {
            this.f96402a = new ArrayList(20);
        }

        public final Builder a(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "value");
            Companion r5 = Headers.f96400b;
            Companion.a(r5, r3);
            Companion.b(r5, r4, r3);
            d(r3, r4);
            return this;
        }

        public final Builder b(Headers r5) {
            Intrinsics.h(r5, "headers");
            int r3 = r5.size();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L5;
            d(r5.d(r4), r5.h(r4));
            r4 = r4 + 1;
            goto L3
        L5:
            return this;
        }

        public final Builder c(String r8) {
            Intrinsics.h(r8, "line");
            int r9 = StringsKt.s0(r8, ':', 1, false, 4, null);
            if (r9 == (-1)) goto L7;
            String r3 = r8.substring(0, r9);
            Intrinsics.g(r3, "this as java.lang.String…ing(startIndex, endIndex)");
            String r10 = r8.substring(r9 + 1);
            Intrinsics.g(r10, "this as java.lang.String).substring(startIndex)");
            d(r3, r10);
            return this;
        L7:
            if (r8.charAt(0) != ':') goto L10;
            String r11 = r8.substring(1);
            Intrinsics.g(r11, "this as java.lang.String).substring(startIndex)");
            d("", r11);
            return this;
        L10:
            d("", r8);
            return this;
        }

        public final Builder d(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "value");
            this.f96402a.add(r3);
            this.f96402a.add(StringsKt.x1(r4).toString());
            return this;
        }

        public final Headers e() {
            return new Headers((String[]) this.f96402a.toArray(new String[0]), null);
        }

        public final String f(String r5) {
            Intrinsics.h(r5, "name");
            int r3 = this.f96402a.size() - 2;
            int r4 = ProgressionUtilKt.c(r3, 0, -2);
            if (r4 <= r3) goto L5;
            return null;
        L5:
            if (StringsKt.L(r5, (String) this.f96402a.get(r3), true) == true) goto L7;
            if (r3 == r4) goto L14;
            r3 = r3 - 2;
            goto L5
        L14:
            return null;
        L7:
            return (String) this.f96402a.get(r3 + 1);
        }

        public final List g() {
            return this.f96402a;
        }

        public final Builder h(String r4) {
            Intrinsics.h(r4, "name");
            int r3 = 0;
        L4:
            if (r3 >= this.f96402a.size()) goto L9;
            if (StringsKt.L(r4, (String) this.f96402a.get(r3), true) == false) goto L8;
            this.f96402a.remove(r3);
            this.f96402a.remove(r3);
            r3 = r3 - 2;
        L8:
            r3 = r3 + 2;
            goto L4
        L9:
            return this;
        }

        public final Builder i(String r3, String r4) {
            Intrinsics.h(r3, "name");
            Intrinsics.h(r4, "value");
            Companion r5 = Headers.f96400b;
            Companion.a(r5, r3);
            Companion.b(r5, r4, r3);
            h(r3);
            d(r3, r4);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lokhttp3/Headers$Companion;", "", "<init>", "()V", "", "", "namesAndValues", "name", "f", "([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "d", "(Ljava/lang/String;)V", "value", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/Headers;", "g", "([Ljava/lang/String;)Lokhttp3/Headers;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static final /* synthetic */ void a(Companion r3, String r4) {
            r3.d(r4);
        }

        public static final /* synthetic */ void b(Companion r3, String r4, String r5) {
            r3.e(r4, r5);
        }

        public static final /* synthetic */ String c(Companion r3, String[] r4, String r5) {
            return r3.f(r4, r5);
        }

        private final void d(String r5) {
            if (r5.length() <= 0) goto L15;
            int r3 = r5.length();
            int r4 = 0;
        L5:
            if (r4 >= r3) goto L13;
            char r6 = r5.charAt(r4);
            if ('!' > r6) goto L12;
            if (r6 >= 127) goto L12;
            r4 = r4 + 1;
        L12:
            throw new IllegalArgumentException(Util.t("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(r6), Integer.valueOf(r4), r5}).toString());
        L13:
            return;
        L15:
            throw new IllegalArgumentException("name is empty");
        }

        private final void e(String r5, String r6) {
            int r3 = r5.length();
            int r4 = 0;
        L3:
            if (r4 >= r3) goto L18;
            char r7 = r5.charAt(r4);
            if (r7 == '\t') goto L17;
            if (' ' > r7) goto L11;
            if (r7 < 127) goto L17;
        L11:
            StringBuilder r8 = new StringBuilder();
            r8.append(Util.t("Unexpected char %#04x at %d in %s value", new Object[]{Integer.valueOf(r7), Integer.valueOf(r4), r6}));
            if (Util.H(r6) == false) goto L14;
            String r9 = "";
        L15:
            r8.append(r9);
            throw new IllegalArgumentException(r8.toString().toString());
        L14:
            r9 = ": " + r5;
        L17:
            r4 = r4 + 1;
            goto L3
        }

        private final String f(String[] r5, String r6) {
            int r3 = r5.length - 2;
            int r4 = ProgressionUtilKt.c(r3, 0, -2);
            if (r4 <= r3) goto L5;
            return null;
        L5:
            if (StringsKt.L(r6, r5[r3], true) == true) goto L7;
            if (r3 == r4) goto L14;
            r3 = r3 - 2;
            goto L5
        L14:
            return null;
        L7:
            return r5[r3 + 1];
        }

        public final Headers g(String... r6) {
            Intrinsics.h(r6, "namesAndValues");
            if ((r6.length % 2) != 0) goto L19;
            String[] r7 = (String[]) r6.clone();
            int r3 = r7.length;
            int r4 = 0;
            int r5 = 0;
        L5:
            if (r5 >= r3) goto L11;
            String r8 = r7[r5];
            if (r8 == null) goto L10;
            r7[r5] = StringsKt.x1(r8).toString();
            r5 = r5 + 1;
            goto L5
        L10:
            throw new IllegalArgumentException("Headers cannot be null");
        L11:
            int r9 = ProgressionUtilKt.c(0, r7.length - 1, 2);
            if (r9 < 0) goto L17;
        L13:
            String r10 = r7[r4];
            String r11 = r7[r4 + 1];
            d(r10);
            e(r11, r10);
            if (r4 == r9) goto L17;
            r4 = r4 + 2;
        L17:
            return new Headers(r7, null);
        L19:
            throw new IllegalArgumentException("Expected alternating header names and values");
        }

        private Companion() {
        }
    }

    static {
        f96400b = new Companion(null);
    }

    public /* synthetic */ Headers(String[] r3, DefaultConstructorMarker r4) {
        this(r3);
    }

    public static final Headers f(String... r3) {
        return f96400b.g(r3);
    }

    public final String a(String r3) {
        Intrinsics.h(r3, "name");
        return Companion.c(f96400b, this.f96401a, r3);
    }

    public final String d(int r3) {
        return this.f96401a[r3 * 2];
    }

    public final Builder e() {
        Builder r3 = new Builder();
        CollectionsKt.E(r3.g(), this.f96401a);
        return r3;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof Headers) == true) goto L5;
        return false;
    L5:
        if (Arrays.equals(this.f96401a, ((Headers) r3).f96401a) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public final Map g() {
        TreeMap r3 = new TreeMap(StringsKt.N(StringCompanionObject.f86636a));
        int r4 = size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        String r6 = d(r5);
        Locale r7 = Locale.US;
        Intrinsics.g(r7, "US");
        String r8 = r6.toLowerCase(r7);
        Intrinsics.g(r8, "this as java.lang.String).toLowerCase(locale)");
        List r9 = (List) r3.get(r8);
        if (r9 != null) goto L7;
        r9 = new ArrayList(2);
        r3.put(r8, r9);
    L7:
        r9.add(h(r5));
        r5 = r5 + 1;
        goto L3
    L8:
        return r3;
    }

    public final String h(int r3) {
        return this.f96401a[(r3 * 2) + 1];
    }

    public int hashCode() {
        return Arrays.hashCode(this.f96401a);
    }

    public final List i(String r6) {
        Intrinsics.h(r6, "name");
        int r3 = size();
        ArrayList r4 = null;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L10;
        if (StringsKt.L(r6, d(r5), true) == false) goto L9;
        if (r4 != null) goto L8;
        r4 = new ArrayList(2);
    L8:
        r4.add(h(r5));
    L9:
        r5 = r5 + 1;
        goto L3
    L10:
        if (r4 == null) goto L14;
        List r7 = Collections.unmodifiableList(r4);
        Intrinsics.g(r7, "{\n      Collections.unmodifiableList(result)\n    }");
        return r7;
    L14:
        return CollectionsKt.n();
    }

    @Override // java.lang.Iterable
    public Iterator<Pair<? extends String, ? extends String>> iterator() {
        int r3 = size();
        Pair[] r4 = new Pair[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L6;
        r4[r5] = TuplesKt.a(d(r5), h(r5));
        r5 = r5 + 1;
        goto L3
    L6:
        return ArrayIteratorKt.a(r4);
    }

    public final int size() {
        return this.f96401a.length / 2;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        int r4 = size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        String r6 = d(r5);
        String r7 = h(r5);
        r3.append(r6);
        r3.append(": ");
        if (Util.H(r6) == false) goto L7;
        r7 = "██";
    L7:
        r3.append(r7);
        r3.append("\n");
        r5 = r5 + 1;
        goto L3
    L8:
        String r8 = r3.toString();
        Intrinsics.g(r8, "StringBuilder().apply(builderAction).toString()");
        return r8;
    }

    private Headers(String[] r3) {
        this.f96401a = r3;
    }
}
