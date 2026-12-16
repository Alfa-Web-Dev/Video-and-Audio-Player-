package kotlin.collections.builders;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0006*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0013\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u001a\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001e\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {ExifInterface.LONGITUDE_EAST, "", "size", "", "d", "(I)[Ljava/lang/Object;", "T", "offset", "length", "", "thisCollection", "", "j", "([Ljava/lang/Object;IILjava/util/Collection;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([Ljava/lang/Object;II)I", "", "other", "", CmcdData.STREAMING_FORMAT_HLS, "([Ljava/lang/Object;IILjava/util/List;)Z", "newSize", "e", "([Ljava/lang/Object;I)[Ljava/lang/Object;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "f", "([Ljava/lang/Object;I)V", "fromIndex", "toIndex", "g", "([Ljava/lang/Object;II)V", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension
public final class ListBuilderKt {
    public static final /* synthetic */ boolean a(Object[] r3, int r4, int r5, List r6) {
        return h(r3, r4, r5, r6);
    }

    public static final /* synthetic */ int b(Object[] r3, int r4, int r5) {
        return i(r3, r4, r5);
    }

    public static final /* synthetic */ String c(Object[] r3, int r4, int r5, Collection r6) {
        return j(r3, r4, r5, r6);
    }

    public static final Object[] d(int r3) {
        if (r3 < 0) goto L6;
        return new Object[r3];
    L6:
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public static final Object[] e(Object[] r3, int r4) {
        Intrinsics.h(r3, "<this>");
        Object[] r5 = Arrays.copyOf(r3, r4);
        Intrinsics.g(r5, "copyOf(...)");
        return r5;
    }

    public static final void f(Object[] r3, int r4) {
        Intrinsics.h(r3, "<this>");
        r3[r4] = null;
    }

    public static final void g(Object[] r3, int r4, int r5) {
        Intrinsics.h(r3, "<this>");
    L3:
        if (r4 >= r5) goto L5;
        f(r3, r4);
        r4 = r4 + 1;
        goto L3
    }

    private static final boolean h(Object[] r4, int r5, int r6, List r7) {
        if (r6 == r7.size()) goto L5;
        return false;
    L5:
        int r3 = 0;
    L6:
        if (r3 >= r6) goto L11;
        if (Intrinsics.c(r4[r5 + r3], r7.get(r3)) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    private static final int i(Object[] r4, int r5, int r6) {
        int r3 = 1;
        int r7 = 0;
    L3:
        if (r7 >= r6) goto L9;
        Object r8 = r4[r5 + r7];
        int r9 = r3 * 31;
        if (r8 == null) goto L7;
        int r10 = r8.hashCode();
    L8:
        r3 = r9 + r10;
        r7 = r7 + 1;
        goto L3
    L7:
        r10 = 0;
        goto L8
    L9:
        return r3;
    }

    private static final String j(Object[] r3, int r4, int r5, Collection r6) {
        StringBuilder r7 = new StringBuilder((r5 * 3) + 2);
        r7.append("[");
        int r8 = 0;
    L3:
        if (r8 >= r5) goto L11;
        if (r8 <= 0) goto L6;
        r7.append(", ");
    L6:
        Object r9 = r3[r4 + r8];
        if (r9 != r6) goto L9;
        r7.append("(this Collection)");
    L10:
        r8 = r8 + 1;
        goto L3
    L9:
        r7.append(r9);
        goto L10
    L11:
        r7.append("]");
        String r10 = r7.toString();
        Intrinsics.g(r10, "toString(...)");
        return r10;
    }
}
