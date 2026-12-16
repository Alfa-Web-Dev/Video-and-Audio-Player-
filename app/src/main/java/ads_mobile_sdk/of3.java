package ads_mobile_sdk;

import androidx.javascriptengine.JavaScriptIsolate;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
public final class of3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f11610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f11611b;

    public of3(CoroutineScope r3) {
        Intrinsics.h(r3, "backgroundScope");
        this.f11610a = r3;
        this.f11611b = new ConcurrentHashMap();
    }

    public static final /* synthetic */ ConcurrentHashMap a(of3 r3) {
        return r3.f11611b;
    }

    public final void a() {
        Collection r3 = this.f11611b.values();
        Intrinsics.g(r3, "<get-values>(...)");
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Job r5 = (Job) r4.next();
        Intrinsics.e(r5);
        Job.DefaultImpls.a(r5, null, 1, null);
        goto L4
    L6:
        this.f11611b.clear();
    }

    public final void a(JavaScriptIsolate r12, JsonObject r13) {
        Intrinsics.h(r12, "isolate");
        Intrinsics.h(r13, "commandJson");
        String r3 = r13.get("action").getAsString();
        String r6 = r13.get("id").getAsString();
        if (r3 == null) goto L37;
        int r4 = r3.hashCode();
        if (r4 == (-1735228601)) goto L33;
        if (r4 == (-1337725356)) goto L26;
        if (r4 == (-167812558)) goto L19;
        if (r4 != 1659754143) goto L37;
        if (r3.equals("setTimeout") == false) goto L37;
        long r5 = r13.get("delay").getAsLong();
        Job r14 = f34.a(this.f11610a, null, new mf3(r5, r12, r6, this, null), 3);
        ConcurrentHashMap r7 = this.f11611b;
        Intrinsics.e(r6);
        r7.put(r6, r14);
        return;
    L19:
        if (r3.equals("clearInterval") == false) goto L40;
        Job r15 = (Job) this.f11611b.remove(r6);
        if (r15 == null) goto L38;
        Job.DefaultImpls.a(r15, null, 1, null);
        return;
    L38:
        return;
    L40:
        return;
    L26:
        if (r3.equals("clearTimeout") == false) goto L41;
        Job r16 = (Job) this.f11611b.remove(r6);
        if (r16 == null) goto L39;
        Job.DefaultImpls.a(r16, null, 1, null);
        return;
    L39:
        return;
    L41:
        return;
    L33:
        if (r3.equals("setInterval") == false) goto L42;
        long r8 = RangesKt.f(r13.get("delay").getAsLong(), 4);
        Job r17 = f34.a(this.f11610a, null, new nf3(r8, r12, r6, null), 3);
        ConcurrentHashMap r9 = this.f11611b;
        Intrinsics.e(r6);
        r9.put(r6, r17);
        return;
    L42:
        return;
    }
}
