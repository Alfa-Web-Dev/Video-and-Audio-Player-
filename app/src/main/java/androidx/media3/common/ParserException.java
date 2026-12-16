package androidx.media3.common;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class ParserException extends IOException {
    public final boolean contentIsMalformed;
    public final int dataType;

    protected ParserException(@Nullable String r3, @Nullable Throwable r4, boolean r5, int r6) {
        super(r3, r4);
        this.contentIsMalformed = r5;
        this.dataType = r6;
    }

    public static ParserException createForMalformedContainer(@Nullable String r3, @Nullable Throwable r4) {
        return new ParserException(r3, r4, true, 1);
    }

    public static ParserException createForMalformedDataOfUnknownType(@Nullable String r3, @Nullable Throwable r4) {
        return new ParserException(r3, r4, true, 0);
    }

    public static ParserException createForMalformedManifest(@Nullable String r3, @Nullable Throwable r4) {
        return new ParserException(r3, r4, true, 4);
    }

    public static ParserException createForManifestWithUnsupportedFeature(@Nullable String r3, @Nullable Throwable r4) {
        return new ParserException(r3, r4, false, 4);
    }

    public static ParserException createForUnsupportedContainerFeature(@Nullable String r4) {
        return new ParserException(r4, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String r3 = super.getMessage();
        StringBuilder r4 = new StringBuilder();
        if (r3 == null) goto L5;
        String r5 = r3 + " ";
    L6:
        r4.append(r5);
        r4.append("{contentIsMalformed=");
        r4.append(this.contentIsMalformed);
        r4.append(", dataType=");
        r4.append(this.dataType);
        r4.append("}");
        return r4.toString();
    L5:
        r5 = "";
        goto L6
    }
}
