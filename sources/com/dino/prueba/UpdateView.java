package com.dino.prueba;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppUpdater.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0097\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u00102\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00067"}, d2 = {"Lcom/dino/prueba/UpdateView;", "", "local", "", "remota", "estado", "sistema", "disponible", "", "alDia", "apkUrl", "fecha", "titulo", "cambios", "", "nota", "historial", "Lcom/dino/prueba/UpdateNote;", "error", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getAlDia", "()Z", "getApkUrl", "()Ljava/lang/String;", "getCambios", "()Ljava/util/List;", "getDisponible", "getError", "getEstado", "getFecha", "getHistorial", "getLocal", "getNota", "getRemota", "getSistema", "getTitulo", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UpdateView {
    public static final int $stable = 8;
    private final boolean alDia;
    private final String apkUrl;
    private final List<String> cambios;
    private final boolean disponible;
    private final String error;
    private final String estado;
    private final String fecha;
    private final List<UpdateNote> historial;
    private final String local;
    private final String nota;
    private final String remota;
    private final String sistema;
    private final String titulo;

    public UpdateView() {
        this(null, null, null, null, false, false, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocal() {
        return this.local;
    }

    public final List<String> component10() {
        return this.cambios;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNota() {
        return this.nota;
    }

    public final List<UpdateNote> component12() {
        return this.historial;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRemota() {
        return this.remota;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEstado() {
        return this.estado;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSistema() {
        return this.sistema;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getDisponible() {
        return this.disponible;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getAlDia() {
        return this.alDia;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getApkUrl() {
        return this.apkUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitulo() {
        return this.titulo;
    }

    public final UpdateView copy(String local, String remota, String estado, String sistema, boolean disponible, boolean alDia, String apkUrl, String fecha, String titulo, List<String> cambios, String nota, List<UpdateNote> historial, String error) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remota, "remota");
        Intrinsics.checkNotNullParameter(estado, "estado");
        Intrinsics.checkNotNullParameter(sistema, "sistema");
        Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(cambios, "cambios");
        Intrinsics.checkNotNullParameter(nota, "nota");
        Intrinsics.checkNotNullParameter(historial, "historial");
        Intrinsics.checkNotNullParameter(error, "error");
        return new UpdateView(local, remota, estado, sistema, disponible, alDia, apkUrl, fecha, titulo, cambios, nota, historial, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateView)) {
            return false;
        }
        UpdateView updateView = (UpdateView) other;
        return Intrinsics.areEqual(this.local, updateView.local) && Intrinsics.areEqual(this.remota, updateView.remota) && Intrinsics.areEqual(this.estado, updateView.estado) && Intrinsics.areEqual(this.sistema, updateView.sistema) && this.disponible == updateView.disponible && this.alDia == updateView.alDia && Intrinsics.areEqual(this.apkUrl, updateView.apkUrl) && Intrinsics.areEqual(this.fecha, updateView.fecha) && Intrinsics.areEqual(this.titulo, updateView.titulo) && Intrinsics.areEqual(this.cambios, updateView.cambios) && Intrinsics.areEqual(this.nota, updateView.nota) && Intrinsics.areEqual(this.historial, updateView.historial) && Intrinsics.areEqual(this.error, updateView.error);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.local.hashCode() * 31) + this.remota.hashCode()) * 31) + this.estado.hashCode()) * 31) + this.sistema.hashCode()) * 31) + Boolean.hashCode(this.disponible)) * 31) + Boolean.hashCode(this.alDia)) * 31) + this.apkUrl.hashCode()) * 31) + this.fecha.hashCode()) * 31) + this.titulo.hashCode()) * 31) + this.cambios.hashCode()) * 31) + this.nota.hashCode()) * 31) + this.historial.hashCode()) * 31) + this.error.hashCode();
    }

    public String toString() {
        return "UpdateView(local=" + this.local + ", remota=" + this.remota + ", estado=" + this.estado + ", sistema=" + this.sistema + ", disponible=" + this.disponible + ", alDia=" + this.alDia + ", apkUrl=" + this.apkUrl + ", fecha=" + this.fecha + ", titulo=" + this.titulo + ", cambios=" + this.cambios + ", nota=" + this.nota + ", historial=" + this.historial + ", error=" + this.error + ")";
    }

    public UpdateView(String local, String remota, String estado, String sistema, boolean disponible, boolean alDia, String apkUrl, String fecha, String titulo, List<String> list, String nota, List<UpdateNote> list2, String error) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remota, "remota");
        Intrinsics.checkNotNullParameter(estado, "estado");
        Intrinsics.checkNotNullParameter(sistema, "sistema");
        Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(list, "cambios");
        Intrinsics.checkNotNullParameter(nota, "nota");
        Intrinsics.checkNotNullParameter(list2, "historial");
        Intrinsics.checkNotNullParameter(error, "error");
        this.local = local;
        this.remota = remota;
        this.estado = estado;
        this.sistema = sistema;
        this.disponible = disponible;
        this.alDia = alDia;
        this.apkUrl = apkUrl;
        this.fecha = fecha;
        this.titulo = titulo;
        this.cambios = list;
        this.nota = nota;
        this.historial = list2;
        this.error = error;
    }

    public /* synthetic */ UpdateView(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, String str6, String str7, List list, String str8, List list2, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? false : z, (i & 32) != 0 ? true : z2, (i & 64) != 0 ? "" : str5, (i & 128) != 0 ? "" : str6, (i & 256) != 0 ? "" : str7, (i & 512) != 0 ? CollectionsKt.emptyList() : list, (i & 1024) != 0 ? "" : str8, (i & 2048) != 0 ? CollectionsKt.emptyList() : list2, (i & 4096) == 0 ? str9 : "");
    }

    public final String getLocal() {
        return this.local;
    }

    public final String getRemota() {
        return this.remota;
    }

    public final String getEstado() {
        return this.estado;
    }

    public final String getSistema() {
        return this.sistema;
    }

    public final boolean getDisponible() {
        return this.disponible;
    }

    public final boolean getAlDia() {
        return this.alDia;
    }

    public final String getApkUrl() {
        return this.apkUrl;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final String getTitulo() {
        return this.titulo;
    }

    public final List<String> getCambios() {
        return this.cambios;
    }

    public final String getNota() {
        return this.nota;
    }

    public final List<UpdateNote> getHistorial() {
        return this.historial;
    }

    public final String getError() {
        return this.error;
    }
}
