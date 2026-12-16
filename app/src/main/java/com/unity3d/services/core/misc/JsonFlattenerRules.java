package com.unity3d.services.core.misc;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class JsonFlattenerRules {
    List<String> _reduceKeys;
    List<String> _skipKeys;
    List<String> _topLevelToInclude;

    public JsonFlattenerRules(List<String> r3, List<String> r4, List<String> r5) {
        this._topLevelToInclude = r3;
        this._reduceKeys = r4;
        this._skipKeys = r5;
    }

    public List<String> getReduceKeys() {
        return this._reduceKeys;
    }

    public List<String> getSkipKeys() {
        return this._skipKeys;
    }

    public List<String> getTopLevelToInclude() {
        return this._topLevelToInclude;
    }
}
