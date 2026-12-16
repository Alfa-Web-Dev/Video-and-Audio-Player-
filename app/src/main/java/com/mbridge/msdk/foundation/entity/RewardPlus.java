package com.mbridge.msdk.foundation.entity;

import android.text.TextUtils;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class RewardPlus implements Serializable, NoProGuard {
    public static final String AMOUNT = "amount";
    public static final String AMOUNT_MAX = "amount_max";
    public static final String CALLBACK_RULE = "callback_rule";
    public static final String CURRENCY_ID = "currency_id";
    public static final String ICON = "icon";
    public static final String NAME = "name";
    public static final String VIRTUAL_CURRENCY = "virtual_currency";
    private int amount;
    private int amountMax;
    private int callbackRule;
    private int currencyId;
    private String icon;
    private String name;
    private String virtualCurrency;

    public RewardPlus() {
        this.amount = 1;
        this.amountMax = 0;
        this.callbackRule = 1;
        this.currencyId = 1;
        this.icon = "";
        this.name = "Virtual Item";
        this.virtualCurrency = "";
    }

    public static RewardPlus parse(JSONObject r4) {
        if (r4 == null) goto L10;
        RewardPlus r3 = new RewardPlus();
        r3.setAmountMax(r4.optInt(AMOUNT_MAX, 0));
        r3.setCallbackRule(r4.optInt(CALLBACK_RULE, 1));
        r3.setVirtualCurrency(r4.optString(VIRTUAL_CURRENCY, ""));
        r3.setIcon(r4.optString("icon", ""));
        r3.setCurrencyId(r4.optInt(CURRENCY_ID, 1));
        if (r4.has(AMOUNT) == false) goto L7;
        r3.setAmount(r4.optInt(AMOUNT, 1));
    L7:
        if (r4.has("name") == false) goto L9;
        r3.setName(r4.optString("name", "Virtual Item"));
    L9:
        return r3;
    L10:
        return null;
    }

    public static RewardPlus parseByString(String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return null;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        return parse(new JSONObject(r3));
    L12:
        return null;
    }

    public int getAmount() {
        return this.amount;
    }

    public int getAmountMax() {
        return this.amountMax;
    }

    public int getCallbackRule() {
        return this.callbackRule;
    }

    public int getCurrencyId() {
        return this.currencyId;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getName() {
        return this.name;
    }

    public String getVirtualCurrency() {
        return this.virtualCurrency;
    }

    public void setAmount(int r3) {
        this.amount = r3;
    }

    public void setAmountMax(int r3) {
        this.amountMax = r3;
    }

    public void setCallbackRule(int r3) {
        this.callbackRule = r3;
    }

    public void setCurrencyId(int r3) {
        this.currencyId = r3;
    }

    public void setIcon(String r3) {
        this.icon = r3;
    }

    public void setName(String r3) {
        this.name = r3;
    }

    public void setVirtualCurrency(String r3) {
        this.virtualCurrency = r3;
    }

    public JSONObject toJsonObject() {
        JSONObject r3 = new JSONObject();
        r3.put(AMOUNT_MAX, this.amountMax);     // Catch: JSONException -> L5
        r3.put(CALLBACK_RULE, this.callbackRule);     // Catch: JSONException -> L5
        r3.put(VIRTUAL_CURRENCY, this.virtualCurrency);     // Catch: JSONException -> L5
        r3.put(AMOUNT, this.amount);     // Catch: JSONException -> L5
        r3.put("icon", this.icon);     // Catch: JSONException -> L5
        r3.put(CURRENCY_ID, this.currencyId);     // Catch: JSONException -> L5
        r3.put("name", this.name);     // Catch: JSONException -> L5
        return r3;
    L5:
        e = move-exception;
        e.printStackTrace();
        return r3;
    }
}
