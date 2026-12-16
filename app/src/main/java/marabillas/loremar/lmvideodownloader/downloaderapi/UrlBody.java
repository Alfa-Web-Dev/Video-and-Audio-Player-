package marabillas.loremar.lmvideodownloader.downloaderapi;

import androidx.annotation.Keep;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/downloaderapi/UrlBody;", "", "url", "", "formJson", "", "<init>", "(Ljava/lang/String;Z)V", "getUrl", "()Ljava/lang/String;", "getFormJson", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlBody {
    private final boolean formJson;

    @NotNull
    private final String url;

    public UrlBody(@NotNull String r3, boolean r4) {
        Intrinsics.h(r3, "url");
        this.url = r3;
        this.formJson = r4;
    }

    public static /* synthetic */ UrlBody copy$default(UrlBody r3, String r4, boolean r5, int r6, Object r7) {
        if ((r6 & 1) == 0) goto L6;
        r4 = r3.url;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r5 = r3.formJson;
    L9:
        return r3.copy(r4, r5);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    public final boolean component2() {
        return this.formJson;
    }

    @NotNull
    public final UrlBody copy(@NotNull String r3, boolean r4) {
        Intrinsics.h(r3, "url");
        return new UrlBody(r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof UrlBody) == true) goto L8;
        return false;
    L8:
        UrlBody r6 = (UrlBody) r5;
        if (Intrinsics.c(this.url, r6.url) == true) goto L12;
        return false;
    L12:
        if (this.formJson == r6.formJson) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean getFormJson() {
        return this.formJson;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (this.url.hashCode() * 31) + Boolean.hashCode(this.formJson);
    }

    @NotNull
    public String toString() {
        return "UrlBody(url=" + this.url + ", formJson=" + this.formJson + ")";
    }

    public /* synthetic */ UrlBody(String r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r4 = false;
    L5:
        this(r3, r4);
    }
}
