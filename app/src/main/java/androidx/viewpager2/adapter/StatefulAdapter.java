package androidx.viewpager2.adapter;

import android.os.Parcelable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface StatefulAdapter {
    void restoreState(@NonNull Parcelable r3);

    @NonNull
    Parcelable saveState();
}
