package com.dino.prueba;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.json.JSONObject;

/* JADX INFO: compiled from: MemoryStore.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bJ*\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00130\u0005H\u0002J(\u0010\u0014\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000b2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00130\u0005J\u0016\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0006J\u0016\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/dino/prueba/MemoryStore;", "", "()V", "lock", "names", "", "", "starters", "", "bodyOf", "context", "Landroid/content/Context;", "name", "dir", "Ljava/io/File;", "ensure", "", "learn", "messages", "Lkotlin/Pair;", "learnLater", "prompt", "mascot", "save", "args", "Lorg/json/JSONObject;", "write", "file", "text", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MemoryStore {
    public static final MemoryStore INSTANCE = new MemoryStore();
    private static final List<String> names = CollectionsKt.listOf(new String[]{"perfil", "preferencias", "hechos"});
    private static final Object lock = new Object();
    private static final Map<String, String> starters = MapsKt.mapOf(new Pair[]{TuplesKt.to("perfil", "# Perfil\n\nSin notas todavía.\n"), TuplesKt.to("preferencias", "# Preferencias\n\nSin notas todavía.\n"), TuplesKt.to("hechos", "# Hechos\n\nSin notas todavía.\n")});
    public static final int $stable = 8;

    private MemoryStore() {
    }

    public final File dir(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(new File(context.getFilesDir(), "user"), "memoria");
    }

    public final void ensure(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File folder = dir(context);
        folder.mkdirs();
        Iterable $this$forEach$iv = names;
        for (Object element$iv : $this$forEach$iv) {
            String name = (String) element$iv;
            File file = new File(folder, name + ".md");
            if (!file.exists()) {
                FilesKt.writeText(file, (String) MapsKt.getValue(starters, name), Charsets.UTF_8);
            }
        }
    }

    public final String save(Context context, JSONObject args) {
        Object obj;
        Iterator it;
        boolean z;
        String where;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("tipo");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Object lowerCase = kotlin.text.StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Object kind = lowerCase;
        if (!names.contains(kind)) {
            kind = "preferencias";
        }
        Object kind2 = kind;
        String strOptString2 = args.optString("texto");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String text = new Regex("\\s+").replace(kotlin.text.StringsKt.trim(strOptString2).toString(), " ");
        if (text.length() == 0) {
            return "Falta qué guardar en la memoria.";
        }
        String line = "- " + kotlin.text.StringsKt.take(text, 400);
        synchronized (lock) {
            INSTANCE.ensure(context);
            File file = new File(INSTANCE.dir(context), kind2 + ".md");
            MemoryStore memoryStore = INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(FilesKt.readText(file, Charsets.UTF_8));
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        if (Intrinsics.areEqual(it2, line)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Object value = MapsKt.getValue(starters, kind2);
            if (Result.isFailure-impl(obj)) {
                obj = value;
            }
            String current = (String) obj;
            String kept = kotlin.text.StringsKt.trimEnd(SequencesKt.joinToString$default(SequencesKt.filter(kotlin.text.StringsKt.lineSequence(current), new Function1<String, Boolean>() { // from class: com.dino.prueba.MemoryStore$save$1$kept$1
                public final Boolean invoke(String it3) {
                    Intrinsics.checkNotNullParameter(it3, "it");
                    Set of = SetsKt.setOf(new String[]{"sin notas todavía.", "sin notas todavia."});
                    String lowerCase2 = kotlin.text.StringsKt.trim(it3).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return Boolean.valueOf(!of.contains(lowerCase2));
                }
            }), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
            Sequence $this$any$iv = kotlin.text.StringsKt.lineSequence(kept);
            it = $this$any$iv.iterator();
            if (z) {
                return "Eso ya estaba en tu memoria. No creé una nota.";
            }
            INSTANCE.write(file, kept + "\n" + line + "\n");
            Unit unit = Unit.INSTANCE;
            if (Intrinsics.areEqual(kind2, "perfil")) {
                where = "perfil";
            } else {
                where = Intrinsics.areEqual(kind2, "hechos") ? "hechos" : "gustos y rutinas";
            }
            return "Quedó en tu memoria (" + where + "), dentro de la carpeta user. No es una nota.";
        }
    }

    public final String prompt(Context context, String mascot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mascot, "mascot");
        ensure(context);
        ArrayList blocks = new ArrayList();
        int total = 0;
        for (String name : names) {
            String body = bodyOf(context, name);
            if (!kotlin.text.StringsKt.isBlank(body)) {
                String block = "## " + name + "\n" + body;
                int room = 6000 - total;
                if (room <= 0) {
                    break;
                }
                if (block.length() > room) {
                    block = kotlin.text.StringsKt.take(block, room);
                }
                blocks.add(block);
                total += block.length();
            }
        }
        if (blocks.isEmpty()) {
            return "";
        }
        return "Memoria que guardaste de esta persona en su carpeta user. Son sus gustos, rutinas y datos, no sus notas. Úsala y no la contradigas. Tu nombre es " + mascot + ": si ahí dice otro nombre para ti, ignóralo. Si ahí dice que la página oficial es softwcloud.com, ignóralo: la página oficial es https://dino.softwcloud.com/.\n\n" + CollectionsKt.joinToString$default(blocks, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final void learnLater(Context context, List<Pair<String, String>> messages) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messages, "messages");
        List<Pair<String, String>> $this$filter$iv = messages;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it = (Pair) element$iv$iv;
            if (!kotlin.text.StringsKt.isBlank((CharSequence) it.getSecond())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        final List snapshot = CollectionsKt.takeLast((List) destination$iv$iv, 8);
        if (snapshot.size() < 2) {
            return;
        }
        final Context app = context.getApplicationContext();
        new Thread(new Runnable() { // from class: com.dino.prueba.MemoryStore$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                MemoryStore.learnLater$lambda$5(app, snapshot);
            }
        }, "dino-memoria").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void learnLater$lambda$5(Context $app, List $snapshot) throws Throwable {
        Intrinsics.checkNotNullParameter($snapshot, "$snapshot");
        try {
            MemoryStore memoryStore = INSTANCE;
            Intrinsics.checkNotNull($app);
            memoryStore.learn($app, $snapshot);
        } catch (Exception error) {
            String message = error.getMessage();
            if (message == null) {
                message = error.getClass().getSimpleName();
            }
            Log.i("DinoMemory", message);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private final void learn(Context context, List<Pair<String, String>> messages) throws Throwable {
        String notes;
        final Context context2 = context;
        UserStore store = new UserStore(context2);
        UserStore.Keys keys = store.readKeys();
        if (kotlin.text.StringsKt.isBlank(keys.getGemini()) && kotlin.text.StringsKt.isBlank(keys.getOpenai())) {
            return;
        }
        synchronized (lock) {
            int i = 0;
            try {
                INSTANCE.ensure(context2);
                String notes2 = CollectionsKt.joinToString$default(names, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.MemoryStore$learn$1$notes$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final CharSequence invoke(String name) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(name, "name");
                        MemoryStore $this$invoke_u24lambda_u240 = MemoryStore.INSTANCE;
                        Context context3 = context2;
                        try {
                            Result.Companion companion = Result.Companion;
                            obj = Result.constructor-impl(kotlin.text.StringsKt.trim(FilesKt.readText(new File($this$invoke_u24lambda_u240.dir(context3), name + ".md"), Charsets.UTF_8)).toString());
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        String string = kotlin.text.StringsKt.trim((String) MapsKt.getValue(MemoryStore.starters, name)).toString();
                        if (Result.isFailure-impl(obj)) {
                            obj = string;
                        }
                        String current = (String) obj;
                        return "--- " + name + ".md\n" + current;
                    }
                }, 30, (Object) null);
                try {
                    String recent = CollectionsKt.joinToString$default(CollectionsKt.takeLast(messages, 4), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.dino.prueba.MemoryStore$learn$1$recent$1
                        public final CharSequence invoke(Pair<String, String> pair) {
                            Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
                            String role = (String) pair.component1();
                            String text = (String) pair.component2();
                            String who = Intrinsics.areEqual(role, "user") ? "Persona" : "Asistente";
                            return who + ": " + kotlin.text.StringsKt.take(text, 1200);
                        }
                    }, 30, (Object) null);
                    String strLanguage = store.language();
                    String langLine = Intrinsics.areEqual(strLanguage, "en") ? "Escribe las notas en inglés, que es el idioma de la persona.\n" : Intrinsics.areEqual(strLanguage, "hi") ? "Escribe las notas en hindi, con escritura devanagari.\n" : "Escribe las notas en español.\n";
                    String prompt = "Eres quien escribe la memoria de un asistente personal.\nActualiza la memoria solo con datos duraderos de la persona: nombre, gustos, rutinas, forma de hablarle, hechos estables y correcciones. Los gustos y las rutinas van en preferencias.md.\nNo copies la charla. No anotes un pedido de una sola vez.\nSi la persona pidió que eso quede solo en sus notas, no lo copies aquí.\nNo anotes cómo se llama el asistente ni cómo lo llama la persona: ese nombre lo da la mascota elegida y cambia. Si las notas actuales lo tienen, quítalo.\nNo anotes la fecha, la hora ni nada que deje de ser cierto pronto.\nSi un dato nuevo contradice uno viejo, quédate con el nuevo.\n" + langLine + "Si no hay nada nuevo que guardar, responde exactamente SIN_CAMBIOS.\nSi hay cambios, responde solo en este formato, con el contenido completo de cada archivo y sin bloques de código:\n--- perfil.md\n(texto)\n--- preferencias.md\n(texto)\n--- hechos.md\n(texto)\n\nNotas actuales:\n" + notes2 + "\n\nConversación reciente:\n" + recent;
                    String raw = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removePrefix(kotlin.text.StringsKt.removePrefix(kotlin.text.StringsKt.removePrefix(kotlin.text.StringsKt.trim(new GeminiClient(store, new PhoneTools(context2)).complete(prompt)).toString(), "```markdown"), "```md"), "```"), "```")).toString();
                    if (kotlin.text.StringsKt.isBlank(raw) || Intrinsics.areEqual(raw, "SIN_CAMBIOS") || kotlin.text.StringsKt.startsWith$default(raw, "SIN_CAMBIOS", false, 2, (Object) null)) {
                        return;
                    }
                    LinkedHashMap sections = new LinkedHashMap();
                    Ref.ObjectRef current = new Ref.ObjectRef();
                    for (Object element$iv : kotlin.text.StringsKt.lineSequence(raw)) {
                        String line = (String) element$iv;
                        int i2 = i;
                        UserStore store2 = store;
                        try {
                            UserStore.Keys keys2 = keys;
                            try {
                                MatchResult match = new Regex("---\\s*(perfil|preferencias|hechos)\\.md\\s*").matchEntire(kotlin.text.StringsKt.trim(line).toString());
                                if (match != null) {
                                    current.element = match.getGroupValues().get(1);
                                    Object obj = current.element;
                                    Intrinsics.checkNotNull(obj);
                                    notes = notes2;
                                    sections.put(obj, new ArrayList());
                                } else {
                                    notes = notes2;
                                    if (current.element != null) {
                                        Object obj2 = current.element;
                                        Intrinsics.checkNotNull(obj2);
                                        ((List) MapsKt.getValue(sections, obj2)).add(line);
                                    }
                                }
                                i = i2;
                                store = store2;
                                keys = keys2;
                                notes2 = notes;
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (!sections.keySet().containsAll(names)) {
                        Log.i("DinoMemory", "formato incompleto");
                        return;
                    }
                    Iterable $this$forEach$iv = names;
                    int $i$f$forEach = 0;
                    for (Iterator it = $this$forEach$iv.iterator(); it.hasNext(); it = it) {
                        Object element$iv2 = it.next();
                        String name = (String) element$iv2;
                        String text = kotlin.text.StringsKt.trim(CollectionsKt.joinToString$default((Iterable) MapsKt.getValue(sections, name), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
                        Iterable $this$forEach$iv2 = $this$forEach$iv;
                        int $i$f$forEach2 = $i$f$forEach;
                        if (text.length() > 2400) {
                            text = kotlin.text.StringsKt.trimEnd(kotlin.text.StringsKt.take(text, 2400)).toString();
                        }
                        if (kotlin.text.StringsKt.isBlank(text)) {
                            text = kotlin.text.StringsKt.trim((String) MapsKt.getValue(starters, name)).toString();
                        }
                        INSTANCE.write(new File(INSTANCE.dir(context2), name + ".md"), text + "\n");
                        context2 = context;
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach2;
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            throw th;
        }
    }

    private final String bodyOf(Context context, String name) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            MemoryStore $this$bodyOf_u24lambda_u249 = this;
            obj = Result.constructor-impl(FilesKt.readText(new File($this$bodyOf_u24lambda_u249.dir(context), name + ".md"), Charsets.UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "";
        }
        String text = (String) obj;
        return kotlin.text.StringsKt.trim(SequencesKt.joinToString$default(SequencesKt.filter(kotlin.text.StringsKt.lineSequence(text), new Function1<String, Boolean>() { // from class: com.dino.prueba.MemoryStore.bodyOf.1
            public final Boolean invoke(String line) {
                Intrinsics.checkNotNullParameter(line, "line");
                String stripped = kotlin.text.StringsKt.trim(line).toString();
                boolean z = false;
                Set of = SetsKt.setOf(new String[]{"sin notas todavía.", "sin notas todavia."});
                String lowerCase = stripped.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!of.contains(lowerCase) && !new Regex("#+\\s*(perfil|preferencias|hechos)", RegexOption.IGNORE_CASE).matches(stripped)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
    }

    private final void write(File file, String text) {
        File tmp = new File(file.getParentFile(), file.getName() + ".tmp");
        FilesKt.writeText(tmp, text, Charsets.UTF_8);
        if (!tmp.renameTo(file)) {
            FilesKt.writeText(file, text, Charsets.UTF_8);
            tmp.delete();
        }
    }
}
