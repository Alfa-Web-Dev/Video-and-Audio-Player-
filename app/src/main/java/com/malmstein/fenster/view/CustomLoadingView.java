package com.malmstein.fenster.view;

import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.malmstein.fenster.R;

/* JADX INFO: loaded from: classes5.dex */
public class CustomLoadingView extends FrameLayout {
    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(R.layout.view_loading, this);
    }
}
