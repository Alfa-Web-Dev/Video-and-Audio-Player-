package org.reactivestreams;

import java.util.concurrent.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class FlowAdapters {

    static final class FlowPublisherFromReactive<T> implements Flow.Publisher<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Publisher f99658a;

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber r3) {
            Publisher r4 = this.f99658a;
            if (r3 != null) goto L5;
            ReactiveToFlowSubscriber r5 = null;
        L6:
            r4.a(r5);
            return;
        L5:
            r5 = new ReactiveToFlowSubscriber(r3);
            goto L6
        }
    }

    static final class FlowToReactiveProcessor<T, U> implements Flow.Processor<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Processor f99659a;

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.f99659a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable r3) {
            this.f99659a.onError(r3);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(Object r3) {
            this.f99659a.onNext(r3);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription r3) {
            Processor r4 = this.f99659a;
            if (r3 != null) goto L5;
            ReactiveToFlowSubscription r5 = null;
        L6:
            r4.b(r5);
            return;
        L5:
            r5 = new ReactiveToFlowSubscription(r3);
            goto L6
        }

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber r3) {
            Processor r4 = this.f99659a;
            if (r3 != null) goto L5;
            ReactiveToFlowSubscriber r5 = null;
        L6:
            r4.a(r5);
            return;
        L5:
            r5 = new ReactiveToFlowSubscriber(r3);
            goto L6
        }
    }

    static final class FlowToReactiveSubscriber<T> implements Flow.Subscriber<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Subscriber f99660a;

        public FlowToReactiveSubscriber(Subscriber r3) {
            this.f99660a = r3;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.f99660a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable r3) {
            this.f99660a.onError(r3);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(Object r3) {
            this.f99660a.onNext(r3);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription r3) {
            Subscriber r4 = this.f99660a;
            if (r3 != null) goto L5;
            ReactiveToFlowSubscription r5 = null;
        L6:
            r4.b(r5);
            return;
        L5:
            r5 = new ReactiveToFlowSubscription(r3);
            goto L6
        }
    }

    static final class FlowToReactiveSubscription implements Flow.Subscription {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Subscription f99661a;

        public FlowToReactiveSubscription(Subscription r3) {
            this.f99661a = r3;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void cancel() {
            this.f99661a.cancel();
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void request(long r3) {
            this.f99661a.request(r3);
        }
    }

    static final class ReactivePublisherFromFlow<T> implements Publisher<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Publisher f99662a;

        @Override // org.reactivestreams.Publisher
        public void a(Subscriber r3) {
            Flow.Publisher r4 = this.f99662a;
            if (r3 != null) goto L5;
            FlowToReactiveSubscriber r5 = null;
        L6:
            a.a(r4, r5);
            return;
        L5:
            r5 = new FlowToReactiveSubscriber(r3);
            goto L6
        }
    }

    static final class ReactiveToFlowProcessor<T, U> implements Processor<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Processor f99663a;

        @Override // org.reactivestreams.Publisher
        public void a(Subscriber r3) {
            Flow.Processor r4 = this.f99663a;
            if (r3 != null) goto L5;
            FlowToReactiveSubscriber r5 = null;
        L6:
            f.a(r4, r5);
            return;
        L5:
            r5 = new FlowToReactiveSubscriber(r3);
            goto L6
        }

        @Override // org.reactivestreams.Subscriber
        public void b(Subscription r3) {
            Flow.Processor r4 = this.f99663a;
            if (r3 != null) goto L5;
            FlowToReactiveSubscription r5 = null;
        L6:
            b.a(r4, r5);
            return;
        L5:
            r5 = new FlowToReactiveSubscription(r3);
            goto L6
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            e.a(this.f99663a);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable r3) {
            c.a(this.f99663a, r3);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object r3) {
            d.a(this.f99663a, r3);
        }
    }

    static final class ReactiveToFlowSubscriber<T> implements Subscriber<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Subscriber f99664a;

        public ReactiveToFlowSubscriber(Flow.Subscriber r3) {
            this.f99664a = r3;
        }

        @Override // org.reactivestreams.Subscriber
        public void b(Subscription r3) {
            Flow.Subscriber r4 = this.f99664a;
            if (r3 != null) goto L5;
            FlowToReactiveSubscription r5 = null;
        L6:
            g.a(r4, r5);
            return;
        L5:
            r5 = new FlowToReactiveSubscription(r3);
            goto L6
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            i.a(this.f99664a);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable r3) {
            j.a(this.f99664a, r3);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object r3) {
            h.a(this.f99664a, r3);
        }
    }

    static final class ReactiveToFlowSubscription implements Subscription {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Flow.Subscription f99665a;

        public ReactiveToFlowSubscription(Flow.Subscription r3) {
            this.f99665a = r3;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            k.a(this.f99665a);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long r3) {
            l.a(this.f99665a, r3);
        }
    }
}
