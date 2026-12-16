package kotlin;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.Serializable;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087@\u0018\u0000 \u0006*\u0006\b\u0000\u0010\u0001 \u00012\u00060\u0002j\u0002`\u0003:\u0002\u001d\u001eB\u0013\b\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u001c\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014\u0088\u0001\u0005\u0092\u0001\u0004\u0018\u00010\u0004¨\u0006\u001f"}, d2 = {"Lkotlin/Result;", "T", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Ljava/lang/Object;", "", "f", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "j", "(Ljava/lang/Object;)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getValue$annotations", "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isSuccess", CmcdData.STREAMING_FORMAT_HLS, "isFailure", "Companion", "Failure", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class Result<T> implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Companion f86128b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f86129a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/Result$Companion;", "", "<init>", "()V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lkotlin/Result$Failure;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "exception", "<init>", "(Ljava/lang/Throwable;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Ljava/lang/Throwable;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Failure implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f86130a;

        public Failure(Throwable r3) {
            Intrinsics.h(r3, "exception");
            this.f86130a = r3;
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof Failure) == true) goto L5;
            return false;
        L5:
            if (Intrinsics.c(this.f86130a, ((Failure) r3).f86130a) == false) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return this.f86130a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f86130a + ')';
        }
    }

    static {
        f86128b = new Companion(null);
    }

    private /* synthetic */ Result(Object r3) {
        this.f86129a = r3;
    }

    public static final /* synthetic */ Result a(Object r3) {
        return new Result(r3);
    }

    public static Object b(Object r3) {
        return r3;
    }

    public static boolean c(Object r3, Object r4) {
        if ((r4 instanceof Result) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(r3, ((Result) r4).k()) == true) goto L8;
        return false;
    L8:
        return true;
    }

    public static final boolean d(Object r3, Object r4) {
        return Intrinsics.c(r3, r4);
    }

    public static final Throwable f(Object r3) {
        if ((r3 instanceof Failure) == true) goto L5;
        return null;
    L5:
        return ((Failure) r3).f86130a;
    }

    public static int g(Object r3) {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return r3.hashCode();
    }

    public static final boolean h(Object r3) {
        return r3 instanceof Failure;
    }

    public static final boolean i(Object r3) {
        return !(r3 instanceof Failure);
    }

    public static String j(Object r3) {
        if ((r3 instanceof Failure) == false) goto L7;
        return ((Failure) r3).toString();
    L7:
        return "Success(" + r3 + ')';
    }

    public boolean equals(Object r3) {
        return c(this.f86129a, r3);
    }

    public int hashCode() {
        return g(this.f86129a);
    }

    public final /* synthetic */ Object k() {
        return this.f86129a;
    }

    public String toString() {
        return j(this.f86129a);
    }
}
