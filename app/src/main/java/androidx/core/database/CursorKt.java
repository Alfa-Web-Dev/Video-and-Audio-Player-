package androidx.core.database;

import android.database.Cursor;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b\u001a\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\u0007\u001a\u001c\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\n\u001a\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0004*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\f\u001a\u001c\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\u000f\u001a\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u0014*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0086\b¨\u0006\u0015"}, d2 = {"getBlobOrNull", "", "Landroid/database/Cursor;", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "getDoubleOrNull", "", "(Landroid/database/Cursor;I)Ljava/lang/Double;", "getFloatOrNull", "", "(Landroid/database/Cursor;I)Ljava/lang/Float;", "getIntOrNull", "(Landroid/database/Cursor;I)Ljava/lang/Integer;", "getLongOrNull", "", "(Landroid/database/Cursor;I)Ljava/lang/Long;", "getShortOrNull", "", "(Landroid/database/Cursor;I)Ljava/lang/Short;", "getStringOrNull", "", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CursorKt {
    @Nullable
    public static final byte[] getBlobOrNull(@NotNull Cursor r3, int r4) {
        if (r3.isNull(r4) == false) goto L7;
        return null;
    L7:
        return r3.getBlob(r4);
    }

    @Nullable
    public static final Double getDoubleOrNull(@NotNull Cursor r3, int r4) {
        if (r3.isNull(r4) == false) goto L7;
        return null;
    L7:
        return Double.valueOf(r3.getDouble(r4));
    }

    @Nullable
    public static final Float getFloatOrNull(@NotNull Cursor r3, int r4) {
        if (r3.isNull(r4) == false) goto L7;
        return null;
    L7:
        return Float.valueOf(r3.getFloat(r4));
    }

    @Nullable
    public static final Integer getIntOrNull(@NotNull Cursor r3, int r4) {
        if (r3.isNull(r4) == false) goto L7;
        return null;
    L7:
        return Integer.valueOf(r3.getInt(r4));
    }

    @Nullable
    public static final Long getLongOrNull(@NotNull Cursor r3, int r4) {
        if (r3.isNull(r4) == false) goto L7;
        return null;
    L7:
        return Long.valueOf(r3.getLong(r4));
    }

    @Nullable
    public static final Short getShortOrNull(@NotNull Cursor r3, int r4) {
        if (r3.isNull(r4) == false) goto L7;
        return null;
    L7:
        return Short.valueOf(r3.getShort(r4));
    }

    @Nullable
    public static final String getStringOrNull(@NotNull Cursor r3, int r4) {
        if (r3.isNull(r4) == false) goto L7;
        return null;
    L7:
        return r3.getString(r4);
    }
}
