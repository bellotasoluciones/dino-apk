package com.dino.prueba;

import android.opengl.GLES30;
import java.nio.Buffer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AtlasOrb.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u000e\u001a\u00020\u000bJ\u001e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0019J\u0016\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0019J\u0016\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/dino/prueba/Program;", "", "vertex", "", "fragment", "(Ljava/lang/String;Ljava/lang/String;)V", "id", "", "getId", "()I", "bind", "", "mesh", "Lcom/dino/prueba/Mesh;", "delete", "draw", "mode", "count", "drawIndexed", "unbind", "uniform1", "name", "value", "", "uniform3", "", "uniform3v", "uniformMat", "use", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class Program {
    private final int id;

    public Program(String vertex, String fragment) {
        Intrinsics.checkNotNullParameter(vertex, "vertex");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.id = AtlasOrbKt.link(vertex, fragment);
    }

    public final int getId() {
        return this.id;
    }

    public final void use() {
        GLES30.glUseProgram(this.id);
    }

    public final void uniform1(String name, float value) {
        Intrinsics.checkNotNullParameter(name, "name");
        GLES30.glUniform1f(GLES30.glGetUniformLocation(this.id, name), value);
    }

    public final void uniform3(String name, float[] value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        GLES30.glUniform3f(GLES30.glGetUniformLocation(this.id, name), value[0], value[1], value[2]);
    }

    public final void uniform3v(String name, float[] value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        uniform3(name, value);
    }

    public final void uniformMat(String name, float[] value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        GLES30.glUniformMatrix4fv(GLES30.glGetUniformLocation(this.id, name), 1, false, value, 0);
    }

    public final void draw(Mesh mesh, int mode, int count) {
        Intrinsics.checkNotNullParameter(mesh, "mesh");
        bind(mesh);
        GLES30.glDrawArrays(mode, 0, count);
        unbind(mesh);
    }

    public final void drawIndexed(Mesh mesh) {
        Intrinsics.checkNotNullParameter(mesh, "mesh");
        bind(mesh);
        mesh.getIndices().position(0);
        GLES30.glDrawElements(4, mesh.getCount(), 5123, mesh.getIndices());
        unbind(mesh);
    }

    public final void delete() {
        GLES30.glDeleteProgram(this.id);
    }

    private final void bind(Mesh mesh) {
        mesh.getVerts().position(0);
        int offset = 0;
        for (Pair<String, Integer> pair : mesh.getAttrs()) {
            String name = (String) pair.component1();
            int size = ((Number) pair.component2()).intValue();
            int loc = GLES30.glGetAttribLocation(this.id, name);
            if (loc >= 0) {
                mesh.getVerts().position(offset);
                GLES30.glEnableVertexAttribArray(loc);
                GLES30.glVertexAttribPointer(loc, size, 5126, false, mesh.getStride() * 4, (Buffer) mesh.getVerts());
            }
            offset += size;
        }
    }

    private final void unbind(Mesh mesh) {
        Iterator<Pair<String, Integer>> it = mesh.getAttrs().iterator();
        while (it.hasNext()) {
            String name = (String) it.next().component1();
            int loc = GLES30.glGetAttribLocation(this.id, name);
            if (loc >= 0) {
                GLES30.glDisableVertexAttribArray(loc);
            }
        }
    }
}
