package androidx.media3.database;

import android.database.SQLException;
import androidx.media3.common.util.UnstableApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class DatabaseIOException extends IOException {
    public DatabaseIOException(SQLException r3) {
        super(r3);
    }

    public DatabaseIOException(SQLException r3, String r4) {
        super(r4, r3);
    }
}
