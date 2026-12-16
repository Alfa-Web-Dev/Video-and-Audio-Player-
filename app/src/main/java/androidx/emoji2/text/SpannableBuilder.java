package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SpannableBuilder extends SpannableStringBuilder {

    @NonNull
    private final Class<?> mWatcherClass;

    @NonNull
    private final List<WatcherWrapper> mWatchers;

    private static class WatcherWrapper implements TextWatcher, SpanWatcher {
        private final AtomicInteger mBlockCalls;
        final Object mObject;

        WatcherWrapper(Object r3) {
            this.mBlockCalls = new AtomicInteger(0);
            this.mObject = r3;
        }

        private boolean isEmojiSpan(Object r3) {
            return r3 instanceof EmojiSpan;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r3) {
            ((TextWatcher) this.mObject).afterTextChanged(r3);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r3, int r4, int r5, int r6) {
            ((TextWatcher) this.mObject).beforeTextChanged(r3, r4, r5, r6);
        }

        final void blockCalls() {
            this.mBlockCalls.incrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable r3, Object r4, int r5, int r6) {
            if (this.mBlockCalls.get() > 0) goto L5;
        L7:
            ((SpanWatcher) this.mObject).onSpanAdded(r3, r4, r5, r6);
            return;
        L5:
            if (isEmojiSpan(r4) == false) goto L7;
        }

        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable r9, Object r10, int r11, int r12, int r13, int r14) {
            if (this.mBlockCalls.get() <= 0) goto L8;
            if (isEmojiSpan(r10) == false) goto L8;
            return;
        L8:
            if (Build.VERSION.SDK_INT < 28) goto L10;
        L14:
            int r4 = r11;
            int r6 = r13;
        L15:
            ((SpanWatcher) this.mObject).onSpanChanged(r9, r10, r4, r12, r6, r14);
            return;
        L10:
            if (r11 <= r12) goto L12;
            r11 = 0;
        L12:
            if (r13 <= r14) goto L14;
            r4 = r11;
            r6 = 0;
            goto L15
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable r3, Object r4, int r5, int r6) {
            if (this.mBlockCalls.get() > 0) goto L5;
        L7:
            ((SpanWatcher) this.mObject).onSpanRemoved(r3, r4, r5, r6);
            return;
        L5:
            if (isEmojiSpan(r4) == false) goto L7;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r3, int r4, int r5, int r6) {
            ((TextWatcher) this.mObject).onTextChanged(r3, r4, r5, r6);
        }

        final void unblockCalls() {
            this.mBlockCalls.decrementAndGet();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    SpannableBuilder(@NonNull Class<?> r3) {
        this.mWatchers = new ArrayList();
        Preconditions.checkNotNull(r3, "watcherClass cannot be null");
        this.mWatcherClass = r3;
    }

    private void blockWatchers() {
        int r3 = 0;
    L4:
        if (r3 >= this.mWatchers.size()) goto L6;
        this.mWatchers.get(r3).blockCalls();
        r3 = r3 + 1;
        goto L4
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static SpannableBuilder create(@NonNull Class<?> r3, @NonNull CharSequence r4) {
        return new SpannableBuilder(r3, r4);
    }

    private void fireWatchers() {
        int r3 = 0;
    L4:
        if (r3 >= this.mWatchers.size()) goto L6;
        this.mWatchers.get(r3).onTextChanged(this, 0, length(), length());
        r3 = r3 + 1;
        goto L4
    }

    private WatcherWrapper getWatcherFor(Object r4) {
        int r3 = 0;
    L4:
        if (r3 >= this.mWatchers.size()) goto L9;
        WatcherWrapper r5 = this.mWatchers.get(r3);
        if (r5.mObject == r4) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r5;
    L9:
        return null;
    }

    private boolean isWatcher(@Nullable Object r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (isWatcher(r3.getClass()) == false) goto L9;
        return true;
    L9:
        return false;
    }

    private void unblockwatchers() {
        int r3 = 0;
    L4:
        if (r3 >= this.mWatchers.size()) goto L6;
        this.mWatchers.get(r3).unblockCalls();
        r3 = r3 + 1;
        goto L4
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Editable append(char r3) {
        return append(r3);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void beginBatchEdit() {
        blockWatchers();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable delete(int r3, int r4) {
        return delete(r3, r4);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void endBatchEdit() {
        unblockwatchers();
        fireWatchers();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(@Nullable Object r3) {
        if (isWatcher(r3) == false) goto L8;
        WatcherWrapper r4 = getWatcherFor(r3);
        if (r4 == null) goto L8;
        r3 = r4;
    L8:
        return super.getSpanEnd(r3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(@Nullable Object r3) {
        if (isWatcher(r3) == false) goto L8;
        WatcherWrapper r4 = getWatcherFor(r3);
        if (r4 == null) goto L8;
        r3 = r4;
    L8:
        return super.getSpanFlags(r3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(@Nullable Object r3) {
        if (isWatcher(r3) == false) goto L8;
        WatcherWrapper r4 = getWatcherFor(r3);
        if (r4 == null) goto L8;
        r3 = r4;
    L8:
        return super.getSpanStart(r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    @SuppressLint({"UnknownNullness"})
    public <T> T[] getSpans(int r3, int r4, @NonNull Class<T> r5) {
        if (isWatcher(r5) == false) goto L10;
        WatcherWrapper[] r6 = (WatcherWrapper[]) super.getSpans(r3, r4, WatcherWrapper.class);
        T[] r7 = (T[]) ((Object[]) Array.newInstance(r5, r6.length));
        int r8 = 0;
    L6:
        if (r8 >= r6.length) goto L8;
        r7[r8] = r6[r8].mObject;
        r8 = r8 + 1;
        goto L6
    L8:
        return r7;
    L10:
        return (T[]) super.getSpans(r3, r4, r5);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable insert(int r3, CharSequence r4) {
        return insert(r3, r4);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int r3, int r4, @Nullable Class r5) {
        if (r5 != null) goto L4;
    L5:
        r5 = WatcherWrapper.class;
    L7:
        return super.nextSpanTransition(r3, r4, r5);
    L4:
        if (isWatcher(r5) == false) goto L7;
        goto L5
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(@Nullable Object r3) {
        if (isWatcher(r3) == false) goto L7;
        WatcherWrapper r4 = getWatcherFor(r3);
        if (r4 == null) goto L8;
        r3 = r4;
    L8:
        super.removeSpan(r3);
        if (r4 == null) goto L12;
        this.mWatchers.remove(r4);
        return;
    L12:
        return;
    L7:
        r4 = null;
        goto L8
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable replace(int r3, int r4, CharSequence r5) {
        return replace(r3, r4, r5);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(@Nullable Object r3, int r4, int r5, int r6) {
        if (isWatcher(r3) == false) goto L5;
        WatcherWrapper r7 = new WatcherWrapper(r3);
        this.mWatchers.add(r7);
        r3 = r7;
    L5:
        super.setSpan(r3, r4, r5, r6);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    @SuppressLint({"UnknownNullness"})
    public CharSequence subSequence(int r3, int r4) {
        return new SpannableBuilder(this.mWatcherClass, this, r3, r4);
    }

    private boolean isWatcher(@NonNull Class<?> r3) {
        if (this.mWatcherClass != r3) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Editable append(@SuppressLint({"UnknownNullness"}) CharSequence r3) {
        return append(r3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder delete(int r3, int r4) {
        super.delete(r3, r4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable insert(int r3, CharSequence r4, int r5, int r6) {
        return insert(r3, r4, r5, r6);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public /* bridge */ /* synthetic */ Editable replace(int r3, int r4, CharSequence r5, int r6, int r7) {
        return replace(r3, r4, r5, r6, r7);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Editable append(@SuppressLint({"UnknownNullness"}) CharSequence r3, int r4, int r5) {
        return append(r3, r4, r5);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int r3, CharSequence r4) {
        super.insert(r3, r4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int r3, int r4, CharSequence r5) {
        blockWatchers();
        super.replace(r3, r4, r5);
        unblockwatchers();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Appendable append(char r3) throws IOException {
        return append(r3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder insert(int r3, CharSequence r4, int r5, int r6) {
        super.insert(r3, r4, r5, r6);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    SpannableBuilder(@NonNull Class<?> r3, @NonNull CharSequence r4) {
        super(r4);
        this.mWatchers = new ArrayList();
        Preconditions.checkNotNull(r3, "watcherClass cannot be null");
        this.mWatcherClass = r3;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Appendable append(@SuppressLint({"UnknownNullness"}) CharSequence r3) throws IOException {
        return append(r3);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public /* bridge */ /* synthetic */ Appendable append(@SuppressLint({"UnknownNullness"}) CharSequence r3, int r4, int r5) throws IOException {
        return append(r3, r4, r5);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder replace(int r3, int r4, CharSequence r5, int r6, int r7) {
        blockWatchers();
        super.replace(r3, r4, r5, r6, r7);
        unblockwatchers();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence r3) {
        super.append(r3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(char r3) {
        super.append(r3);
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    SpannableBuilder(@NonNull Class<?> r3, @NonNull CharSequence r4, int r5, int r6) {
        super(r4, r5, r6);
        this.mWatchers = new ArrayList();
        Preconditions.checkNotNull(r3, "watcherClass cannot be null");
        this.mWatcherClass = r3;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    @NonNull
    public SpannableStringBuilder append(@SuppressLint({"UnknownNullness"}) CharSequence r3, int r4, int r5) {
        super.append(r3, r4, r5);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    @SuppressLint({"UnknownNullness"})
    public SpannableStringBuilder append(CharSequence r3, Object r4, int r5) {
        super.append(r3, r4, r5);
        return this;
    }
}
