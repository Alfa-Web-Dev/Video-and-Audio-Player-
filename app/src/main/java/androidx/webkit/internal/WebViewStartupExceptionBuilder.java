package androidx.webkit.internal;

import androidx.webkit.WebViewStartupException;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewStartupExceptionBuilder implements BiConsumer<Integer, Object> {
    Integer mErrorCode;
    String mErrorMessage;

    public WebViewStartupExceptionBuilder() {
    }

    public static WebViewStartupException buildException(Consumer<BiConsumer<Integer, Object>> r3) {
        WebViewStartupExceptionBuilder r4 = new WebViewStartupExceptionBuilder();
        r3.accept(r4);
        Integer r5 = r4.mErrorCode;
        if (r5 == null) goto L5;
        r5.getClass();
        return new WebViewStartupException(r4.mErrorMessage);
    L5:
        return new WebViewStartupException(r4.mErrorMessage);
    }

    @Override // java.util.function.BiConsumer
    public /* bridge */ /* synthetic */ void accept(Integer r3, Object r4) {
        accept2(r3, r4);
    }

    /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
    public void accept2(Integer r3, Object r4) {
        int r5 = r3.intValue();
        if (r5 != 0) goto L5;
        this.mErrorCode = (Integer) r4;
        return;
    L5:
        if (r5 != 1) goto L7;
        this.mErrorMessage = (String) r4;
        return;
    L7:
        if (r3.intValue() < 0) goto L10;
        return;
    L10:
        throw new UnsupportedOperationException("The current AndroidX version doesn't support this callback value: " + r3);
    }
}
