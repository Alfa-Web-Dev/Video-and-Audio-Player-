package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.FloatLayout;
import androidx.constraintlayout.widget.R;
import androidx.core.view.GravityCompat;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class MotionLabel extends View implements FloatLayout {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    static final String TAG = "MotionLabel";
    private boolean mAutoSize;
    private int mAutoSizeTextType;
    float mBackgroundPanX;
    float mBackgroundPanY;
    private float mBaseTextSize;
    private float mDeltaLeft;
    private float mFloatHeight;
    private float mFloatWidth;
    private String mFontFamily;
    private int mGravity;
    private Layout mLayout;
    boolean mNotBuilt;
    Matrix mOutlinePositionMatrix;
    private int mPaddingBottom;
    private int mPaddingLeft;
    private int mPaddingRight;
    private int mPaddingTop;
    TextPaint mPaint;
    Paint mPaintCache;
    float mPaintTextSize;
    Path mPath;
    RectF mRect;
    float mRotate;
    private float mRound;
    private float mRoundPercent;
    private int mStyleIndex;
    Paint mTempPaint;
    Rect mTempRect;
    private String mText;
    private Drawable mTextBackground;
    private Bitmap mTextBackgroundBitmap;
    private Rect mTextBounds;
    private int mTextFillColor;
    private int mTextOutlineColor;
    private float mTextOutlineThickness;
    private float mTextPanX;
    private float mTextPanY;
    private BitmapShader mTextShader;
    private Matrix mTextShaderMatrix;
    private float mTextSize;
    private int mTextureEffect;
    private float mTextureHeight;
    private float mTextureWidth;
    private int mTypefaceIndex;
    private boolean mUseOutline;
    ViewOutlineProvider mViewOutlineProvider;
    float mZoom;

    public MotionLabel(Context r6) {
        super(r6);
        this.mPaint = new TextPaint();
        this.mPath = new Path();
        this.mTextFillColor = 65535;
        this.mTextOutlineColor = 65535;
        this.mUseOutline = false;
        this.mRoundPercent = 0.0f;
        this.mRound = Float.NaN;
        this.mTextSize = 48.0f;
        this.mBaseTextSize = Float.NaN;
        this.mTextOutlineThickness = 0.0f;
        this.mText = "Hello World";
        this.mNotBuilt = true;
        this.mTextBounds = new Rect();
        this.mPaddingLeft = 1;
        this.mPaddingRight = 1;
        this.mPaddingTop = 1;
        this.mPaddingBottom = 1;
        this.mGravity = 8388659;
        this.mAutoSizeTextType = 0;
        this.mAutoSize = false;
        this.mTextureHeight = Float.NaN;
        this.mTextureWidth = Float.NaN;
        this.mTextPanX = 0.0f;
        this.mTextPanY = 0.0f;
        this.mPaintCache = new Paint();
        this.mTextureEffect = 0;
        this.mBackgroundPanX = Float.NaN;
        this.mBackgroundPanY = Float.NaN;
        this.mZoom = Float.NaN;
        this.mRotate = Float.NaN;
        init(r6, null);
    }

    static /* synthetic */ float access$000(MotionLabel r3) {
        return r3.mRoundPercent;
    }

    static /* synthetic */ float access$100(MotionLabel r3) {
        return r3.mRound;
    }

    private void adjustTexture(float r3, float r4, float r5, float r6) {
        if (this.mTextShaderMatrix != null) goto L5;
        return;
    L5:
        this.mFloatWidth = r5 - r3;
        this.mFloatHeight = r6 - r4;
        updateShaderMatrix();
    }

    private float getHorizontalOffset() {
        if (Float.isNaN(this.mBaseTextSize) == false) goto L5;
        float r3 = 1.0f;
    L6:
        TextPaint r4 = this.mPaint;
        String r5 = this.mText;
        float r6 = r3 * r4.measureText(r5, 0, r5.length());
        if (Float.isNaN(this.mFloatWidth) == false) goto L9;
        float r7 = getMeasuredWidth();
    L11:
        return ((((r7 - getPaddingLeft()) - getPaddingRight()) - r6) * (this.mTextPanX + 1.0f)) / 2.0f;
    L9:
        r7 = this.mFloatWidth;
        goto L11
    L5:
        r3 = this.mTextSize / this.mBaseTextSize;
        goto L6
    }

    private float getVerticalOffset() {
        if (Float.isNaN(this.mBaseTextSize) == false) goto L5;
        float r3 = 1.0f;
    L6:
        Paint.FontMetrics r4 = this.mPaint.getFontMetrics();
        if (Float.isNaN(this.mFloatHeight) == false) goto L9;
        float r5 = getMeasuredHeight();
    L10:
        float r6 = (r5 - getPaddingTop()) - getPaddingBottom();
        float r7 = r4.descent;
        float r8 = r4.ascent;
        return (((r6 - ((r7 - r8) * r3)) * (1.0f - this.mTextPanY)) / 2.0f) - (r3 * r8);
    L9:
        r5 = this.mFloatHeight;
        goto L10
    L5:
        r3 = this.mTextSize / this.mBaseTextSize;
        goto L6
    }

    private void init(Context r6, AttributeSet r7) {
        setUpTheme(r6);
        if (r7 == null) goto L77;
        TypedArray r8 = getContext().obtainStyledAttributes(r7, R.styleable.MotionLabel);
        int r9 = r8.getIndexCount();
        int r3 = 0;
    L5:
        if (r3 >= r9) goto L76;
        int r4 = r8.getIndex(r3);
        if (r4 != R.styleable.MotionLabel_android_text) goto L10;
        setText(r8.getText(r4));
    L75:
        r3 = r3 + 1;
        goto L5
    L10:
        if (r4 != R.styleable.MotionLabel_android_fontFamily) goto L13;
        this.mFontFamily = r8.getString(r4);
        goto L75
    L13:
        if (r4 != R.styleable.MotionLabel_scaleFromTextSize) goto L16;
        this.mBaseTextSize = r8.getDimensionPixelSize(r4, (int) this.mBaseTextSize);
        goto L75
    L16:
        if (r4 != R.styleable.MotionLabel_android_textSize) goto L19;
        this.mTextSize = r8.getDimensionPixelSize(r4, (int) this.mTextSize);
        goto L75
    L19:
        if (r4 != R.styleable.MotionLabel_android_textStyle) goto L22;
        this.mStyleIndex = r8.getInt(r4, this.mStyleIndex);
        goto L75
    L22:
        if (r4 != R.styleable.MotionLabel_android_typeface) goto L25;
        this.mTypefaceIndex = r8.getInt(r4, this.mTypefaceIndex);
        goto L75
    L25:
        if (r4 != R.styleable.MotionLabel_android_textColor) goto L28;
        this.mTextFillColor = r8.getColor(r4, this.mTextFillColor);
        goto L75
    L28:
        if (r4 != R.styleable.MotionLabel_borderRound) goto L31;
        float r5 = r8.getDimension(r4, this.mRound);
        this.mRound = r5;
        setRound(r5);
        goto L75
    L31:
        if (r4 != R.styleable.MotionLabel_borderRoundPercent) goto L34;
        float r10 = r8.getFloat(r4, this.mRoundPercent);
        this.mRoundPercent = r10;
        setRoundPercent(r10);
        goto L75
    L34:
        if (r4 != R.styleable.MotionLabel_android_gravity) goto L37;
        setGravity(r8.getInt(r4, -1));
        goto L75
    L37:
        if (r4 != R.styleable.MotionLabel_android_autoSizeTextType) goto L40;
        this.mAutoSizeTextType = r8.getInt(r4, 0);
        goto L75
    L40:
        if (r4 != R.styleable.MotionLabel_textOutlineColor) goto L43;
        this.mTextOutlineColor = r8.getInt(r4, this.mTextOutlineColor);
        this.mUseOutline = true;
        goto L75
    L43:
        if (r4 != R.styleable.MotionLabel_textOutlineThickness) goto L46;
        this.mTextOutlineThickness = r8.getDimension(r4, this.mTextOutlineThickness);
        this.mUseOutline = true;
        goto L75
    L46:
        if (r4 != R.styleable.MotionLabel_textBackground) goto L49;
        this.mTextBackground = r8.getDrawable(r4);
        this.mUseOutline = true;
        goto L75
    L49:
        if (r4 != R.styleable.MotionLabel_textBackgroundPanX) goto L52;
        this.mBackgroundPanX = r8.getFloat(r4, this.mBackgroundPanX);
        goto L75
    L52:
        if (r4 != R.styleable.MotionLabel_textBackgroundPanY) goto L55;
        this.mBackgroundPanY = r8.getFloat(r4, this.mBackgroundPanY);
        goto L75
    L55:
        if (r4 != R.styleable.MotionLabel_textPanX) goto L58;
        this.mTextPanX = r8.getFloat(r4, this.mTextPanX);
        goto L75
    L58:
        if (r4 != R.styleable.MotionLabel_textPanY) goto L61;
        this.mTextPanY = r8.getFloat(r4, this.mTextPanY);
        goto L75
    L61:
        if (r4 != R.styleable.MotionLabel_textBackgroundRotate) goto L64;
        this.mRotate = r8.getFloat(r4, this.mRotate);
        goto L75
    L64:
        if (r4 != R.styleable.MotionLabel_textBackgroundZoom) goto L67;
        this.mZoom = r8.getFloat(r4, this.mZoom);
        goto L75
    L67:
        if (r4 != R.styleable.MotionLabel_textureHeight) goto L70;
        this.mTextureHeight = r8.getDimension(r4, this.mTextureHeight);
        goto L75
    L70:
        if (r4 != R.styleable.MotionLabel_textureWidth) goto L73;
        this.mTextureWidth = r8.getDimension(r4, this.mTextureWidth);
        goto L75
    L73:
        if (r4 != R.styleable.MotionLabel_textureEffect) goto L75;
        this.mTextureEffect = r8.getInt(r4, this.mTextureEffect);
        goto L75
    L76:
        r8.recycle();
    L77:
        setupTexture();
        setupPath();
    }

    private void setTypefaceFromAttrs(String r5, int r6, int r7) {
        if (r5 == null) goto L7;
        Typeface r8 = Typeface.create(r5, r7);
        if (r8 == null) goto L8;
        setTypeface(r8);
        return;
    L8:
        boolean r3 = true;
        if (r6 == 1) goto L16;
        if (r6 != 2) goto L12;
        r8 = Typeface.SERIF;
    L17:
        float r9 = 0.0f;
        if (r7 <= 0) goto L35;
        if (r8 != null) goto L21;
        Typeface r10 = Typeface.defaultFromStyle(r7);
    L22:
        setTypeface(r10);
        if (r10 == null) goto L25;
        int r11 = r10.getStyle();
    L26:
        int r12 = (~r11) & r7;
        TextPaint r13 = this.mPaint;
        if ((r12 & 1) != 0) goto L30;
        r3 = false;
    L30:
        r13.setFakeBoldText(r3);
        TextPaint r14 = this.mPaint;
        if ((r12 & 2) == 0) goto L33;
        r9 = -0.25f;
    L33:
        r14.setTextSkewX(r9);
        return;
    L25:
        r11 = 0;
        goto L26
    L21:
        r10 = Typeface.create(r8, r7);
        goto L22
    L35:
        this.mPaint.setFakeBoldText(false);
        this.mPaint.setTextSkewX(0.0f);
        setTypeface(r8);
        return;
    L12:
        if (r6 != 3) goto L17;
        r8 = Typeface.MONOSPACE;
        goto L17
    L16:
        r8 = Typeface.SANS_SERIF;
        goto L17
    L7:
        r8 = null;
        goto L8
    }

    private void setUpTheme(Context r4) {
        TypedValue r3 = new TypedValue();
        r4.getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, r3, true);
        TextPaint r5 = this.mPaint;
        int r6 = r3.data;
        this.mTextFillColor = r6;
        r5.setColor(r6);
    }

    private void setupTexture() {
        if (this.mTextBackground == null) goto L28;
        this.mTextShaderMatrix = new Matrix();
        int r3 = this.mTextBackground.getIntrinsicWidth();
        int r4 = this.mTextBackground.getIntrinsicHeight();
        int r5 = 128;
        if (r3 > 0) goto L12;
        r3 = getWidth();
        if (r3 != 0) goto L12;
        if (Float.isNaN(this.mTextureWidth) == false) goto L11;
        r3 = 128;
        goto L12
    L11:
        r3 = (int) this.mTextureWidth;
    L12:
        if (r4 > 0) goto L21;
        r4 = getHeight();
        if (r4 != 0) goto L21;
        if (Float.isNaN(this.mTextureHeight) == true) goto L19;
        r5 = (int) this.mTextureHeight;
    L19:
        r4 = r5;
    L21:
        if (this.mTextureEffect == 0) goto L23;
        r3 = r3 / 2;
        r4 = r4 / 2;
    L23:
        this.mTextBackgroundBitmap = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
        Canvas r6 = new Canvas(this.mTextBackgroundBitmap);
        this.mTextBackground.setBounds(0, 0, r6.getWidth(), r6.getHeight());
        this.mTextBackground.setFilterBitmap(true);
        this.mTextBackground.draw(r6);
        if (this.mTextureEffect == 0) goto L26;
        this.mTextBackgroundBitmap = blur(this.mTextBackgroundBitmap, 4);
    L26:
        Bitmap r7 = this.mTextBackgroundBitmap;
        Shader.TileMode r8 = Shader.TileMode.REPEAT;
        this.mTextShader = new BitmapShader(r7, r8, r8);
        return;
    }

    private void updateShaderMatrix() {
        float r3 = 0.0f;
        if (Float.isNaN(this.mBackgroundPanX) == false) goto L5;
        float r4 = 0.0f;
    L7:
        if (Float.isNaN(this.mBackgroundPanY) == false) goto L9;
        float r5 = 0.0f;
    L11:
        if (Float.isNaN(this.mZoom) == false) goto L13;
        float r6 = 1.0f;
    L15:
        if (Float.isNaN(this.mRotate) == true) goto L18;
        r3 = this.mRotate;
    L18:
        this.mTextShaderMatrix.reset();
        float r7 = this.mTextBackgroundBitmap.getWidth();
        float r8 = this.mTextBackgroundBitmap.getHeight();
        if (Float.isNaN(this.mTextureWidth) == false) goto L21;
        float r9 = this.mFloatWidth;
    L23:
        if (Float.isNaN(this.mTextureHeight) == false) goto L25;
        float r10 = this.mFloatHeight;
    L27:
        if ((r7 * r10) >= (r8 * r9)) goto L29;
        float r11 = r9 / r7;
    L30:
        float r12 = r6 * r11;
        this.mTextShaderMatrix.postScale(r12, r12);
        float r13 = r7 * r12;
        float r14 = r9 - r13;
        float r15 = r12 * r8;
        float r16 = r10 - r15;
        if (Float.isNaN(this.mTextureHeight) == true) goto L34;
        r16 = this.mTextureHeight / 2.0f;
    L34:
        if (Float.isNaN(this.mTextureWidth) == true) goto L36;
        r14 = this.mTextureWidth / 2.0f;
    L36:
        float r17 = (((r5 * r16) + r10) - r15) * 0.5f;
        this.mTextShaderMatrix.postTranslate((((r4 * r14) + r9) - r13) * 0.5f, r17);
        this.mTextShaderMatrix.postRotate(r3, r9 / 2.0f, r10 / 2.0f);
        this.mTextShader.setLocalMatrix(this.mTextShaderMatrix);
        return;
    L29:
        r11 = r10 / r8;
        goto L30
    L25:
        r10 = this.mTextureHeight;
        goto L27
    L21:
        r9 = this.mTextureWidth;
        goto L23
    L13:
        r6 = this.mZoom;
        goto L15
    L9:
        r5 = this.mBackgroundPanY;
        goto L11
    L5:
        r4 = this.mBackgroundPanX;
        goto L7
    }

    Bitmap blur(Bitmap r6, int r7) {
        int r3 = r6.getWidth();
        int r4 = r3 / 2;
        int r5 = r6.getHeight() / 2;
        Bitmap r8 = Bitmap.createScaledBitmap(r6, r4, r5, true);
        int r9 = 0;
    L3:
        if (r9 >= r7) goto L9;
        if (r4 < 32) goto L9;
        if (r5 < 32) goto L9;
        r4 = r4 / 2;
        r5 = r5 / 2;
        r8 = Bitmap.createScaledBitmap(r8, r4, r5, true);
        r9 = r9 + 1;
    L9:
        return r8;
    }

    void buildShape(float r11) {
        if (this.mUseOutline == false) goto L5;
    L7:
        this.mPath.reset();
        String r3 = this.mText;
        int r5 = r3.length();
        this.mPaint.getTextBounds(r3, 0, r5, this.mTextBounds);
        this.mPaint.getTextPath(r3, 0, r5, 0.0f, 0.0f, this.mPath);
        if (r11 == 1.0f) goto L10;
        Log.v(TAG, Debug.getLoc() + " scale " + r11);
        Matrix r4 = new Matrix();
        r4.postScale(r11, r11);
        this.mPath.transform(r4);
    L10:
        Rect r12 = this.mTextBounds;
        r12.right--;
        r12.left++;
        r12.bottom++;
        r12.top--;
        RectF r13 = new RectF();
        r13.bottom = getHeight();
        r13.right = getWidth();
        this.mNotBuilt = false;
        return;
    L5:
        if (r11 != 1.0f) goto L7;
    }

    public float getRound() {
        return this.mRound;
    }

    public float getRoundPercent() {
        return this.mRoundPercent;
    }

    public float getScaleFromTextSize() {
        return this.mBaseTextSize;
    }

    public float getTextBackgroundPanX() {
        return this.mBackgroundPanX;
    }

    public float getTextBackgroundPanY() {
        return this.mBackgroundPanY;
    }

    public float getTextBackgroundRotate() {
        return this.mRotate;
    }

    public float getTextBackgroundZoom() {
        return this.mZoom;
    }

    public int getTextOutlineColor() {
        return this.mTextOutlineColor;
    }

    public float getTextPanX() {
        return this.mTextPanX;
    }

    public float getTextPanY() {
        return this.mTextPanY;
    }

    public float getTextureHeight() {
        return this.mTextureHeight;
    }

    public float getTextureWidth() {
        return this.mTextureWidth;
    }

    public Typeface getTypeface() {
        return this.mPaint.getTypeface();
    }

    @Override // android.view.View
    public void layout(int r9, int r10, int r11, int r12) {
        super.layout(r9, r10, r11, r12);
        boolean r3 = Float.isNaN(this.mBaseTextSize);
        if (r3 == false) goto L5;
        float r4 = 1.0f;
    L6:
        this.mFloatWidth = r11 - r9;
        this.mFloatHeight = r12 - r10;
        if (this.mAutoSize == false) goto L22;
        if (this.mTempRect != null) goto L11;
        this.mTempPaint = new Paint();
        this.mTempRect = new Rect();
        this.mTempPaint.set(this.mPaint);
        this.mPaintTextSize = this.mTempPaint.getTextSize();
    L11:
        Paint r5 = this.mTempPaint;
        String r6 = this.mText;
        r5.getTextBounds(r6, 0, r6.length(), this.mTempRect);
        int r7 = this.mTempRect.width();
        int r8 = (int) (this.mTempRect.height() * 1.3f);
        float r13 = (this.mFloatWidth - this.mPaddingRight) - this.mPaddingLeft;
        float r14 = (this.mFloatHeight - this.mPaddingBottom) - this.mPaddingTop;
        if (r3 == false) goto L17;
        float r15 = r7;
        float r16 = r8;
        if ((r15 * r14) <= (r16 * r13)) goto L16;
        this.mPaint.setTextSize((this.mPaintTextSize * r13) / r15);
        goto L22
    L16:
        this.mPaint.setTextSize((this.mPaintTextSize * r14) / r16);
        goto L22
    L17:
        float r17 = r7;
        float r18 = r8;
        if ((r17 * r14) <= (r18 * r13)) goto L20;
        r4 = r13 / r17;
        goto L22
    L20:
        r4 = r14 / r18;
    L22:
        if (this.mUseOutline == true) goto L26;
        if (r3 == false) goto L26;
        return;
    L26:
        adjustTexture(r9, r10, r11, r12);
        buildShape(r4);
        return;
    L5:
        r4 = this.mTextSize / this.mBaseTextSize;
        goto L6
    }

    @Override // android.view.View
    protected void onDraw(@NonNull Canvas r5) {
        if (Float.isNaN(this.mBaseTextSize) == false) goto L5;
        float r3 = 1.0f;
    L6:
        super.onDraw(r5);
        if (this.mUseOutline == true) goto L13;
        if (r3 != 1.0f) goto L13;
        float r4 = this.mPaddingLeft + getHorizontalOffset();
        r5.drawText(this.mText, this.mDeltaLeft + r4, this.mPaddingTop + getVerticalOffset(), this.mPaint);
        return;
    L13:
        if (this.mNotBuilt == false) goto L16;
        buildShape(r3);
    L16:
        if (this.mOutlinePositionMatrix != null) goto L19;
        this.mOutlinePositionMatrix = new Matrix();
    L19:
        if (this.mUseOutline == false) goto L29;
        this.mPaintCache.set(this.mPaint);
        this.mOutlinePositionMatrix.reset();
        float r6 = this.mPaddingLeft + getHorizontalOffset();
        float r7 = this.mPaddingTop + getVerticalOffset();
        this.mOutlinePositionMatrix.postTranslate(r6, r7);
        this.mOutlinePositionMatrix.preScale(r3, r3);
        this.mPath.transform(this.mOutlinePositionMatrix);
        if (this.mTextShader == null) goto L23;
        this.mPaint.setFilterBitmap(true);
        this.mPaint.setShader(this.mTextShader);
    L24:
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
        r5.drawPath(this.mPath, this.mPaint);
        if (this.mTextShader == null) goto L27;
        this.mPaint.setShader(null);
    L27:
        this.mPaint.setColor(this.mTextOutlineColor);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
        r5.drawPath(this.mPath, this.mPaint);
        this.mOutlinePositionMatrix.reset();
        this.mOutlinePositionMatrix.postTranslate(-r6, -r7);
        this.mPath.transform(this.mOutlinePositionMatrix);
        this.mPaint.set(this.mPaintCache);
        return;
    L23:
        this.mPaint.setColor(this.mTextFillColor);
        goto L24
    L29:
        float r8 = this.mPaddingLeft + getHorizontalOffset();
        float r9 = this.mPaddingTop + getVerticalOffset();
        this.mOutlinePositionMatrix.reset();
        this.mOutlinePositionMatrix.preTranslate(r8, r9);
        this.mPath.transform(this.mOutlinePositionMatrix);
        this.mPaint.setColor(this.mTextFillColor);
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
        r5.drawPath(this.mPath, this.mPaint);
        this.mOutlinePositionMatrix.reset();
        this.mOutlinePositionMatrix.preTranslate(-r8, -r9);
        this.mPath.transform(this.mOutlinePositionMatrix);
        return;
    L5:
        r3 = this.mTextSize / this.mBaseTextSize;
        goto L6
    }

    @Override // android.view.View
    protected void onMeasure(int r9, int r10) {
        int r3 = View.MeasureSpec.getMode(r9);
        int r4 = View.MeasureSpec.getMode(r10);
        int r11 = View.MeasureSpec.getSize(r9);
        int r12 = View.MeasureSpec.getSize(r10);
        this.mAutoSize = false;
        this.mPaddingLeft = getPaddingLeft();
        this.mPaddingRight = getPaddingRight();
        this.mPaddingTop = getPaddingTop();
        this.mPaddingBottom = getPaddingBottom();
        if (r3 != 1073741824) goto L9;
        if (r4 != 1073741824) goto L9;
        if (this.mAutoSizeTextType == 0) goto L18;
        this.mAutoSize = true;
    L18:
        setMeasuredDimension(r11, r12);
        return;
    L9:
        TextPaint r5 = this.mPaint;
        String r6 = this.mText;
        r5.getTextBounds(r6, 0, r6.length(), this.mTextBounds);
        if (r3 == 1073741824) goto L12;
        r11 = (int) (this.mTextBounds.width() + 0.99999f);
    L12:
        r11 = r11 + (this.mPaddingLeft + this.mPaddingRight);
        if (r4 == 1073741824) goto L18;
        int r7 = (int) (this.mPaint.getFontMetricsInt(null) + 0.99999f);
        if (r4 != Integer.MIN_VALUE) goto L17;
        r7 = Math.min(r12, r7);
    L17:
        r12 = (this.mPaddingTop + this.mPaddingBottom) + r7;
        goto L18
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int r8) {
        if ((r8 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK) != 0) goto L6;
        r8 = r8 | 8388611;
    L6:
        if ((r8 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE) != 0) goto L9;
        r8 = r8 | 48;
    L9:
        if (r8 == this.mGravity) goto L11;
        invalidate();
    L11:
        this.mGravity = r8;
        int r3 = r8 & Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE;
        if (r3 != 48) goto L14;
        this.mTextPanY = -1.0f;
    L18:
        int r9 = r8 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (r9 != 3) goto L21;
    L29:
        this.mTextPanX = -1.0f;
        return;
    L21:
        if (r9 == 5) goto L27;
        if (r9 == 8388611) goto L29;
        if (r9 == 8388613) goto L27;
        this.mTextPanX = 0.0f;
        return;
    L27:
        this.mTextPanX = 1.0f;
        return;
    L14:
        if (r3 == 80) goto L16;
        this.mTextPanY = 0.0f;
        goto L18
    L16:
        this.mTextPanY = 1.0f;
        goto L18
    }

    @RequiresApi(21)
    public void setRound(float r5) {
        if (Float.isNaN(r5) == false) goto L7;
        this.mRound = r5;
        float r6 = this.mRoundPercent;
        this.mRoundPercent = -1.0f;
        setRoundPercent(r6);
        return;
    L7:
        if (this.mRound == r5) goto L9;
        boolean r3 = true;
    L10:
        this.mRound = r5;
        if (r5 != 0.0f) goto L13;
        setClipToOutline(false);
    L23:
        if (r3 == false) goto L26;
        invalidateOutline();
        return;
    L26:
        return;
    L13:
        if (this.mPath != null) goto L16;
        this.mPath = new Path();
    L16:
        if (this.mRect != null) goto L19;
        this.mRect = new RectF();
    L19:
        if (this.mViewOutlineProvider != null) goto L21;
        ViewOutlineProvider r7 = new AnonymousClass2(this);
        this.mViewOutlineProvider = r7;
        setOutlineProvider(r7);
    L21:
        setClipToOutline(true);
        this.mRect.set(0.0f, 0.0f, getWidth(), getHeight());
        this.mPath.reset();
        Path r8 = this.mPath;
        RectF r4 = this.mRect;
        float r9 = this.mRound;
        r8.addRoundRect(r4, r9, r9, Path.Direction.CW);
        goto L23
    L9:
        r3 = false;
        goto L10
    }

    @RequiresApi(21)
    public void setRoundPercent(float r6) {
        if (this.mRoundPercent == r6) goto L5;
        boolean r3 = true;
    L6:
        this.mRoundPercent = r6;
        if (r6 != 0.0f) goto L9;
        setClipToOutline(false);
    L19:
        if (r3 == false) goto L22;
        invalidateOutline();
        return;
    L22:
        return;
    L9:
        if (this.mPath != null) goto L12;
        this.mPath = new Path();
    L12:
        if (this.mRect != null) goto L15;
        this.mRect = new RectF();
    L15:
        if (this.mViewOutlineProvider != null) goto L17;
        ViewOutlineProvider r7 = new AnonymousClass1(this);
        this.mViewOutlineProvider = r7;
        setOutlineProvider(r7);
    L17:
        setClipToOutline(true);
        int r8 = getWidth();
        int r4 = getHeight();
        float r5 = (Math.min(r8, r4) * this.mRoundPercent) / 2.0f;
        this.mRect.set(0.0f, 0.0f, r8, r4);
        this.mPath.reset();
        this.mPath.addRoundRect(this.mRect, r5, r5, Path.Direction.CW);
        goto L19
    L5:
        r3 = false;
        goto L6
    }

    public void setScaleFromTextSize(float r3) {
        this.mBaseTextSize = r3;
    }

    public void setText(CharSequence r3) {
        this.mText = r3.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float r3) {
        this.mBackgroundPanX = r3;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextBackgroundPanY(float r3) {
        this.mBackgroundPanY = r3;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextBackgroundRotate(float r3) {
        this.mRotate = r3;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextBackgroundZoom(float r3) {
        this.mZoom = r3;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextFillColor(int r3) {
        this.mTextFillColor = r3;
        invalidate();
    }

    public void setTextOutlineColor(int r3) {
        this.mTextOutlineColor = r3;
        this.mUseOutline = true;
        invalidate();
    }

    public void setTextOutlineThickness(float r3) {
        this.mTextOutlineThickness = r3;
        this.mUseOutline = true;
        if (Float.isNaN(r3) == false) goto L5;
        this.mTextOutlineThickness = 1.0f;
        this.mUseOutline = false;
    L5:
        invalidate();
    }

    public void setTextPanX(float r3) {
        this.mTextPanX = r3;
        invalidate();
    }

    public void setTextPanY(float r3) {
        this.mTextPanY = r3;
        invalidate();
    }

    public void setTextSize(float r3) {
        this.mTextSize = r3;
        TextPaint r4 = this.mPaint;
        if (Float.isNaN(this.mBaseTextSize) == true) goto L6;
        r3 = this.mBaseTextSize;
    L6:
        r4.setTextSize(r3);
        if (Float.isNaN(this.mBaseTextSize) == false) goto L9;
        float r5 = 1.0f;
    L10:
        buildShape(r5);
        requestLayout();
        invalidate();
        return;
    L9:
        r5 = this.mTextSize / this.mBaseTextSize;
        goto L10
    }

    public void setTextureHeight(float r3) {
        this.mTextureHeight = r3;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextureWidth(float r3) {
        this.mTextureWidth = r3;
        updateShaderMatrix();
        invalidate();
    }

    public void setTypeface(Typeface r3) {
        if (Objects.equals(this.mPaint.getTypeface(), r3) == true) goto L8;
        this.mPaint.setTypeface(r3);
        if (this.mLayout == null) goto L9;
        this.mLayout = null;
        requestLayout();
        invalidate();
        return;
    L9:
        return;
    }

    void setupPath() {
        this.mPaddingLeft = getPaddingLeft();
        this.mPaddingRight = getPaddingRight();
        this.mPaddingTop = getPaddingTop();
        this.mPaddingBottom = getPaddingBottom();
        setTypefaceFromAttrs(this.mFontFamily, this.mTypefaceIndex, this.mStyleIndex);
        this.mPaint.setColor(this.mTextFillColor);
        this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaint.setFlags(128);
        setTextSize(this.mTextSize);
        this.mPaint.setAntiAlias(true);
    }

    @Override // androidx.constraintlayout.motion.widget.FloatLayout
    public void layout(float r9, float r10, float r11, float r12) {
        int r3 = (int) (r9 + 0.5f);
        this.mDeltaLeft = r9 - r3;
        int r4 = (int) (r11 + 0.5f);
        int r5 = r4 - r3;
        int r6 = (int) (r12 + 0.5f);
        int r7 = (int) (0.5f + r10);
        int r8 = r6 - r7;
        float r13 = r11 - r9;
        this.mFloatWidth = r13;
        float r14 = r12 - r10;
        this.mFloatHeight = r14;
        adjustTexture(r9, r10, r11, r12);
        if (getMeasuredHeight() == r8) goto L5;
    L8:
        measure(View.MeasureSpec.makeMeasureSpec(r5, 1073741824), View.MeasureSpec.makeMeasureSpec(r8, 1073741824));
        super.layout(r3, r7, r4, r6);
    L10:
        if (this.mAutoSize == true) goto L12;
        return;
    L12:
        if (this.mTempRect != null) goto L14;
        this.mTempPaint = new Paint();
        this.mTempRect = new Rect();
        this.mTempPaint.set(this.mPaint);
        this.mPaintTextSize = this.mTempPaint.getTextSize();
    L14:
        this.mFloatWidth = r13;
        this.mFloatHeight = r14;
        Paint r15 = this.mTempPaint;
        String r16 = this.mText;
        r15.getTextBounds(r16, 0, r16.length(), this.mTempRect);
        int r17 = this.mTempRect.width();
        float r18 = this.mTempRect.height() * 1.3f;
        float r19 = (r13 - this.mPaddingRight) - this.mPaddingLeft;
        float r20 = (r14 - this.mPaddingBottom) - this.mPaddingTop;
        float r21 = r17;
        if ((r21 * r20) <= (r18 * r19)) goto L17;
        this.mPaint.setTextSize((this.mPaintTextSize * r19) / r21);
    L19:
        if (this.mUseOutline == true) goto L23;
        if (Float.isNaN(this.mBaseTextSize) == false) goto L23;
        return;
    L23:
        if (Float.isNaN(this.mBaseTextSize) == false) goto L25;
        float r22 = 1.0f;
    L26:
        buildShape(r22);
        return;
    L25:
        r22 = this.mTextSize / this.mBaseTextSize;
        goto L26
    L17:
        this.mPaint.setTextSize((this.mPaintTextSize * r20) / r18);
        goto L19
    L5:
        if (getMeasuredWidth() != r5) goto L8;
        super.layout(r3, r7, r4, r6);
        goto L10
    }

    public MotionLabel(Context r6, @Nullable AttributeSet r7) {
        super(r6, r7);
        this.mPaint = new TextPaint();
        this.mPath = new Path();
        this.mTextFillColor = 65535;
        this.mTextOutlineColor = 65535;
        this.mUseOutline = false;
        this.mRoundPercent = 0.0f;
        this.mRound = Float.NaN;
        this.mTextSize = 48.0f;
        this.mBaseTextSize = Float.NaN;
        this.mTextOutlineThickness = 0.0f;
        this.mText = "Hello World";
        this.mNotBuilt = true;
        this.mTextBounds = new Rect();
        this.mPaddingLeft = 1;
        this.mPaddingRight = 1;
        this.mPaddingTop = 1;
        this.mPaddingBottom = 1;
        this.mGravity = 8388659;
        this.mAutoSizeTextType = 0;
        this.mAutoSize = false;
        this.mTextureHeight = Float.NaN;
        this.mTextureWidth = Float.NaN;
        this.mTextPanX = 0.0f;
        this.mTextPanY = 0.0f;
        this.mPaintCache = new Paint();
        this.mTextureEffect = 0;
        this.mBackgroundPanX = Float.NaN;
        this.mBackgroundPanY = Float.NaN;
        this.mZoom = Float.NaN;
        this.mRotate = Float.NaN;
        init(r6, r7);
    }

    public MotionLabel(Context r5, @Nullable AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.mPaint = new TextPaint();
        this.mPath = new Path();
        this.mTextFillColor = 65535;
        this.mTextOutlineColor = 65535;
        this.mUseOutline = false;
        this.mRoundPercent = 0.0f;
        this.mRound = Float.NaN;
        this.mTextSize = 48.0f;
        this.mBaseTextSize = Float.NaN;
        this.mTextOutlineThickness = 0.0f;
        this.mText = "Hello World";
        this.mNotBuilt = true;
        this.mTextBounds = new Rect();
        this.mPaddingLeft = 1;
        this.mPaddingRight = 1;
        this.mPaddingTop = 1;
        this.mPaddingBottom = 1;
        this.mGravity = 8388659;
        this.mAutoSizeTextType = 0;
        this.mAutoSize = false;
        this.mTextureHeight = Float.NaN;
        this.mTextureWidth = Float.NaN;
        this.mTextPanX = 0.0f;
        this.mTextPanY = 0.0f;
        this.mPaintCache = new Paint();
        this.mTextureEffect = 0;
        this.mBackgroundPanX = Float.NaN;
        this.mBackgroundPanY = Float.NaN;
        this.mZoom = Float.NaN;
        this.mRotate = Float.NaN;
        init(r5, r6);
    }
}
