package com.dino.prueba;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.Closeable;
import java.net.URLEncoder;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: StoreClient.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u00015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004J\u001e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0004J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0004J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0004J \u0010\u001d\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J\u0018\u0010\u001e\u001a\n \u001f*\u0004\u0018\u00010\u00040\u00042\u0006\u0010 \u001a\u00020\u0004H\u0002J\u0012\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0018J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0018J\u000e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u0004J\u0018\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0004J\u0018\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u000e\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0004J\u001a\u0010,\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0018H\u0002J\u0016\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0004J\u000e\u00102\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\u0011J\u0018\u00103\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0004J\u0018\u00103\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u0018\u00104\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/dino/prueba/StoreClient;", "", "()V", "CHECKOUT", "", "OS", "TIENDA", "WHATSAPP", "getWHATSAPP", "()Ljava/lang/String;", "http", "Lokhttp3/OkHttpClient;", "jsonType", "Lokhttp3/MediaType;", "abrir", "", "context", "Landroid/content/Context;", "url", "cargarCatalogo", "", "Lcom/dino/prueba/StoreClient$Modulo;", "lang", "catalogo", "Lorg/json/JSONObject;", "pcId", "checkout", "modulo", "confirmar", "cupon", "enc", "kotlin.jvm.PlatformType", "value", "get", "paginaWompi", "data", "paraEste", "", "item", "pasarelaLista", "publicKey", "pedirPrueba", "plano", "html", "post", "body", "precio", "valor", "", "moneda", "registroPendiente", "reloj", "texto", "Modulo", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StoreClient {
    public static final String CHECKOUT = "https://ia.softwcloud.com/dino/api/checkout.php";
    public static final String OS = "android";
    public static final String TIENDA = "https://ia.softwcloud.com/dino/api/tienda.php";
    public static final StoreClient INSTANCE = new StoreClient();
    private static final MediaType jsonType = MediaType.Companion.get("application/json; charset=utf-8");
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(20, TimeUnit.SECONDS).readTimeout(25, TimeUnit.SECONDS).build();
    public static final int $stable = 8;

    private StoreClient() {
    }

    public final String getWHATSAPP() {
        return "https://wa.me/573246679945?text=" + enc("Hola, tengo un problema con el pago en Dino.");
    }

    public final boolean registroPendiente(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UserStore(context).registroPendiente();
    }

    public final JSONObject catalogo(String pcId) {
        String str;
        Intrinsics.checkNotNullParameter(pcId, "pcId");
        if (kotlin.text.StringsKt.isBlank(pcId)) {
            str = "https://ia.softwcloud.com/dino/api/tienda.php?";
        } else {
            str = "https://ia.softwcloud.com/dino/api/tienda.php?id=" + enc(pcId) + "&";
        }
        String url = str + "os=android";
        return get(url);
    }

    public final boolean paraEste(JSONObject item) {
        Intrinsics.checkNotNullParameter(item, "item");
        JSONArray lista = item.optJSONArray("dispositivos");
        if (lista == null || lista.length() == 0) {
            return true;
        }
        int length = lista.length();
        for (int index = 0; index < length; index++) {
            String strOptString = lista.optString(index);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, OS)) {
                return true;
            }
        }
        return false;
    }

    public final JSONObject reloj(String pcId, String modulo) {
        Intrinsics.checkNotNullParameter(pcId, "pcId");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        if (kotlin.text.StringsKt.isBlank(pcId) || kotlin.text.StringsKt.isBlank(modulo)) {
            return null;
        }
        return get("https://ia.softwcloud.com/dino/api/tienda.php?id=" + enc(pcId) + "&modulo=" + enc(modulo) + "&reloj=1");
    }

    public final JSONObject reloj(Context context, String modulo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        if (registroPendiente(context)) {
            return null;
        }
        return reloj(PhoneId.INSTANCE.id(context), modulo);
    }

    public final JSONObject pedirPrueba(String pcId, String modulo) throws JSONException {
        Intrinsics.checkNotNullParameter(pcId, "pcId");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        JSONObject jSONObjectPut = new JSONObject().put("id", pcId).put("modulo", modulo).put("os", OS);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return post(TIENDA, jSONObjectPut);
    }

    public final JSONObject pedirPrueba(Context context, String modulo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        if (registroPendiente(context)) {
            return null;
        }
        return pedirPrueba(PhoneId.INSTANCE.id(context), modulo);
    }

    public final JSONObject cupon(String pcId, String modulo, String cupon) throws JSONException {
        Intrinsics.checkNotNullParameter(pcId, "pcId");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        Intrinsics.checkNotNullParameter(cupon, "cupon");
        JSONObject jSONObjectPut = new JSONObject().put("id", pcId).put("modulo", modulo).put("cupon", cupon).put("os", OS);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return post(TIENDA, jSONObjectPut);
    }

    public final JSONObject checkout(String pcId, String modulo) throws JSONException {
        Intrinsics.checkNotNullParameter(pcId, "pcId");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        JSONObject jSONObjectPut = new JSONObject().put("id", pcId).put("modulo", modulo).put("os", OS);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return post(CHECKOUT, jSONObjectPut);
    }

    public final boolean pasarelaLista(String publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        String key = kotlin.text.StringsKt.trim(publicKey).toString();
        if (!new Regex("^pub_(?:test|prod)_[A-Za-z0-9]{8,80}$").matches(key)) {
            return false;
        }
        try {
            Request request = new Request.Builder().url("https://production.wompi.co/v1/merchants/" + key).header("Accept", "application/json").header("User-Agent", "Dino").build();
            Response response = (Closeable) http.newCall(request).execute();
            try {
                Response response2 = response;
                ResponseBody responseBodyBody = response2.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                String str = "";
                if (strString == null) {
                    strString = "";
                }
                String text = kotlin.text.StringsKt.trim(strString).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
                String strHeader$default = Response.header$default(response2, "Content-Type", (String) null, 2, (Object) null);
                if (strHeader$default != null) {
                    str = strHeader$default;
                }
                String tipo = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(tipo, "toLowerCase(...)");
                if (response2.code() >= 500) {
                    CloseableKt.closeFinally(response, (Throwable) null);
                    return false;
                }
                if (!kotlin.text.StringsKt.isBlank(text) && !kotlin.text.StringsKt.startsWith$default(text, "<", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(text, "captcha", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(text, "cf-challenge", false, 2, (Object) null)) {
                    boolean z = kotlin.text.StringsKt.contains$default(tipo, "json", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(text, "{", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(text, "[", false, 2, (Object) null);
                    CloseableKt.closeFinally(response, (Throwable) null);
                    return z;
                }
                CloseableKt.closeFinally(response, (Throwable) null);
                return false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return false;
        }
        return false;
    }

    public final String paginaWompi(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("public-key", data.optString("publicKey"));
        String strOptString = data.optString("currency");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "COP";
        }
        pairArr[1] = TuplesKt.to("currency", strOptString);
        pairArr[2] = TuplesKt.to("amount-in-cents", String.valueOf(data.optInt("amountInCents")));
        pairArr[3] = TuplesKt.to("reference", data.optString("reference"));
        String query = CollectionsKt.joinToString$default(CollectionsKt.listOf(pairArr), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.dino.prueba.StoreClient$paginaWompi$query$2
            public final CharSequence invoke(Pair<String, String> pair) {
                Intrinsics.checkNotNullParameter(pair, "it");
                String strEnc = StoreClient.INSTANCE.enc((String) pair.getFirst());
                StoreClient storeClient = StoreClient.INSTANCE;
                Object second = pair.getSecond();
                Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
                return strEnc + "=" + storeClient.enc((String) second);
            }
        }, 30, (Object) null);
        String strOptString2 = data.optString("signature");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        return "https://checkout.wompi.co/p/?" + query + "&signature:integrity=" + enc(strOptString2);
    }

    public final void abrir(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        if (kotlin.text.StringsKt.startsWith$default(url, "https://checkout.wompi.co/", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(url, "https://wa.me/", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(url, "https://t.me/", false, 2, (Object) null)) {
            DskGuard.INSTANCE.allowUserLeave();
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
        }
    }

    /* JADX INFO: compiled from: StoreClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\fHÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\u008b\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u00103\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\fHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u00067"}, d2 = {"Lcom/dino/prueba/StoreClient$Modulo;", "", "id", "", "nombre", "descripcion", "descripcionLarga", "icono", "precio", "", "moneda", "pruebaDias", "", "comprado", "", "pruebaGratis", "fechaPrueba", "proceso", "pago", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;IZZLjava/lang/String;ZLjava/lang/String;)V", "getComprado", "()Z", "getDescripcion", "()Ljava/lang/String;", "getDescripcionLarga", "getFechaPrueba", "getIcono", "getId", "getMoneda", "getNombre", "getPago", "getPrecio", "()D", "getProceso", "getPruebaDias", "()I", "getPruebaGratis", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Modulo {
        public static final int $stable = 0;
        private final boolean comprado;
        private final String descripcion;
        private final String descripcionLarga;
        private final String fechaPrueba;
        private final String icono;
        private final String id;
        private final String moneda;
        private final String nombre;
        private final String pago;
        private final double precio;
        private final boolean proceso;
        private final int pruebaDias;
        private final boolean pruebaGratis;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getPruebaGratis() {
            return this.pruebaGratis;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getFechaPrueba() {
            return this.fechaPrueba;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getProceso() {
            return this.proceso;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getPago() {
            return this.pago;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNombre() {
            return this.nombre;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescripcion() {
            return this.descripcion;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescripcionLarga() {
            return this.descripcionLarga;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIcono() {
            return this.icono;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final double getPrecio() {
            return this.precio;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getMoneda() {
            return this.moneda;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getPruebaDias() {
            return this.pruebaDias;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getComprado() {
            return this.comprado;
        }

        public final Modulo copy(String id, String nombre, String descripcion, String descripcionLarga, String icono, double precio, String moneda, int pruebaDias, boolean comprado, boolean pruebaGratis, String fechaPrueba, boolean proceso, String pago) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(descripcion, "descripcion");
            Intrinsics.checkNotNullParameter(descripcionLarga, "descripcionLarga");
            Intrinsics.checkNotNullParameter(icono, "icono");
            Intrinsics.checkNotNullParameter(moneda, "moneda");
            Intrinsics.checkNotNullParameter(fechaPrueba, "fechaPrueba");
            Intrinsics.checkNotNullParameter(pago, "pago");
            return new Modulo(id, nombre, descripcion, descripcionLarga, icono, precio, moneda, pruebaDias, comprado, pruebaGratis, fechaPrueba, proceso, pago);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Modulo)) {
                return false;
            }
            Modulo modulo = (Modulo) other;
            return Intrinsics.areEqual(this.id, modulo.id) && Intrinsics.areEqual(this.nombre, modulo.nombre) && Intrinsics.areEqual(this.descripcion, modulo.descripcion) && Intrinsics.areEqual(this.descripcionLarga, modulo.descripcionLarga) && Intrinsics.areEqual(this.icono, modulo.icono) && Double.compare(this.precio, modulo.precio) == 0 && Intrinsics.areEqual(this.moneda, modulo.moneda) && this.pruebaDias == modulo.pruebaDias && this.comprado == modulo.comprado && this.pruebaGratis == modulo.pruebaGratis && Intrinsics.areEqual(this.fechaPrueba, modulo.fechaPrueba) && this.proceso == modulo.proceso && Intrinsics.areEqual(this.pago, modulo.pago);
        }

        public int hashCode() {
            return (((((((((((((((((((((((this.id.hashCode() * 31) + this.nombre.hashCode()) * 31) + this.descripcion.hashCode()) * 31) + this.descripcionLarga.hashCode()) * 31) + this.icono.hashCode()) * 31) + Double.hashCode(this.precio)) * 31) + this.moneda.hashCode()) * 31) + Integer.hashCode(this.pruebaDias)) * 31) + Boolean.hashCode(this.comprado)) * 31) + Boolean.hashCode(this.pruebaGratis)) * 31) + this.fechaPrueba.hashCode()) * 31) + Boolean.hashCode(this.proceso)) * 31) + this.pago.hashCode();
        }

        public String toString() {
            return "Modulo(id=" + this.id + ", nombre=" + this.nombre + ", descripcion=" + this.descripcion + ", descripcionLarga=" + this.descripcionLarga + ", icono=" + this.icono + ", precio=" + this.precio + ", moneda=" + this.moneda + ", pruebaDias=" + this.pruebaDias + ", comprado=" + this.comprado + ", pruebaGratis=" + this.pruebaGratis + ", fechaPrueba=" + this.fechaPrueba + ", proceso=" + this.proceso + ", pago=" + this.pago + ")";
        }

        public Modulo(String id, String nombre, String descripcion, String descripcionLarga, String icono, double precio, String moneda, int pruebaDias, boolean comprado, boolean pruebaGratis, String fechaPrueba, boolean proceso, String pago) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(descripcion, "descripcion");
            Intrinsics.checkNotNullParameter(descripcionLarga, "descripcionLarga");
            Intrinsics.checkNotNullParameter(icono, "icono");
            Intrinsics.checkNotNullParameter(moneda, "moneda");
            Intrinsics.checkNotNullParameter(fechaPrueba, "fechaPrueba");
            Intrinsics.checkNotNullParameter(pago, "pago");
            this.id = id;
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.descripcionLarga = descripcionLarga;
            this.icono = icono;
            this.precio = precio;
            this.moneda = moneda;
            this.pruebaDias = pruebaDias;
            this.comprado = comprado;
            this.pruebaGratis = pruebaGratis;
            this.fechaPrueba = fechaPrueba;
            this.proceso = proceso;
            this.pago = pago;
        }

        public final String getId() {
            return this.id;
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getDescripcion() {
            return this.descripcion;
        }

        public final String getDescripcionLarga() {
            return this.descripcionLarga;
        }

        public final String getIcono() {
            return this.icono;
        }

        public final double getPrecio() {
            return this.precio;
        }

        public final String getMoneda() {
            return this.moneda;
        }

        public final int getPruebaDias() {
            return this.pruebaDias;
        }

        public final boolean getComprado() {
            return this.comprado;
        }

        public final boolean getPruebaGratis() {
            return this.pruebaGratis;
        }

        public final String getFechaPrueba() {
            return this.fechaPrueba;
        }

        public final boolean getProceso() {
            return this.proceso;
        }

        public final String getPago() {
            return this.pago;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:102:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:104:0x0202  */
    /* JADX WARN: Code duplicated, block: B:105:0x0209  */
    /* JADX WARN: Code duplicated, block: B:108:0x020d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0227  */
    /* JADX WARN: Code duplicated, block: B:115:0x0243  */
    /* JADX WARN: Code duplicated, block: B:118:0x026e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0289  */
    /* JADX WARN: Code duplicated, block: B:126:0x0290 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x0295  */
    /* JADX WARN: Code duplicated, block: B:44:0x0110  */
    /* JADX WARN: Code duplicated, block: B:47:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x011c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0132  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    /* JADX WARN: Code duplicated, block: B:58:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:62:0x015b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ea  */
    public final List<Modulo> cargarCatalogo(Context context, String lang) throws JSONException {
        JSONObject jSONObjectCatalogo;
        String str;
        JSONObject data;
        String str2;
        boolean z;
        String estado;
        boolean proceso;
        String fecha;
        boolean proceso2;
        boolean comprado;
        boolean prueba;
        String strTexto;
        Object objOpt;
        String strOptString;
        boolean z2;
        boolean z3;
        JSONObject reloj;
        String strOptString2;
        StoreClient storeClient = this;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (registroPendiente(context) || (jSONObjectCatalogo = storeClient.catalogo((pc = PhoneId.INSTANCE.id(context2)))) == null) {
            return null;
        }
        JSONObject data2 = jSONObjectCatalogo;
        if (!data2.optBoolean("ok")) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = data2.optJSONArray("modulos");
        if (jSONArrayOptJSONArray == null) {
            return CollectionsKt.emptyList();
        }
        JSONArray rows = jSONArrayOptJSONArray;
        Iterable $this$associateBy$iv = Shop.INSTANCE.leerValidas(context2);
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        Iterator it = $this$associateBy$iv.iterator();
        while (true) {
            str = "id";
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            JSONObject it2 = (JSONObject) element$iv$iv;
            destination$iv$iv.put(it2.optString("id"), element$iv$iv);
        }
        Map local = destination$iv$iv;
        List out = new ArrayList();
        int length = rows.length();
        int index = 0;
        while (index < length) {
            JSONObject item = rows.optJSONObject(index);
            if (item == null) {
                data = data2;
                str2 = str;
            } else {
                String strOptString3 = item.optString(str);
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String id = kotlin.text.StringsKt.trim(strOptString3).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
                if (kotlin.text.StringsKt.isBlank(id)) {
                    data = data2;
                    str2 = str;
                } else if (storeClient.paraEste(item)) {
                    JSONObject saved = (JSONObject) local.get(id);
                    String strOptString4 = saved != null ? saved.optString("estado") : null;
                    if (strOptString4 == null) {
                        strOptString4 = "";
                    }
                    String estado2 = strOptString4;
                    boolean comprado2 = false;
                    boolean prueba2 = false;
                    if (saved != null) {
                        data = data2;
                        if (saved.optBoolean("proceso")) {
                            z = true;
                        }
                        if (z) {
                            estado = estado2;
                        } else {
                            estado = estado2;
                            if (Intrinsics.areEqual(estado, "en proceso")) {
                                proceso = false;
                            }
                            fecha = item.optString("fechaPrueba");
                            if (Intrinsics.areEqual(estado, "comprado")) {
                                str2 = str;
                            } else if (!item.optBoolean("comprado") || Intrinsics.areEqual(estado, "legado")) {
                                str2 = str;
                                if (Intrinsics.areEqual(storeClient.confirmar(context2, id).optString("estado"), "comprado")) {
                                    comprado2 = true;
                                }
                            } else {
                                str2 = str;
                            }
                            if (comprado2 && Intrinsics.areEqual(estado, "en proceso")) {
                                JSONObject answer = storeClient.confirmar(context2, id);
                                boolean proceso3 = answer.optBoolean("proceso");
                                if (!Intrinsics.areEqual(answer.optString("estado"), "comprado")) {
                                    proceso2 = proceso3;
                                } else {
                                    comprado2 = true;
                                    proceso2 = false;
                                }
                            } else {
                                proceso2 = proceso;
                            }
                            if (comprado2 && (Intrinsics.areEqual(estado, "prueba") || Intrinsics.areEqual(estado, "comprado"))) {
                                if (Intrinsics.areEqual(estado, "comprado")) {
                                    comprado2 = true;
                                } else {
                                    prueba2 = true;
                                }
                                comprado = comprado2;
                                prueba = prueba2;
                            } else if (comprado2 && (!kotlin.text.StringsKt.isBlank(estado)) && !Intrinsics.areEqual(estado, "en proceso")) {
                                comprado = comprado2;
                                prueba = false;
                            } else if (comprado2 && item.optBoolean("comprado")) {
                                comprado = false;
                                prueba = false;
                            } else if (comprado2 && item.optBoolean("pruebaGratis")) {
                                try {
                                    Shop.INSTANCE.guardarPrueba(context2, id);
                                    comprado = comprado2;
                                    prueba = true;
                                } catch (Exception e) {
                                    comprado = comprado2;
                                    prueba = false;
                                }
                            } else {
                                comprado = comprado2;
                                prueba = false;
                            }
                            if (prueba) {
                                Intrinsics.checkNotNull(fecha);
                                if (kotlin.text.StringsKt.isBlank(fecha)) {
                                    reloj = storeClient.reloj(context2, id);
                                    if (reloj != null) {
                                        strOptString2 = reloj.optString("fin");
                                    } else {
                                        strOptString2 = null;
                                    }
                                    fecha = strOptString2 != null ? strOptString2 : "";
                                }
                            }
                            List list = out;
                            strTexto = storeClient.texto(item.opt("nombre"), lang);
                            if (kotlin.text.StringsKt.isBlank(strTexto)) {
                                strTexto = id;
                            }
                            String str3 = strTexto;
                            String strPlano = storeClient.plano(storeClient.texto(item.opt("descripcion"), lang));
                            objOpt = item.opt("descripcionLarga");
                            if (objOpt == null) {
                                objOpt = item.opt("descripcion");
                            }
                            String strTexto2 = storeClient.texto(objOpt, lang);
                            String strOptString5 = item.optString("icono");
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                            double dOptDouble = item.optDouble("precio", Double.NaN);
                            strOptString = item.optString("moneda");
                            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                                strOptString = "COP";
                            }
                            Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                            String str4 = strOptString;
                            int iOptInt = item.optInt("pruebaDias");
                            if (prueba || comprado) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            Intrinsics.checkNotNull(fecha);
                            if (proceso2 || comprado) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            String strOptString6 = item.optString("pago");
                            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                            list.add(new Modulo(id, str3, strPlano, strTexto2, strOptString5, dOptDouble, str4, iOptInt, comprado, z2, fecha, z3, strOptString6));
                        }
                        proceso = true;
                        fecha = item.optString("fechaPrueba");
                        if (Intrinsics.areEqual(estado, "comprado")) {
                            if (item.optBoolean("comprado")) {
                            }
                            str2 = str;
                            if (Intrinsics.areEqual(storeClient.confirmar(context2, id).optString("estado"), "comprado")) {
                                comprado2 = true;
                            }
                        } else {
                            str2 = str;
                        }
                        if (comprado2) {
                            proceso2 = proceso;
                        } else {
                            proceso2 = proceso;
                        }
                        if (comprado2) {
                            if (comprado2) {
                            }
                            if (comprado2) {
                                if (comprado2) {
                                    comprado = comprado2;
                                    prueba = false;
                                } else {
                                    comprado = comprado2;
                                    prueba = false;
                                }
                            } else if (comprado2) {
                                comprado = comprado2;
                                prueba = false;
                            } else {
                                comprado = comprado2;
                                prueba = false;
                            }
                        } else {
                            if (comprado2) {
                            }
                            if (comprado2) {
                                if (comprado2) {
                                    comprado = comprado2;
                                    prueba = false;
                                } else {
                                    comprado = comprado2;
                                    prueba = false;
                                }
                            } else if (comprado2) {
                                comprado = comprado2;
                                prueba = false;
                            } else {
                                comprado = comprado2;
                                prueba = false;
                            }
                        }
                        if (prueba) {
                            Intrinsics.checkNotNull(fecha);
                            if (kotlin.text.StringsKt.isBlank(fecha)) {
                                reloj = storeClient.reloj(context2, id);
                                if (reloj != null) {
                                    strOptString2 = reloj.optString("fin");
                                } else {
                                    strOptString2 = null;
                                }
                                fecha = strOptString2 != null ? strOptString2 : "";
                            }
                        }
                        List list2 = out;
                        strTexto = storeClient.texto(item.opt("nombre"), lang);
                        if (kotlin.text.StringsKt.isBlank(strTexto)) {
                            strTexto = id;
                        }
                        String str5 = strTexto;
                        String strPlano2 = storeClient.plano(storeClient.texto(item.opt("descripcion"), lang));
                        objOpt = item.opt("descripcionLarga");
                        if (objOpt == null) {
                            objOpt = item.opt("descripcion");
                        }
                        String strTexto3 = storeClient.texto(objOpt, lang);
                        String strOptString7 = item.optString("icono");
                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                        double dOptDouble2 = item.optDouble("precio", Double.NaN);
                        strOptString = item.optString("moneda");
                        if (kotlin.text.StringsKt.isBlank(strOptString)) {
                            strOptString = "COP";
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                        String str6 = strOptString;
                        int iOptInt2 = item.optInt("pruebaDias");
                        if (prueba) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        Intrinsics.checkNotNull(fecha);
                        if (proceso2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        String strOptString8 = item.optString("pago");
                        Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                        list2.add(new Modulo(id, str5, strPlano2, strTexto3, strOptString7, dOptDouble2, str6, iOptInt2, comprado, z2, fecha, z3, strOptString8));
                    } else {
                        data = data2;
                    }
                    z = false;
                    if (z) {
                        estado = estado2;
                        if (Intrinsics.areEqual(estado, "en proceso")) {
                            proceso = false;
                        }
                        fecha = item.optString("fechaPrueba");
                        if (Intrinsics.areEqual(estado, "comprado")) {
                            if (item.optBoolean("comprado")) {
                            }
                            str2 = str;
                            if (Intrinsics.areEqual(storeClient.confirmar(context2, id).optString("estado"), "comprado")) {
                                comprado2 = true;
                            }
                        } else {
                            str2 = str;
                        }
                        if (comprado2) {
                            proceso2 = proceso;
                        } else {
                            proceso2 = proceso;
                        }
                        if (comprado2) {
                            if (comprado2) {
                            }
                            if (comprado2) {
                                if (comprado2) {
                                    comprado = comprado2;
                                    prueba = false;
                                } else {
                                    comprado = comprado2;
                                    prueba = false;
                                }
                            } else if (comprado2) {
                                comprado = comprado2;
                                prueba = false;
                            } else {
                                comprado = comprado2;
                                prueba = false;
                            }
                        } else {
                            if (comprado2) {
                            }
                            if (comprado2) {
                                if (comprado2) {
                                    comprado = comprado2;
                                    prueba = false;
                                } else {
                                    comprado = comprado2;
                                    prueba = false;
                                }
                            } else if (comprado2) {
                                comprado = comprado2;
                                prueba = false;
                            } else {
                                comprado = comprado2;
                                prueba = false;
                            }
                        }
                        if (prueba) {
                            Intrinsics.checkNotNull(fecha);
                            if (kotlin.text.StringsKt.isBlank(fecha)) {
                                reloj = storeClient.reloj(context2, id);
                                if (reloj != null) {
                                    strOptString2 = reloj.optString("fin");
                                } else {
                                    strOptString2 = null;
                                }
                                fecha = strOptString2 != null ? strOptString2 : "";
                            }
                        }
                        List list3 = out;
                        strTexto = storeClient.texto(item.opt("nombre"), lang);
                        if (kotlin.text.StringsKt.isBlank(strTexto)) {
                            strTexto = id;
                        }
                        String str7 = strTexto;
                        String strPlano3 = storeClient.plano(storeClient.texto(item.opt("descripcion"), lang));
                        objOpt = item.opt("descripcionLarga");
                        if (objOpt == null) {
                            objOpt = item.opt("descripcion");
                        }
                        String strTexto4 = storeClient.texto(objOpt, lang);
                        String strOptString9 = item.optString("icono");
                        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                        double dOptDouble3 = item.optDouble("precio", Double.NaN);
                        strOptString = item.optString("moneda");
                        if (kotlin.text.StringsKt.isBlank(strOptString)) {
                            strOptString = "COP";
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                        String str8 = strOptString;
                        int iOptInt3 = item.optInt("pruebaDias");
                        if (prueba) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        Intrinsics.checkNotNull(fecha);
                        if (proceso2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        String strOptString10 = item.optString("pago");
                        Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
                        list3.add(new Modulo(id, str7, strPlano3, strTexto4, strOptString9, dOptDouble3, str8, iOptInt3, comprado, z2, fecha, z3, strOptString10));
                    } else {
                        estado = estado2;
                    }
                    proceso = true;
                    fecha = item.optString("fechaPrueba");
                    if (Intrinsics.areEqual(estado, "comprado")) {
                        if (item.optBoolean("comprado")) {
                        }
                        str2 = str;
                        if (Intrinsics.areEqual(storeClient.confirmar(context2, id).optString("estado"), "comprado")) {
                            comprado2 = true;
                        }
                    } else {
                        str2 = str;
                    }
                    if (comprado2) {
                        proceso2 = proceso;
                    } else {
                        proceso2 = proceso;
                    }
                    if (comprado2) {
                        if (comprado2) {
                        }
                        if (comprado2) {
                            if (comprado2) {
                                comprado = comprado2;
                                prueba = false;
                            } else {
                                comprado = comprado2;
                                prueba = false;
                            }
                        } else if (comprado2) {
                            comprado = comprado2;
                            prueba = false;
                        } else {
                            comprado = comprado2;
                            prueba = false;
                        }
                    } else {
                        if (comprado2) {
                        }
                        if (comprado2) {
                            if (comprado2) {
                                comprado = comprado2;
                                prueba = false;
                            } else {
                                comprado = comprado2;
                                prueba = false;
                            }
                        } else if (comprado2) {
                            comprado = comprado2;
                            prueba = false;
                        } else {
                            comprado = comprado2;
                            prueba = false;
                        }
                    }
                    if (prueba) {
                        Intrinsics.checkNotNull(fecha);
                        if (kotlin.text.StringsKt.isBlank(fecha)) {
                            reloj = storeClient.reloj(context2, id);
                            if (reloj != null) {
                                strOptString2 = reloj.optString("fin");
                            } else {
                                strOptString2 = null;
                            }
                            fecha = strOptString2 != null ? strOptString2 : "";
                        }
                    }
                    List list4 = out;
                    strTexto = storeClient.texto(item.opt("nombre"), lang);
                    if (kotlin.text.StringsKt.isBlank(strTexto)) {
                        strTexto = id;
                    }
                    String str9 = strTexto;
                    String strPlano4 = storeClient.plano(storeClient.texto(item.opt("descripcion"), lang));
                    objOpt = item.opt("descripcionLarga");
                    if (objOpt == null) {
                        objOpt = item.opt("descripcion");
                    }
                    String strTexto5 = storeClient.texto(objOpt, lang);
                    String strOptString11 = item.optString("icono");
                    Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(...)");
                    double dOptDouble4 = item.optDouble("precio", Double.NaN);
                    strOptString = item.optString("moneda");
                    if (kotlin.text.StringsKt.isBlank(strOptString)) {
                        strOptString = "COP";
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                    String str10 = strOptString;
                    int iOptInt4 = item.optInt("pruebaDias");
                    if (prueba) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    Intrinsics.checkNotNull(fecha);
                    if (proceso2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    String strOptString12 = item.optString("pago");
                    Intrinsics.checkNotNullExpressionValue(strOptString12, "optString(...)");
                    list4.add(new Modulo(id, str9, strPlano4, strTexto5, strOptString11, dOptDouble4, str10, iOptInt4, comprado, z2, fecha, z3, strOptString12));
                } else {
                    data = data2;
                    str2 = str;
                }
            }
            index++;
            storeClient = this;
            context2 = context;
            rows = rows;
            local = local;
            String pc = pc;
            data2 = data;
            length = length;
            str = str2;
            out = out;
        }
        return out;
    }

    public final String texto(Object value, String lang) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        if (value == null ? true : Intrinsics.areEqual(value, JSONObject.NULL)) {
            return "";
        }
        if (value instanceof String) {
            return (String) value;
        }
        if (!(value instanceof JSONObject)) {
            return value.toString();
        }
        String strOptString = ((JSONObject) value).optString(lang);
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = ((JSONObject) value).optString("es");
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        return strOptString;
    }

    public final String plano(String html) {
        Intrinsics.checkNotNullParameter(html, "html");
        return kotlin.text.StringsKt.trim(new Regex("\\s+").replace(kotlin.text.StringsKt.replace$default(new Regex("<[^>]+>").replace(html, " "), "&nbsp;", " ", false, 4, (Object) null), " ")).toString();
    }

    public final String precio(double valor, String moneda) {
        Intrinsics.checkNotNullParameter(moneda, "moneda");
        if (!((Double.isInfinite(valor) || Double.isNaN(valor)) ? false : true)) {
            return "";
        }
        String str = moneda;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "COP";
        }
        String code = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(code, "toUpperCase(...)");
        try {
            NumberFormat $this$precio_u24lambda_u247 = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
            $this$precio_u24lambda_u247.setCurrency(Currency.getInstance(code));
            $this$precio_u24lambda_u247.setMaximumFractionDigits(0);
            String formatted = $this$precio_u24lambda_u247.format(valor);
            Intrinsics.checkNotNull(formatted);
            String upperCase = formatted.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (!kotlin.text.StringsKt.contains$default(upperCase, code, false, 2, (Object) null)) {
                formatted = formatted + " " + code;
            }
            Intrinsics.checkNotNull(formatted);
            return formatted;
        } catch (Exception e) {
            return ((int) valor) + " " + code;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v12 ??, new type: org.json.JSONObject
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v12 ??, new type: org.json.JSONObject
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v2 ??, new type: org.json.JSONObject
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r2v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v2 ??, new type: org.json.JSONObject
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v12 org.json.JSONObject, new type: org.json.JSONObject
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 5 more
     */
    public final JSONObject confirmar(Context context, String modulo) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        String id = kotlin.text.StringsKt.trim(modulo).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        Shop.Acceso acceso = Shop.INSTANCE.revisar(context, id);
        if (Intrinsics.areEqual(acceso.getEstado(), "comprado")) {
            if (Intrinsics.areEqual(id, "telegram")) {
                TelegramBot.INSTANCE.refrescar(context);
            }
            JSONObject jSONObjectPut = new JSONObject().put("ok", true).put("estado", "comprado").put("proceso", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        String str = "ausente";
        if (registroPendiente(context)) {
            JSONObject jSONObjectPut2 = new JSONObject().put("ok", true);
            String estado = acceso.getEstado();
            if (!kotlin.text.StringsKt.isBlank(estado)) {
                str = estado;
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("estado", str).put("proceso", acceso.getProceso()).put("registroPendiente", true);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
            return jSONObjectPut3;
        }
        JSONObject remoto = reloj(context, id);
        if (remoto == null || !remoto.optBoolean("ok")) {
            if (acceso.getProceso()) {
                JSONObject jSONObjectPut4 = new JSONObject().put("ok", (boolean) r6).put("estado", "en proceso").put("proceso", true);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                return jSONObjectPut4;
            }
            JSONObject jSONObjectPut5 = new JSONObject().put((String) r7, (boolean) r6).put("estado", acceso.getEstado()).put("proceso", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
            return jSONObjectPut5;
        }
        Shop shop = Shop.INSTANCE;
        String strOptString = remoto.optString("pago");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String resultado = shop.clasificarPago(strOptString, remoto.optBoolean("comprado"));
        if (Intrinsics.areEqual(resultado, "comprado")) {
            try {
                Shop shop2 = Shop.INSTANCE;
                String strOptString2 = remoto.optString("firma");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                shop2.cerrarPago(context, id, "comprado", strOptString2);
                if (Intrinsics.areEqual(id, "telegram")) {
                    TelegramBot.INSTANCE.refrescar(context);
                }
                JSONObject jSONObjectPut6 = new JSONObject().put("ok", true).put("estado", "comprado").put("proceso", false);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
                return jSONObjectPut6;
            } catch (Exception e) {
                JSONObject jSONObjectPut7 = new JSONObject().put("ok", false).put("estado", acceso.getEstado()).put("proceso", acceso.getProceso());
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, "put(...)");
                return jSONObjectPut7;
            }
        }
        if (Intrinsics.areEqual(acceso.getEstado(), "legado")) {
            Shop.INSTANCE.quitar(context, id);
            JSONObject jSONObjectPut8 = new JSONObject().put("ok", true).put("estado", "ausente").put("proceso", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut8, "put(...)");
            return jSONObjectPut8;
        }
        if (!acceso.getProceso()) {
            JSONObject jSONObjectPut9 = new JSONObject().put("ok", true).put("estado", acceso.getEstado()).put("proceso", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, "put(...)");
            return jSONObjectPut9;
        }
        if (resultado == null) {
            JSONObject jSONObjectPut10 = new JSONObject().put("ok", true).put("estado", "en proceso").put("proceso", true);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut10, "put(...)");
            return jSONObjectPut10;
        }
        Shop.cerrarPago$default(Shop.INSTANCE, context, id, resultado, null, 8, null);
        JSONObject jSONObjectPut11 = new JSONObject().put("ok", true).put("estado", resultado).put("proceso", false);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut11, "put(...)");
        return jSONObjectPut11;
    }

    private final JSONObject get(String url) {
        try {
            Request request = new Request.Builder().url(url).header("Accept", "application/json").header("Cache-Control", "no-store").build();
            Response response = (Closeable) http.newCall(request).execute();
            try {
                Response response2 = response;
                if (!response2.isSuccessful()) {
                    CloseableKt.closeFinally(response, (Throwable) null);
                    return null;
                }
                ResponseBody responseBodyBody = response2.body();
                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                if (strString == null) {
                    strString = "";
                }
                JSONObject jSONObject = new JSONObject(strString);
                CloseableKt.closeFinally(response, (Throwable) null);
                return jSONObject;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }

    private final JSONObject post(String url, JSONObject body) {
        try {
            Request.Builder builderHeader = new Request.Builder().url(url).header("Accept", "application/json");
            RequestBody.Companion companion = RequestBody.Companion;
            String string = body.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request request = builderHeader.post(companion.create(string, jsonType)).build();
            Response response = (Closeable) http.newCall(request).execute();
            try {
                Response response2 = response;
                ResponseBody responseBodyBody = response2.body();
                String raw = responseBodyBody != null ? responseBodyBody.string() : null;
                if (raw == null) {
                    raw = "";
                }
                JSONObject jSONObject = kotlin.text.StringsKt.isBlank(raw) ? null : new JSONObject(raw);
                CloseableKt.closeFinally(response, (Throwable) null);
                return jSONObject;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(response, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String enc(String value) {
        return URLEncoder.encode(value, "UTF-8");
    }
}
