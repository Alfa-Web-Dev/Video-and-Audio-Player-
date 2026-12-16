package marabillas.loremar.lmvideodownloader.downloaderapi;

import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.DiffUtil;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/downloaderapi/ApiVideoModelItem;", "", TypedValues.TransitionType.S_DURATION, "", "thumb", "type", "variants", "", "Lmarabillas/loremar/lmvideodownloader/downloaderapi/Variant;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getDuration", "()Ljava/lang/String;", "getThumb", "getType", "getVariants", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApiVideoModelItem {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final DiffUtil.ItemCallback<ApiVideoModelItem> DIFF = null;

    @Nullable
    private final String duration;

    @Nullable
    private final String thumb;

    @Nullable
    private final String type;

    @Nullable
    private final List<Variant> variants;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lmarabillas/loremar/lmvideodownloader/downloaderapi/ApiVideoModelItem$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lmarabillas/loremar/lmvideodownloader/downloaderapi/ApiVideoModelItem;", "DIFF", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "a", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "videoDownloader_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final DiffUtil.ItemCallback a() {
            return ApiVideoModelItem.access$getDIFF$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        DIFF = new ApiVideoModelItem$Companion$DIFF$1();
    }

    public ApiVideoModelItem(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable List<Variant> r6) {
        this.duration = r3;
        this.thumb = r4;
        this.type = r5;
        this.variants = r6;
    }

    public static final /* synthetic */ DiffUtil.ItemCallback access$getDIFF$cp() {
        return DIFF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApiVideoModelItem copy$default(ApiVideoModelItem r3, String r4, String r5, String r6, List r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r4 = r3.duration;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r5 = r3.thumb;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r6 = r3.type;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r7 = r3.variants;
    L15:
        return r3.copy(r4, r5, r6, r7);
    }

    @Nullable
    public final String component1() {
        return this.duration;
    }

    @Nullable
    public final String component2() {
        return this.thumb;
    }

    @Nullable
    public final String component3() {
        return this.type;
    }

    @Nullable
    public final List<Variant> component4() {
        return this.variants;
    }

    @NotNull
    public final ApiVideoModelItem copy(@Nullable String r3, @Nullable String r4, @Nullable String r5, @Nullable List<Variant> r6) {
        return new ApiVideoModelItem(r3, r4, r5, r6);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ApiVideoModelItem) == true) goto L8;
        return false;
    L8:
        ApiVideoModelItem r6 = (ApiVideoModelItem) r5;
        if (Intrinsics.c(this.duration, r6.duration) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.thumb, r6.thumb) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.type, r6.type) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.variants, r6.variants) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Nullable
    public final String getDuration() {
        return this.duration;
    }

    @Nullable
    public final String getThumb() {
        return this.thumb;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final List<Variant> getVariants() {
        return this.variants;
    }

    public int hashCode() {
        String r3 = this.duration;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.thumb;
        if (r7 != null) goto L9;
        int r8 = 0;
    L10:
        int r9 = (r6 + r8) * 31;
        String r10 = this.type;
        if (r10 != null) goto L13;
        int r11 = 0;
    L14:
        int r12 = (r9 + r11) * 31;
        List<Variant> r13 = this.variants;
        if (r13 == null) goto L19;
        r4 = r13.hashCode();
    L19:
        return r12 + r4;
    L13:
        r11 = r10.hashCode();
        goto L14
    L9:
        r8 = r7.hashCode();
        goto L10
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ApiVideoModelItem(duration=" + this.duration + ", thumb=" + this.thumb + ", type=" + this.type + ", variants=" + this.variants + ")";
    }
}
