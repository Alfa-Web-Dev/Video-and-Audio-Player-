package org.junit.rules;

import java.util.Collections;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;

/* JADX INFO: loaded from: classes7.dex */
public class RuleChain implements TestRule {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final RuleChain f99413b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f99414a;

    static {
        f99413b = new RuleChain(Collections.EMPTY_LIST);
    }

    private RuleChain(List r3) {
        this.f99414a = r3;
    }

    @Override // org.junit.rules.TestRule
    public Statement apply(Statement r3, Description r4) {
        return new RunRules(r3, this.f99414a, r4);
    }
}
