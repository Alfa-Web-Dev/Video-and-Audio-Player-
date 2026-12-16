package androidx.media3.common.text;

import android.os.Bundle;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function {
    public /* synthetic */ b() {
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object r3) {
        return Cue.fromBundle((Bundle) r3);
    }
}
