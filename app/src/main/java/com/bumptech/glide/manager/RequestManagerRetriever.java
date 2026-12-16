package com.bumptech.glide.manager;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RequestManagerRetriever implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final RequestManagerFactory f25341f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile RequestManager f25342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RequestManagerFactory f25343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayMap f25344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FrameWaiter f25345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LifecycleRequestManagerRetriever f25346e;

    public interface RequestManagerFactory {
        RequestManager a(Glide r3, Lifecycle r4, RequestManagerTreeNode r5, Context r6);
    }

    static {
        f25341f = new AnonymousClass1();
    }

    public RequestManagerRetriever(RequestManagerFactory r3) {
        this.f25344c = new ArrayMap();
        if (r3 != null) goto L6;
        r3 = f25341f;
    L6:
        this.f25343b = r3;
        this.f25346e = new LifecycleRequestManagerRetriever(r3);
        this.f25345d = b();
    }

    private static void a(Activity r3) {
        if (r3.isDestroyed() == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    private static FrameWaiter b() {
        if (HardwareConfigState.f25181f == false) goto L10;
        if (HardwareConfigState.f25180e == false) goto L10;
        return new FirstFrameWaiter();
    L10:
        return new DoNothingFirstFrameWaiter();
    }

    private static Activity c(Context r3) {
        if ((r3 instanceof Activity) == false) goto L7;
        return (Activity) r3;
    L7:
        if ((r3 instanceof ContextWrapper) == true) goto L9;
        return null;
    L9:
        return c(((ContextWrapper) r3).getBaseContext());
    }

    private static void d(Collection r3, Map r4) {
        if (r3 == null) goto L13;
        Iterator r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L21;
        Fragment r6 = (Fragment) r5.next();
        if (r6 == null) goto L6;
        if (r6.getView() == null) goto L6;
        r4.put(r6.getView(), r6);
        d(r6.getChildFragmentManager().getFragments(), r4);
        goto L6
    L21:
        return;
    }

    private Fragment e(View r3, FragmentActivity r4) {
        this.f25344c.clear();
        d(r4.getSupportFragmentManager().getFragments(), this.f25344c);
        View r5 = r4.findViewById(R.id.content);
        Fragment r6 = null;
    L4:
        if (r3.equals(r5) == true) goto L11;
        r6 = (Fragment) this.f25344c.get(r3);
        if (r6 != null) goto L11;
        if ((r3.getParent() instanceof View) == false) goto L11;
        r3 = (View) r3.getParent();
    L11:
        this.f25344c.clear();
        return r6;
    }

    private RequestManager j(Context r5) {
        if (this.f25342a != null) goto L15;
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L6:
        if (this.f25342a != null) goto L10;
        Glide r3 = Glide.c(r5.getApplicationContext());     // Catch: Throwable -> L8
        this.f25342a = this.f25343b.a(r3, new ApplicationLifecycle(), new EmptyRequestManagerTreeNode(), r5.getApplicationContext());     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
    L15:
        return this.f25342a;
    }

    private static boolean k(Context r3) {
        Activity r4 = c(r3);
        if (r4 != null) goto L5;
        return true;
    L5:
        if (r4.isFinishing() == false) goto L11;
        return false;
    L11:
        return true;
    }

    public RequestManager f(Context r3) {
        if (r3 == null) goto L20;
        if (Util.t() == false) goto L18;
        if ((r3 instanceof Application) == true) goto L18;
        if ((r3 instanceof FragmentActivity) == false) goto L12;
        return i((FragmentActivity) r3);
    L12:
        if ((r3 instanceof ContextWrapper) == false) goto L18;
        ContextWrapper r4 = (ContextWrapper) r3;
        if (r4.getBaseContext().getApplicationContext() == null) goto L18;
        return f(r4.getBaseContext());
    L18:
        return j(r3);
    L20:
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public RequestManager g(View r3) {
        if (Util.s() == true) goto L5;
        Preconditions.d(r3);
        Preconditions.e(r3.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity r4 = c(r3.getContext());
        if (r4 != null) goto L11;
        return f(r3.getContext().getApplicationContext());
    L11:
        if ((r4 instanceof FragmentActivity) == false) goto L19;
        FragmentActivity r5 = (FragmentActivity) r4;
        Fragment r6 = e(r3, r5);
        if (r6 == null) goto L17;
        return h(r6);
    L17:
        return i(r5);
    L19:
        return f(r3.getContext().getApplicationContext());
    L5:
        return f(r3.getContext().getApplicationContext());
    }

    public RequestManager h(Fragment r9) {
        Preconditions.e(r9.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (Util.s() == false) goto L7;
        return f(r9.getContext().getApplicationContext());
    L7:
        if (r9.getActivity() == null) goto L9;
        this.f25345d.a(r9.getActivity());
    L9:
        FragmentManager r6 = r9.getChildFragmentManager();
        Context r3 = r9.getContext();
        Glide r4 = Glide.c(r3.getApplicationContext());
        return this.f25346e.b(r3, r4, r9.getLifecycle(), r6, r9.isVisible());
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r3) {
        return false;
    }

    public RequestManager i(FragmentActivity r8) {
        if (Util.s() == true) goto L5;
        a(r8);
        this.f25345d.a(r8);
        boolean r6 = k(r8);
        Glide r3 = Glide.c(r8.getApplicationContext());
        return this.f25346e.b(r8, r3, r8.getLifecycle(), r8.getSupportFragmentManager(), r6);
    L5:
        return f(r8.getApplicationContext());
    }
}
