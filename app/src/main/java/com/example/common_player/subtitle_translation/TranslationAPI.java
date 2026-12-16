package com.example.common_player.subtitle_translation;

import kotlin.Metadata;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/example/common_player/subtitle_translation/TranslationAPI;", "", "translate", "Lretrofit2/Call;", "", "apiKey", "body", "Lokhttp3/RequestBody;", "common_player_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TranslationAPI {
    @Headers({"Content-Type: application/json"})
    @POST("language/translate/v2")
    @NotNull
    Call<String> translate(@NotNull @Query("key") String r3, @Body @NotNull RequestBody r4);
}
