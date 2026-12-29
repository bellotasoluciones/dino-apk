package com.dino.prueba;

import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b0\n¢\u0006\u0002\u0010\rR#\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/dino/prueba/Mesh;", "", "verts", "Ljava/nio/FloatBuffer;", "indices", "Ljava/nio/ShortBuffer;", "count", "", "stride", "attrs", "", "Lkotlin/Pair;", "", "(Ljava/nio/FloatBuffer;Ljava/nio/ShortBuffer;IILjava/util/List;)V", "getAttrs", "()Ljava/util/List;", "getCount", "()I", "getIndices", "()Ljava/nio/ShortBuffer;", "getStride", "getVerts", "()Ljava/nio/FloatBuffer;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class Mesh {
    private final List<Pair<String, Integer>> attrs;
    private final int count;
    private final ShortBuffer indices;
    private final int stride;
    private final FloatBuffer verts;

    public Mesh(FloatBuffer verts, ShortBuffer indices, int count, int stride, List<Pair<String, Integer>> list) {
        Intrinsics.checkNotNullParameter(verts, "verts");
        Intrinsics.checkNotNullParameter(indices, "indices");
        Intrinsics.checkNotNullParameter(list, "attrs");
        this.verts = verts;
        this.indices = indices;
        this.count = count;
        this.stride = stride;
        this.attrs = list;
    }

    public final List<Pair<String, Integer>> getAttrs() {
        return this.attrs;
    }

    public final int getCount() {
        return this.count;
    }

    public final ShortBuffer getIndices() {
        return this.indices;
    }

    public final int getStride() {
        return this.stride;
    }

    public final FloatBuffer getVerts() {
        return this.verts;
    }
}
