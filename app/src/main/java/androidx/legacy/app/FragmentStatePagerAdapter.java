package androidx.legacy.app;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FragmentStatePagerAdapter extends PagerAdapter {
    private static final boolean DEBUG = false;
    private static final String TAG = "FragStatePagerAdapter";
    private FragmentTransaction mCurTransaction;
    private Fragment mCurrentPrimaryItem;
    private final FragmentManager mFragmentManager;
    private ArrayList<Fragment> mFragments;
    private ArrayList<Fragment.SavedState> mSavedState;

    @Deprecated
    public FragmentStatePagerAdapter(FragmentManager r3) {
        this.mCurTransaction = null;
        this.mSavedState = new ArrayList();
        this.mFragments = new ArrayList();
        this.mCurrentPrimaryItem = null;
        this.mFragmentManager = r3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public void destroyItem(ViewGroup r3, int r4, Object r5) {
        Fragment r6 = (Fragment) r5;
        if (this.mCurTransaction != null) goto L6;
        this.mCurTransaction = this.mFragmentManager.beginTransaction();
    L6:
        if (this.mSavedState.size() > r4) goto L8;
        this.mSavedState.add(null);
        goto L6
    L8:
        ArrayList<Fragment.SavedState> r7 = this.mSavedState;
        if (r6.isAdded() == false) goto L11;
        Fragment.SavedState r8 = this.mFragmentManager.saveFragmentInstanceState(r6);
    L12:
        r7.set(r4, r8);
        this.mFragments.set(r4, null);
        this.mCurTransaction.remove(r6);
        return;
    L11:
        r8 = null;
        goto L12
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

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public Object instantiateItem(ViewGroup r4, int r5) {
        if (this.mFragments.size() <= r5) goto L8;
        Fragment r3 = this.mFragments.get(r5);
        if (r3 == null) goto L8;
        return r3;
    L8:
        if (this.mCurTransaction != null) goto L10;
        this.mCurTransaction = this.mFragmentManager.beginTransaction();
    L10:
        Fragment r6 = getItem(r5);
        if (this.mSavedState.size() <= r5) goto L16;
        Fragment.SavedState r7 = this.mSavedState.get(r5);
        if (r7 == null) goto L16;
        r6.setInitialSavedState(r7);
    L16:
        if (this.mFragments.size() > r5) goto L18;
        this.mFragments.add(null);
        goto L16
    L18:
        r6.setMenuVisibility(false);
        FragmentCompat.setUserVisibleHint(r6, false);
        this.mFragments.set(r5, r6);
        this.mCurTransaction.add(r4.getId(), r6);
        return r6;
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
    public void restoreState(Parcelable r6, ClassLoader r7) {
        if (r6 == null) goto L21;
        Bundle r8 = (Bundle) r6;
        r8.setClassLoader(r7);
        Parcelable[] r9 = r8.getParcelableArray("states");
        this.mSavedState.clear();
        this.mFragments.clear();
        if (r9 == null) goto L9;
        int r3 = 0;
    L7:
        if (r3 >= r9.length) goto L9;
        this.mSavedState.add((Fragment.SavedState) r9[r3]);
        r3 = r3 + 1;
    L9:
        Iterator<T> r10 = r8.keySet().iterator();
    L11:
        if (r10.hasNext() == false) goto L32;
        String r4 = (String) r10.next();
        if (r4.startsWith("f") == false) goto L11;
        int r5 = Integer.parseInt(r4.substring(1));
        Fragment r11 = this.mFragmentManager.getFragment(r8, r4);
        if (r11 != null) goto L17;
        Log.w(TAG, "Bad fragment at key " + r4);
    L17:
        if (this.mFragments.size() > r5) goto L19;
        this.mFragments.add(null);
        goto L17
    L19:
        FragmentCompat.setMenuVisibility(r11, false);
        this.mFragments.set(r5, r11);
        goto L11
    L32:
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    public Parcelable saveState() {
        if (this.mSavedState.size() <= 0) goto L5;
        Bundle r3 = new Bundle();
        Fragment.SavedState[] r4 = new Fragment.SavedState[this.mSavedState.size()];
        this.mSavedState.toArray(r4);
        r3.putParcelableArray("states", r4);
    L6:
        int r5 = 0;
    L8:
        if (r5 >= this.mFragments.size()) goto L17;
        Fragment r6 = this.mFragments.get(r5);
        if (r6 == null) goto L16;
        if (r6.isAdded() == false) goto L16;
        if (r3 != null) goto L15;
        r3 = new Bundle();
    L15:
        this.mFragmentManager.putFragment(r3, "f" + r5, r6);
    L16:
        r5 = r5 + 1;
        goto L8
    L17:
        return r3;
    L5:
        r3 = null;
        goto L6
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
