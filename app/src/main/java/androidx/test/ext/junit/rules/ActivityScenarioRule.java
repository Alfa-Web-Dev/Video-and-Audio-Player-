package androidx.test.ext.junit.rules;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.test.core.app.ActivityScenario;
import androidx.test.internal.util.Checks;
import org.junit.rules.ExternalResource;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityScenarioRule<A extends Activity> extends ExternalResource {

    @Nullable
    private ActivityScenario<A> scenario;
    private final Supplier<ActivityScenario<A>> scenarioSupplier;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    interface Supplier<T> {
        T get();
    }

    public ActivityScenarioRule(final Class<A> r3) {
        this.scenarioSupplier = new c(r3);
    }

    public static /* synthetic */ ActivityScenario b(Intent r3) {
        return ActivityScenario.launch((Intent) Checks.checkNotNull(r3));
    }

    public static /* synthetic */ ActivityScenario c(Intent r3, Bundle r4) {
        return ActivityScenario.launch((Intent) Checks.checkNotNull(r3), r4);
    }

    public static /* synthetic */ ActivityScenario d(Class r3, Bundle r4) {
        return ActivityScenario.launch((Class) Checks.checkNotNull(r3), r4);
    }

    public static /* synthetic */ ActivityScenario e(Class r3) {
        return ActivityScenario.launch((Class) Checks.checkNotNull(r3));
    }

    @Override // org.junit.rules.ExternalResource
    protected void after() {
        this.scenario.close();
    }

    @Override // org.junit.rules.ExternalResource
    protected void before() throws Throwable {
        this.scenario = this.scenarioSupplier.get();
    }

    public ActivityScenario<A> getScenario() {
        return (ActivityScenario) Checks.checkNotNull(this.scenario);
    }

    public ActivityScenarioRule(final Class<A> r3, @Nullable final Bundle r4) {
        this.scenarioSupplier = new a(r3, r4);
    }

    public ActivityScenarioRule(final Intent r3) {
        this.scenarioSupplier = new d(r3);
    }

    public ActivityScenarioRule(final Intent r3, @Nullable final Bundle r4) {
        this.scenarioSupplier = new b(r3, r4);
    }
}
