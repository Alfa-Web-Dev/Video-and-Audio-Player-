package com.facebook.ads.internal.api;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import androidx.annotation.UiThread;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdViewConstructorParams {
    public static final int CONTEXT = 0;
    public static final int CONTEXT_ATTRS = 1;
    public static final int CONTEXT_ATTRS_STYLE_ATTR = 2;
    public static final int CONTEXT_ATTRS_STYLE_ATTR_STYLE_RES = 3;
    private final AttributeSet mAttributeSet;
    private final Context mContext;
    private final int mDefStyleAttr;
    private final int mDefStyleRes;
    private final int mInitializationType;

    public AdViewConstructorParams(Context r3) {
        this.mInitializationType = 0;
        this.mContext = r3;
        this.mAttributeSet = null;
        this.mDefStyleAttr = 0;
        this.mDefStyleRes = 0;
    }

    public AttributeSet getAttributeSet() {
        return this.mAttributeSet;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getDefStyleAttr() {
        return this.mDefStyleAttr;
    }

    public int getDefStyleRes() {
        return this.mDefStyleRes;
    }

    public int getInitializationType() {
        return this.mInitializationType;
    }

    public AdViewConstructorParams(Context r3, AttributeSet r4) {
        this.mInitializationType = 1;
        this.mContext = r3;
        this.mAttributeSet = r4;
        this.mDefStyleAttr = 0;
        this.mDefStyleRes = 0;
    }

    public AdViewConstructorParams(Context r3, AttributeSet r4, int r5) {
        this.mInitializationType = 2;
        this.mContext = r3;
        this.mAttributeSet = r4;
        this.mDefStyleAttr = r5;
        this.mDefStyleRes = 0;
    }

    public AdViewConstructorParams(Context r3, AttributeSet r4, int r5, int r6) {
        this.mInitializationType = 3;
        this.mContext = r3;
        this.mAttributeSet = r4;
        this.mDefStyleAttr = r5;
        this.mDefStyleRes = r6;
    }
}
