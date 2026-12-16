package com.rocks.themelibrary;

import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"Lcom/rocks/themelibrary/CoroutineThread;", "", "<init>", "()V", "doInBackground", "", "onPostExecute", "execute", "executeForActivityLifeCycle", "activity", "Landroidx/fragment/app/FragmentActivity;", "executeForViewmodelScope", "viewModel", "Landroidx/lifecycle/ViewModel;", "themelibrary_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class CoroutineThread {

    /* JADX INFO: renamed from: com.rocks.themelibrary.CoroutineThread$execute$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.rocks.themelibrary.CoroutineThread$execute$1", f = "CoroutineThread.kt", l = {23}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f74344t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ CoroutineThread f74345u;

        /* JADX INFO: renamed from: com.rocks.themelibrary.CoroutineThread$execute$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.rocks.themelibrary.CoroutineThread$execute$1$1", f = "CoroutineThread.kt", l = {}, m = "invokeSuspend")
        static final class C04141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f74346t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ CoroutineThread f74347u;

            C04141(CoroutineThread r3, Continuation r4) {
                this.f74347u = r3;
                super(2, r4);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object r3, Continuation r4) {
                return new C04141(this.f74347u, r4);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
                return invoke((CoroutineScope) r3, (Continuation) r4);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object r3) {
                IntrinsicsKt.g();
                if (this.f74346t != 0) goto L7;
                ResultKt.b(r3);
                this.f74347u.onPostExecute();
                return Unit.f86163a;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope r3, Continuation r4) {
                return ((C04141) create(r3, r4)).invokeSuspend(Unit.f86163a);
            }
        }

        AnonymousClass1(CoroutineThread r3, Continuation r4) {
            this.f74345u = r3;
            super(2, r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object r3, Continuation r4) {
            return new AnonymousClass1(this.f74345u, r4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
            return invoke((CoroutineScope) r3, (Continuation) r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object r6) {
            Object r3 = IntrinsicsKt.g();
            int r4 = this.f74344t;
            if (r4 == 0) goto L11;
            if (r4 != 1) goto L10;
            ResultKt.b(r6);     // Catch: Throwable -> L7
        L18:
        L17:
            return Unit.f86163a;
        L10:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L11:
            ResultKt.b(r6);
            this.f74345u.doInBackground();
            MainCoroutineDispatcher r7 = Dispatchers.c();     // Catch: Throwable -> L7
            C04141 r5 = new C04141(this.f74345u, null);     // Catch: Throwable -> L7
            this.f74344t = 1;     // Catch: Throwable -> L7
            if (BuildersKt.g(r7, r5, this) != r3) goto L18;
            return r3;
        L7:
            th = move-exception;
            Log.d("FullScreenPhotos", "execute: " + th);
            goto L17
        }

        public final Object invoke(CoroutineScope r3, Continuation r4) {
            return ((AnonymousClass1) create(r3, r4)).invokeSuspend(Unit.f86163a);
        }
    }

    /* JADX INFO: renamed from: com.rocks.themelibrary.CoroutineThread$executeForActivityLifeCycle$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.rocks.themelibrary.CoroutineThread$executeForActivityLifeCycle$1", f = "CoroutineThread.kt", l = {43}, m = "invokeSuspend")
    static final class C34601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f74348t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ CoroutineThread f74349u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ FragmentActivity f74350v;

        /* JADX INFO: renamed from: com.rocks.themelibrary.CoroutineThread$executeForActivityLifeCycle$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.rocks.themelibrary.CoroutineThread$executeForActivityLifeCycle$1$1", f = "CoroutineThread.kt", l = {}, m = "invokeSuspend")
        static final class C04151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f74351t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ FragmentActivity f74352u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ CoroutineThread f74353v;

            C04151(FragmentActivity r3, CoroutineThread r4, Continuation r5) {
                this.f74352u = r3;
                this.f74353v = r4;
                super(2, r5);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object r3, Continuation r4) {
                return new C04151(this.f74352u, this.f74353v, r4);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
                return invoke((CoroutineScope) r3, (Continuation) r4);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object r3) {
                IntrinsicsKt.g();
                if (this.f74351t != 0) goto L10;
                ResultKt.b(r3);
                if (ThemeUtils.W(this.f74352u) == false) goto L8;
                this.f74353v.onPostExecute();
            L8:
                return Unit.f86163a;
            L10:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope r3, Continuation r4) {
                return ((C04151) create(r3, r4)).invokeSuspend(Unit.f86163a);
            }
        }

        C34601(CoroutineThread r3, FragmentActivity r4, Continuation r5) {
            this.f74349u = r3;
            this.f74350v = r4;
            super(2, r5);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object r3, Continuation r4) {
            return new C34601(this.f74349u, this.f74350v, r4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
            return invoke((CoroutineScope) r3, (Continuation) r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object r7) {
            Object r3 = IntrinsicsKt.g();
            int r4 = this.f74348t;
            if (r4 == 0) goto L8;
            if (r4 != 1) goto L7;
            ResultKt.b(r7);
        L12:
            return Unit.f86163a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.b(r7);
            this.f74349u.doInBackground();
            MainCoroutineDispatcher r8 = Dispatchers.c();
            C04151 r5 = new C04151(this.f74350v, this.f74349u, null);
            this.f74348t = 1;
            if (BuildersKt.g(r8, r5, this) != r3) goto L12;
            return r3;
        }

        public final Object invoke(CoroutineScope r3, Continuation r4) {
            return ((C34601) create(r3, r4)).invokeSuspend(Unit.f86163a);
        }
    }

    /* JADX INFO: renamed from: com.rocks.themelibrary.CoroutineThread$executeForViewmodelScope$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.rocks.themelibrary.CoroutineThread$executeForViewmodelScope$1", f = "CoroutineThread.kt", l = {59}, m = "invokeSuspend")
    static final class C34611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f74354t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ CoroutineThread f74355u;

        /* JADX INFO: renamed from: com.rocks.themelibrary.CoroutineThread$executeForViewmodelScope$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.rocks.themelibrary.CoroutineThread$executeForViewmodelScope$1$1", f = "CoroutineThread.kt", l = {}, m = "invokeSuspend")
        static final class C04161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f74356t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ CoroutineThread f74357u;

            C04161(CoroutineThread r3, Continuation r4) {
                this.f74357u = r3;
                super(2, r4);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object r3, Continuation r4) {
                return new C04161(this.f74357u, r4);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
                return invoke((CoroutineScope) r3, (Continuation) r4);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object r3) {
                IntrinsicsKt.g();
                if (this.f74356t != 0) goto L7;
                ResultKt.b(r3);
                this.f74357u.onPostExecute();
                return Unit.f86163a;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope r3, Continuation r4) {
                return ((C04161) create(r3, r4)).invokeSuspend(Unit.f86163a);
            }
        }

        C34611(CoroutineThread r3, Continuation r4) {
            this.f74355u = r3;
            super(2, r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object r3, Continuation r4) {
            return new C34611(this.f74355u, r4);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object r3, Object r4) {
            return invoke((CoroutineScope) r3, (Continuation) r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object r6) {
            Object r3 = IntrinsicsKt.g();
            int r4 = this.f74354t;
            if (r4 == 0) goto L8;
            if (r4 != 1) goto L7;
            ResultKt.b(r6);
        L12:
            return Unit.f86163a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.b(r6);
            this.f74355u.doInBackground();
            MainCoroutineDispatcher r7 = Dispatchers.c();
            C04161 r5 = new C04161(this.f74355u, null);
            this.f74354t = 1;
            if (BuildersKt.g(r7, r5, this) != r3) goto L12;
            return r3;
        }

        public final Object invoke(CoroutineScope r3, Continuation r4) {
            return ((C34611) create(r3, r4)).invokeSuspend(Unit.f86163a);
        }
    }

    public CoroutineThread() {
    }

    public abstract void doInBackground();

    public final void execute() {
        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.b()), null, null, new AnonymousClass1(this, null), 3, null);     // Catch: Throwable -> L4
        return;
    }

    public final void executeForActivityLifeCycle(@Nullable FragmentActivity r8) {
        if (ThemeUtils.W(r8) == false) goto L12;
        if (r8 == null) goto L13;
        LifecycleCoroutineScope r3 = LifecycleOwnerKt.getLifecycleScope(r8);     // Catch: Throwable -> L9
        if (r3 == null) goto L14;
        BuildersKt.d(r3, Dispatchers.b(), null, new C34601(this, r8, null), 2, null);     // Catch: Throwable -> L9
        return;
    L14:
        return;
    L13:
        return;
    L12:
        return;
    }

    public final void executeForViewmodelScope(@Nullable ViewModel r7) {
        if (r7 == null) goto L10;
        CoroutineScope r3 = ViewModelKt.getViewModelScope(r7);     // Catch: Throwable -> L7
        if (r3 == null) goto L11;
        BuildersKt.d(r3, Dispatchers.b(), null, new C34611(this, null), 2, null);     // Catch: Throwable -> L7
        return;
    L11:
        return;
    L12:
        return;
    }

    public abstract void onPostExecute();
}
