package com.google.android.gms.cast.framework.internal.featurehighlight;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cast.framework.R;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class HelpTextView extends LinearLayout {

    @VisibleForTesting
    TextView bodyTextView;

    @VisibleForTesting
    TextView headerTextView;

    @Keep
    public HelpTextView(@NonNull Context r3, @NonNull AttributeSet r4) {
        super(r3, r4);
    }

    private void setTextAndVisibility(TextView r3, @Nullable CharSequence r4) {
        r3.setText(r4);
        if (true == TextUtils.isEmpty(r4)) goto L5;
        int r5 = 0;
    L6:
        r3.setVisibility(r5);
        return;
    L5:
        r5 = 8;
        goto L6
    }

    @NonNull
    @Keep
    public View asView() {
        return this;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        TextView r3 = (TextView) findViewById(R.id.cast_featurehighlight_help_text_header_view);
        r3.getClass();
        this.headerTextView = r3;
        TextView r4 = (TextView) findViewById(R.id.cast_featurehighlight_help_text_body_view);
        r4.getClass();
        this.bodyTextView = r4;
    }

    @Keep
    public void setText(@Nullable CharSequence r3, @Nullable CharSequence r4) {
        setTextAndVisibility(this.headerTextView, r3);
        setTextAndVisibility(this.bodyTextView, r4);
    }
}
