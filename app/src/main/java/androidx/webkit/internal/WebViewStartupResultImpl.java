package androidx.webkit.internal;

import androidx.webkit.StartUpLocation;
import androidx.webkit.WebViewStartUpResult;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewStartupResultImpl implements WebViewStartUpResult, BiConsumer<Integer, Object> {
    private List<StartUpLocation> mAsyncStartupLocations;
    private List<StartUpLocation> mBlockingStartupLocations;
    private Long mMaxTimePerTaskUiThreadMillis;
    private Long mTotalTimeUiThreadMillis;

    private static class StartUpLocationImpl implements StartUpLocation {
        private final Throwable mThrowable;

        StartUpLocationImpl(Throwable r3) {
            this.mThrowable = r3;
        }

        @Override // androidx.webkit.StartUpLocation
        public Throwable getStackInformation() {
            return this.mThrowable;
        }
    }

    public WebViewStartupResultImpl(Consumer<BiConsumer<Integer, Object>> r3) {
        this.mBlockingStartupLocations = new ArrayList();
        this.mAsyncStartupLocations = new ArrayList();
        r3.accept(this);
    }

    @Override // java.util.function.BiConsumer
    public /* bridge */ /* synthetic */ void accept(Integer r3, Object r4) {
        accept2(r3, r4);
    }

    @Override // androidx.webkit.WebViewStartUpResult
    public Long getMaxTimePerTaskInUiThreadMillis() {
        return this.mMaxTimePerTaskUiThreadMillis;
    }

    @Override // androidx.webkit.WebViewStartUpResult
    public List<StartUpLocation> getNonUiThreadBlockingStartUpLocations() {
        return this.mAsyncStartupLocations;
    }

    @Override // androidx.webkit.WebViewStartUpResult
    public Long getTotalTimeInUiThreadMillis() {
        return this.mTotalTimeUiThreadMillis;
    }

    @Override // androidx.webkit.WebViewStartUpResult
    public List<StartUpLocation> getUiThreadBlockingStartUpLocations() {
        return this.mBlockingStartupLocations;
    }

    /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
    public void accept2(Integer r3, Object r4) {
        int r5 = r3.intValue();
        if (r5 != 0) goto L5;
        if (r4 == null) goto L33;
        this.mTotalTimeUiThreadMillis = (Long) r4;
        return;
    L33:
        return;
    L5:
        if (r5 != 1) goto L7;
        if (r4 == null) goto L32;
        this.mMaxTimePerTaskUiThreadMillis = (Long) r4;
        return;
    L32:
        return;
    L7:
        if (r5 != 2) goto L9;
        this.mBlockingStartupLocations.add(new StartUpLocationImpl((Throwable) r4));
        return;
    L9:
        if (r5 == 3) goto L16;
        if (r3.intValue() < 0) goto L14;
        return;
    L14:
        throw new UnsupportedOperationException("The current AndroidX version doesn't support this callback value: " + r3);
    L16:
        if ((r4 instanceof List) == false) goto L21;
        List r6 = (List) r4;
        if (r6.isEmpty() == true) goto L31;
        this.mAsyncStartupLocations.add(new StartUpLocationImpl((Throwable) r6.get(0)));
        return;
    L31:
        return;
    L21:
        this.mAsyncStartupLocations.add(new StartUpLocationImpl((Throwable) r4));
    }
}
