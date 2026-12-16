package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes.dex */
public class MockView extends View {
    private int mDiagonalsColor;
    private boolean mDrawDiagonals;
    private boolean mDrawLabel;
    private int mMargin;
    private Paint mPaintDiagonals;
    private Paint mPaintText;
    private Paint mPaintTextBackground;
    protected String mText;
    private int mTextBackgroundColor;
    private Rect mTextBounds;
    private int mTextColor;

    public MockView(Context r4) {
        super(r4);
        this.mPaintDiagonals = new Paint();
        this.mPaintText = new Paint();
        this.mPaintTextBackground = new Paint();
        this.mDrawDiagonals = true;
        this.mDrawLabel = true;
        this.mText = null;
        this.mTextBounds = new Rect();
        this.mDiagonalsColor = Color.argb(255, 0, 0, 0);
        this.mTextColor = Color.argb(255, 200, 200, 200);
        this.mTextBackgroundColor = Color.argb(255, 50, 50, 50);
        this.mMargin = 4;
        init(r4, null);
    }

    private void init(Context r5, AttributeSet r6) {
        if (r6 == null) goto L26;
        TypedArray r7 = r5.obtainStyledAttributes(r6, R.styleable.MockView);
        int r3 = r7.getIndexCount();
        int r4 = 0;
    L4:
        if (r4 >= r3) goto L24;
        int r8 = r7.getIndex(r4);
        if (r8 != R.styleable.MockView_mock_label) goto L9;
        this.mText = r7.getString(r8);
    L23:
        r4 = r4 + 1;
        goto L4
    L9:
        if (r8 != R.styleable.MockView_mock_showDiagonals) goto L12;
        this.mDrawDiagonals = r7.getBoolean(r8, this.mDrawDiagonals);
        goto L23
    L12:
        if (r8 != R.styleable.MockView_mock_diagonalsColor) goto L15;
        this.mDiagonalsColor = r7.getColor(r8, this.mDiagonalsColor);
        goto L23
    L15:
        if (r8 != R.styleable.MockView_mock_labelBackgroundColor) goto L18;
        this.mTextBackgroundColor = r7.getColor(r8, this.mTextBackgroundColor);
        goto L23
    L18:
        if (r8 != R.styleable.MockView_mock_labelColor) goto L21;
        this.mTextColor = r7.getColor(r8, this.mTextColor);
        goto L23
    L21:
        if (r8 != R.styleable.MockView_mock_showLabel) goto L23;
        this.mDrawLabel = r7.getBoolean(r8, this.mDrawLabel);
        goto L23
    L24:
        r7.recycle();
    L26:
        if (this.mText == null) goto L31;
    L28:
        this.mPaintDiagonals.setColor(this.mDiagonalsColor);
        this.mPaintDiagonals.setAntiAlias(true);
        this.mPaintText.setColor(this.mTextColor);
        this.mPaintText.setAntiAlias(true);
        this.mPaintTextBackground.setColor(this.mTextBackgroundColor);
        this.mMargin = Math.round(this.mMargin * (getResources().getDisplayMetrics().xdpi / 160.0f));
        return;
    L31:
        this.mText = r5.getResources().getResourceEntryName(getId());     // Catch: Exception -> L30
        goto L28
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas r13) {
        super.onDraw(r13);
        int r3 = getWidth();
        int r4 = getHeight();
        if (this.mDrawDiagonals == false) goto L5;
        r3 = r3 - 1;
        r4 = r4 - 1;
        float r5 = r3;
        float r6 = r4;
        Canvas r7 = r13;
        r7.drawLine(0.0f, 0.0f, r5, r6, this.mPaintDiagonals);
        r7.drawLine(0.0f, r6, r5, 0.0f, this.mPaintDiagonals);
        r7.drawLine(0.0f, 0.0f, r5, 0.0f, this.mPaintDiagonals);
        r7.drawLine(r5, 0.0f, r5, r6, this.mPaintDiagonals);
        r7.drawLine(r5, r6, 0.0f, r6, this.mPaintDiagonals);
        r7.drawLine(0.0f, r6, 0.0f, 0.0f, this.mPaintDiagonals);
    L6:
        String r14 = this.mText;
        if (r14 != null) goto L9;
        return;
    L9:
        if (this.mDrawLabel == false) goto L13;
        this.mPaintText.getTextBounds(r14, 0, r14.length(), this.mTextBounds);
        float r15 = (r3 - this.mTextBounds.width()) / 2.0f;
        float r8 = ((r4 - this.mTextBounds.height()) / 2.0f) + this.mTextBounds.height();
        this.mTextBounds.offset((int) r15, (int) r8);
        Rect r9 = this.mTextBounds;
        int r10 = r9.left;
        int r11 = this.mMargin;
        r9.set(r10 - r11, r9.top - r11, r9.right + r11, r9.bottom + r11);
        r7.drawRect(this.mTextBounds, this.mPaintTextBackground);
        r7.drawText(this.mText, r15, r8, this.mPaintText);
        return;
    L13:
        return;
    L5:
        r7 = r13;
        goto L6
    }

    public MockView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.mPaintDiagonals = new Paint();
        this.mPaintText = new Paint();
        this.mPaintTextBackground = new Paint();
        this.mDrawDiagonals = true;
        this.mDrawLabel = true;
        this.mText = null;
        this.mTextBounds = new Rect();
        this.mDiagonalsColor = Color.argb(255, 0, 0, 0);
        this.mTextColor = Color.argb(255, 200, 200, 200);
        this.mTextBackgroundColor = Color.argb(255, 50, 50, 50);
        this.mMargin = 4;
        init(r3, r4);
    }

    public MockView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.mPaintDiagonals = new Paint();
        this.mPaintText = new Paint();
        this.mPaintTextBackground = new Paint();
        this.mDrawDiagonals = true;
        this.mDrawLabel = true;
        this.mText = null;
        this.mTextBounds = new Rect();
        this.mDiagonalsColor = Color.argb(255, 0, 0, 0);
        this.mTextColor = Color.argb(255, 200, 200, 200);
        this.mTextBackgroundColor = Color.argb(255, 50, 50, 50);
        this.mMargin = 4;
        init(r3, r4);
    }
}
