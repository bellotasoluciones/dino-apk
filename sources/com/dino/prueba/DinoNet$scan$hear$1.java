package com.dino.prueba;

import android.content.Context;
import android.os.Handler;
import java.net.InetAddress;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: compiled from: DinoNet.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "data", "Lorg/json/JSONObject;", "address", "Ljava/net/InetAddress;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class DinoNet$scan$hear$1 extends Lambda implements Function2<JSONObject, InetAddress, Unit> {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ Function1<DinoNet.Peer, Unit> $onFound;
    final /* synthetic */ ConcurrentHashMap.KeySetView<String, Boolean> $seen;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DinoNet$scan$hear$1(ConcurrentHashMap.KeySetView<String, Boolean> keySetView, Context context, Function1<? super DinoNet.Peer, Unit> function1) {
        super(2);
        this.$seen = keySetView;
        this.$ctx = context;
        this.$onFound = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((JSONObject) p1, (InetAddress) p2);
        return Unit.INSTANCE;
    }

    public final void invoke(JSONObject data, InetAddress address) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(address, "address");
        String id = data.optString("id");
        Intrinsics.checkNotNull(id);
        if ((!kotlin.text.StringsKt.isBlank(id)) && this.$seen.add(id)) {
            final DinoNet.Peer peer = DinoNet.INSTANCE.peerOf(data, address);
            DinoNet dinoNet = DinoNet.INSTANCE;
            Context context = this.$ctx;
            Intrinsics.checkNotNullExpressionValue(context, "$ctx");
            dinoNet.rememberAddress(context, peer);
            Handler handler = DinoNet.main;
            final Function1<DinoNet.Peer, Unit> function1 = this.$onFound;
            handler.post(new Runnable() { // from class: com.dino.prueba.DinoNet$scan$hear$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet$scan$hear$1.invoke$lambda$0(function1, peer);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(Function1 $onFound, DinoNet.Peer $peer) {
        Intrinsics.checkNotNullParameter($onFound, "$onFound");
        Intrinsics.checkNotNullParameter($peer, "$peer");
        $onFound.invoke($peer);
    }
}
