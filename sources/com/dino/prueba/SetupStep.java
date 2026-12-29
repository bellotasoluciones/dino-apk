package com.dino.prueba;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Setup.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/dino/prueba/SetupStep;", "", "(Ljava/lang/String;I)V", "Idioma", "Mascota", "Proveedor", "Claves", "Permisos", "Registro", "Terminos", "Bienvenida", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
enum SetupStep {
    Idioma,
    Mascota,
    Proveedor,
    Claves,
    Permisos,
    Registro,
    Terminos,
    Bienvenida;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<SetupStep> getEntries() {
        return $ENTRIES;
    }
}
