package com.dino.prueba;

import android.content.Intent;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: ChatHtml.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/dino/prueba/ChatHtmlKt$ChatHtml$1$1$1$1", "Landroid/webkit/WebViewClient;", "onPageFinished", "", "view", "Landroid/webkit/WebView;", "url", "", "shouldOverrideUrlLoading", "", "request", "Landroid/webkit/WebResourceRequest;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChatHtmlKt$ChatHtml$1$1$1$1 extends WebViewClient {
    final /* synthetic */ MutableIntState $heightPx$delegate;

    ChatHtmlKt$ChatHtml$1$1$1$1(MutableIntState $heightPx$delegate) {
        this.$heightPx$delegate = $heightPx$delegate;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(final WebView view, String url) {
        Intrinsics.checkNotNullParameter(view, "view");
        final MutableIntState mutableIntState = this.$heightPx$delegate;
        view.evaluateJavascript("(function(){return Math.ceil(document.body.scrollHeight);})()", new ValueCallback() { // from class: com.dino.prueba.ChatHtmlKt$ChatHtml$1$1$1$1$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                ChatHtmlKt$ChatHtml$1$1$1$1.onPageFinished$lambda$0(view, mutableIntState, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPageFinished$lambda$0(WebView $view, MutableIntState $heightPx$delegate, String rawHeight) {
        String string;
        String strTrim;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter($view, "$view");
        Intrinsics.checkNotNullParameter($heightPx$delegate, "$heightPx$delegate");
        if (rawHeight == null || (string = kotlin.text.StringsKt.trim(rawHeight).toString()) == null || (strTrim = kotlin.text.StringsKt.trim(string, new char[]{'\"'})) == null || (floatOrNull = kotlin.text.StringsKt.toFloatOrNull(strTrim)) == null) {
            return;
        }
        float css = floatOrNull.floatValue();
        int px = MathKt.roundToInt($view.getResources().getDisplayMetrics().density * css);
        if (px <= 0 || px == ChatHtmlKt.ChatHtml_Jy8F4Js$lambda$2($heightPx$delegate)) {
            return;
        }
        $heightPx$delegate.setIntValue(px);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(request, "request");
        Uri uri = request.getUrl();
        if (uri == null) {
            return true;
        }
        if (Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) {
            DskGuard.INSTANCE.allowUserLeave();
            view.getContext().startActivity(new Intent("android.intent.action.VIEW", uri).addFlags(268435456));
        }
        return true;
    }
}
