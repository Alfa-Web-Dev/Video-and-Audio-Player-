package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PagerAdapter {
    public static final int POSITION_NONE = -2;
    public static final int POSITION_UNCHANGED = -1;
    private final DataSetObservable mObservable;
    private DataSetObserver mViewPagerObserver;

    public PagerAdapter() {
        this.mObservable = new DataSetObservable();
    }

    public void destroyItem(@NonNull ViewGroup r3, int r4, @NonNull Object r5) {
        destroyItem(r3, r4, r5);
    }

    @Deprecated
    public void finishUpdate(@NonNull View r3) {
    }

    public abstract int getCount();

    public int getItemPosition(@NonNull Object r3) {
        return -1;
    }

    @Nullable
    public CharSequence getPageTitle(int r3) {
        return null;
    }

    public float getPageWidth(int r3) {
        return 1.0f;
    }

    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r3, int r4) {
        return instantiateItem(r3, r4);
    }

    public abstract boolean isViewFromObject(@NonNull View r3, @NonNull Object r4);

    public void notifyDataSetChanged() {
        monitor-enter(this);
        DataSetObserver r3 = this.mViewPagerObserver;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.onChanged();     // Catch: Throwable -> L6
    L8:
        monitor-exit(this);     // Catch: Throwable -> L6
        this.mObservable.notifyChanged();
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void registerDataSetObserver(@NonNull DataSetObserver r3) {
        this.mObservable.registerObserver(r3);
    }

    public void restoreState(@Nullable Parcelable r3, @Nullable ClassLoader r4) {
    }

    @Nullable
    public Parcelable saveState() {
        return null;
    }

    @Deprecated
    public void setPrimaryItem(@NonNull View r3, int r4, @NonNull Object r5) {
    }

    void setViewPagerObserver(DataSetObserver r3) {
        monitor-enter(this);
        this.mViewPagerObserver = r3;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Deprecated
    public void startUpdate(@NonNull View r3) {
    }

    public void unregisterDataSetObserver(@NonNull DataSetObserver r3) {
        this.mObservable.unregisterObserver(r3);
    }

    @Deprecated
    public void destroyItem(@NonNull View r3, int r4, @NonNull Object r5) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void finishUpdate(@NonNull ViewGroup r3) {
        finishUpdate(r3);
    }

    @NonNull
    @Deprecated
    public Object instantiateItem(@NonNull View r3, int r4) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    public void setPrimaryItem(@NonNull ViewGroup r3, int r4, @NonNull Object r5) {
        setPrimaryItem(r3, r4, r5);
    }

    public void startUpdate(@NonNull ViewGroup r3) {
        startUpdate(r3);
    }
}
