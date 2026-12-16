package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class CueEncoder {
    public CueEncoder() {
    }

    public byte[] encode(List<Cue> r3, long r4) {
        ArrayList<Bundle> r5 = BundleCollectionUtil.toBundleArrayList(r3, new a());
        Bundle r6 = new Bundle();
        r6.putParcelableArrayList("c", r5);
        r6.putLong("d", r4);
        Parcel r7 = Parcel.obtain();
        r7.writeBundle(r6);
        byte[] r8 = r7.marshall();
        r7.recycle();
        return r8;
    }
}
