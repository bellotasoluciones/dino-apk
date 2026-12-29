package com.dino.prueba;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.bouncycastle.crypto.params.Ed25519PublicKeyParameters;
import org.bouncycastle.crypto.signers.Ed25519Signer;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Shop.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001IB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J(\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\b\b\u0002\u0010\u001c\u001a\u00020\u0004J \u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020 J\u0018\u0010#\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002J\u0016\u0010%\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004J\u0016\u0010&\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004J\u0018\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0013J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0002J&\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\u0018\u00100\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u00042\u0006\u00101\u001a\u00020 J\u001a\u00102\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004H\u0002J\u0018\u00103\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004J\u0018\u00104\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004J\u001e\u00105\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\f\u00106\u001a\b\u0012\u0004\u0012\u00020+07H\u0002J\u0010\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020\u0004H\u0002J \u0010:\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J \u0010;\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0016\u0010<\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004J\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020+072\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020+072\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010?\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010@\u001a\u00020 H\u0002J\u0018\u0010A\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010@\u001a\u00020 H\u0002J\b\u0010B\u001a\u00020\u0004H\u0002J\u0016\u0010C\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004J\u0016\u0010D\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004J\u0010\u0010E\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0016\u0010F\u001a\u00020G2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004J\u0018\u0010H\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/dino/prueba/Shop;", "", "()V", "CLAVE", "", "ESPERA", "", "ESPERA_MINUTOS", "", "ESTADOS", "FIRMA_PUBLICA", "MODULO", "Lkotlin/text/Regex;", "PAGO_NO", "PAGO_OK", "bogota", "Ljava/util/TimeZone;", "kotlin.jvm.PlatformType", "abierto", "", "context", "Landroid/content/Context;", "modulo", "archivo", "Ljava/io/File;", "cerrarPago", "", "estado", "firma", "cifrar", "pc", "cifrarBytesCon", "", "material", "data", "cifrarTexto", "texto", "cifrarTextoCon", "cifrarTextoPc", "clasificarPago", "pago", "comprado", "copiar", "Lorg/json/JSONObject;", "row", "descifrar", "Lkotlin/Pair;", "token", "descifrarBytesCon", "blob", "descifrarTexto", "descifrarTextoCon", "descifrarTextoPc", "escribir", "rows", "", "esperandoDeMas", "fecha", "firmaValida", "guardarFirma", "guardarPrueba", "leer", "leerValidas", "llave", "salt", "llaveDe", "marca", "marcarProceso", "quitar", "respuestaPago", "revisar", "Lcom/dino/prueba/Shop$Acceso;", "sanear", "Acceso", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Shop {
    private static final String CLAVE = "dino_admin";
    private static final int ESPERA_MINUTOS = 15;
    private static final String FIRMA_PUBLICA = "lJdmOmzSRfOalixPlU7+/KdICE0n8yeSkmQ7Ccn3zdE=";
    public static final Shop INSTANCE = new Shop();
    private static final Set<String> ESTADOS = SetsKt.setOf(new String[]{"prueba", "comprado"});
    private static final Set<String> ESPERA = SetsKt.setOf(new String[]{"", "en proceso", "pendiente", "pending", "procesando"});
    private static final Set<String> PAGO_OK = SetsKt.setOf(new String[]{"comprado", "aprobado", "aprobada", "approved"});
    private static final Set<String> PAGO_NO = SetsKt.setOf(new String[]{"rechazado", "rechazada", "declined", "denied", "voided", "anulada", "anulado", "fallida", "fallido"});
    private static final Regex MODULO = new Regex("^[a-z0-9_-]{1,40}$");
    private static final TimeZone bogota = TimeZone.getTimeZone("GMT-05:00");
    public static final int $stable = 8;

    private Shop() {
    }

    /* JADX INFO: compiled from: Shop.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/dino/prueba/Shop$Acceso;", "", "estado", "", "proceso", "", "(Ljava/lang/String;Z)V", "getEstado", "()Ljava/lang/String;", "getProceso", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Acceso {
        public static final int $stable = 0;
        private final String estado;
        private final boolean proceso;

        public static /* synthetic */ Acceso copy$default(Acceso acceso, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = acceso.estado;
            }
            if ((i & 2) != 0) {
                z = acceso.proceso;
            }
            return acceso.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEstado() {
            return this.estado;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getProceso() {
            return this.proceso;
        }

        public final Acceso copy(String estado, boolean proceso) {
            Intrinsics.checkNotNullParameter(estado, "estado");
            return new Acceso(estado, proceso);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Acceso)) {
                return false;
            }
            Acceso acceso = (Acceso) other;
            return Intrinsics.areEqual(this.estado, acceso.estado) && this.proceso == acceso.proceso;
        }

        public int hashCode() {
            return (this.estado.hashCode() * 31) + Boolean.hashCode(this.proceso);
        }

        public String toString() {
            return "Acceso(estado=" + this.estado + ", proceso=" + this.proceso + ")";
        }

        public Acceso(String estado, boolean proceso) {
            Intrinsics.checkNotNullParameter(estado, "estado");
            this.estado = estado;
            this.proceso = proceso;
        }

        public final String getEstado() {
            return this.estado;
        }

        public final boolean getProceso() {
            return this.proceso;
        }
    }

    public final Acceso revisar(Context context, String modulo) throws JSONException {
        Object element$iv;
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        String pc = PhoneId.INSTANCE.id(context);
        String id = kotlin.text.StringsKt.trim(modulo).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        if (kotlin.text.StringsKt.isBlank(pc) || !MODULO.matches(id)) {
            boolean z = false;
            return new Acceso("ausente", z);
        }
        sanear(context, pc);
        Iterable $this$firstOrNull$iv = leer(context);
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            JSONObject it2 = (JSONObject) element$iv;
            String strOptString = it2.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } while (!Intrinsics.areEqual(lowerCase, id));
        JSONObject fila = (JSONObject) element$iv;
        if (fila == null) {
            return new Acceso("ausente", false);
        }
        String strOptString2 = fila.optString("estado");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String lowerCase2 = kotlin.text.StringsKt.trim(strOptString2).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        boolean proceso = Intrinsics.areEqual(lowerCase2, "en proceso");
        String token = fila.optString("token");
        Intrinsics.checkNotNull(token);
        if (firmaValida(id, pc, token)) {
            return new Acceso("comprado", false);
        }
        Pair<String, String> pairDescifrar = descifrar(token, pc);
        if (pairDescifrar != null && Intrinsics.areEqual(pairDescifrar.getFirst(), id) && Intrinsics.areEqual(pairDescifrar.getSecond(), "comprado")) {
            return new Acceso("legado", false);
        }
        if (pairDescifrar != null && Intrinsics.areEqual(pairDescifrar.getFirst(), id)) {
            return new Acceso((String) pairDescifrar.getSecond(), proceso && !Intrinsics.areEqual(pairDescifrar.getSecond(), "comprado"));
        }
        if (proceso) {
            return new Acceso("ausente", true);
        }
        String strOptString3 = fila.optString("estado");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String visible = kotlin.text.StringsKt.trim(strOptString3).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(visible, "toLowerCase(...)");
        if (respuestaPago(visible)) {
            return new Acceso("ausente", false);
        }
        quitar(context, id);
        return new Acceso("corrupto", false);
    }

    public final List<JSONObject> leerValidas(Context context) throws JSONException {
        JSONObject jSONObjectPut;
        Intrinsics.checkNotNullParameter(context, "context");
        String pc = PhoneId.INSTANCE.id(context);
        if (kotlin.text.StringsKt.isBlank(pc)) {
            return CollectionsKt.emptyList();
        }
        sanear(context, pc);
        Iterable $this$mapNotNull$iv = leer(context);
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        int $i$f$mapNotNullTo = 0;
        Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        int $i$f$forEach = 0;
        Iterator it = $this$forEach$iv$iv$iv.iterator();
        while (it.hasNext()) {
            Object element$iv$iv$iv = it.next();
            JSONObject row = (JSONObject) element$iv$iv$iv;
            String strOptString = row.optString("id");
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            String modulo = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(modulo, "toLowerCase(...)");
            Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
            String token = row.optString("token");
            int $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
            Shop shop = INSTANCE;
            Intrinsics.checkNotNull(token);
            Pair<String, String> pairDescifrar = shop.descifrar(token, pc);
            Iterable $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv;
            int $i$f$forEach2 = $i$f$forEach;
            String strOptString2 = row.optString("estado");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            Iterator it2 = it;
            String lowerCase = kotlin.text.StringsKt.trim(strOptString2).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean proceso = Intrinsics.areEqual(lowerCase, "en proceso");
            String pc2 = pc;
            if (INSTANCE.firmaValida(modulo, pc, token)) {
                jSONObjectPut = new JSONObject().put("id", modulo).put("estado", "comprado").put("proceso", false);
            } else if (pairDescifrar != null && Intrinsics.areEqual(pairDescifrar.getFirst(), modulo) && Intrinsics.areEqual(pairDescifrar.getSecond(), "comprado")) {
                jSONObjectPut = new JSONObject().put("id", modulo).put("estado", "legado").put("proceso", false);
            } else if (pairDescifrar == null || !Intrinsics.areEqual(pairDescifrar.getFirst(), modulo)) {
                String strOptString3 = row.optString("estado");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String visible = kotlin.text.StringsKt.trim(strOptString3).toString().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(visible, "toLowerCase(...)");
                if (proceso) {
                    jSONObjectPut = new JSONObject().put("id", modulo).put("estado", "en proceso").put("proceso", true);
                } else {
                    jSONObjectPut = INSTANCE.respuestaPago(visible) ? new JSONObject().put("id", modulo).put("estado", visible).put("proceso", false) : null;
                }
            } else {
                jSONObjectPut = new JSONObject().put("id", modulo).put("estado", proceso ? "en proceso" : (String) pairDescifrar.getSecond()).put("proceso", proceso);
            }
            if (jSONObjectPut != null) {
                destination$iv$iv.add(jSONObjectPut);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
            $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
            $i$f$forEach = $i$f$forEach2;
            it = it2;
            pc = pc2;
        }
        return (List) destination$iv$iv;
    }

    public final void guardarPrueba(Context context, String modulo) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        String pc = PhoneId.INSTANCE.id(context);
        String id = kotlin.text.StringsKt.trim(modulo).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        if (kotlin.text.StringsKt.isBlank(pc) || !MODULO.matches(id)) {
            throw new IllegalArgumentException("datos");
        }
        Iterable $this$filter$iv = leer(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            JSONObject it = (JSONObject) element$iv$iv;
            String strOptString = it.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JSONObject it2 = (JSONObject) item$iv$iv;
            destination$iv$iv2.add(INSTANCE.copiar(it2));
        }
        List<? extends JSONObject> mutableList = CollectionsKt.toMutableList((List) destination$iv$iv2);
        mutableList.add(new JSONObject().put("id", id).put("estado", "prueba").put("token", cifrar(id, pc, "prueba")));
        escribir(context, mutableList);
    }

    public final String marcarProceso(Context context, String modulo) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        String pc = PhoneId.INSTANCE.id(context);
        String id = kotlin.text.StringsKt.trim(modulo).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        if (kotlin.text.StringsKt.isBlank(pc) || !MODULO.matches(id)) {
            throw new IllegalArgumentException("datos");
        }
        String str = "";
        List rows = new ArrayList();
        Iterable $this$forEach$iv = leer(context);
        for (Object element$iv : $this$forEach$iv) {
            JSONObject row = (JSONObject) element$iv;
            String strOptString = row.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, id)) {
                String strOptString2 = row.optString("token");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                str = strOptString2;
            } else {
                rows.add(INSTANCE.copiar(row));
            }
            $this$forEach$iv = $this$forEach$iv2;
        }
        if (firmaValida(id, pc, str)) {
            rows.add(new JSONObject().put("id", id).put("estado", "comprado").put("token", str));
            escribir(context, rows);
            return "comprado";
        }
        Pair<String, String> pairDescifrar = descifrar(str, pc);
        if (pairDescifrar != null && Intrinsics.areEqual(pairDescifrar.getFirst(), id) && Intrinsics.areEqual(pairDescifrar.getSecond(), "comprado")) {
            rows.add(new JSONObject().put("id", id).put("estado", "legado").put("token", str));
            escribir(context, rows);
            return "legado";
        }
        if (pairDescifrar == null || !Intrinsics.areEqual(pairDescifrar.getFirst(), id)) {
            str = "";
        }
        rows.add(new JSONObject().put("id", id).put("estado", "en proceso").put("fecha", marca()).put("token", str));
        escribir(context, rows);
        return "en proceso";
    }

    public static /* synthetic */ void cerrarPago$default(Shop shop, Context context, String str, String str2, String str3, int i, Object obj) throws JSONException {
        if ((i & 8) != 0) {
            str3 = "";
        }
        shop.cerrarPago(context, str, str2, str3);
    }

    public final void cerrarPago(Context context, String modulo, String estado, String firma) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        Intrinsics.checkNotNullParameter(estado, "estado");
        Intrinsics.checkNotNullParameter(firma, "firma");
        String pc = PhoneId.INSTANCE.id(context);
        String id = kotlin.text.StringsKt.trim(modulo).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        String limpio = kotlin.text.StringsKt.trim(estado).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(limpio, "toLowerCase(...)");
        if (Intrinsics.areEqual(limpio, "comprado")) {
            guardarFirma(context, id, firma);
            return;
        }
        if (kotlin.text.StringsKt.isBlank(pc) || !MODULO.matches(id) || !new Regex("^[a-z0-9_-]{1,40}$").matches(limpio)) {
            throw new IllegalArgumentException("datos");
        }
        Object token = "";
        List rows = new ArrayList();
        Iterable $this$forEach$iv = leer(context);
        for (Object element$iv : $this$forEach$iv) {
            JSONObject row = (JSONObject) element$iv;
            String strOptString = row.optString("id");
            String pc2 = pc;
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Iterable $this$forEach$iv2 = $this$forEach$iv;
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, id)) {
                Object objOptString = row.optString("token");
                Intrinsics.checkNotNullExpressionValue(objOptString, "optString(...)");
                token = objOptString;
            } else {
                rows.add(INSTANCE.copiar(row));
            }
            pc = pc2;
            $this$forEach$iv = $this$forEach$iv2;
        }
        rows.add(new JSONObject().put("id", id).put("estado", limpio).put("token", token));
        escribir(context, rows);
    }

    public final void quitar(Context context, String modulo) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        Iterable $this$filter$iv = leer(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            JSONObject it = (JSONObject) element$iv$iv;
            String strOptString = it.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = kotlin.text.StringsKt.trim(modulo).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, lowerCase2)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JSONObject it2 = (JSONObject) item$iv$iv;
            destination$iv$iv2.add(INSTANCE.copiar(it2));
        }
        escribir(context, (List) destination$iv$iv2);
    }

    public final String clasificarPago(String pago, boolean comprado) {
        Intrinsics.checkNotNullParameter(pago, "pago");
        if (comprado) {
            return "comprado";
        }
        String limpio = kotlin.text.StringsKt.trim(pago).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(limpio, "toLowerCase(...)");
        if (ESPERA.contains(limpio)) {
            return null;
        }
        if (PAGO_OK.contains(limpio)) {
            return "comprado";
        }
        if (Intrinsics.areEqual(limpio, "error")) {
            return "error";
        }
        String str = "rechazado";
        if (PAGO_NO.contains(limpio)) {
            return "rechazado";
        }
        String seguro = kotlin.text.StringsKt.take(new Regex("[^a-z0-9_-]").replace(limpio, ""), 40);
        String str2 = seguro;
        if (!kotlin.text.StringsKt.isBlank(str2)) {
            str = str2;
        }
        return str;
    }

    public final boolean abierto(Context context, String modulo) throws JSONException {
        JSONObject reloj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(modulo, "modulo");
        Acceso acceso = revisar(context, modulo);
        if (Intrinsics.areEqual(acceso.getEstado(), "comprado")) {
            return true;
        }
        if (Intrinsics.areEqual(acceso.getEstado(), "prueba") && (reloj = StoreClient.INSTANCE.reloj(context, modulo)) != null) {
            return reloj.optBoolean("ok") && !reloj.optBoolean("vencido");
        }
        return false;
    }

    private final void guardarFirma(Context context, String modulo, String firma) throws JSONException {
        String pc = PhoneId.INSTANCE.id(context);
        if (kotlin.text.StringsKt.isBlank(pc) || !firmaValida(modulo, pc, firma)) {
            throw new IllegalArgumentException("firma");
        }
        Iterable $this$filter$iv = leer(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            JSONObject it = (JSONObject) element$iv$iv;
            String strOptString = it.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.areEqual(lowerCase, modulo)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JSONObject it2 = (JSONObject) item$iv$iv;
            destination$iv$iv2.add(INSTANCE.copiar(it2));
        }
        List<? extends JSONObject> mutableList = CollectionsKt.toMutableList((List) destination$iv$iv2);
        mutableList.add(new JSONObject().put("id", modulo).put("estado", "comprado").put("token", kotlin.text.StringsKt.trim(firma).toString()));
        escribir(context, mutableList);
    }

    private final void sanear(Context context, String pc) throws JSONException {
        boolean cambio;
        List rows = leer(context);
        List nuevos = new ArrayList();
        boolean cambio2 = false;
        List $this$forEach$iv = rows;
        for (Object element$iv : $this$forEach$iv) {
            JSONObject row = (JSONObject) element$iv;
            String strOptString = row.optString("estado");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "en proceso")) {
                Shop shop = INSTANCE;
                String strOptString2 = row.optString("fecha");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                if (shop.esperandoDeMas(strOptString2)) {
                    String strOptString3 = row.optString("id");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String modulo = kotlin.text.StringsKt.trim(strOptString3).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(modulo, "toLowerCase(...)");
                    String token = row.optString("token");
                    Shop shop2 = INSTANCE;
                    Intrinsics.checkNotNull(token);
                    rows = rows;
                    if (shop2.firmaValida(modulo, pc, token)) {
                        cambio = true;
                        nuevos.add(new JSONObject().put("id", modulo).put("estado", "comprado").put("token", token));
                    } else {
                        cambio = true;
                        Pair<String, String> pairDescifrar = INSTANCE.descifrar(token, pc);
                        if (pairDescifrar != null && Intrinsics.areEqual(pairDescifrar.getFirst(), modulo) && ESTADOS.contains(pairDescifrar.getSecond())) {
                            nuevos.add(new JSONObject().put("id", modulo).put("estado", Intrinsics.areEqual(pairDescifrar.getSecond(), "comprado") ? "legado" : (String) pairDescifrar.getSecond()).put("token", token));
                        }
                    }
                    cambio2 = cambio;
                }
                rows = rows;
            }
            nuevos.add(INSTANCE.copiar(row));
            rows = rows;
        }
        if (cambio2) {
            escribir(context, nuevos);
        }
    }

    private final boolean firmaValida(String modulo, String pc, String firma) {
        String id = kotlin.text.StringsKt.trim(modulo).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(id, "toLowerCase(...)");
        String raw = kotlin.text.StringsKt.trim(firma).toString();
        if (kotlin.text.StringsKt.isBlank(pc) || kotlin.text.StringsKt.isBlank(raw) || !MODULO.matches(id)) {
            return false;
        }
        try {
            byte[] firmaBytes = Base64.decode(raw, 0);
            if (firmaBytes.length != 64) {
                return false;
            }
            byte[] publica = Base64.decode(FIRMA_PUBLICA, 0);
            byte[] mensaje = (id + "<>" + pc + "<>comprado").getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(mensaje, "getBytes(...)");
            Ed25519Signer verifier = new Ed25519Signer();
            verifier.init(false, new Ed25519PublicKeyParameters(publica, 0));
            verifier.update(mensaje, 0, mensaje.length);
            return verifier.verifySignature(firmaBytes);
        } catch (Exception e) {
            return false;
        }
    }

    private final String cifrar(String modulo, String pc, String estado) {
        return cifrarTexto(pc, modulo + "<>" + pc + "<>" + estado);
    }

    private final Pair<String, String> descifrar(String token, String pc) {
        try {
            String claro = descifrarTexto(pc, token);
            if (claro != null) {
                String modulo = kotlin.text.StringsKt.substringBefore$default(claro, "<>", (String) null, 2, (Object) null);
                String resto = kotlin.text.StringsKt.substringAfter$default(claro, "<>", (String) null, 2, (Object) null);
                String tokenPc = kotlin.text.StringsKt.substringBeforeLast$default(resto, "<>", (String) null, 2, (Object) null);
                String estado = kotlin.text.StringsKt.substringAfterLast$default(resto, "<>", (String) null, 2, (Object) null);
                if (Intrinsics.areEqual(tokenPc, pc) && ESTADOS.contains(estado) && MODULO.matches(modulo)) {
                    return TuplesKt.to(modulo, estado);
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public final String cifrarTextoPc(String pc, String texto) {
        Intrinsics.checkNotNullParameter(pc, "pc");
        Intrinsics.checkNotNullParameter(texto, "texto");
        return cifrarTextoCon(pc + CLAVE, texto);
    }

    public final String descifrarTextoPc(String pc, String token) {
        Intrinsics.checkNotNullParameter(pc, "pc");
        Intrinsics.checkNotNullParameter(token, "token");
        return descifrarTextoCon(pc + CLAVE, token);
    }

    public final String cifrarTextoCon(String material, String texto) {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(texto, "texto");
        byte[] bytes = texto.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(cifrarBytesCon(material, bytes), 10);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final String descifrarTextoCon(String material, String token) {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(token, "token");
        try {
            byte[] blob = Base64.decode(token, 10);
            Intrinsics.checkNotNull(blob);
            byte[] claro = descifrarBytesCon(material, blob);
            if (claro == null) {
                return null;
            }
            return new String(claro, Charsets.UTF_8);
        } catch (Exception e) {
            return null;
        }
    }

    public final byte[] cifrarBytesCon(String material, byte[] data) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(data, "data");
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        byte[] nonce = new byte[12];
        new SecureRandom().nextBytes(nonce);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(llaveDe(material, salt), "AES"), new GCMParameterSpec(128, nonce));
        byte[] bArrPlus = ArraysKt.plus(salt, nonce);
        byte[] bArrDoFinal = cipher.doFinal(data);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return ArraysKt.plus(bArrPlus, bArrDoFinal);
    }

    public final byte[] descifrarBytesCon(String material, byte[] blob) {
        Intrinsics.checkNotNullParameter(material, "material");
        Intrinsics.checkNotNullParameter(blob, "blob");
        try {
            if (blob.length >= 29 && !kotlin.text.StringsKt.isBlank(material)) {
                byte[] salt = ArraysKt.copyOfRange(blob, 0, 16);
                byte[] nonce = ArraysKt.copyOfRange(blob, 16, 28);
                byte[] cifrado = ArraysKt.copyOfRange(blob, 28, blob.length);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, new SecretKeySpec(llaveDe(material, salt), "AES"), new GCMParameterSpec(128, nonce));
                return cipher.doFinal(cifrado);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private final String cifrarTexto(String pc, String texto) {
        return cifrarTextoPc(pc, texto);
    }

    private final String descifrarTexto(String pc, String token) {
        return descifrarTextoPc(pc, token);
    }

    private final byte[] llave(String pc, byte[] salt) {
        return llaveDe(pc + CLAVE, salt);
    }

    private final byte[] llaveDe(String material, byte[] salt) {
        char[] charArray = material.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        PBEKeySpec spec = new PBEKeySpec(charArray, salt, 120000, 256);
        byte[] encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        return encoded;
    }

    private final File archivo(Context context) {
        File it = new File(context.getFilesDir(), "user/shop");
        it.mkdirs();
        return new File(it, "compras.json");
    }

    private final List<JSONObject> leer(Context context) {
        try {
            JSONObject data = new JSONObject(FilesKt.readText(archivo(context), Charsets.UTF_8));
            JSONArray rows = data.optJSONArray("modulos");
            if (rows == null) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$mapNotNull$iv = RangesKt.until(0, rows.length());
            Collection destination$iv$iv = new ArrayList();
            IntIterator it = $this$mapNotNull$iv.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = it.nextInt();
                JSONObject jSONObjectOptJSONObject = rows.optJSONObject(element$iv$iv$iv);
                if (jSONObjectOptJSONObject != null) {
                    destination$iv$iv.add(jSONObjectOptJSONObject);
                }
            }
            return (List) destination$iv$iv;
        } catch (Exception e) {
            return CollectionsKt.emptyList();
        }
    }

    private final void escribir(Context context, List<? extends JSONObject> rows) throws JSONException {
        File file = archivo(context);
        String payload = new JSONObject().put("modulos", new JSONArray((Collection) rows)).toString(2) + "\n";
        File tmp = new File(file.getParentFile(), "compras.json.tmp");
        FilesKt.writeText(tmp, payload, Charsets.UTF_8);
        tmp.renameTo(file);
    }

    private final JSONObject copiar(JSONObject row) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String strOptString = row.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        JSONObject copia = jSONObject.put("id", lowerCase).put("estado", row.optString("estado")).put("token", row.optString("token"));
        String strOptString2 = row.optString("fecha");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String fecha = kotlin.text.StringsKt.trim(strOptString2).toString();
        if (!kotlin.text.StringsKt.isBlank(fecha)) {
            copia.put("fecha", fecha);
        }
        Intrinsics.checkNotNull(copia);
        return copia;
    }

    private final boolean respuestaPago(String estado) {
        return (kotlin.text.StringsKt.isBlank(estado) ^ true) && !SetsKt.setOf(new String[]{"prueba", "comprado", "en proceso"}).contains(estado);
    }

    private final String marca() {
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        fmt.setTimeZone(bogota);
        String str = fmt.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final boolean esperandoDeMas(String fecha) {
        try {
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
            fmt.setTimeZone(bogota);
            Date inicio = fmt.parse(kotlin.text.StringsKt.trim(fecha).toString());
            return inicio == null || new Date().getTime() - inicio.getTime() >= 900000;
        } catch (Exception e) {
            return true;
        }
    }
}
