package com.dino.prueba;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppUpdater.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/dino/prueba/UpdateNote;", "", "version", "", "fecha", "titulo", "cambios", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCambios", "()Ljava/util/List;", "getFecha", "()Ljava/lang/String;", "getTitulo", "getVersion", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UpdateNote {
    public static final int $stable = 8;
    private final List<String> cambios;
    private final String fecha;
    private final String titulo;
    private final String version;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateNote copy$default(UpdateNote updateNote, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateNote.version;
        }
        if ((i & 2) != 0) {
            str2 = updateNote.fecha;
        }
        if ((i & 4) != 0) {
            str3 = updateNote.titulo;
        }
        if ((i & 8) != 0) {
            list = updateNote.cambios;
        }
        return updateNote.copy(str, str2, str3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitulo() {
        return this.titulo;
    }

    public final List<String> component4() {
        return this.cambios;
    }

    public final UpdateNote copy(String version, String fecha, String titulo, List<String> cambios) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(cambios, "cambios");
        return new UpdateNote(version, fecha, titulo, cambios);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateNote)) {
            return false;
        }
        UpdateNote updateNote = (UpdateNote) other;
        return Intrinsics.areEqual(this.version, updateNote.version) && Intrinsics.areEqual(this.fecha, updateNote.fecha) && Intrinsics.areEqual(this.titulo, updateNote.titulo) && Intrinsics.areEqual(this.cambios, updateNote.cambios);
    }

    public int hashCode() {
        return (((((this.version.hashCode() * 31) + this.fecha.hashCode()) * 31) + this.titulo.hashCode()) * 31) + this.cambios.hashCode();
    }

    public String toString() {
        return "UpdateNote(version=" + this.version + ", fecha=" + this.fecha + ", titulo=" + this.titulo + ", cambios=" + this.cambios + ")";
    }

    public UpdateNote(String version, String fecha, String titulo, List<String> list) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(titulo, "titulo");
        Intrinsics.checkNotNullParameter(list, "cambios");
        this.version = version;
        this.fecha = fecha;
        this.titulo = titulo;
        this.cambios = list;
    }

    public final String getVersion() {
        return this.version;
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
}
