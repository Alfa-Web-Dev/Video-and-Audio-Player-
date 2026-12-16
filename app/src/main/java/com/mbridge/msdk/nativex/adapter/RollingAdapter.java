package com.mbridge.msdk.nativex.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.mbridge.msdk.nativex.view.MBNativeRollView;
import com.mbridge.msdk.out.Frame;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class RollingAdapter extends PagerAdapter {
    private List<Frame> list;
    private List<View> listview;
    private MBNativeRollView.a mvinterface;

    public RollingAdapter(List<Frame> r3) {
        this.list = new ArrayList();
        this.listview = new ArrayList();
        this.list = r3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup r3, int r4, Object r5) {
        r3.removeView(this.listview.get(r4));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.list.size();
    }

    public MBNativeRollView.a getMvinterface() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup r3, int r4) {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View r3, Object r4) {
        if (r3 != r4) goto L5;
        return true;
    L5:
        return false;
    }

    public void setMvinterface(MBNativeRollView.a r3) {
    }
}
