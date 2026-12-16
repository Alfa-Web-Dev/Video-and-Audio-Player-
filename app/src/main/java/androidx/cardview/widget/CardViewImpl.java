package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
interface CardViewImpl {
    ColorStateList getBackgroundColor(CardViewDelegate r3);

    float getElevation(CardViewDelegate r3);

    float getMaxElevation(CardViewDelegate r3);

    float getMinHeight(CardViewDelegate r3);

    float getMinWidth(CardViewDelegate r3);

    float getRadius(CardViewDelegate r3);

    void initStatic();

    void initialize(CardViewDelegate r3, Context r4, ColorStateList r5, float r6, float r7, float r8);

    void onCompatPaddingChanged(CardViewDelegate r3);

    void onPreventCornerOverlapChanged(CardViewDelegate r3);

    void setBackgroundColor(CardViewDelegate r3, @Nullable ColorStateList r4);

    void setElevation(CardViewDelegate r3, float r4);

    void setMaxElevation(CardViewDelegate r3, float r4);

    void setRadius(CardViewDelegate r3, float r4);

    void updatePadding(CardViewDelegate r3);
}
