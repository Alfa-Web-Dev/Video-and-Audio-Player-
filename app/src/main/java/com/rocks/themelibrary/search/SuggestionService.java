package com.rocks.themelibrary.search;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
public interface SuggestionService {
    @GET("search")
    Call<String> getSuggestions(@Query("client") String r3, @Query("client") String r4, @Query("ds") String r5, @Query(CampaignEx.JSON_KEY_AD_Q) String r6);
}
