package kotlinx.coroutines.internal;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u0004\u0018\u00010\u0002¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/internal/InlineList;", ExifInterface.LONGITUDE_EAST, "", "holder", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "element", "e", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension
public final class InlineList<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f92651a;

    public static Object a(Object r3) {
        return r3;
    }

    public static /* synthetic */ Object b(Object r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r3 = null;
    L6:
        return a(r3);
    }

    public static boolean c(Object r3, Object r4) {
        if ((r4 instanceof InlineList) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r3, ((InlineList) r4).g()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static int d(Object r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.hashCode();
    }

    public static final Object e(Object r3, Object r4) {
        if (r3 != null) goto L6;
        return a(r4);
    L6:
        if ((r3 instanceof ArrayList) == false) goto L9;
        Intrinsics.f(r3, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
        ((ArrayList) r3).add(r4);
        return a(r3);
    L9:
        ArrayList r5 = new ArrayList(4);
        r5.add(r3);
        r5.add(r4);
        return a(r5);
    }

    public static String f(Object r3) {
        return "InlineList(holder=" + r3 + ')';
    }

    public boolean equals(Object r3) {
        return c(this.f92651a, r3);
    }

    public final /* synthetic */ Object g() {
        return this.f92651a;
    }

    public int hashCode() {
        return d(this.f92651a);
    }

    public String toString() {
        return f(this.f92651a);
    }
}
