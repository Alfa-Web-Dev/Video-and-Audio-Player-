package androidx.webkit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Profile.ExperimentalUrlPrefetch
public class NoVarySearchHeader {
    public final List<String> consideredQueryParameters;
    public final boolean ignoreDifferencesInParameters;
    public final List<String> ignoredQueryParameters;
    public final boolean varyOnKeyOrder;

    private NoVarySearchHeader(boolean r3, boolean r4, List<String> r5, List<String> r6) {
        this.varyOnKeyOrder = r3;
        this.ignoreDifferencesInParameters = r4;
        this.ignoredQueryParameters = Collections.unmodifiableList(new ArrayList(r5));
        this.consideredQueryParameters = Collections.unmodifiableList(new ArrayList(r6));
    }

    @Profile.ExperimentalUrlPrefetch
    public static NoVarySearchHeader alwaysVaryHeader() {
        List r3 = Collections.EMPTY_LIST;
        return new NoVarySearchHeader(true, false, r3, r3);
    }

    @Profile.ExperimentalUrlPrefetch
    public static NoVarySearchHeader neverVaryExcept(boolean r3, List<String> r4) {
        return new NoVarySearchHeader(r3, true, Collections.EMPTY_LIST, r4);
    }

    @Profile.ExperimentalUrlPrefetch
    public static NoVarySearchHeader neverVaryHeader() {
        List r3 = Collections.EMPTY_LIST;
        return new NoVarySearchHeader(false, true, r3, r3);
    }

    @Profile.ExperimentalUrlPrefetch
    public static NoVarySearchHeader varyExcept(boolean r3, List<String> r4) {
        return new NoVarySearchHeader(r3, false, r4, Collections.EMPTY_LIST);
    }
}
