package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.util.SelectedStateListDrawable;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class UCropFragment extends Fragment {
    public static final int ALL = 3;
    private static final long CONTROLS_ANIMATION_DURATION = 50;
    public static final Bitmap.CompressFormat DEFAULT_COMPRESS_FORMAT = null;
    public static final int DEFAULT_COMPRESS_QUALITY = 90;
    public static final int NONE = 0;
    public static final int ROTATE = 2;
    private static final int ROTATE_WIDGET_SENSITIVITY_COEFFICIENT = 42;
    public static final int SCALE = 1;
    private static final int SCALE_WIDGET_SENSITIVITY_COEFFICIENT = 15000;
    private static final int TABS_COUNT = 3;
    public static final String TAG = "UCropFragment";
    private UCropFragmentCallback callback;
    private int mActiveControlsWidgetColor;
    private int mActiveWidgetColor;
    private int[] mAllowedGestures;
    private View mBlockingView;
    private Bitmap.CompressFormat mCompressFormat;
    private int mCompressQuality;
    private Transition mControlsTransition;
    private List<ViewGroup> mCropAspectRatioViews;
    private GestureCropImageView mGestureCropImageView;
    private TransformImageView.TransformImageListener mImageListener;
    private ViewGroup mLayoutAspectRatio;
    private ViewGroup mLayoutRotate;
    private ViewGroup mLayoutScale;
    private int mLogoColor;
    private OverlayView mOverlayView;

    @ColorInt
    private int mRootViewBackgroundColor;
    private boolean mShowBottomControls;
    private final View.OnClickListener mStateClickListener;
    private TextView mTextViewRotateAngle;
    private TextView mTextViewScalePercent;
    private UCropView mUCropView;
    private ViewGroup mWrapperStateAspectRatio;
    private ViewGroup mWrapperStateRotate;
    private ViewGroup mWrapperStateScale;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GestureTypes {
    }

    public class UCropResult {
        public int mResultCode;
        public Intent mResultData;
        final /* synthetic */ UCropFragment this$0;

        public UCropResult(UCropFragment r3, int r4, Intent r5) {
            this.this$0 = r3;
            this.mResultCode = r4;
            this.mResultData = r5;
        }
    }

    static {
        DEFAULT_COMPRESS_FORMAT = Bitmap.CompressFormat.JPEG;
    }

    public UCropFragment() {
        this.mCropAspectRatioViews = new ArrayList();
        this.mCompressFormat = DEFAULT_COMPRESS_FORMAT;
        this.mCompressQuality = 90;
        this.mAllowedGestures = new int[]{1, 2, 3};
        this.mImageListener = new AnonymousClass1(this);
        this.mStateClickListener = new AnonymousClass7(this);
    }

    static /* synthetic */ void access$000(UCropFragment r3, float r4) {
        r3.setAngleText(r4);
    }

    static /* synthetic */ void access$100(UCropFragment r3, float r4) {
        r3.setScaleText(r4);
    }

    static /* synthetic */ UCropView access$200(UCropFragment r3) {
        return r3.mUCropView;
    }

    static /* synthetic */ View access$300(UCropFragment r3) {
        return r3.mBlockingView;
    }

    static /* synthetic */ UCropFragmentCallback access$400(UCropFragment r3) {
        return r3.callback;
    }

    static /* synthetic */ GestureCropImageView access$500(UCropFragment r3) {
        return r3.mGestureCropImageView;
    }

    static /* synthetic */ List access$600(UCropFragment r3) {
        return r3.mCropAspectRatioViews;
    }

    static /* synthetic */ void access$700(UCropFragment r3) {
        r3.resetRotation();
    }

    static /* synthetic */ void access$800(UCropFragment r3, int r4) {
        r3.rotateByAngle(r4);
    }

    static /* synthetic */ void access$900(UCropFragment r3, int r4) {
        r3.setWidgetState(r4);
    }

    private void addBlockingView(View r3) {
        if (this.mBlockingView != null) goto L5;
        this.mBlockingView = new View(getContext());
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, -1);
        this.mBlockingView.setLayoutParams(r4);
        this.mBlockingView.setClickable(true);
    L5:
        ((RelativeLayout) r3.findViewById(R.id.ucrop_photobox)).addView(this.mBlockingView);
    }

    private void changeSelectedTab(int r5) {
        if (getView() == null) goto L5;
        TransitionManager.beginDelayedTransition((ViewGroup) getView().findViewById(R.id.ucrop_photobox), this.mControlsTransition);
    L5:
        View r3 = this.mWrapperStateScale.findViewById(R.id.text_view_scale);
        int r4 = 8;
        if (r5 != R.id.state_scale) goto L8;
        int r6 = 0;
    L9:
        r3.setVisibility(r6);
        View r7 = this.mWrapperStateAspectRatio.findViewById(R.id.text_view_crop);
        if (r5 != R.id.state_aspect_ratio) goto L12;
        int r8 = 0;
    L13:
        r7.setVisibility(r8);
        View r9 = this.mWrapperStateRotate.findViewById(R.id.text_view_rotate);
        if (r5 != R.id.state_rotate) goto L16;
        r4 = 0;
    L16:
        r9.setVisibility(r4);
        return;
    L12:
        r8 = 8;
        goto L13
    L8:
        r6 = 8;
        goto L9
    }

    private void initiateRootViews(View r4) {
        UCropView r3 = (UCropView) r4.findViewById(R.id.ucrop);
        this.mUCropView = r3;
        this.mGestureCropImageView = r3.getCropImageView();
        this.mOverlayView = this.mUCropView.getOverlayView();
        this.mGestureCropImageView.setTransformImageListener(this.mImageListener);
        ((ImageView) r4.findViewById(R.id.image_view_logo)).setColorFilter(this.mLogoColor, PorterDuff.Mode.SRC_ATOP);
        r4.findViewById(R.id.ucrop_frame).setBackgroundColor(this.mRootViewBackgroundColor);
    }

    public static UCropFragment newInstance(Bundle r3) {
        UCropFragment r4 = new UCropFragment();
        r4.setArguments(r3);
        return r4;
    }

    private void processOptions(@NonNull Bundle r8) {
        String r3 = r8.getString(UCrop.Options.EXTRA_COMPRESSION_FORMAT_NAME);
        if (TextUtils.isEmpty(r3) == true) goto L5;
        Bitmap.CompressFormat r4 = Bitmap.CompressFormat.valueOf(r3);
    L6:
        if (r4 != null) goto L8;
        r4 = DEFAULT_COMPRESS_FORMAT;
    L8:
        this.mCompressFormat = r4;
        this.mCompressQuality = r8.getInt(UCrop.Options.EXTRA_COMPRESSION_QUALITY, 90);
        int[] r5 = r8.getIntArray(UCrop.Options.EXTRA_ALLOWED_GESTURES);
        if (r5 != null) goto L11;
    L13:
        this.mGestureCropImageView.setMaxBitmapSize(r8.getInt(UCrop.Options.EXTRA_MAX_BITMAP_SIZE, 0));
        this.mGestureCropImageView.setMaxScaleMultiplier(r8.getFloat(UCrop.Options.EXTRA_MAX_SCALE_MULTIPLIER, 10.0f));
        this.mGestureCropImageView.setImageToWrapCropBoundsAnimDuration(r8.getInt(UCrop.Options.EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION, 500));
        this.mOverlayView.setFreestyleCropEnabled(r8.getBoolean(UCrop.Options.EXTRA_FREE_STYLE_CROP, false));
        this.mOverlayView.setDimmedColor(r8.getInt(UCrop.Options.EXTRA_DIMMED_LAYER_COLOR, getResources().getColor(R.color.ucrop_color_default_dimmed)));
        this.mOverlayView.setCircleDimmedLayer(r8.getBoolean(UCrop.Options.EXTRA_CIRCLE_DIMMED_LAYER, false));
        this.mOverlayView.setShowCropFrame(r8.getBoolean(UCrop.Options.EXTRA_SHOW_CROP_FRAME, true));
        this.mOverlayView.setCropFrameColor(r8.getInt(UCrop.Options.EXTRA_CROP_FRAME_COLOR, getResources().getColor(R.color.ucrop_color_default_crop_frame)));
        this.mOverlayView.setCropFrameStrokeWidth(r8.getInt(UCrop.Options.EXTRA_CROP_FRAME_STROKE_WIDTH, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.mOverlayView.setShowCropGrid(r8.getBoolean(UCrop.Options.EXTRA_SHOW_CROP_GRID, true));
        this.mOverlayView.setCropGridRowCount(r8.getInt(UCrop.Options.EXTRA_CROP_GRID_ROW_COUNT, 2));
        this.mOverlayView.setCropGridColumnCount(r8.getInt(UCrop.Options.EXTRA_CROP_GRID_COLUMN_COUNT, 2));
        this.mOverlayView.setCropGridColor(r8.getInt(UCrop.Options.EXTRA_CROP_GRID_COLOR, getResources().getColor(R.color.ucrop_color_default_crop_grid)));
        this.mOverlayView.setCropGridStrokeWidth(r8.getInt(UCrop.Options.EXTRA_CROP_GRID_STROKE_WIDTH, getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width)));
        float r6 = r8.getFloat(UCrop.EXTRA_ASPECT_RATIO_X, 0.0f);
        float r7 = r8.getFloat(UCrop.EXTRA_ASPECT_RATIO_Y, 0.0f);
        int r9 = r8.getInt(UCrop.Options.EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT, 0);
        ArrayList r10 = r8.getParcelableArrayList(UCrop.Options.EXTRA_ASPECT_RATIO_OPTIONS);
        if (r6 > 0.0f) goto L16;
    L21:
        if (r10 != null) goto L23;
    L25:
        this.mGestureCropImageView.setTargetAspectRatio(0.0f);
    L26:
        int r11 = r8.getInt(UCrop.EXTRA_MAX_SIZE_X, 0);
        int r12 = r8.getInt(UCrop.EXTRA_MAX_SIZE_Y, 0);
        if (r11 <= 0) goto L31;
        if (r12 <= 0) goto L32;
        this.mGestureCropImageView.setMaxResultImageSizeX(r11);
        this.mGestureCropImageView.setMaxResultImageSizeY(r12);
        return;
    L32:
        return;
    L31:
        return;
    L23:
        if (r9 >= r10.size()) goto L25;
        this.mGestureCropImageView.setTargetAspectRatio(((AspectRatio) r10.get(r9)).getAspectRatioX() / ((AspectRatio) r10.get(r9)).getAspectRatioY());
        goto L26
    L16:
        if (r7 <= 0.0f) goto L21;
        ViewGroup r13 = this.mWrapperStateAspectRatio;
        if (r13 == null) goto L20;
        r13.setVisibility(8);
    L20:
        this.mGestureCropImageView.setTargetAspectRatio(r6 / r7);
        goto L26
    L11:
        if (r5.length != 3) goto L13;
        this.mAllowedGestures = r5;
        goto L13
    L5:
        r4 = null;
        goto L6
    }

    private void resetRotation() {
        GestureCropImageView r3 = this.mGestureCropImageView;
        r3.postRotate(-r3.getCurrentAngle());
        this.mGestureCropImageView.setImageToWrapCropBounds();
    }

    private void rotateByAngle(int r3) {
        this.mGestureCropImageView.postRotate(r3);
        this.mGestureCropImageView.setImageToWrapCropBounds();
    }

    private void setAllowedGestures(int r6) {
        GestureCropImageView r3 = this.mGestureCropImageView;
        int r4 = this.mAllowedGestures[r6];
        boolean r5 = false;
        if (r4 == 3) goto L7;
        if (r4 == 1) goto L7;
        boolean r7 = false;
    L8:
        r3.setScaleEnabled(r7);
        GestureCropImageView r8 = this.mGestureCropImageView;
        int r9 = this.mAllowedGestures[r6];
        if (r9 != 3) goto L11;
    L12:
        r5 = true;
    L13:
        r8.setRotateEnabled(r5);
        return;
    L11:
        if (r9 != 2) goto L13;
    L7:
        r7 = true;
        goto L8
    }

    private void setAngleText(float r4) {
        TextView r3 = this.mTextViewRotateAngle;
        if (r3 == null) goto L6;
        r3.setText(String.format(Locale.getDefault(), "%.1f°", new Object[]{Float.valueOf(r4)}));
        return;
    }

    private void setImageData(@NonNull Bundle r3) {
        Uri r4 = (Uri) r3.getParcelable(UCrop.EXTRA_INPUT_URI);
        Uri r5 = (Uri) r3.getParcelable(UCrop.EXTRA_OUTPUT_URI);
        processOptions(r3);
        if (r4 == null) goto L10;
        if (r5 == null) goto L10;
        this.mGestureCropImageView.setImageUri(r4, r5);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        this.callback.onCropFinish(getError(e));
        return;
    L10:
        this.callback.onCropFinish(getError(new NullPointerException(getString(R.string.ucrop_error_input_data_is_absent))));
    }

    private void setInitialState() {
        if (this.mShowBottomControls == true) goto L5;
        setAllowedGestures(0);
        return;
    L5:
        if (this.mWrapperStateAspectRatio.getVisibility() != 0) goto L8;
        setWidgetState(R.id.state_aspect_ratio);
        return;
    L8:
        setWidgetState(R.id.state_scale);
    }

    private void setScaleText(float r4) {
        TextView r3 = this.mTextViewScalePercent;
        if (r3 == null) goto L6;
        r3.setText(String.format(Locale.getDefault(), "%d%%", new Object[]{Integer.valueOf((int) (r4 * 100.0f))}));
        return;
    }

    private void setWidgetState(@IdRes int r6) {
        if (this.mShowBottomControls == true) goto L5;
        return;
    L5:
        ViewGroup r3 = this.mWrapperStateAspectRatio;
        if (r6 != R.id.state_aspect_ratio) goto L8;
        boolean r4 = true;
    L9:
        r3.setSelected(r4);
        ViewGroup r5 = this.mWrapperStateRotate;
        if (r6 != R.id.state_rotate) goto L12;
        boolean r7 = true;
    L13:
        r5.setSelected(r7);
        ViewGroup r8 = this.mWrapperStateScale;
        if (r6 != R.id.state_scale) goto L16;
        boolean r9 = true;
    L17:
        r8.setSelected(r9);
        ViewGroup r10 = this.mLayoutAspectRatio;
        int r11 = 8;
        if (r6 != R.id.state_aspect_ratio) goto L20;
        int r12 = 0;
    L21:
        r10.setVisibility(r12);
        ViewGroup r13 = this.mLayoutRotate;
        if (r6 != R.id.state_rotate) goto L24;
        int r14 = 0;
    L25:
        r13.setVisibility(r14);
        ViewGroup r15 = this.mLayoutScale;
        if (r6 != R.id.state_scale) goto L28;
        r11 = 0;
    L28:
        r15.setVisibility(r11);
        changeSelectedTab(r6);
        if (r6 != R.id.state_scale) goto L33;
        setAllowedGestures(0);
        return;
    L33:
        if (r6 != R.id.state_rotate) goto L36;
        setAllowedGestures(1);
        return;
    L36:
        setAllowedGestures(2);
        return;
    L24:
        r14 = 8;
        goto L25
    L20:
        r12 = 8;
        goto L21
    L16:
        r9 = false;
        goto L17
    L12:
        r7 = false;
        goto L13
    L8:
        r4 = false;
        goto L9
    }

    private void setupAspectRatioWidget(@NonNull Bundle r9, View r10) {
        int r3 = r9.getInt(UCrop.Options.EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT, 0);
        ArrayList r11 = r9.getParcelableArrayList(UCrop.Options.EXTRA_ASPECT_RATIO_OPTIONS);
        if (r11 != null) goto L5;
    L6:
        r11 = new ArrayList();
        r11.add(new AspectRatio(null, 1.0f, 1.0f));
        r11.add(new AspectRatio(null, 3.0f, 4.0f));
        r11.add(new AspectRatio(getString(R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
        r11.add(new AspectRatio(null, 3.0f, 2.0f));
        r11.add(new AspectRatio(null, 16.0f, 9.0f));
        r3 = 2;
    L7:
        LinearLayout r12 = (LinearLayout) r10.findViewById(R.id.layout_aspect_ratio);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(0, -1);
        r4.weight = 1.0f;
        Iterator r13 = r11.iterator();
    L9:
        if (r13.hasNext() == false) goto L11;
        AspectRatio r5 = (AspectRatio) r13.next();
        FrameLayout r6 = (FrameLayout) getLayoutInflater().inflate(R.layout.ucrop_aspect_ratio, null);
        r6.setLayoutParams(r4);
        AspectRatioTextView r7 = (AspectRatioTextView) r6.getChildAt(0);
        r7.setActiveColor(this.mActiveWidgetColor);
        r7.setAspectRatio(r5);
        r12.addView(r6);
        this.mCropAspectRatioViews.add(r6);
        goto L9
    L11:
        this.mCropAspectRatioViews.get(r3).setSelected(true);
        Iterator<ViewGroup> r14 = this.mCropAspectRatioViews.iterator();
    L13:
        if (r14.hasNext() == false) goto L15;
        r14.next().setOnClickListener(new AnonymousClass2(this));
        goto L13
    L15:
        return;
    L5:
        if (r11.isEmpty() == false) goto L7;
        goto L6
    }

    private void setupRotateWidget(View r3) {
        this.mTextViewRotateAngle = (TextView) r3.findViewById(R.id.text_view_rotate);
        ((HorizontalProgressWheelView) r3.findViewById(R.id.rotate_scroll_wheel)).setScrollingListener(new AnonymousClass3(this));
        ((HorizontalProgressWheelView) r3.findViewById(R.id.rotate_scroll_wheel)).setMiddleLineColor(this.mActiveWidgetColor);
        r3.findViewById(R.id.wrapper_reset_rotate).setOnClickListener(new AnonymousClass4(this));
        r3.findViewById(R.id.wrapper_rotate_by_angle).setOnClickListener(new AnonymousClass5(this));
    }

    private void setupScaleWidget(View r3) {
        this.mTextViewScalePercent = (TextView) r3.findViewById(R.id.text_view_scale);
        ((HorizontalProgressWheelView) r3.findViewById(R.id.scale_scroll_wheel)).setScrollingListener(new AnonymousClass6(this));
        ((HorizontalProgressWheelView) r3.findViewById(R.id.scale_scroll_wheel)).setMiddleLineColor(this.mActiveWidgetColor);
    }

    private void setupStatesWrapper(View r6) {
        ImageView r3 = (ImageView) r6.findViewById(R.id.image_view_state_scale);
        ImageView r4 = (ImageView) r6.findViewById(R.id.image_view_state_rotate);
        ImageView r7 = (ImageView) r6.findViewById(R.id.image_view_state_aspect_ratio);
        r3.setImageDrawable(new SelectedStateListDrawable(r3.getDrawable(), this.mActiveControlsWidgetColor));
        r4.setImageDrawable(new SelectedStateListDrawable(r4.getDrawable(), this.mActiveControlsWidgetColor));
        r7.setImageDrawable(new SelectedStateListDrawable(r7.getDrawable(), this.mActiveControlsWidgetColor));
    }

    public void cropAndSaveImage() {
        this.mBlockingView.setClickable(true);
        this.callback.loadingProgress(true);
        this.mGestureCropImageView.cropAndSaveImage(this.mCompressFormat, this.mCompressQuality, new AnonymousClass8(this));
    }

    protected UCropResult getError(Throwable r4) {
        return new UCropResult(this, 96, new Intent().putExtra(UCrop.EXTRA_ERROR, r4));
    }

    protected UCropResult getResult(Uri r4, float r5, int r6, int r7, int r8, int r9) {
        return new UCropResult(this, -1, new Intent().putExtra(UCrop.EXTRA_OUTPUT_URI, r4).putExtra(UCrop.EXTRA_OUTPUT_CROP_ASPECT_RATIO, r5).putExtra(UCrop.EXTRA_OUTPUT_IMAGE_WIDTH, r8).putExtra(UCrop.EXTRA_OUTPUT_IMAGE_HEIGHT, r9).putExtra(UCrop.EXTRA_OUTPUT_OFFSET_X, r6).putExtra(UCrop.EXTRA_OUTPUT_OFFSET_Y, r7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context r3) {
        super.onAttach(r3);
        if ((getParentFragment() instanceof UCropFragmentCallback) == false) goto L7;
        this.callback = (UCropFragmentCallback) getParentFragment();
        return;
    L7:
        if ((r3 instanceof UCropFragmentCallback) == false) goto L11;
        this.callback = (UCropFragmentCallback) r3;
        return;
    L11:
        throw new IllegalArgumentException(r3.toString() + " must implement UCropFragmentCallback");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater r3, @Nullable ViewGroup r4, @Nullable Bundle r5) {
        View r6 = r3.inflate(R.layout.ucrop_fragment_photobox, r4, false);
        Bundle r7 = getArguments();
        setupViews(r6, r7);
        setImageData(r7);
        setInitialState();
        addBlockingView(r6);
        return r6;
    }

    public void setCallback(UCropFragmentCallback r3) {
        this.callback = r3;
    }

    public void setupViews(View r5, Bundle r6) {
        this.mActiveWidgetColor = r6.getInt(UCrop.Options.EXTRA_UCROP_COLOR_WIDGET_ACTIVE, ContextCompat.getColor(getContext(), R.color.ucrop_color_widget_background));
        this.mActiveControlsWidgetColor = r6.getInt(UCrop.Options.EXTRA_UCROP_COLOR_WIDGET_ACTIVE, ContextCompat.getColor(getContext(), R.color.ucrop_color_widget_active));
        this.mLogoColor = r6.getInt(UCrop.Options.EXTRA_UCROP_LOGO_COLOR, ContextCompat.getColor(getContext(), R.color.ucrop_color_default_logo));
        this.mShowBottomControls = !r6.getBoolean(UCrop.Options.EXTRA_HIDE_BOTTOM_CONTROLS, false);
        this.mRootViewBackgroundColor = r6.getInt(UCrop.Options.EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR, ContextCompat.getColor(getContext(), R.color.ucrop_color_crop_background));
        initiateRootViews(r5);
        this.callback.loadingProgress(true);
        if (this.mShowBottomControls == false) goto L6;
        ViewGroup r3 = (ViewGroup) r5.findViewById(R.id.controls_wrapper);
        r3.setVisibility(0);
        r3.setBackgroundColor(this.mRootViewBackgroundColor);
        LayoutInflater.from(getContext()).inflate(R.layout.ucrop_controls, r3, true);
        AutoTransition r4 = new AutoTransition();
        this.mControlsTransition = r4;
        r4.setDuration(CONTROLS_ANIMATION_DURATION);
        ViewGroup r7 = (ViewGroup) r5.findViewById(R.id.state_aspect_ratio);
        this.mWrapperStateAspectRatio = r7;
        r7.setOnClickListener(this.mStateClickListener);
        ViewGroup r8 = (ViewGroup) r5.findViewById(R.id.state_rotate);
        this.mWrapperStateRotate = r8;
        r8.setOnClickListener(this.mStateClickListener);
        ViewGroup r9 = (ViewGroup) r5.findViewById(R.id.state_scale);
        this.mWrapperStateScale = r9;
        r9.setOnClickListener(this.mStateClickListener);
        this.mLayoutAspectRatio = (ViewGroup) r5.findViewById(R.id.layout_aspect_ratio);
        this.mLayoutRotate = (ViewGroup) r5.findViewById(R.id.layout_rotate_wheel);
        this.mLayoutScale = (ViewGroup) r5.findViewById(R.id.layout_scale_wheel);
        setupAspectRatioWidget(r6, r5);
        setupRotateWidget(r5);
        setupScaleWidget(r5);
        setupStatesWrapper(r5);
        return;
    }
}
