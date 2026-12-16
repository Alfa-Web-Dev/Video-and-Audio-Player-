package ads_mobile_sdk;

import androidx.webkit.StartUpLocation;
import androidx.webkit.WebViewStartUpResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i94 implements v61 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewStartUpResult f6896a;

    public i94(WebViewStartUpResult r3) {
        this.f6896a = r3;
    }

    @Override // ads_mobile_sdk.v61
    public final List a() {
        List<StartUpLocation> r3 = this.f6896a.getNonUiThreadBlockingStartUpLocations();     // Catch: Throwable -> L17
        if (r3 == null) goto L16;
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L17
        Iterator<T> r5 = r3.iterator();     // Catch: Throwable -> L17
    L6:
        if (r5.hasNext() == false) goto L15;
        Throwable r6 = ((StartUpLocation) r5.next()).getStackInformation();     // Catch: Throwable -> L17
        if (r6 == null) goto L11;
        String r7 = r6.toString();     // Catch: Throwable -> L17
    L12:
        if (r7 == null) goto L6;
        r4.add(r7);     // Catch: Throwable -> L17
        goto L6
    L11:
        r7 = null;
        goto L12
    L15:
        return r4;
    L16:
        return null;
    }

    @Override // ads_mobile_sdk.v61
    public final List b() {
        List<StartUpLocation> r3 = this.f6896a.getUiThreadBlockingStartUpLocations();     // Catch: Throwable -> L17
        if (r3 == null) goto L16;
        ArrayList r4 = new ArrayList();     // Catch: Throwable -> L17
        Iterator<T> r5 = r3.iterator();     // Catch: Throwable -> L17
    L6:
        if (r5.hasNext() == false) goto L15;
        Throwable r6 = ((StartUpLocation) r5.next()).getStackInformation();     // Catch: Throwable -> L17
        if (r6 == null) goto L11;
        String r7 = r6.toString();     // Catch: Throwable -> L17
    L12:
        if (r7 == null) goto L6;
        r4.add(r7);     // Catch: Throwable -> L17
        goto L6
    L11:
        r7 = null;
        goto L12
    L15:
        return r4;
    L16:
        return null;
    }

    @Override // ads_mobile_sdk.v61
    public final Long getMaxTimePerTaskInUiThreadMillis() {
        return this.f6896a.getMaxTimePerTaskInUiThreadMillis();
    L4:
        return null;
    }

    @Override // ads_mobile_sdk.v61
    public final Long getTotalTimeInUiThreadMillis() {
        return this.f6896a.getTotalTimeInUiThreadMillis();
    L4:
        return null;
    }
}
