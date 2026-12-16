package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.InlineMe;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class UnrecognizedInputFormatException extends ParserException {
    public final ImmutableList<SniffFailure> sniffFailures;
    public final Uri uri;

    @InlineMe
    @Deprecated
    public UnrecognizedInputFormatException(String r3, Uri r4) {
        this(r3, r4, ImmutableList.F());
    }

    @Override // androidx.media3.common.ParserException, java.lang.Throwable
    public String getMessage() {
        String r3 = super.getMessage();
        if (this.sniffFailures.isEmpty() == false) goto L6;
        return r3;
    L6:
        return r3 + "\nsniff failures: " + this.sniffFailures;
    }

    public UnrecognizedInputFormatException(String r4, Uri r5, List<? extends SniffFailure> r6) {
        super(r4, null, false, 1);
        this.uri = r5;
        this.sniffFailures = ImmutableList.y(r6);
    }
}
