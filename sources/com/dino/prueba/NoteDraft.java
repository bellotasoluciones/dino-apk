package com.dino.prueba;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesScreen.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/dino/prueba/NoteDraft;", "", "id", "", "titulo", "carpeta", "fecha", "contenido", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCarpeta", "()Ljava/lang/String;", "getContenido", "getFecha", "getId", "getTitulo", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class NoteDraft {
    private final String carpeta;
    private final String contenido;
    private final String fecha;
    private final String id;
    private final String titulo;

    public NoteDraft() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ NoteDraft copy$default(NoteDraft noteDraft, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noteDraft.id;
        }
        if ((i & 2) != 0) {
            str2 = noteDraft.titulo;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = noteDraft.carpeta;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = noteDraft.fecha;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = noteDraft.contenido;
        }
        return noteDraft.copy(str, str6, str7, str8, str5);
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
    public final String getCarpeta() {
        return this.carpeta;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContenido() {
        return this.contenido;
    }

    public final NoteDraft copy(String id, String titulo, String carpeta, String fecha, String contenido) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(carpeta, "carpeta");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(contenido, "contenido");
        return new NoteDraft(id, titulo, carpeta, fecha, contenido);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteDraft)) {
            return false;
        }
        NoteDraft noteDraft = (NoteDraft) other;
        return Intrinsics.areEqual(this.id, noteDraft.id) && Intrinsics.areEqual(this.titulo, noteDraft.titulo) && Intrinsics.areEqual(this.carpeta, noteDraft.carpeta) && Intrinsics.areEqual(this.fecha, noteDraft.fecha) && Intrinsics.areEqual(this.contenido, noteDraft.contenido);
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.titulo.hashCode()) * 31) + this.carpeta.hashCode()) * 31) + this.fecha.hashCode()) * 31) + this.contenido.hashCode();
    }

    public String toString() {
        return "NoteDraft(id=" + this.id + ", titulo=" + this.titulo + ", carpeta=" + this.carpeta + ", fecha=" + this.fecha + ", contenido=" + this.contenido + ")";
    }

    public NoteDraft(String id, String titulo, String carpeta, String fecha, String contenido) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(carpeta, "carpeta");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(contenido, "contenido");
        this.id = id;
        this.titulo = titulo;
        this.carpeta = carpeta;
        this.fecha = fecha;
        this.contenido = contenido;
    }

    public /* synthetic */ NoteDraft(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitulo() {
        return this.titulo;
    }

    public final String getCarpeta() {
        return this.carpeta;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final String getContenido() {
        return this.contenido;
    }
}
