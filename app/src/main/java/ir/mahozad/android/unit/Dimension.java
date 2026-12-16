package ir.mahozad.android.unit;

import android.content.res.Resources;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jacoco.agent.rt.internal_8ff85ea.Offline;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078$X¤\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lir/mahozad/android/unit/Dimension;", "", "<init>", "()V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "c", "()F", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "px", "DP", "PX", "SP", "Lir/mahozad/android/unit/Dimension$PX;", "Lir/mahozad/android/unit/Dimension$DP;", "Lir/mahozad/android/unit/Dimension$SP;", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class Dimension {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static transient /* synthetic */ boolean[] f85984a;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Lir/mahozad/android/unit/Dimension$DP;", "Lir/mahozad/android/unit/Dimension;", "", "value", "<init>", "(F)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "()F", "px", "d", "getDp", "dp", "e", "getSp", "sp", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class DP extends Dimension {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static transient /* synthetic */ boolean[] f85985f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f85986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f85987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f85988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f85989e;

        public DP(float r4) {
            boolean[] r3 = a();
            super(null);
            this.f85986b = r4;
            r3[0] = true;
            this.f85987c = c() * Resources.getSystem().getDisplayMetrics().density;
            r3[1] = true;
            this.f85988d = c();
            r3[2] = true;
            this.f85989e = new PX(b()).e();
            r3[3] = true;
        }

        private static /* synthetic */ boolean[] a() {
            boolean[] r3 = f85985f;
            if (r3 != null) goto L6;
            boolean[] r4 = Offline.a(5520274231067857419L, "ir/mahozad/android/unit/Dimension$DP", 19);
            f85985f = r4;
            return r4;
        L6:
            return r3;
        }

        @Override // ir.mahozad.android.unit.Dimension
        public float b() {
            boolean[] r3 = a();
            float r4 = this.f85987c;
            r3[5] = true;
            return r4;
        }

        @Override // ir.mahozad.android.unit.Dimension
        protected float c() {
            boolean[] r3 = a();
            float r4 = this.f85986b;
            r3[4] = true;
            return r4;
        }

        public boolean equals(Object r5) {
            boolean[] r3 = a();
            if (this != r5) goto L7;
            r3[15] = true;
            return true;
        L7:
            if ((r5 instanceof DP) == true) goto L11;
            r3[16] = true;
            return false;
        L11:
            if (Intrinsics.c(Float.valueOf(c()), Float.valueOf(((DP) r5).c())) == true) goto L14;
            r3[17] = true;
            return false;
        L14:
            r3[18] = true;
            return true;
        }

        public int hashCode() {
            boolean[] r3 = a();
            int r4 = Float.hashCode(c());
            r3[14] = true;
            return r4;
        }

        @Override // ir.mahozad.android.unit.Dimension
        public String toString() {
            boolean[] r3 = a();
            String r4 = "DP(value=" + c() + ')';
            r3[13] = true;
            return r4;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014¨\u0006\u001a"}, d2 = {"Lir/mahozad/android/unit/Dimension$PX;", "Lir/mahozad/android/unit/Dimension;", "", "value", "<init>", "(F)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "()F", "px", "d", "dp", "e", "sp", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class PX extends Dimension {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static transient /* synthetic */ boolean[] f85990f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f85991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f85992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f85993d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f85994e;

        public PX(float r4) {
            boolean[] r3 = a();
            super(null);
            this.f85991b = r4;
            r3[0] = true;
            this.f85992c = c();
            r3[1] = true;
            this.f85993d = c() / Resources.getSystem().getDisplayMetrics().density;
            r3[2] = true;
            this.f85994e = c() / Resources.getSystem().getDisplayMetrics().scaledDensity;
            r3[3] = true;
        }

        private static /* synthetic */ boolean[] a() {
            boolean[] r3 = f85990f;
            if (r3 != null) goto L6;
            boolean[] r4 = Offline.a(-2543752289420273046L, "ir/mahozad/android/unit/Dimension$PX", 19);
            f85990f = r4;
            return r4;
        L6:
            return r3;
        }

        @Override // ir.mahozad.android.unit.Dimension
        public float b() {
            boolean[] r3 = a();
            float r4 = this.f85992c;
            r3[5] = true;
            return r4;
        }

        @Override // ir.mahozad.android.unit.Dimension
        protected float c() {
            boolean[] r3 = a();
            float r4 = this.f85991b;
            r3[4] = true;
            return r4;
        }

        public float d() {
            boolean[] r3 = a();
            float r4 = this.f85993d;
            r3[6] = true;
            return r4;
        }

        public float e() {
            boolean[] r3 = a();
            float r4 = this.f85994e;
            r3[7] = true;
            return r4;
        }

        public boolean equals(Object r5) {
            boolean[] r3 = a();
            if (this != r5) goto L7;
            r3[15] = true;
            return true;
        L7:
            if ((r5 instanceof PX) == true) goto L11;
            r3[16] = true;
            return false;
        L11:
            if (Intrinsics.c(Float.valueOf(c()), Float.valueOf(((PX) r5).c())) == true) goto L14;
            r3[17] = true;
            return false;
        L14:
            r3[18] = true;
            return true;
        }

        public int hashCode() {
            boolean[] r3 = a();
            int r4 = Float.hashCode(c());
            r3[14] = true;
            return r4;
        }

        @Override // ir.mahozad.android.unit.Dimension
        public String toString() {
            boolean[] r3 = a();
            String r4 = "PX(value=" + c() + ')';
            r3[13] = true;
            return r4;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u001b\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001c"}, d2 = {"Lir/mahozad/android/unit/Dimension$SP;", "Lir/mahozad/android/unit/Dimension;", "", "value", "<init>", "(F)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "()F", "px", "d", "getDp", "dp", "e", "getSp", "sp", "piechart_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class SP extends Dimension {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static transient /* synthetic */ boolean[] f85995f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f85996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f85997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f85998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f85999e;

        public SP(float r4) {
            boolean[] r3 = a();
            super(null);
            this.f85996b = r4;
            r3[0] = true;
            this.f85997c = c() * Resources.getSystem().getDisplayMetrics().scaledDensity;
            r3[1] = true;
            this.f85998d = new PX(b()).d();
            r3[2] = true;
            this.f85999e = c();
            r3[3] = true;
        }

        private static /* synthetic */ boolean[] a() {
            boolean[] r3 = f85995f;
            if (r3 != null) goto L6;
            boolean[] r4 = Offline.a(-363400867202463071L, "ir/mahozad/android/unit/Dimension$SP", 19);
            f85995f = r4;
            return r4;
        L6:
            return r3;
        }

        @Override // ir.mahozad.android.unit.Dimension
        public float b() {
            boolean[] r3 = a();
            float r4 = this.f85997c;
            r3[5] = true;
            return r4;
        }

        @Override // ir.mahozad.android.unit.Dimension
        protected float c() {
            boolean[] r3 = a();
            float r4 = this.f85996b;
            r3[4] = true;
            return r4;
        }

        public boolean equals(Object r5) {
            boolean[] r3 = a();
            if (this != r5) goto L7;
            r3[15] = true;
            return true;
        L7:
            if ((r5 instanceof SP) == true) goto L11;
            r3[16] = true;
            return false;
        L11:
            if (Intrinsics.c(Float.valueOf(c()), Float.valueOf(((SP) r5).c())) == true) goto L14;
            r3[17] = true;
            return false;
        L14:
            r3[18] = true;
            return true;
        }

        public int hashCode() {
            boolean[] r3 = a();
            int r4 = Float.hashCode(c());
            r3[14] = true;
            return r4;
        }

        @Override // ir.mahozad.android.unit.Dimension
        public String toString() {
            boolean[] r3 = a();
            String r4 = "SP(value=" + c() + ')';
            r3[13] = true;
            return r4;
        }
    }

    public /* synthetic */ Dimension(DefaultConstructorMarker r3) {
        boolean[] r4 = a();
        this();
        r4[4] = true;
    }

    private static /* synthetic */ boolean[] a() {
        boolean[] r3 = f85984a;
        if (r3 != null) goto L6;
        boolean[] r4 = Offline.a(703527878126040732L, "ir/mahozad/android/unit/Dimension", 5);
        f85984a = r4;
        return r4;
    L6:
        return r3;
    }

    public abstract float b();

    protected abstract float c();

    public String toString() {
        boolean[] r3 = a();
        StringBuilder r4 = new StringBuilder();
        r4.append(Reflection.b(getClass()).r());
        r4.append(": ");
        r4.append(c());
        String r5 = Reflection.b(getClass()).r();
        if (r5 != null) goto L5;
        r3[1] = true;
        String r6 = null;
    L6:
        r4.append(r6);
        String r7 = r4.toString();
        r3[3] = true;
        return r7;
    L5:
        r6 = r5.toLowerCase(Locale.ROOT);
        Intrinsics.g(r6, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
        r3[2] = true;
        goto L6
    }

    private Dimension() {
        a()[0] = true;
    }
}
