package kotlinx.serialization.json.internal;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonFriendModuleApi
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Lkotlinx/serialization/json/internal/InternalJsonReaderCodePointImpl;", "Lkotlinx/serialization/json/internal/InternalJsonReader;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "", "c", "()I", "", "buffer", "bufferOffset", "count", "a", "([CII)I", "", "Ljava/lang/Character;", "bufferedChar", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class InternalJsonReaderCodePointImpl implements InternalJsonReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Character f93284a;

    @Override // kotlinx.serialization.json.internal.InternalJsonReader
    public final int a(char[] r5, int r6, int r7) {
        Intrinsics.h(r5, "buffer");
        Character r3 = this.f93284a;
        if (r3 == null) goto L5;
        Intrinsics.e(r3);
        r5[r6] = r3.charValue();
        this.f93284a = null;
        int r4 = 1;
    L6:
        if (r4 >= r7) goto L16;
        if (b() == true) goto L16;
        int r8 = c();
        if (r8 <= 65535) goto L11;
        char r9 = (char) ((r8 >>> 10) + 55232);
        char r10 = (char) ((r8 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
        r5[r6 + r4] = r9;
        int r11 = r4 + 1;
        if (r11 < r7) goto L14;
        this.f93284a = Character.valueOf(r10);
        r4 = r11;
        goto L6
    L14:
        r5[r11 + r6] = r10;
        r4 = r4 + 2;
        goto L6
    L11:
        r5[r6 + r4] = (char) r8;
        r4 = r4 + 1;
    L16:
        if (r4 <= 0) goto L18;
        return r4;
    L18:
        return -1;
    L5:
        r4 = 0;
        goto L6
    }

    public abstract boolean b();

    public abstract int c();
}
