package androidx.legacy.app;

import android.R;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {
    private boolean mAttached;
    private int mContainerId;
    private Context mContext;
    private FragmentManager mFragmentManager;
    private TabInfo mLastTab;
    private TabHost.OnTabChangeListener mOnTabChangeListener;
    private FrameLayout mRealTabContent;
    private final ArrayList<TabInfo> mTabs;

    static class DummyTabFactory implements TabHost.TabContentFactory {
        private final Context mContext;

        public DummyTabFactory(Context r3) {
            this.mContext = r3;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String r3) {
            View r4 = new View(this.mContext);
            r4.setMinimumWidth(0);
            r4.setMinimumHeight(0);
            return r4;
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;
        String curTab;

        static {
            CREATOR = new AnonymousClass1();
        }

        SavedState(Parcelable r3) {
            super(r3);
        }

        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.curTab + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel r3, int r4) {
            super.writeToParcel(r3, r4);
            r3.writeString(this.curTab);
        }

        SavedState(Parcel r3) {
            super(r3);
            this.curTab = r3.readString();
        }
    }

    static final class TabInfo {
        final Bundle args;
        final Class<?> clss;
        Fragment fragment;
        final String tag;

        TabInfo(String r3, Class<?> r4, Bundle r5) {
            this.tag = r3;
            this.clss = r4;
            this.args = r5;
        }
    }

    @Deprecated
    public FragmentTabHost(Context r3) {
        super(r3, null);
        this.mTabs = new ArrayList();
        initFragmentTabHost(r3, null);
    }

    private FragmentTransaction doTabChanged(String r5, FragmentTransaction r6) {
        TabInfo r3 = null;
        int r4 = 0;
    L4:
        if (r4 >= this.mTabs.size()) goto L9;
        TabInfo r7 = this.mTabs.get(r4);
        if (r7.tag.equals(r5) == false) goto L8;
        r3 = r7;
    L8:
        r4 = r4 + 1;
        goto L4
    L9:
        if (r3 == null) goto L26;
        if (this.mLastTab == r3) goto L24;
        if (r6 != null) goto L14;
        r6 = this.mFragmentManager.beginTransaction();
    L14:
        TabInfo r8 = this.mLastTab;
        if (r8 == null) goto L19;
        Fragment r9 = r8.fragment;
        if (r9 == null) goto L19;
        r6.detach(r9);
    L19:
        Fragment r10 = r3.fragment;
        if (r10 != null) goto L22;
        Fragment r11 = Fragment.instantiate(this.mContext, r3.clss.getName(), r3.args);
        r3.fragment = r11;
        r6.add(this.mContainerId, r11, r3.tag);
    L23:
        this.mLastTab = r3;
        goto L24
    L22:
        r6.attach(r10);
    L24:
        return r6;
    L26:
        throw new IllegalStateException("No tab known for tag " + r5);
    }

    private void ensureContent() {
        if (this.mRealTabContent != null) goto L9;
        FrameLayout r3 = (FrameLayout) findViewById(this.mContainerId);
        this.mRealTabContent = r3;
        if (r3 == null) goto L8;
        return;
    L8:
        throw new IllegalStateException("No tab content FrameLayout found for id " + this.mContainerId);
    }

    private void ensureHierarchy(Context r8) {
        if (findViewById(R.id.tabs) != null) goto L6;
        LinearLayout r3 = new LinearLayout(r8);
        r3.setOrientation(1);
        addView(r3, new FrameLayout.LayoutParams(-1, -1));
        TabWidget r4 = new TabWidget(r8);
        r4.setId(R.id.tabs);
        r4.setOrientation(0);
        r3.addView(r4, new LinearLayout.LayoutParams(-1, -2, 0.0f));
        FrameLayout r5 = new FrameLayout(r8);
        r5.setId(R.id.tabcontent);
        r3.addView(r5, new LinearLayout.LayoutParams(0, 0, 0.0f));
        FrameLayout r6 = new FrameLayout(r8);
        this.mRealTabContent = r6;
        r6.setId(this.mContainerId);
        r3.addView(r6, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        return;
    }

    private void initFragmentTabHost(Context r3, AttributeSet r4) {
        TypedArray r5 = r3.obtainStyledAttributes(r4, new int[]{R.attr.inflatedId}, 0, 0);
        this.mContainerId = r5.getResourceId(0, 0);
        r5.recycle();
        super.setOnTabChangedListener(this);
    }

    @Deprecated
    public void addTab(TabHost.TabSpec r3, Class<?> r4, Bundle r5) {
        r3.setContent(new DummyTabFactory(this.mContext));
        String r6 = r3.getTag();
        TabInfo r7 = new TabInfo(r6, r4, r5);
        if (this.mAttached == false) goto L9;
        Fragment r8 = this.mFragmentManager.findFragmentByTag(r6);
        r7.fragment = r8;
        if (r8 == null) goto L9;
        if (r8.isDetached() == true) goto L9;
        FragmentTransaction r9 = this.mFragmentManager.beginTransaction();
        r9.detach(r7.fragment);
        r9.commit();
    L9:
        this.mTabs.add(r7);
        addTab(r3);
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String r3 = getCurrentTabTag();
        FragmentTransaction r4 = null;
        int r5 = 0;
    L4:
        if (r5 >= this.mTabs.size()) goto L16;
        TabInfo r6 = this.mTabs.get(r5);
        Fragment r7 = this.mFragmentManager.findFragmentByTag(r6.tag);
        r6.fragment = r7;
        if (r7 == null) goto L15;
        if (r7.isDetached() == true) goto L15;
        if (r6.tag.equals(r3) == false) goto L12;
        this.mLastTab = r6;
        goto L15
    L12:
        if (r4 != null) goto L14;
        r4 = this.mFragmentManager.beginTransaction();
    L14:
        r4.detach(r6.fragment);
    L15:
        r5 = r5 + 1;
        goto L4
    L16:
        this.mAttached = true;
        FragmentTransaction r8 = doTabChanged(r3, r4);
        if (r8 == null) goto L25;
        r8.commit();
        this.mFragmentManager.executePendingTransactions();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mAttached = false;
    }

    @Override // android.view.View
    @Deprecated
    protected void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r3);
        return;
    L6:
        SavedState r4 = (SavedState) r3;
        super.onRestoreInstanceState(r4.getSuperState());
        setCurrentTabByTag(r4.curTab);
    }

    @Override // android.view.View
    @Deprecated
    protected Parcelable onSaveInstanceState() {
        SavedState r3 = new SavedState(super.onSaveInstanceState());
        r3.curTab = getCurrentTabTag();
        return r3;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(String r3) {
        if (this.mAttached == false) goto L7;
        FragmentTransaction r4 = doTabChanged(r3, null);
        if (r4 == null) goto L7;
        r4.commit();
    L7:
        TabHost.OnTabChangeListener r5 = this.mOnTabChangeListener;
        if (r5 == null) goto L11;
        r5.onTabChanged(r3);
        return;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(TabHost.OnTabChangeListener r3) {
        this.mOnTabChangeListener = r3;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public void setup(Context r3, FragmentManager r4) {
        ensureHierarchy(r3);
        super.setup();
        this.mContext = r3;
        this.mFragmentManager = r4;
        ensureContent();
    }

    @Deprecated
    public FragmentTabHost(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mTabs = new ArrayList();
        initFragmentTabHost(r3, r4);
    }

    @Deprecated
    public void setup(Context r3, FragmentManager r4, int r5) {
        ensureHierarchy(r3);
        super.setup();
        this.mContext = r3;
        this.mFragmentManager = r4;
        this.mContainerId = r5;
        ensureContent();
        this.mRealTabContent.setId(r5);
        if (getId() != (-1)) goto L6;
        setId(R.id.tabhost);
        return;
    }
}
