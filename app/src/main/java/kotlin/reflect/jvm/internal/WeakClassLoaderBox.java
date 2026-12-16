package kotlin.reflect.jvm.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\fR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u0011\u0010\u0005¨\u0006\u001f"}, d2 = {"Lkotlin/reflect/jvm/internal/WeakClassLoaderBox;", "", "Ljava/lang/ClassLoader;", "classLoader", "<init>", "(Ljava/lang/ClassLoader;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "a", "Ljava/lang/ref/WeakReference;", "getRef", "()Ljava/lang/ref/WeakReference;", "ref", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getIdentityHashCode", "identityHashCode", "c", "Ljava/lang/ClassLoader;", "getTemporaryStrongRef", "()Ljava/lang/ClassLoader;", "temporaryStrongRef", "kotlin-reflection"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class WeakClassLoaderBox {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f87023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f87024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClassLoader f87025c;

    public WeakClassLoaderBox(ClassLoader r3) {
        Intrinsics.h(r3, "classLoader");
        this.f87023a = new WeakReference(r3);
        this.f87024b = System.identityHashCode(r3);
        this.f87025c = r3;
    }

    public final void a(ClassLoader r3) {
        this.f87025c = r3;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof WeakClassLoaderBox) == true) goto L5;
        return false;
    L5:
        if (this.f87023a.get() != ((WeakClassLoaderBox) r3).f87023a.get()) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.f87024b;
    }

    public String toString() {
        ClassLoader r3 = (ClassLoader) this.f87023a.get();
        if (r3 == null) goto L8;
        String r4 = r3.toString();
        if (r4 == null) goto L10;
        return r4;
    L10:
        return "<null>";
    L8:
        return "<null>";
    }
}
