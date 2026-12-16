package androidx.sqlite;

import androidx.annotation.IntRange;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nH&J\u001a\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\fH\u0016J\u001a\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0013H&J\u0012\u0010\u0014\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0015\u001a\u00020\b2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0016\u001a\u00020\n2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0017\u001a\u00020\f2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0018\u001a\u00020\u000e2\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0019\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u001a\u001a\u00020\u00112\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u001b\u001a\u00020\u00132\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u001c\u001a\u00020\u00112\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u001d\u001a\u00020\u0006H&J\u0012\u0010\u001e\u001a\u00020\u00132\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 H\u0016J\u0012\u0010!\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\"\u001a\u00020\u0011H&J\b\u0010#\u001a\u00020\u0004H&J\b\u0010$\u001a\u00020\u0004H&J\b\u0010%\u001a\u00020\u0004H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006&À\u0006\u0001"}, d2 = {"Landroidx/sqlite/SQLiteStatement;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "bindBlob", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "value", "", "bindDouble", "", "bindFloat", "", "bindLong", "", "bindInt", "bindBoolean", "", "bindText", "", "bindNull", "getBlob", "getDouble", "getFloat", "getLong", "getInt", "getBoolean", "getText", "isNull", "getColumnCount", "getColumnName", "getColumnNames", "", "getColumnType", "step", "reset", "clearBindings", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
public interface SQLiteStatement extends AutoCloseable {
    /* JADX INFO: renamed from: bindBlob */
    void mo66bindBlob(@IntRange(from = 1) int r3, @NotNull byte[] r4);

    default void bindBoolean(@IntRange(from = 1) int r3, boolean r4) {
        if (r4 == false) goto L4;
        long r5 = 1;
    L5:
        mo68bindLong(r3, r5);
        return;
    L4:
        r5 = 0;
        goto L5
    }

    /* JADX INFO: renamed from: bindDouble */
    void mo67bindDouble(@IntRange(from = 1) int r3, double r4);

    default void bindFloat(@IntRange(from = 1) int r3, float r4) {
        mo67bindDouble(r3, r4);
    }

    default void bindInt(@IntRange(from = 1) int r3, int r4) {
        mo68bindLong(r3, r4);
    }

    /* JADX INFO: renamed from: bindLong */
    void mo68bindLong(@IntRange(from = 1) int r3, long r4);

    /* JADX INFO: renamed from: bindNull */
    void mo69bindNull(@IntRange(from = 1) int r3);

    /* JADX INFO: renamed from: bindText */
    void mo70bindText(@IntRange(from = 1) int r3, @NotNull String r4);

    /* JADX INFO: renamed from: clearBindings */
    void mo71clearBindings();

    @Override // java.lang.AutoCloseable
    void close();

    @NotNull
    byte[] getBlob(@IntRange(from = 0) int r3);

    default boolean getBoolean(@IntRange(from = 0) int r5) {
        if (getLong(r5) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    int getColumnCount();

    @NotNull
    String getColumnName(@IntRange(from = 0) int r3);

    @NotNull
    default List<String> getColumnNames() {
        int r3 = getColumnCount();
        ArrayList r4 = new ArrayList(r3);
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4.add(getColumnName(r5));
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    int getColumnType(@IntRange(from = 0) int r3);

    double getDouble(@IntRange(from = 0) int r3);

    default float getFloat(@IntRange(from = 0) int r3) {
        return (float) getDouble(r3);
    }

    default int getInt(@IntRange(from = 0) int r3) {
        return (int) getLong(r3);
    }

    long getLong(@IntRange(from = 0) int r3);

    @NotNull
    String getText(@IntRange(from = 0) int r3);

    boolean isNull(@IntRange(from = 0) int r3);

    void reset();

    boolean step();
}
