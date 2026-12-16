package com.squareup.picasso;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public class RequestCreator {
    private static final AtomicInteger nextId = null;
    private final Request.Builder data;
    private boolean deferred;
    private Drawable errorDrawable;
    private int errorResId;
    private int memoryPolicy;
    private int networkPolicy;
    private boolean noFade;
    private final Picasso picasso;
    private Drawable placeholderDrawable;
    private int placeholderResId;
    private boolean setPlaceholder;
    private Object tag;

    static {
        nextId = new AtomicInteger();
    }

    RequestCreator(Picasso r3, Uri r4, int r5) {
        this.setPlaceholder = true;
        if (r3.shutdown == true) goto L7;
        this.picasso = r3;
        this.data = new Request.Builder(r4, r5, r3.defaultBitmapConfig);
        return;
    L7:
        throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
    }

    private Request createRequest(long r8) {
        int r3 = nextId.getAndIncrement();
        Request r4 = this.data.build();
        r4.id = r3;
        r4.started = r8;
        boolean r5 = this.picasso.loggingEnabled;
        if (r5 == false) goto L5;
        Utils.log("Main", "created", r4.plainId(), r4.toString());
    L5:
        Request r6 = this.picasso.transformRequest(r4);
        if (r6 == r4) goto L10;
        r6.id = r3;
        r6.started = r8;
        if (r5 == false) goto L10;
        Utils.log("Main", "changed", r6.logId(), "into " + r6);
    L10:
        return r6;
    }

    private Drawable getPlaceholderDrawable() {
        int r3 = this.placeholderResId;
        if (r3 == 0) goto L7;
        return this.picasso.context.getDrawable(r3);
    L7:
        return this.placeholderDrawable;
    }

    private void performRemoteViewInto(RemoteViewsAction r3) {
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == false) goto L8;
        Bitmap r4 = this.picasso.quickMemoryCacheCheck(r3.getKey());
        if (r4 == null) goto L8;
        r3.complete(r4, Picasso.LoadedFrom.MEMORY);
        return;
    L8:
        int r5 = this.placeholderResId;
        if (r5 == 0) goto L11;
        r3.setImageResource(r5);
    L11:
        this.picasso.enqueueAndSubmit(r3);
    }

    public RequestCreator centerCrop() {
        this.data.centerCrop(17);
        return this;
    }

    public RequestCreator centerInside() {
        this.data.centerInside();
        return this;
    }

    RequestCreator clearTag() {
        this.tag = null;
        return this;
    }

    public RequestCreator config(@NonNull Bitmap.Config r3) {
        this.data.config(r3);
        return this;
    }

    public RequestCreator error(@DrawableRes int r3) {
        if (r3 == 0) goto L10;
        if (this.errorDrawable != null) goto L8;
        this.errorResId = r3;
        return this;
    L8:
        throw new IllegalStateException("Error image already set.");
    L10:
        throw new IllegalArgumentException("Error image resource invalid.");
    }

    public void fetch() {
        fetch(null);
    }

    public RequestCreator fit() {
        this.deferred = true;
        return this;
    }

    public Bitmap get() throws IOException {
        long r3 = System.nanoTime();
        Utils.checkNotMain();
        if (this.deferred == true) goto L11;
        if (this.data.hasImage() == true) goto L8;
        return null;
    L8:
        Request r4 = createRequest(r3);
        String r7 = Utils.createKey(r4, new StringBuilder());
        GetAction r5 = new GetAction(this.picasso, r4, this.memoryPolicy, this.networkPolicy, this.tag, r7);
        Picasso r6 = this.picasso;
        return BitmapHunter.forRequest(r6, r6.dispatcher, r6.cache, r6.stats, r5).hunt();
    L11:
        throw new IllegalStateException("Fit cannot be used with get.");
    }

    Object getTag() {
        return this.tag;
    }

    public void into(@NonNull Target r15) {
        long r3 = System.nanoTime();
        Utils.checkMain();
        if (r15 == null) goto L27;
        if (this.deferred == true) goto L25;
        Drawable r4 = null;
        if (this.data.hasImage() == true) goto L13;
        this.picasso.cancelRequest(r15);
        if (this.setPlaceholder == false) goto L11;
        r4 = getPlaceholderDrawable();
    L11:
        r15.onPrepareLoad(r4);
        return;
    L13:
        Request r7 = createRequest(r3);
        String r11 = Utils.createKey(r7);
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == false) goto L20;
        Bitmap r5 = this.picasso.quickMemoryCacheCheck(r11);
        if (r5 == null) goto L20;
        this.picasso.cancelRequest(r15);
        r15.onBitmapLoaded(r5, Picasso.LoadedFrom.MEMORY);
        return;
    L20:
        if (this.setPlaceholder == false) goto L22;
        r4 = getPlaceholderDrawable();
    L22:
        r15.onPrepareLoad(r4);
        TargetAction r6 = new TargetAction(this.picasso, r15, r7, this.memoryPolicy, this.networkPolicy, this.errorDrawable, r11, this.tag, this.errorResId);
        this.picasso.enqueueAndSubmit(r6);
        return;
    L25:
        throw new IllegalStateException("Fit cannot be used with a Target.");
    L27:
        throw new IllegalArgumentException("Target must not be null.");
    }

    public RequestCreator memoryPolicy(@NonNull MemoryPolicy r5, @NonNull MemoryPolicy... r6) {
        if (r5 == null) goto L19;
        int r3 = this.memoryPolicy;
        this.memoryPolicy = r5.index | r3;
        if (r6 == null) goto L17;
        if (r6.length <= 0) goto L15;
        int r7 = r6.length;
        int r4 = 0;
    L9:
        if (r4 >= r7) goto L15;
        MemoryPolicy r8 = r6[r4];
        if (r8 == null) goto L14;
        int r9 = this.memoryPolicy;
        this.memoryPolicy = r8.index | r9;
        r4 = r4 + 1;
        goto L9
    L14:
        throw new IllegalArgumentException("Memory policy cannot be null.");
    L15:
        return this;
    L17:
        throw new IllegalArgumentException("Memory policy cannot be null.");
    L19:
        throw new IllegalArgumentException("Memory policy cannot be null.");
    }

    public RequestCreator networkPolicy(@NonNull NetworkPolicy r5, @NonNull NetworkPolicy... r6) {
        if (r5 == null) goto L19;
        int r3 = this.networkPolicy;
        this.networkPolicy = r5.index | r3;
        if (r6 == null) goto L17;
        if (r6.length <= 0) goto L15;
        int r7 = r6.length;
        int r4 = 0;
    L9:
        if (r4 >= r7) goto L15;
        NetworkPolicy r8 = r6[r4];
        if (r8 == null) goto L14;
        int r9 = this.networkPolicy;
        this.networkPolicy = r8.index | r9;
        r4 = r4 + 1;
        goto L9
    L14:
        throw new IllegalArgumentException("Network policy cannot be null.");
    L15:
        return this;
    L17:
        throw new IllegalArgumentException("Network policy cannot be null.");
    L19:
        throw new IllegalArgumentException("Network policy cannot be null.");
    }

    public RequestCreator noFade() {
        this.noFade = true;
        return this;
    }

    public RequestCreator noPlaceholder() {
        if (this.placeholderResId != 0) goto L11;
        if (this.placeholderDrawable != null) goto L9;
        this.setPlaceholder = false;
        return this;
    L9:
        throw new IllegalStateException("Placeholder image already set.");
    L11:
        throw new IllegalStateException("Placeholder resource already set.");
    }

    public RequestCreator onlyScaleDown() {
        this.data.onlyScaleDown();
        return this;
    }

    public RequestCreator placeholder(@DrawableRes int r3) {
        if (this.setPlaceholder == false) goto L14;
        if (r3 == 0) goto L12;
        if (this.placeholderDrawable != null) goto L10;
        this.placeholderResId = r3;
        return this;
    L10:
        throw new IllegalStateException("Placeholder image already set.");
    L12:
        throw new IllegalArgumentException("Placeholder image resource invalid.");
    L14:
        throw new IllegalStateException("Already explicitly declared as no placeholder.");
    }

    public RequestCreator priority(@NonNull Picasso.Priority r3) {
        this.data.priority(r3);
        return this;
    }

    public RequestCreator purgeable() {
        this.data.purgeable();
        return this;
    }

    public RequestCreator resize(int r3, int r4) {
        this.data.resize(r3, r4);
        return this;
    }

    public RequestCreator resizeDimen(int r3, int r4) {
        Resources r5 = this.picasso.context.getResources();
        return resize(r5.getDimensionPixelSize(r3), r5.getDimensionPixelSize(r4));
    }

    public RequestCreator rotate(float r3) {
        this.data.rotate(r3);
        return this;
    }

    public RequestCreator stableKey(@NonNull String r3) {
        this.data.stableKey(r3);
        return this;
    }

    public RequestCreator tag(@NonNull Object r3) {
        if (r3 == null) goto L10;
        if (this.tag != null) goto L8;
        this.tag = r3;
        return this;
    L8:
        throw new IllegalStateException("Tag already set.");
    L10:
        throw new IllegalArgumentException("Tag invalid.");
    }

    public RequestCreator transform(@NonNull Transformation r3) {
        this.data.transform(r3);
        return this;
    }

    RequestCreator unfit() {
        this.deferred = false;
        return this;
    }

    public RequestCreator centerCrop(int r3) {
        this.data.centerCrop(r3);
        return this;
    }

    public void fetch(@Nullable Callback r13) {
        long r3 = System.nanoTime();
        if (this.deferred == true) goto L22;
        if (this.data.hasImage() == true) goto L7;
        return;
    L7:
        if (this.data.hasPriority() == true) goto L9;
        this.data.priority(Picasso.Priority.LOW);
    L9:
        Request r6 = createRequest(r3);
        String r10 = Utils.createKey(r6, new StringBuilder());
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == true) goto L12;
    L19:
        this.picasso.submit(new FetchAction(this.picasso, r6, this.memoryPolicy, this.networkPolicy, this.tag, r10, r13));
        return;
    L12:
        if (this.picasso.quickMemoryCacheCheck(r10) == null) goto L19;
        if (this.picasso.loggingEnabled == false) goto L16;
        Utils.log("Main", "completed", r6.plainId(), "from " + Picasso.LoadedFrom.MEMORY);
    L16:
        if (r13 == null) goto L24;
        r13.onSuccess();
        return;
    L24:
        return;
    L22:
        throw new IllegalStateException("Fit cannot be used with fetch.");
    }

    public RequestCreator rotate(float r3, float r4, float r5) {
        this.data.rotate(r3, r4, r5);
        return this;
    }

    public RequestCreator transform(@NonNull List<? extends Transformation> r3) {
        this.data.transform(r3);
        return this;
    }

    public RequestCreator error(@NonNull Drawable r3) {
        if (r3 == null) goto L10;
        if (this.errorResId != 0) goto L8;
        this.errorDrawable = r3;
        return this;
    L8:
        throw new IllegalStateException("Error image already set.");
    L10:
        throw new IllegalArgumentException("Error image may not be null.");
    }

    @VisibleForTesting
    RequestCreator() {
        this.setPlaceholder = true;
        this.picasso = null;
        this.data = new Request.Builder(null, 0, null);
    }

    public RequestCreator placeholder(@NonNull Drawable r3) {
        if (this.setPlaceholder == false) goto L11;
        if (this.placeholderResId != 0) goto L9;
        this.placeholderDrawable = r3;
        return this;
    L9:
        throw new IllegalStateException("Placeholder image already set.");
    L11:
        throw new IllegalStateException("Already explicitly declared as no placeholder.");
    }

    public void into(@NonNull RemoteViews r7, @IdRes int r8, int r9, @NonNull Notification r10) {
        into(r7, r8, r9, r10, null);
    }

    public void into(@NonNull RemoteViews r8, @IdRes int r9, int r10, @NonNull Notification r11, @Nullable String r12) {
        into(r8, r9, r10, r11, r12, null);
    }

    public void into(@NonNull RemoteViews r19, @IdRes int r20, int r21, @NonNull Notification r22, @Nullable String r23, Callback r24) {
        long r3 = System.nanoTime();
        if (r19 == null) goto L22;
        if (r22 == null) goto L20;
        if (this.deferred == true) goto L18;
        if (this.placeholderDrawable != null) goto L16;
        if (this.placeholderResId != 0) goto L16;
        if (this.errorDrawable != null) goto L16;
        Request r6 = createRequest(r3);
        String r14 = Utils.createKey(r6, new StringBuilder());
        performRemoteViewInto(new RemoteViewsAction.NotificationAction(this.picasso, r6, r19, r20, r21, r22, r23, this.memoryPolicy, this.networkPolicy, r14, this.tag, this.errorResId, r24));
        return;
    L16:
        throw new IllegalArgumentException("Cannot use placeholder or error drawables with remote views.");
    L18:
        throw new IllegalStateException("Fit cannot be used with RemoteViews.");
    L20:
        throw new IllegalArgumentException("Notification must not be null.");
    L22:
        throw new IllegalArgumentException("RemoteViews must not be null.");
    }

    public void into(@NonNull RemoteViews r3, @IdRes int r4, @NonNull int[] r5) {
        into(r3, r4, r5, null);
    }

    public void into(@NonNull RemoteViews r17, @IdRes int r18, @NonNull int[] r19, Callback r20) {
        long r3 = System.nanoTime();
        if (r17 == null) goto L22;
        if (r19 == null) goto L20;
        if (this.deferred == true) goto L18;
        if (this.placeholderDrawable != null) goto L16;
        if (this.placeholderResId != 0) goto L16;
        if (this.errorDrawable != null) goto L16;
        Request r6 = createRequest(r3);
        String r12 = Utils.createKey(r6, new StringBuilder());
        performRemoteViewInto(new RemoteViewsAction.AppWidgetAction(this.picasso, r6, r17, r18, r19, this.memoryPolicy, this.networkPolicy, r12, this.tag, this.errorResId, r20));
        return;
    L16:
        throw new IllegalArgumentException("Cannot use placeholder or error drawables with remote views.");
    L18:
        throw new IllegalStateException("Fit cannot be used with remote views.");
    L20:
        throw new IllegalArgumentException("appWidgetIds must not be null.");
    L22:
        throw new IllegalArgumentException("remoteViews must not be null.");
    }

    public void into(ImageView r3) {
        into(r3, null);
    }

    public void into(ImageView r13, Callback r14) {
        long r3 = System.nanoTime();
        Utils.checkMain();
        if (r13 == null) goto L42;
        if (this.data.hasImage() == true) goto L11;
        this.picasso.cancelRequest(r13);
        if (this.setPlaceholder == false) goto L43;
        PicassoDrawable.setPlaceholder(r13, getPlaceholderDrawable());
        return;
    L43:
        return;
    L11:
        if (this.deferred == true) goto L13;
    L26:
        Request r6 = createRequest(r3);
        String r8 = Utils.createKey(r6);
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == false) goto L37;
        Bitmap r4 = this.picasso.quickMemoryCacheCheck(r8);
        if (r4 == null) goto L37;
        this.picasso.cancelRequest(r13);
        Picasso r5 = this.picasso;
        Context r7 = r5.context;
        Picasso.LoadedFrom r9 = Picasso.LoadedFrom.MEMORY;
        PicassoDrawable.setBitmap(r13, r7, r4, r9, this.noFade, r5.indicatorsEnabled);
        if (this.picasso.loggingEnabled == false) goto L33;
        Utils.log("Main", "completed", r6.plainId(), "from " + r9);
    L33:
        if (r14 == null) goto L44;
        r14.onSuccess();
        return;
    L44:
        return;
    L37:
        if (this.setPlaceholder == false) goto L39;
        PicassoDrawable.setPlaceholder(r13, getPlaceholderDrawable());
    L39:
        this.picasso.enqueueAndSubmit(new ImageViewAction(this.picasso, r13, r6, this.memoryPolicy, this.networkPolicy, this.errorResId, this.errorDrawable, r8, this.tag, r14, this.noFade));
        return;
    L13:
        if (this.data.hasSize() == true) goto L25;
        int r10 = r13.getWidth();
        int r11 = r13.getHeight();
        if (r10 == 0) goto L20;
        if (r11 == 0) goto L20;
        this.data.resize(r10, r11);
    L20:
        if (this.setPlaceholder == false) goto L22;
        PicassoDrawable.setPlaceholder(r13, getPlaceholderDrawable());
    L22:
        this.picasso.defer(r13, new DeferredRequestCreator(this, r13, r14));
        return;
    L25:
        throw new IllegalStateException("Fit cannot be used with resize.");
    L42:
        throw new IllegalArgumentException("Target must not be null.");
    }
}
