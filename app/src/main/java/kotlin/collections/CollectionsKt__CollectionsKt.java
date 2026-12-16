package kotlin.collections;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u000e\u0010\f\u001a7\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000fj\b\u0012\u0004\u0012\u00028\u0000`\u0010\"\u0004\b\u0000\u0010\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\"\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0000*\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a5\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0000*\u00020\u00132\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u00000\u0001\"\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0017\u0010\f\u001a%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001aG\u0010\u001e\u001a\u00020\u001b\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u001a*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00072\b\u0010\u0014\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u000f\u0010$\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%\u001a\u000f\u0010&\u001a\u00020!H\u0001¢\u0006\u0004\b&\u0010%\"\u0019\u0010*\u001a\u00020'*\u0006\u0012\u0002\b\u00030\u00048F¢\u0006\u0006\u001a\u0004\b(\u0010)\"!\u0010-\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00078F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"T", "", "", "isVarargs", "", "j", "([Ljava/lang/Object;Z)Ljava/util/Collection;", "", "n", "()Ljava/util/List;", "elements", CampaignEx.JSON_KEY_AD_Q, "([Ljava/lang/Object;)Ljava/util/List;", "", "t", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([Ljava/lang/Object;)Ljava/util/ArrayList;", "", "element", "r", "(Ljava/lang/Object;)Ljava/util/List;", CmcdData.STREAMING_FORMAT_SS, "u", "(Ljava/util/List;)Ljava/util/List;", "", "", "fromIndex", "toIndex", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;Ljava/lang/Comparable;II)I", "size", "", "v", "(III)V", "x", "()V", "w", "Lkotlin/ranges/IntRange;", "o", "(Ljava/util/Collection;)Lkotlin/ranges/IntRange;", "indices", "p", "(Ljava/util/List;)I", "lastIndex", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
@SourceDebugExtension
class CollectionsKt__CollectionsKt extends CollectionsKt__CollectionsJVMKt {
    public static ArrayList i(Object... r3) {
        Intrinsics.h(r3, "elements");
        if (r3.length != 0) goto L7;
        return new ArrayList();
    L7:
        return new ArrayList(j(r3, true));
    }

    public static final Collection j(Object[] r3, boolean r4) {
        Intrinsics.h(r3, "<this>");
        return new ArrayAsCollection(r3, r4);
    }

    public static /* synthetic */ Collection k(Object[] r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r4 = false;
    L6:
        return j(r3, r4);
    }

    public static final int l(List r3, Comparable r4, int r5, int r6) {
        Intrinsics.h(r3, "<this>");
        v(r3.size(), r5, r6);
        int r7 = r6 - 1;
    L3:
        if (r5 > r7) goto L11;
        int r8 = (r5 + r7) >>> 1;
        int r9 = ComparisonsKt.d((Comparable) r3.get(r8), r4);
        if (r9 < 0) goto L6;
        if (r9 <= 0) goto L9;
        r7 = r8 - 1;
        goto L3
    L9:
        return r8;
    L6:
        r5 = r8 + 1;
        goto L3
    L11:
        return -(r5 + 1);
    }

    public static /* synthetic */ int m(List r3, Comparable r4, int r5, int r6, int r7, Object r8) {
        if ((r7 & 2) == 0) goto L6;
        r5 = 0;
    L6:
        if ((r7 & 4) == 0) goto L9;
        r6 = r3.size();
    L9:
        return l(r3, r4, r5, r6);
    }

    public static List n() {
        return EmptyList.f86249a;
    }

    public static IntRange o(Collection r3) {
        Intrinsics.h(r3, "<this>");
        return new IntRange(0, r3.size() - 1);
    }

    public static int p(List r3) {
        Intrinsics.h(r3, "<this>");
        return r3.size() - 1;
    }

    public static List q(Object... r3) {
        Intrinsics.h(r3, "elements");
        if (r3.length <= 0) goto L7;
        return ArraysKt___ArraysJvmKt.h(r3);
    L7:
        return n();
    }

    public static List r(Object r3) {
        if (r3 == null) goto L6;
        return CollectionsKt__CollectionsJVMKt.e(r3);
    L6:
        return n();
    }

    public static List s(Object... r3) {
        Intrinsics.h(r3, "elements");
        return ArraysKt___ArraysKt.a0(r3);
    }

    public static List t(Object... r3) {
        Intrinsics.h(r3, "elements");
        if (r3.length != 0) goto L7;
        return new ArrayList();
    L7:
        return new ArrayList(j(r3, true));
    }

    public static final List u(List r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.size();
        if (r4 == 0) goto L10;
        if (r4 == 1) goto L8;
        return r3;
    L8:
        return CollectionsKt__CollectionsJVMKt.e(r3.get(0));
    L10:
        return n();
    }

    private static final void v(int r3, int r4, int r5) {
        if (r4 > r5) goto L12;
        if (r4 < 0) goto L10;
        if (r5 > r3) goto L8;
        return;
    L8:
        throw new IndexOutOfBoundsException("toIndex (" + r5 + ") is greater than size (" + r3 + ").");
    L10:
        throw new IndexOutOfBoundsException("fromIndex (" + r4 + ") is less than zero.");
    L12:
        throw new IllegalArgumentException("fromIndex (" + r4 + ") is greater than toIndex (" + r5 + ").");
    }

    public static void w() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void x() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
