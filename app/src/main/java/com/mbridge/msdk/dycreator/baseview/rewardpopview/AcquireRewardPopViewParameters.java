package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AcquireRewardPopViewParameters {
    public int autoDismissTime;
    public AcquireRewardPopViewBehaviourListener behaviourListener;
    public int buttonBackgroundDarkColor;
    public int buttonBackgroundLightColor;
    public int buttonTextDarkColor;
    public int buttonTextLightColor;
    public boolean canClickMaskArea;
    public int containerBackgroundColor;
    public String failTip;
    public int failTipTextColor;
    public String failTitle;
    public int failTitleGradientEndColor;
    public int failTitleGradientStartColor;
    public int failTitleShadowColor;
    public float failTitleShadowDx;
    public float failTitleShadowDy;
    public float failTitleShadowRadius;
    public int failTitleTextSize;
    public String language;
    public String placementId;
    public int reduceTime;
    public List<String> rightAnswerList;
    public String slideSuccessTitle;
    public String slideTip;
    public String slideTitle;
    public String successTip;
    public int successTipTextColor;
    public String successTitle;
    public int successTitleGradientEndColor;
    public int successTitleGradientStartColor;
    public int successTitleShadowColor;
    public float successTitleShadowDx;
    public float successTitleShadowDy;
    public float successTitleShadowRadius;
    public int successTitleTextSize;
    public int tipTextColor;
    public String tips;
    public String title;
    public int titleTextColor;
    public String unitId;
    public int viewBackLayerBottomColor;
    public int viewBackLayerTopColor;
    public int viewForegroundBottomColor;
    public int viewForegroundTopColor;
    public int viewType;
    public List<String> wrongAnswerList;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AcquireRewardPopViewParameters f53097a;

        public Builder(String r3, String r4, int r5, String r6) {
            AcquireRewardPopViewParameters r7 = new AcquireRewardPopViewParameters();
            this.f53097a = r7;
            r7.placementId = r3;
            r7.unitId = r4;
            r7.viewType = r5;
            r7.language = r6;
            a(r6);
        }

        private void a(String r6) {
            if (TextUtils.isEmpty(r6) == false) goto L6;
        L4:
            String r7 = "EN";
        L18:
            if (r7.equalsIgnoreCase("ZH") == false) goto L22;
            AcquireRewardPopViewParameters r8 = this.f53097a;
            r8.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_CN;
            r8.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_CN;
            r8.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_CN;
            r8.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_CN;
            r8.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_CN;
            r8.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_CN;
            r8.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_CN;
            r8.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_CN;
            r8.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_CN;
            r8.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_CN);
            return;
        L22:
            if (r7.equalsIgnoreCase("EN") == false) goto L26;
            AcquireRewardPopViewParameters r9 = this.f53097a;
            r9.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_EN;
            r9.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_EN;
            r9.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_EN;
            r9.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_EN;
            r9.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_EN;
            r9.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_EN;
            r9.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_EN;
            r9.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_EN;
            r9.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_EN;
            r9.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_EN);
            return;
        L26:
            if (r7.equalsIgnoreCase("JA") == false) goto L30;
            AcquireRewardPopViewParameters r10 = this.f53097a;
            r10.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_JP;
            r10.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_JP;
            r10.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_JP;
            r10.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_JP;
            r10.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_JP;
            r10.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_JP;
            r10.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_JP;
            r10.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_JP;
            r10.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_JP;
            r10.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_JP);
            return;
        L30:
            if (r7.equalsIgnoreCase("KO") == false) goto L33;
            AcquireRewardPopViewParameters r11 = this.f53097a;
            r11.title = AcquireRewardPopViewConst.DEFAULT_QUESTION_TITLE_TEXT_KR;
            r11.tips = AcquireRewardPopViewConst.DEFAULT_QUESTION_TIP_TEXT_KR;
            r11.successTitle = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TITLE_TEXT_KR;
            r11.successTip = AcquireRewardPopViewConst.DEFAULT_SUCCESS_TIP_TEXT_KR;
            r11.failTitle = AcquireRewardPopViewConst.DEFAULT_FAIL_TITLE_TEXT_KR;
            r11.failTip = AcquireRewardPopViewConst.DEFAULT_FAIL_TIP_TEXT_KR;
            r11.slideTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_TITLE_TEXT_KR;
            r11.slideTip = AcquireRewardPopViewConst.DEFAULT_SLIDE_TIP_TEXT_KR;
            r11.slideSuccessTitle = AcquireRewardPopViewConst.DEFAULT_SLIDE_SUCCESS_TEXT_KR;
            r11.wrongAnswerList = Arrays.asList(AcquireRewardPopViewConst.DEFAULT_RANDOM_ANSWERS_KR);
            return;
        L33:
            return;
        L6:
            if (r6.equalsIgnoreCase("CN") == false) goto L9;
            r7 = "ZH";
            goto L18
        L9:
            if (r6.equalsIgnoreCase("UK") == true) goto L4;
            if (r6.equalsIgnoreCase("JP") == false) goto L15;
            r7 = "JA";
            goto L18
        L15:
            if (r6.equalsIgnoreCase("KR") == false) goto L4;
            r7 = "KO";
            goto L18
        }

        public AcquireRewardPopViewParameters build() {
            return this.f53097a;
        }

        public Builder setAutoDismissTime(int r3) {
            this.f53097a.autoDismissTime = r3;
            return this;
        }

        public Builder setBehaviourListener(AcquireRewardPopViewBehaviourListener r3) {
            this.f53097a.behaviourListener = r3;
            return this;
        }

        public Builder setButtonBackgroundDarkColor(int r3) {
            this.f53097a.buttonBackgroundDarkColor = r3;
            return this;
        }

        public Builder setButtonBackgroundLightColor(int r3) {
            this.f53097a.buttonBackgroundLightColor = r3;
            return this;
        }

        public Builder setButtonTextDarkColor(int r3) {
            this.f53097a.buttonTextDarkColor = r3;
            return this;
        }

        public Builder setButtonTextLightColor(int r3) {
            this.f53097a.buttonTextLightColor = r3;
            return this;
        }

        public Builder setCanClickMaskArea(boolean r3) {
            this.f53097a.canClickMaskArea = r3;
            return this;
        }

        public Builder setContainerBackgroundColor(int r3) {
            this.f53097a.containerBackgroundColor = r3;
            return this;
        }

        public Builder setFailTip(String r3) {
            this.f53097a.failTip = r3;
            return this;
        }

        public Builder setFailTipTextColor(int r3) {
            this.f53097a.failTipTextColor = r3;
            return this;
        }

        public Builder setFailTitle(String r3) {
            this.f53097a.failTitle = r3;
            return this;
        }

        public Builder setFailTitleGradientEndColor(int r3) {
            this.f53097a.failTitleGradientEndColor = r3;
            return this;
        }

        public Builder setFailTitleGradientStartColor(int r3) {
            this.f53097a.failTitleGradientStartColor = r3;
            return this;
        }

        public Builder setFailTitleShadowColor(int r3) {
            this.f53097a.failTitleShadowColor = r3;
            return this;
        }

        public Builder setFailTitleShadowDx(float r3) {
            this.f53097a.failTitleShadowDx = r3;
            return this;
        }

        public Builder setFailTitleShadowDy(float r3) {
            this.f53097a.failTitleShadowDy = r3;
            return this;
        }

        public Builder setFailTitleShadowRadius(float r3) {
            this.f53097a.failTitleShadowRadius = r3;
            return this;
        }

        public Builder setFailTitleTextSize(int r3) {
            this.f53097a.failTitleTextSize = r3;
            return this;
        }

        public Builder setReduceTime(int r3) {
            this.f53097a.reduceTime = r3;
            return this;
        }

        public Builder setRightAnswerList(ArrayList<String> r3) {
            this.f53097a.rightAnswerList = r3;
            return this;
        }

        public Builder setSlideSuccessTitle(String r3) {
            this.f53097a.slideSuccessTitle = r3;
            return this;
        }

        public Builder setSlideTip(String r3) {
            this.f53097a.slideTip = r3;
            return this;
        }

        public Builder setSlideTitle(String r3) {
            this.f53097a.slideTitle = r3;
            return this;
        }

        public Builder setSuccessTip(String r3) {
            this.f53097a.successTip = r3;
            return this;
        }

        public Builder setSuccessTipTextColor(int r3) {
            this.f53097a.successTipTextColor = r3;
            return this;
        }

        public Builder setSuccessTitle(String r3) {
            this.f53097a.successTitle = r3;
            return this;
        }

        public Builder setSuccessTitleGradientEndColor(int r3) {
            this.f53097a.successTitleGradientEndColor = r3;
            return this;
        }

        public Builder setSuccessTitleGradientStartColor(int r3) {
            this.f53097a.successTitleGradientStartColor = r3;
            return this;
        }

        public Builder setSuccessTitleShadowColor(int r3) {
            this.f53097a.successTitleShadowColor = r3;
            return this;
        }

        public Builder setSuccessTitleShadowDx(float r3) {
            this.f53097a.successTitleShadowDx = r3;
            return this;
        }

        public Builder setSuccessTitleShadowDy(float r3) {
            this.f53097a.successTitleShadowDy = r3;
            return this;
        }

        public Builder setSuccessTitleShadowRadius(float r3) {
            this.f53097a.successTitleShadowRadius = r3;
            return this;
        }

        public Builder setSuccessTitleTextSize(int r3) {
            this.f53097a.successTitleTextSize = r3;
            return this;
        }

        public Builder setTipTextColor(int r3) {
            this.f53097a.tipTextColor = r3;
            return this;
        }

        public Builder setTips(String r3) {
            this.f53097a.tips = r3;
            return this;
        }

        public Builder setTitle(String r3) {
            this.f53097a.title = r3;
            return this;
        }

        public Builder setTitleTextColor(int r3) {
            this.f53097a.titleTextColor = r3;
            return this;
        }

        public Builder setViewBackLayerBottomColor(int r3) {
            this.f53097a.viewBackLayerBottomColor = r3;
            return this;
        }

        public Builder setViewBackLayerTopColor(int r3) {
            this.f53097a.viewBackLayerTopColor = r3;
            return this;
        }

        public Builder setViewForegroundBottomColor(int r3) {
            this.f53097a.viewForegroundBottomColor = r3;
            return this;
        }

        public Builder setViewForegroundTopColor(int r3) {
            this.f53097a.viewForegroundTopColor = r3;
            return this;
        }

        public Builder setWrongAnswerList(ArrayList<String> r3) {
            this.f53097a.wrongAnswerList = r3;
            return this;
        }
    }

    public AcquireRewardPopViewParameters() {
        this.autoDismissTime = 5;
        this.reduceTime = 0;
        this.canClickMaskArea = true;
        this.viewBackLayerTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFC27A;
        this.viewBackLayerBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF932B;
        this.viewForegroundTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBE2;
        this.viewForegroundBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFE0B5;
        this.buttonBackgroundLightColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF8B00;
        this.buttonBackgroundDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_33EF7601;
        this.titleTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_E56F19;
        this.tipTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_89664C;
        this.buttonTextLightColor = -1;
        this.buttonTextDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_D26700;
        this.successTipTextColor = -1;
        this.failTipTextColor = -1;
        this.containerBackgroundColor = AcquireRewardPopViewConst.DEFAULT_COLOR_50000000;
        this.successTitleGradientStartColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
        this.successTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
        this.successTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
        this.successTitleTextSize = 40;
        this.successTitleShadowRadius = 3.0f;
        this.successTitleShadowDx = 1.5f;
        this.successTitleShadowDy = 1.8f;
        this.failTitleGradientStartColor = -1;
        this.failTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_8B6B45;
        this.failTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_3B3127;
        this.failTitleTextSize = 40;
        this.failTitleShadowRadius = 3.0f;
        this.failTitleShadowDx = 1.5f;
        this.failTitleShadowDy = 1.8f;
    }

    public static Builder builder(String r3, String r4, int r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        q0.b("AcquireRewardPopViewParameters", "Unit id must not null.");
        return null;
    L6:
        if (r5 != 0) goto L9;
        r5 = 1;
    L9:
        if (TextUtils.isEmpty(r6) == false) goto L12;
        r6 = "EN";
    L12:
        return new Builder(r3, r4, r5, r6);
    }
}
