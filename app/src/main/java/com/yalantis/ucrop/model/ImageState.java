package com.yalantis.ucrop.model;

import android.graphics.RectF;

/* JADX INFO: loaded from: classes6.dex */
public class ImageState {
    private RectF mCropRect;
    private float mCurrentAngle;
    private RectF mCurrentImageRect;
    private float mCurrentScale;

    public ImageState(RectF r3, RectF r4, float r5, float r6) {
        this.mCropRect = r3;
        this.mCurrentImageRect = r4;
        this.mCurrentScale = r5;
        this.mCurrentAngle = r6;
    }

    public RectF getCropRect() {
        return this.mCropRect;
    }

    public float getCurrentAngle() {
        return this.mCurrentAngle;
    }

    public RectF getCurrentImageRect() {
        return this.mCurrentImageRect;
    }

    public float getCurrentScale() {
        return this.mCurrentScale;
    }
}
