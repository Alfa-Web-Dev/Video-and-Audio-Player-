package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.TintTypedArray;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class TabItem extends View {
    public final int customLayout;
    public final Drawable icon;
    public final CharSequence text;

    public TabItem(Context r3) {
        this(r3, null);
    }

    public TabItem(Context r3, AttributeSet r4) {
        super(r3, r4);
        TintTypedArray r5 = TintTypedArray.obtainStyledAttributes(r3, r4, R.styleable.TabItem);
        this.text = r5.getText(R.styleable.TabItem_android_text);
        this.icon = r5.getDrawable(R.styleable.TabItem_android_icon);
        this.customLayout = r5.getResourceId(R.styleable.TabItem_android_layout, 0);
        r5.recycle();
    }
}
