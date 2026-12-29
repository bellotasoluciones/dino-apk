package com.dino.prueba;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultStore.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003WXYB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J6\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012J&\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012J\b\u0010!\u001a\u00020\"H\u0002J\u001e\u0010#\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012J0\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u000e\u0010)\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0007J\u0018\u0010,\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u0010H\u0002J\u0010\u0010.\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u0012J\u0010\u00102\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u00103\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0012J\u001c\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00102\n\b\u0002\u00106\u001a\u0004\u0018\u00010'H\u0002J&\u00107\u001a\u00020\u00152\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00122\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001009H\u0002J\u0010\u0010:\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J*\u0010;\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0012H\u0002J\u0006\u0010=\u001a\u00020\u0007J.\u0010>\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012J(\u0010?\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00100\u001a\u00020\u00122\u0006\u0010@\u001a\u00020A2\b\b\u0002\u00101\u001a\u00020\u0012J\u0016\u0010B\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u0012J\u001e\u0010C\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012J\u0018\u0010D\u001a\u00020\f2\u0006\u0010E\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u0012H\u0002J$\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020A\u0018\u00010H2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012J\u0010\u0010I\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u0019J\u001e\u0010J\u001a\b\u0012\u0004\u0012\u00020\u0010092\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0012H\u0002J\u0016\u0010K\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010L\u001a\u00020\u0007J\u000e\u0010M\u001a\u00020N2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010O\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0006\u0010P\u001a\u00020\fJ\u000e\u0010Q\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010R\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010S\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012J\u0018\u0010V\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/dino/prueba/VaultStore;", "", "()V", "EXT", "Lkotlin/text/Regex;", "ID", "MAX_ARCHIVO", "", "MAX_CORTO", "MAX_TEXTO", "NOMBRE", "abierto", "", "gen", "lock", "abrirJson", "Lorg/json/JSONObject;", "secreto", "", "token", "abrirSesion", "", "actualizarAcceso", "Lcom/dino/prueba/VaultStore$Item;", "context", "Landroid/content/Context;", "itemId", "titulo", "usuario", "contrasena", "url", "actualizarNota", "texto", "ahora", "", "borrarItem", "clase", "cambiarFila", "path", "Ljava/io/File;", "clave", "carpeta", "cerrarSesion", "visita", "cifrarJson", "claro", "clavePath", "conExtension", "nombre", "original", "datos", "entrar", "epoch", "row", "blob", "escribirLista", "rows", "", "exigirAbierto", "fila", "archivo", "generacion", "guardarAcceso", "guardarArchivo", "data", "", "guardarClave", "guardarNota", "igual", "a", "b", "leerArchivo", "Lkotlin/Pair;", "leerClave", "leerLista", "limpiar", "limite", "listar", "Lcom/dino/prueba/VaultStore$Lista;", "nombreArchivo", "sesionAbierta", "tieneClave", "userDir", "vaciar", "verAcceso", "Lcom/dino/prueba/VaultStore$Acceso;", "verNota", "Acceso", "Item", "Lista", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VaultStore {
    public static final int MAX_ARCHIVO = 15728640;
    private static final int MAX_CORTO = 500;
    private static final int MAX_TEXTO = 20000;
    private static volatile boolean abierto;
    private static volatile int gen;
    public static final VaultStore INSTANCE = new VaultStore();
    private static final Regex NOMBRE = new Regex("[\\x00-\\x1f<>]");
    private static final Regex ID = new Regex("^[a-f0-9]{32}$");
    private static final Regex EXT = new Regex("^\\.[a-z0-9]{1,10}$");
    private static final Object lock = new Object();
    public static final int $stable = 8;

    private VaultStore() {
    }

    /* JADX INFO: compiled from: VaultStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/dino/prueba/VaultStore$Item;", "", "id", "", "titulo", "modificado", "", "(Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getModificado", "()J", "getTitulo", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final String id;
        private final long modificado;
        private final String titulo;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = item.id;
            }
            if ((i & 2) != 0) {
                str2 = item.titulo;
            }
            if ((i & 4) != 0) {
                j = item.modificado;
            }
            return item.copy(str, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitulo() {
            return this.titulo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getModificado() {
            return this.modificado;
        }

        public final Item copy(String id, String titulo, long modificado) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(titulo, "titulo");
            return new Item(id, titulo, modificado);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.id, item.id) && Intrinsics.areEqual(this.titulo, item.titulo) && this.modificado == item.modificado;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.titulo.hashCode()) * 31) + Long.hashCode(this.modificado);
        }

        public String toString() {
            return "Item(id=" + this.id + ", titulo=" + this.titulo + ", modificado=" + this.modificado + ")";
        }

        public Item(String id, String titulo, long modificado) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(titulo, "titulo");
            this.id = id;
            this.titulo = titulo;
            this.modificado = modificado;
        }

        public final String getId() {
            return this.id;
        }

        public final long getModificado() {
            return this.modificado;
        }

        public final String getTitulo() {
            return this.titulo;
        }
    }

    /* JADX INFO: compiled from: VaultStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JW\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/dino/prueba/VaultStore$Lista;", "", "clave", "", "abierto", "gen", "", "notas", "", "Lcom/dino/prueba/VaultStore$Item;", "accesos", "archivos", "(ZZILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getAbierto", "()Z", "getAccesos", "()Ljava/util/List;", "getArchivos", "getClave", "getGen", "()I", "getNotas", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Lista {
        public static final int $stable = 8;
        private final boolean abierto;
        private final List<Item> accesos;
        private final List<Item> archivos;
        private final boolean clave;
        private final int gen;
        private final List<Item> notas;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Lista copy$default(Lista lista, boolean z, boolean z2, int i, List list, List list2, List list3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = lista.clave;
            }
            if ((i2 & 2) != 0) {
                z2 = lista.abierto;
            }
            boolean z3 = z2;
            if ((i2 & 4) != 0) {
                i = lista.gen;
            }
            int i3 = i;
            if ((i2 & 8) != 0) {
                list = lista.notas;
            }
            List list4 = list;
            if ((i2 & 16) != 0) {
                list2 = lista.accesos;
            }
            List list5 = list2;
            if ((i2 & 32) != 0) {
                list3 = lista.archivos;
            }
            return lista.copy(z, z3, i3, list4, list5, list3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getClave() {
            return this.clave;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAbierto() {
            return this.abierto;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getGen() {
            return this.gen;
        }

        public final List<Item> component4() {
            return this.notas;
        }

        public final List<Item> component5() {
            return this.accesos;
        }

        public final List<Item> component6() {
            return this.archivos;
        }

        public final Lista copy(boolean clave, boolean abierto, int gen, List<Item> notas, List<Item> accesos, List<Item> archivos) {
            Intrinsics.checkNotNullParameter(notas, "notas");
            Intrinsics.checkNotNullParameter(accesos, "accesos");
            Intrinsics.checkNotNullParameter(archivos, "archivos");
            return new Lista(clave, abierto, gen, notas, accesos, archivos);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lista)) {
                return false;
            }
            Lista lista = (Lista) other;
            return this.clave == lista.clave && this.abierto == lista.abierto && this.gen == lista.gen && Intrinsics.areEqual(this.notas, lista.notas) && Intrinsics.areEqual(this.accesos, lista.accesos) && Intrinsics.areEqual(this.archivos, lista.archivos);
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.clave) * 31) + Boolean.hashCode(this.abierto)) * 31) + Integer.hashCode(this.gen)) * 31) + this.notas.hashCode()) * 31) + this.accesos.hashCode()) * 31) + this.archivos.hashCode();
        }

        public String toString() {
            return "Lista(clave=" + this.clave + ", abierto=" + this.abierto + ", gen=" + this.gen + ", notas=" + this.notas + ", accesos=" + this.accesos + ", archivos=" + this.archivos + ")";
        }

        public Lista(boolean clave, boolean abierto, int gen, List<Item> list, List<Item> list2, List<Item> list3) {
            Intrinsics.checkNotNullParameter(list, "notas");
            Intrinsics.checkNotNullParameter(list2, "accesos");
            Intrinsics.checkNotNullParameter(list3, "archivos");
            this.clave = clave;
            this.abierto = abierto;
            this.gen = gen;
            this.notas = list;
            this.accesos = list2;
            this.archivos = list3;
        }

        public final boolean getClave() {
            return this.clave;
        }

        public final boolean getAbierto() {
            return this.abierto;
        }

        public final int getGen() {
            return this.gen;
        }

        public final List<Item> getNotas() {
            return this.notas;
        }

        public final List<Item> getAccesos() {
            return this.accesos;
        }

        public final List<Item> getArchivos() {
            return this.archivos;
        }
    }

    /* JADX INFO: compiled from: VaultStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/dino/prueba/VaultStore$Acceso;", "", "usuario", "", "contrasena", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContrasena", "()Ljava/lang/String;", "getUrl", "getUsuario", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Acceso {
        public static final int $stable = 0;
        private final String contrasena;
        private final String url;
        private final String usuario;

        public static /* synthetic */ Acceso copy$default(Acceso acceso, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = acceso.usuario;
            }
            if ((i & 2) != 0) {
                str2 = acceso.contrasena;
            }
            if ((i & 4) != 0) {
                str3 = acceso.url;
            }
            return acceso.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUsuario() {
            return this.usuario;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContrasena() {
            return this.contrasena;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final Acceso copy(String usuario, String contrasena, String url) {
            Intrinsics.checkNotNullParameter(usuario, "usuario");
            Intrinsics.checkNotNullParameter(contrasena, "contrasena");
            Intrinsics.checkNotNullParameter(url, "url");
            return new Acceso(usuario, contrasena, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Acceso)) {
                return false;
            }
            Acceso acceso = (Acceso) other;
            return Intrinsics.areEqual(this.usuario, acceso.usuario) && Intrinsics.areEqual(this.contrasena, acceso.contrasena) && Intrinsics.areEqual(this.url, acceso.url);
        }

        public int hashCode() {
            return (((this.usuario.hashCode() * 31) + this.contrasena.hashCode()) * 31) + this.url.hashCode();
        }

        public String toString() {
            return "Acceso(usuario=" + this.usuario + ", contrasena=" + this.contrasena + ", url=" + this.url + ")";
        }

        public Acceso(String usuario, String contrasena, String url) {
            Intrinsics.checkNotNullParameter(usuario, "usuario");
            Intrinsics.checkNotNullParameter(contrasena, "contrasena");
            Intrinsics.checkNotNullParameter(url, "url");
            this.usuario = usuario;
            this.contrasena = contrasena;
            this.url = url;
        }

        public final String getContrasena() {
            return this.contrasena;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getUsuario() {
            return this.usuario;
        }
    }

    public final File userDir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(context.getFilesDir(), "user");
    }

    public final File carpeta(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(userDir(context), "baul");
    }

    private final File datos(Context context) {
        return new File(carpeta(context), "datos");
    }

    private final File clavePath(Context context) {
        return new File(carpeta(context), "clave.json");
    }

    public final String limpiar(String texto, int limite) {
        Intrinsics.checkNotNullParameter(texto, "texto");
        return kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(texto, "\u0000", "", false, 4, (Object) null)).toString(), limite);
    }

    public final String leerClave(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        String pc = PhoneId.INSTANCE.id(context);
        if (kotlin.text.StringsKt.isBlank(pc)) {
            return null;
        }
        try {
            JSONObject data = new JSONObject(FilesKt.readText(clavePath(context), Charsets.UTF_8));
            Shop shop = Shop.INSTANCE;
            String strOptString = data.optString("token");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String it = shop.descifrarTextoPc(pc, strOptString);
            String str = it;
            if (!(str == null || kotlin.text.StringsKt.isBlank(str))) {
                return it;
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    public final boolean tieneClave(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return leerClave(context) != null;
    }

    public final boolean sesionAbierta() {
        return abierto;
    }

    public final int generacion() {
        return gen;
    }

    public final void cerrarSesion(int visita) {
        synchronized (lock) {
            if (visita == gen) {
                abierto = false;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void abrirSesion() {
        gen++;
        abierto = true;
    }

    public final boolean entrar(Context context, String contrasena) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contrasena, "contrasena");
        synchronized (lock) {
            String clave = INSTANCE.leerClave(context);
            String str = clave;
            if (!(str == null || str.length() == 0)) {
                if (!(contrasena.length() == 0) && INSTANCE.igual(clave, contrasena)) {
                    INSTANCE.abrirSesion();
                    return true;
                }
            }
            abierto = false;
            return false;
        }
    }

    public final void guardarClave(Context context, String contrasena) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contrasena, "contrasena");
        String pc = PhoneId.INSTANCE.id(context);
        File user = userDir(context);
        if (!user.exists() || kotlin.text.StringsKt.isBlank(pc) || kotlin.text.StringsKt.trim(contrasena).toString().length() < 5 || contrasena.length() > 200) {
            throw new IllegalArgumentException("clave");
        }
        if (tieneClave(context)) {
            throw new IllegalArgumentException("ya");
        }
        File path = clavePath(context);
        File parentFile = path.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        String payload = new JSONObject().put("token", Shop.INSTANCE.cifrarTextoPc(pc, contrasena)).toString() + "\n";
        File tmp = new File(path.getParentFile(), "clave.json.tmp");
        FilesKt.writeText(tmp, payload, Charsets.UTF_8);
        tmp.renameTo(path);
        synchronized (lock) {
            INSTANCE.abrirSesion();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Lista listar(Context context) {
        Item item;
        Item item2;
        Item item3;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context2, "context");
        if (!tieneClave(context)) {
            return new Lista(false, false, gen, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        if (!abierto) {
            return new Lista(true, false, gen, CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        Iterable $this$mapNotNull$iv = leerLista(new File(carpeta(context), "notas.json"), "notas");
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$mapNotNull$iv.iterator();
        while (true) {
            item = null;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv$iv = it.next();
            JSONObject row = (JSONObject) element$iv$iv$iv;
            String id = row.optString("id");
            String strOptString = row.optString("titulo");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String titulo = kotlin.text.StringsKt.trim(strOptString).toString();
            Intrinsics.checkNotNull(id);
            if ((!kotlin.text.StringsKt.isBlank(id)) && (!kotlin.text.StringsKt.isBlank(titulo))) {
                item = new Item(id, titulo, epoch$default(INSTANCE, row, null, 2, null));
            }
            if (item != null) {
                destination$iv$iv.add(item);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
        }
        List notas = (List) destination$iv$iv;
        Iterable $this$mapNotNull$iv2 = leerLista(new File(carpeta(context), "accesos.json"), "accesos");
        int $i$f$mapNotNull2 = 0;
        Collection destination$iv$iv2 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv2;
        int $i$f$mapNotNullTo = 0;
        Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        int $i$f$forEach = 0;
        Iterator it2 = $this$forEach$iv$iv$iv.iterator();
        while (it2.hasNext()) {
            Object element$iv$iv$iv2 = it2.next();
            JSONObject row2 = (JSONObject) element$iv$iv$iv2;
            Iterable $this$mapNotNull$iv3 = $this$mapNotNull$iv2;
            String id2 = row2.optString("id");
            int $i$f$mapNotNull3 = $i$f$mapNotNull2;
            String strOptString2 = row2.optString("titulo");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String titulo2 = kotlin.text.StringsKt.trim(strOptString2).toString();
            Intrinsics.checkNotNull(id2);
            if ((!kotlin.text.StringsKt.isBlank(id2)) && (!kotlin.text.StringsKt.isBlank(titulo2))) {
                item2 = null;
                item3 = new Item(id2, titulo2, epoch$default(INSTANCE, row2, null, 2, null));
            } else {
                item2 = null;
                item3 = null;
            }
            if (item3 != null) {
                destination$iv$iv2.add(item3);
            }
            item = item2;
            $i$f$forEach = $i$f$forEach;
            it2 = it2;
            $this$mapNotNull$iv2 = $this$mapNotNull$iv3;
            $i$f$mapNotNull2 = $i$f$mapNotNull3;
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
            $i$f$mapNotNullTo = $i$f$mapNotNullTo;
            $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv;
        }
        List accesos = (List) destination$iv$iv2;
        Iterable $this$mapNotNull$iv4 = leerLista(new File(carpeta(context), "archivos.json"), "archivos");
        int $i$f$mapNotNull4 = 0;
        Collection destination$iv$iv3 = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv4;
        int $i$f$mapNotNullTo2 = 0;
        Iterable $this$forEach$iv$iv$iv2 = $this$mapNotNullTo$iv$iv2;
        int $i$f$forEach2 = 0;
        for (Object element$iv$iv$iv3 : $this$forEach$iv$iv$iv2) {
            JSONObject row3 = (JSONObject) element$iv$iv$iv3;
            String id3 = row3.optString("id");
            Iterable $this$mapNotNull$iv5 = $this$mapNotNull$iv4;
            String strOptString3 = row3.optString("nombre");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String nombre = kotlin.text.StringsKt.trim(strOptString3).toString();
            Intrinsics.checkNotNull(id3);
            Item item4 = ((kotlin.text.StringsKt.isBlank(id3) ^ true) && (kotlin.text.StringsKt.isBlank(nombre) ^ true)) ? new Item(id3, nombre, INSTANCE.epoch(row3, new File(INSTANCE.datos(context2), id3 + ".bin"))) : null;
            if (item4 != null) {
                destination$iv$iv3.add(item4);
            }
            context2 = context;
            $this$mapNotNull$iv4 = $this$mapNotNull$iv5;
            $i$f$mapNotNull4 = $i$f$mapNotNull4;
            $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv2;
            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo2;
            $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv2;
            $i$f$forEach2 = $i$f$forEach2;
        }
        List archivos = (List) destination$iv$iv3;
        return new Lista(true, true, gen, notas, accesos, archivos);
    }

    public final Item guardarNota(Context context, String titulo, String texto) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(texto, "texto");
        exigirAbierto(context);
        String title = limpiar(titulo, 120);
        String cuerpo = limpiar(texto, MAX_TEXTO);
        if (kotlin.text.StringsKt.isBlank(title) || kotlin.text.StringsKt.isBlank(cuerpo)) {
            throw new IllegalArgumentException("nota");
        }
        String secreto = secreto(context);
        File path = new File(carpeta(context), "notas.json");
        List<? extends JSONObject> mutableList = CollectionsKt.toMutableList(leerLista(path, "notas"));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String id = kotlin.text.StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        long cuando = ahora();
        JSONObject jSONObjectPut = new JSONObject().put("id", id).put("titulo", title).put("modificado", cuando);
        JSONObject jSONObjectPut2 = new JSONObject().put("texto", cuerpo);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        mutableList.add(jSONObjectPut.put("token", cifrarJson(secreto, jSONObjectPut2)));
        escribirLista(path, "notas", mutableList);
        return new Item(id, title, cuando);
    }

    public final Item guardarAcceso(Context context, String titulo, String usuario, String contrasena, String url) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(usuario, "usuario");
        Intrinsics.checkNotNullParameter(contrasena, "contrasena");
        Intrinsics.checkNotNullParameter(url, "url");
        exigirAbierto(context);
        String title = limpiar(titulo, 120);
        String user = limpiar(usuario, MAX_CORTO);
        String pass = limpiar(contrasena, MAX_CORTO);
        if (kotlin.text.StringsKt.isBlank(title) || kotlin.text.StringsKt.isBlank(user) || kotlin.text.StringsKt.isBlank(pass)) {
            throw new IllegalArgumentException("acceso");
        }
        String secreto = secreto(context);
        File path = new File(carpeta(context), "accesos.json");
        List<? extends JSONObject> mutableList = CollectionsKt.toMutableList(leerLista(path, "accesos"));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String id = kotlin.text.StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        long cuando = ahora();
        JSONObject jSONObjectPut = new JSONObject().put("id", id).put("titulo", title).put("modificado", cuando);
        JSONObject jSONObjectPut2 = new JSONObject().put("usuario", user).put("contrasena", pass).put("url", limpiar(url, MAX_CORTO));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        mutableList.add(jSONObjectPut.put("token", cifrarJson(secreto, jSONObjectPut2)));
        escribirLista(path, "accesos", mutableList);
        return new Item(id, title, cuando);
    }

    public final Item actualizarNota(Context context, String itemId, String titulo, String texto) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(texto, "texto");
        exigirAbierto(context);
        String title = limpiar(titulo, 120);
        String cuerpo = limpiar(texto, MAX_TEXTO);
        if (kotlin.text.StringsKt.isBlank(title) || kotlin.text.StringsKt.isBlank(cuerpo)) {
            throw new IllegalArgumentException("nota");
        }
        File file = new File(carpeta(context), "notas.json");
        String strSecreto = secreto(context);
        JSONObject jSONObjectPut = new JSONObject().put("texto", cuerpo);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        cambiarFila(file, "notas", itemId, title, cifrarJson(strSecreto, jSONObjectPut));
        JSONObject jSONObjectFila = fila(context, "notas.json", "notas", itemId);
        if (jSONObjectFila == null) {
            jSONObjectFila = new JSONObject();
        }
        return new Item(itemId, title, epoch$default(this, jSONObjectFila, null, 2, null));
    }

    public final Item actualizarAcceso(Context context, String itemId, String titulo, String usuario, String contrasena, String url) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(usuario, "usuario");
        Intrinsics.checkNotNullParameter(contrasena, "contrasena");
        Intrinsics.checkNotNullParameter(url, "url");
        exigirAbierto(context);
        String title = limpiar(titulo, 120);
        String user = limpiar(usuario, MAX_CORTO);
        String pass = limpiar(contrasena, MAX_CORTO);
        String sitio = limpiar(url, MAX_CORTO);
        if (kotlin.text.StringsKt.isBlank(title) || kotlin.text.StringsKt.isBlank(user) || kotlin.text.StringsKt.isBlank(pass)) {
            throw new IllegalArgumentException("acceso");
        }
        String strSecreto = secreto(context);
        JSONObject jSONObjectPut = new JSONObject().put("usuario", user).put("contrasena", pass).put("url", sitio);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        String token = cifrarJson(strSecreto, jSONObjectPut);
        cambiarFila(new File(carpeta(context), "accesos.json"), "accesos", itemId, title, token);
        JSONObject jSONObjectFila = fila(context, "accesos.json", "accesos", itemId);
        if (jSONObjectFila == null) {
            jSONObjectFila = new JSONObject();
        }
        return new Item(itemId, title, epoch$default(this, jSONObjectFila, null, 2, null));
    }

    public final String verNota(Context context, String itemId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        exigirAbierto(context);
        JSONObject row = fila(context, "notas.json", "notas", itemId);
        if (row == null) {
            return null;
        }
        String strSecreto = secreto(context);
        String strOptString = row.optString("token");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        JSONObject abiertoJson = abrirJson(strSecreto, strOptString);
        if (abiertoJson == null) {
            return null;
        }
        return abiertoJson.optString("texto");
    }

    public final Acceso verAcceso(Context context, String itemId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        exigirAbierto(context);
        JSONObject row = fila(context, "accesos.json", "accesos", itemId);
        if (row == null) {
            return null;
        }
        String strSecreto = secreto(context);
        String strOptString = row.optString("token");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        JSONObject abiertoJson = abrirJson(strSecreto, strOptString);
        if (abiertoJson == null) {
            return null;
        }
        String strOptString2 = abiertoJson.optString("usuario");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = abiertoJson.optString("contrasena");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = abiertoJson.optString("url");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        return new Acceso(strOptString2, strOptString3, strOptString4);
    }

    public static /* synthetic */ Item guardarArchivo$default(VaultStore vaultStore, Context context, String str, byte[] bArr, String str2, int i, Object obj) {
        if ((i & 8) != 0) {
            str2 = "";
        }
        return vaultStore.guardarArchivo(context, str, bArr, str2);
    }

    public final Item guardarArchivo(Context context, String nombre, byte[] data, String original) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(original, "original");
        exigirAbierto(context);
        if (data.length == 0) {
            throw new IllegalArgumentException("archivo");
        }
        if (data.length > 15728640) {
            throw new IllegalArgumentException("grande");
        }
        String limpio = conExtension(nombre, original);
        if (kotlin.text.StringsKt.isBlank(limpio)) {
            throw new IllegalArgumentException("nombre");
        }
        String secreto = secreto(context);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String id = kotlin.text.StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        File it = datos(context);
        it.mkdirs();
        File blob = new File(it, id + ".bin");
        File tmp = new File(it, id + ".bin.tmp");
        FilesKt.writeBytes(tmp, Shop.INSTANCE.cifrarBytesCon(secreto, data));
        if (blob.exists()) {
            blob.delete();
        }
        tmp.renameTo(blob);
        File path = new File(carpeta(context), "archivos.json");
        long cuando = ahora();
        List<? extends JSONObject> mutableList = CollectionsKt.toMutableList(leerLista(path, "archivos"));
        mutableList.add(new JSONObject().put("id", id).put("nombre", limpio).put("modificado", cuando));
        escribirLista(path, "archivos", mutableList);
        return new Item(id, limpio, cuando);
    }

    public final Pair<String, byte[]> leerArchivo(Context context, String itemId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        exigirAbierto(context);
        JSONObject row = fila(context, "archivos.json", "archivos", itemId);
        if (row == null) {
            return null;
        }
        String strOptString = row.optString("nombre");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String nombre = kotlin.text.StringsKt.trim(strOptString).toString();
        if (kotlin.text.StringsKt.isBlank(nombre)) {
            return null;
        }
        try {
            byte[] blob = FilesKt.readBytes(new File(datos(context), itemId + ".bin"));
            byte[] claro = Shop.INSTANCE.descifrarBytesCon(secreto(context), blob);
            if (claro == null) {
                return null;
            }
            return TuplesKt.to(nombre, claro);
        } catch (Exception e) {
            return null;
        }
    }

    public final void borrarItem(Context context, String clase, String itemId) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clase, "clase");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        exigirAbierto(context);
        Map tabla = MapsKt.mapOf(new Pair[]{TuplesKt.to("notas", TuplesKt.to("notas.json", "notas")), TuplesKt.to("accesos", TuplesKt.to("accesos.json", "accesos")), TuplesKt.to("archivos", TuplesKt.to("archivos.json", "archivos"))});
        Pair par = (Pair) tabla.get(clase);
        if (par == null) {
            throw new IllegalArgumentException("ausente");
        }
        if (!ID.matches(itemId)) {
            throw new IllegalArgumentException("ausente");
        }
        File path = new File(carpeta(context), (String) par.getFirst());
        List<JSONObject> listLeerLista = leerLista(path, (String) par.getSecond());
        List<JSONObject> $this$filter$iv = listLeerLista;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Map tabla2 = tabla;
            JSONObject it = (JSONObject) element$iv$iv;
            if (!Intrinsics.areEqual(it.optString("id"), itemId)) {
                destination$iv$iv.add(element$iv$iv);
            }
            tabla = tabla2;
        }
        List queda = (List) destination$iv$iv;
        if (queda.size() == listLeerLista.size()) {
            throw new IllegalArgumentException("ausente");
        }
        if (Intrinsics.areEqual(clase, "archivos")) {
            new File(datos(context), itemId + ".bin").delete();
        }
        escribirLista(path, (String) par.getSecond(), queda);
    }

    public final void vaciar(Context context) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        File folder = carpeta(context).getCanonicalFile();
        File raiz = userDir(context).getCanonicalFile();
        if (!Intrinsics.areEqual(folder, raiz)) {
            String path = folder.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (kotlin.text.StringsKt.startsWith$default(path, raiz.getPath() + File.separator, false, 2, (Object) null)) {
                if (folder.isDirectory()) {
                    Intrinsics.checkNotNull(folder);
                    FilesKt.deleteRecursively(folder);
                }
                synchronized (lock) {
                    gen++;
                    abierto = false;
                    Unit unit = Unit.INSTANCE;
                }
                return;
            }
        }
        throw new IllegalArgumentException("ruta");
    }

    public final String nombreArchivo(String nombre) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        String base = new File(nombre).getName();
        Regex regex = NOMBRE;
        Intrinsics.checkNotNull(base);
        return kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(regex.replace(base, ""), "\"", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null)).toString(), 180);
    }

    public final String conExtension(String nombre, String original) {
        Intrinsics.checkNotNullParameter(nombre, "nombre");
        Intrinsics.checkNotNullParameter(original, "original");
        String limpio = nombreArchivo(limpiar(nombre, 180));
        String it = FilesKt.getExtension(new File(nombreArchivo(original))).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
        String it2 = kotlin.text.StringsKt.isBlank(it) ? "" : "." + it;
        if (kotlin.text.StringsKt.isBlank(limpio) || !EXT.matches(it2)) {
            return limpio;
        }
        String it3 = FilesKt.getExtension(new File(limpio)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(it3, "toLowerCase(...)");
        if (Intrinsics.areEqual(kotlin.text.StringsKt.isBlank(it3) ? "" : "." + it3, it2)) {
            return limpio;
        }
        String stem = kotlin.text.StringsKt.isBlank(FilesKt.getExtension(new File(limpio))) ? limpio : FilesKt.getNameWithoutExtension(new File(limpio));
        return nombreArchivo(stem + it2);
    }

    private final void exigirAbierto(Context context) {
        if (tieneClave(context) && !abierto) {
            throw new IllegalStateException("cerrado");
        }
    }

    private final String secreto(Context context) throws JSONException {
        String strLeerClave = leerClave(context);
        if (strLeerClave != null) {
            return strLeerClave;
        }
        throw new IllegalArgumentException("clave");
    }

    private final String cifrarJson(String secreto, JSONObject claro) {
        Shop shop = Shop.INSTANCE;
        String string = claro.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return shop.cifrarTextoCon(secreto, string);
    }

    private final JSONObject abrirJson(String secreto, String token) {
        String texto = Shop.INSTANCE.descifrarTextoCon(secreto, token);
        if (texto == null) {
            return null;
        }
        try {
            return new JSONObject(texto);
        } catch (Exception e) {
            return null;
        }
    }

    private final List<JSONObject> leerLista(File path, String clave) {
        try {
            try {
                JSONObject data = new JSONObject(FilesKt.readText(path, Charsets.UTF_8));
                try {
                    JSONArray rows = data.optJSONArray(clave);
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
            } catch (Exception e2) {
                return CollectionsKt.emptyList();
            }
        } catch (Exception e3) {
        }
    }

    private final void escribirLista(File path, String clave, List<? extends JSONObject> rows) throws JSONException {
        File parentFile = path.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        JSONArray array = new JSONArray();
        List<? extends JSONObject> $this$forEach$iv = rows;
        for (Object element$iv : $this$forEach$iv) {
            JSONObject it = (JSONObject) element$iv;
            array.put(it);
        }
        String payload = new JSONObject().put(clave, array).toString(2) + "\n";
        File tmp = new File(path.getParentFile(), path.getName() + ".tmp");
        FilesKt.writeText(tmp, payload, Charsets.UTF_8);
        if (path.exists()) {
            path.delete();
        }
        tmp.renameTo(path);
    }

    private final JSONObject fila(Context context, String archivo, String clave, String itemId) {
        Object obj = null;
        if (!ID.matches(itemId)) {
            return null;
        }
        Iterable $this$firstOrNull$iv = leerLista(new File(carpeta(context), archivo), clave);
        for (Object element$iv : $this$firstOrNull$iv) {
            JSONObject it = (JSONObject) element$iv;
            if (Intrinsics.areEqual(it.optString("id"), itemId)) {
                obj = element$iv;
                break;
            }
        }
        return (JSONObject) obj;
    }

    private final void cambiarFila(File path, String clave, String itemId, String titulo, String token) throws JSONException {
        JSONObject jSONObjectPut;
        String str = itemId;
        if (!ID.matches(str)) {
            throw new IllegalArgumentException("ausente");
        }
        List rows = leerLista(path, clave);
        boolean hallada = false;
        List $this$map$iv = rows;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JSONObject row = (JSONObject) item$iv$iv;
            if (Intrinsics.areEqual(row.optString("id"), str)) {
                hallada = true;
                jSONObjectPut = new JSONObject(row.toString()).put("titulo", titulo).put("token", token).put("modificado", INSTANCE.ahora());
            } else {
                jSONObjectPut = row;
            }
            destination$iv$iv.add(jSONObjectPut);
            str = itemId;
            rows = rows;
        }
        List nueva = (List) destination$iv$iv;
        if (!hallada) {
            throw new IllegalArgumentException("ausente");
        }
        escribirLista(path, clave, nueva);
    }

    static /* synthetic */ long epoch$default(VaultStore vaultStore, JSONObject jSONObject, File file, int i, Object obj) {
        if ((i & 2) != 0) {
            file = null;
        }
        return vaultStore.epoch(jSONObject, file);
    }

    private final long epoch(JSONObject row, File blob) {
        long number;
        Object raw = row.opt("modificado");
        if (raw instanceof Number) {
            number = ((Number) raw).longValue();
        } else if (raw instanceof String) {
            Intrinsics.checkNotNull(raw);
            Long longOrNull = kotlin.text.StringsKt.toLongOrNull(kotlin.text.StringsKt.trim((String) raw).toString());
            number = longOrNull != null ? longOrNull.longValue() : 0L;
        } else {
            number = 0;
        }
        if (number > 0) {
            return number;
        }
        if (blob == null || !blob.isFile()) {
            return 0L;
        }
        return blob.lastModified() / ((long) 1000);
    }

    private final long ahora() {
        return System.currentTimeMillis() / ((long) 1000);
    }

    private final boolean igual(String a, String b) {
        byte[] left = a.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(left, "getBytes(...)");
        byte[] right = b.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(right, "getBytes(...)");
        return left.length == right.length && MessageDigest.isEqual(left, right);
    }
}
