package com.dino.prueba;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import com.caverock.androidsvg.SVG;
import java.io.Closeable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: StoreIcons.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0005J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/dino/prueba/StoreIcons;", "", "()V", "cache", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "http", "Lokhttp3/OkHttpClient;", "download", "url", "load", "icon", "renderSvg", "svg", "safeSvg", "raw", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StoreIcons {
    public static final StoreIcons INSTANCE = new StoreIcons();
    private static final HashMap<String, Bitmap> cache = new HashMap<>();
    private static final OkHttpClient http = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build();
    public static final int $stable = 8;

    private StoreIcons() {
    }

    public final Bitmap load(String icon) {
        Bitmap it;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(icon, "icon");
        String raw = kotlin.text.StringsKt.trim(icon).toString();
        if (kotlin.text.StringsKt.isBlank(raw)) {
            return null;
        }
        synchronized (cache) {
            it = cache.get(raw);
        }
        if (it != null) {
            return it;
        }
        if (kotlin.text.StringsKt.startsWith$default(raw, "<svg", false, 2, (Object) null)) {
            bitmap = renderSvg(safeSvg(raw));
        } else {
            bitmap = kotlin.text.StringsKt.startsWith$default(raw, "https://", false, 2, (Object) null) ? download(raw) : null;
        }
        if (bitmap == null) {
            return null;
        }
        synchronized (cache) {
            cache.put(raw, bitmap);
            Unit unit = Unit.INSTANCE;
        }
        return bitmap;
    }

    private final String safeSvg(String raw) {
        return new Regex("(?i)\\son\\w+=(\"[^\"]*\"|'[^']*')").replace(new Regex("(?is)<script[\\s\\S]*?</script>").replace(raw, ""), "");
    }

    private final Bitmap renderSvg(String svg) {
        try {
            SVG parsed = SVG.getFromString(svg);
            Bitmap bitmap = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmap);
            parsed.setDocumentWidth(192);
            parsed.setDocumentHeight(192);
            parsed.renderToCanvas(canvas);
            return bitmap;
        } catch (Exception e) {
            return null;
        }
    }

    private final Bitmap download(String url) {
        byte[] bytes;
        try {
            Request request = new Request.Builder().url(url).header("Accept", "image/*").build();
            Response response = (Closeable) http.newCall(request).execute();
            try {
                Response response2 = response;
                if (!response2.isSuccessful()) {
                    CloseableKt.closeFinally(response, (Throwable) null);
                    return null;
                }
                ResponseBody responseBodyBody = response2.body();
                if (responseBodyBody != null && (bytes = responseBodyBody.bytes()) != null) {
                    if (!(bytes.length == 0) && bytes.length <= 2000000) {
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                        CloseableKt.closeFinally(response, (Throwable) null);
                        return bitmapDecodeByteArray;
                    }
                    CloseableKt.closeFinally(response, (Throwable) null);
                    return null;
                }
                CloseableKt.closeFinally(response, (Throwable) null);
                return null;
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
}
