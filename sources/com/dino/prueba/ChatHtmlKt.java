package com.dino.prueba;

import android.content.Context;
import android.webkit.WebView;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: ChatHtml.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\u001a<\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a*\u0010\f\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002\u001a\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u000e\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0003\u001a\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002"}, d2 = {"ChatHtml", "", "raw", "", "ink", "Landroidx/compose/ui/graphics/Color;", "cream", "accent", "modifier", "Landroidx/compose/ui/Modifier;", "ChatHtml-Jy8F4Js", "(Ljava/lang/String;JJJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "chatPage", "chatPage-WkMS-hQ", "(Ljava/lang/String;JJ)Ljava/lang/String;", "escapeHtml", "text", "hex", "color", "hex-8_81llA", "(J)Ljava/lang/String;", "htmlToPlain", "looksLikeHtml", "", "sanitizeChatHtml", "app_debug", "heightPx", ""}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ChatHtmlKt {
    public static final boolean looksLikeHtml(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String source = kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.removeSurrounding(kotlin.text.StringsKt.trim(text).toString(), "```html", "```"), "```", "```");
        return new Regex("</?(p|h[1-4]|ul|ol|li|table|thead|tbody|tr|th|td|blockquote|strong|em|br|pre|code|a|div|hr|mark)\\b", RegexOption.IGNORE_CASE).containsMatchIn(source);
    }

    public static final String sanitizeChatHtml(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String source = kotlin.text.StringsKt.trim(raw).toString();
        return kotlin.text.StringsKt.trim(new Regex("(?i)(href\\s*=\\s*[\"'])\\s*javascript:[^\"']*", RegexOption.IGNORE_CASE).replace(new Regex("(?i)\\s+on\\w+\\s*=\\s*(\"[^\"]*\"|'[^']*'|[^\\s>]+)").replace(new Regex("(?is)<(iframe|object|embed|img|svg|math|form|link|meta)\\b[^>]*/?>").replace(new Regex("(?is)<(iframe|object|embed|img|svg|math|form|link|meta)\\b[^>]*>.*?</\\1>").replace(new Regex("(?is)<style\\b[^>]*>.*?</style>").replace(new Regex("(?is)<script\\b[^>]*>.*?</script>").replace(new Regex("\\s*```\\s*$").replace(new Regex("^\\s*```(?:html)?\\s*", RegexOption.IGNORE_CASE).replace(source, ""), ""), ""), ""), ""), ""), ""), "$1#")).toString();
    }

    public static final String htmlToPlain(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String marked = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(new Regex("(?is)<[^>]+>").replace(new Regex("(?i)</(td|th)>").replace(new Regex("(?i)</(p|h[1-6]|li|tr|blockquote|pre|div|table|ul|ol)>").replace(new Regex("(?i)<br\\s*/?>").replace(sanitizeChatHtml(raw), "\n"), "\n"), "\t"), ""), "&nbsp;", " ", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&quot;", "\"", false, 4, (Object) null);
        return kotlin.text.StringsKt.trim(new Regex("\n{3,}").replace(CollectionsKt.joinToString$default(kotlin.text.StringsKt.lines(marked), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.ChatHtmlKt.htmlToPlain.1
            public final CharSequence invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return kotlin.text.StringsKt.trim(it).toString();
            }
        }, 30, (Object) null), "\n\n")).toString();
    }

    /* JADX INFO: renamed from: ChatHtml-Jy8F4Js, reason: not valid java name */
    public static final void m4ChatHtmlJy8F4Js(final String raw, final long ink, final long cream, final long accent, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Object value$iv;
        Object value$iv2;
        Modifier modifier3;
        Object value$iv3;
        Object value$iv4;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Composer $composer2 = $composer.startRestartGroup(727853631);
        ComposerKt.sourceInformation($composer2, "C(ChatHtml)P(4,2:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.graphics.Color)59@2604L61,60@2686L40,*61@2762L7,64@2888L1520,92@4427L263,62@2813L1884:ChatHtml.kt#c0lho");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 14) == 0) {
            $dirty |= $composer2.changed(raw) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 112) == 0) {
            $dirty |= $composer2.changed(ink) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 896) == 0) {
            $dirty |= $composer2.changed(cream) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 7168) == 0) {
            $dirty |= $composer2.changed(accent) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 57344) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 46811) != 9362 || !$composer2.getSkipping()) {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(727853631, $dirty, -1, "com.dino.prueba.ChatHtml (ChatHtml.kt:58)");
            }
            $composer2.startReplaceGroup(1290237602);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatHtml.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | (($dirty & 896) == 256) | (($dirty & 7168) == 2048);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                value$iv = m5chatPageWkMShQ(raw, cream, accent);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            final String page = (String) value$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1290240205);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatHtml.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(page);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                value$iv2 = SnapshotIntStateKt.mutableIntStateOf(48);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            final MutableIntState heightPx$delegate = (MutableIntState) value$iv2;
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density $this$ChatHtml_Jy8F4Js_u24lambda_u244 = (Density) objConsume;
            float height = $this$ChatHtml_Jy8F4Js_u24lambda_u244.toDp-u2uoSUM(RangesKt.coerceAtLeast(ChatHtml_Jy8F4Js$lambda$2(heightPx$delegate), 24));
            Modifier modifier5 = SizeKt.height-3ABfNKs(modifier4, height);
            $composer2.startReplaceGroup(1290248149);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatHtml.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(heightPx$delegate);
            modifier3 = modifier4;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = (Function1) new Function1<Context, WebView>() { // from class: com.dino.prueba.ChatHtmlKt$ChatHtml$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final WebView invoke(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        WebView $this$invoke_u24lambda_u240 = new WebView(context);
                        MutableIntState mutableIntState = heightPx$delegate;
                        $this$invoke_u24lambda_u240.setBackgroundColor(0);
                        $this$invoke_u24lambda_u240.getSettings().setJavaScriptEnabled(true);
                        $this$invoke_u24lambda_u240.getSettings().setAllowFileAccess(false);
                        $this$invoke_u24lambda_u240.getSettings().setAllowContentAccess(false);
                        $this$invoke_u24lambda_u240.setVerticalScrollBarEnabled(false);
                        $this$invoke_u24lambda_u240.setHorizontalScrollBarEnabled(false);
                        $this$invoke_u24lambda_u240.setWebViewClient(new ChatHtmlKt$ChatHtml$1$1$1$1(mutableIntState));
                        return $this$invoke_u24lambda_u240;
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            Function1 function1 = (Function1) value$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1290296140);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatHtml.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changed(page) | (($dirty & 112) == 32);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = (Function1) new Function1<WebView, Unit>() { // from class: com.dino.prueba.ChatHtmlKt$ChatHtml$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                        invoke((WebView) p1);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(WebView web) {
                        Intrinsics.checkNotNullParameter(web, "web");
                        if (!Intrinsics.areEqual(web.getTag(), page)) {
                            web.setTag(page);
                            web.setBackgroundColor(ColorKt.toArgb-8_81llA(ink) & 16777215);
                            web.loadDataWithBaseURL("https://dino.local/", page, "text/html", "utf-8", null);
                        }
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            $composer2.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function1, modifier5, (Function1) value$iv4, $composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.dino.prueba.ChatHtmlKt$ChatHtml$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i3) {
                    ChatHtmlKt.m4ChatHtmlJy8F4Js(raw, ink, cream, accent, modifier6, composer, RecomposeScopeImplKt.updateChangedFlags($changed | 1), i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ChatHtml_Jy8F4Js$lambda$2(MutableIntState $heightPx$delegate) {
        IntState $this$getValue$iv = (IntState) $heightPx$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: renamed from: chatPage-WkMS-hQ, reason: not valid java name */
    private static final String m5chatPageWkMShQ(String raw, long cream, long accent) {
        String body;
        if (looksLikeHtml(raw)) {
            body = sanitizeChatHtml(raw);
        } else {
            body = "<p>" + escapeHtml(raw) + "</p>";
        }
        String text = m6hex8_81llA(cream);
        String link = m6hex8_81llA(accent);
        return kotlin.text.StringsKt.trimIndent("\n        <!DOCTYPE html>\n        <html><head>\n        <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n        <style>\n          html,body{margin:0;padding:0;background:transparent;color:" + text + ";\n            font:16px/1.45 sans-serif;}\n          p{margin:0 0 10px;}\n          h3{font-size:18px;margin:14px 0 6px;}\n          ul,ol{margin:6px 0 12px;padding-left:22px;}\n          li{margin:2px 0;}\n          code,pre{font-family:ui-monospace,monospace;background:rgba(255,255,255,.08);}\n          code{padding:1px 4px;border-radius:4px;}\n          pre{padding:10px;border-radius:10px;overflow:auto;}\n          a{color:" + link + ";}\n          table{border-collapse:collapse;width:100%;margin:8px 0;}\n          td,th{border:1px solid rgba(255,255,255,.18);padding:6px 8px;text-align:left;}\n          blockquote{margin:8px 0;padding-left:10px;border-left:3px solid " + link + ";}\n        </style></head><body>" + body + "</body></html>\n    ");
    }

    private static final String escapeHtml(String text) {
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(text, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
    }

    /* JADX INFO: renamed from: hex-8_81llA, reason: not valid java name */
    private static final String m6hex8_81llA(long color) {
        int rgb = ColorKt.toArgb-8_81llA(color) & 16777215;
        String string = Integer.toString(rgb, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "#" + kotlin.text.StringsKt.padStart(string, 6, '0');
    }
}
