package androidx.legacy.app;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FragmentPagerAdapter extends PagerAdapter {
    private static final boolean DEBUG = false;
    private static final String TAG = "FragmentPagerAdapter";
    private FragmentTransaction mCurTransaction;
    private Fragment mCurrentPrimaryItem;
    private final FragmentManager mFragmentManager;

    @Deprecated
    public FragmentPagerAdapter(FragmentManager r3) {
        this.mCurTransaction = null;
        this.mCurrentPrimaryItem = null;
        this.mFragmentManager = r3;
    }

    private static String makeFragmentName(int r3, long r4) {
        return "android:switcher:" + r3 + ":" + r4;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void destroyItem(ViewGroup r3, int r4, Object r5) {
        if (this.mCurTransaction != null) goto L5;
        this.mCurTransaction = this.mFragmentManager.beginTransaction();
    L5:
        this.mCurTransaction.detach((Fragment) r5);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void finishUpdate(ViewGroup r3) {
        FragmentTransaction r4 = this.mCurTransaction;
        if (r4 == null) goto L6;
        r4.commitAllowingStateLoss();
        this.mCurTransaction = null;
        this.mFragmentManager.executePendingTransactions();
        return;
    }

    @Deprecated
    public abstract Fragment getItem(int r3);

    @Deprecated
    public long getItemId(int r3) {
        return r3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public Object instantiateItem(ViewGroup r5, int r6) {
        if (this.mCurTransaction != null) goto L5;
        this.mCurTransaction = this.mFragmentManager.beginTransaction();
    L5:
        long r3 = getItemId(r6);
        String r4 = makeFragmentName(r5.getId(), r3);
        Fragment r7 = this.mFragmentManager.findFragmentByTag(r4);
        if (r7 == null) goto L8;
        this.mCurTransaction.attach(r7);
    L10:
        if (r7 == this.mCurrentPrimaryItem) goto L12;
        r7.setMenuVisibility(false);
        FragmentCompat.setUserVisibleHint(r7, false);
    L12:
        return r7;
    L8:
        r7 = getItem(r6);
        this.mCurTransaction.add(r5.getId(), r7, makeFragmentName(r5.getId(), r3));
        goto L10
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public boolean isViewFromObject(View r3, Object r4) {
        if (((Fragment) r4).getView() != r3) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void restoreState(Parcelable r3, ClassLoader r4) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void setPrimaryItem(ViewGroup r3, int r4, Object r5) {
        Fragment r6 = (Fragment) r5;
        Fragment r7 = this.mCurrentPrimaryItem;
        if (r6 == r7) goto L10;
        if (r7 == null) goto L6;
        r7.setMenuVisibility(false);
        FragmentCompat.setUserVisibleHint(this.mCurrentPrimaryItem, false);
    L6:
        if (r6 == null) goto L8;
        r6.setMenuVisibility(true);
        FragmentCompat.setUserVisibleHint(r6, true);
    L8:
        this.mCurrentPrimaryItem = r6;
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void startUpdate(ViewGroup r3) {
        if (r3.getId() == (-1)) goto L6;
        return;
    L6:
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
