package com.dino.prueba;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.SortedMap;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: OfficeFiles.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001UB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0018\u0010!\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\bH\u0002J\u001e\u0010#\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bJ\u0010\u0010&\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u000bH\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010,\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u0004H\u0002J\u0012\u0010.\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0010H\u0002J\u000e\u00101\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u00102\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u00103\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020\bH\u0002J\u0010\u00106\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u00107\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0016\u00108\u001a\u00020\b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\b0:H\u0002J\u0010\u0010;\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001fH\u0002J\u0010\u0010<\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010=\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010>\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u0004J\u0010\u0010@\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J$\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040B2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u0004H\u0002J\u0010\u0010D\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001e\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u00102\u0006\u0010G\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bJ\u0010\u0010H\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010I\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0002J\u0010\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\bH\u0002J\u0016\u0010M\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010L\u001a\u00020\bJ\u0016\u0010N\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\bJ\u0018\u0010O\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0018\u0010P\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0018\u0010Q\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0010\u0010R\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010S\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0010\u0010T\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/dino/prueba/OfficeFiles;", "", "()V", "READ_CHARS", "", "WRITE_CHARS", "blockedWrite", "", "", "seen", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "textExt", "analyze", "file", "Ljava/io/File;", "part", "colIndex", "letters", "colName", "index", "consider", "", "needle", "mode", "hits", "", "decodeXml", "text", "deflate", "", "data", "details", "kind", "edit", "find", "replace", "extract", "Lcom/dino/prueba/OfficeFiles$Found;", "format", "bytes", "fresh", "", "indexOf", "from", "inflate", "listFolder", "dir", "needsEyes", "oldOffice", "opendoc", "pdfEscape", "line", "pdfFound", "pdfOperators", "pdfStream", "lines", "", "pdfText", "pptx", "read", "start", "limit", "readDocx", "readPdfString", "Lkotlin/Pair;", "open", "readPlain", "search", "root", "query", "stamp", "stripLineNumbers", "content", "stripTags", "raw", "write", "writeDocx", "writePdf", "writePptx", "writeXlsx", "xlsx", "xmlEscape", "zipList", "Found", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OfficeFiles {
    private static final int READ_CHARS = 80000;
    private static final int WRITE_CHARS = 200000;
    public static final OfficeFiles INSTANCE = new OfficeFiles();
    private static final HashMap<String, Long> seen = new HashMap<>();
    private static final Set<String> textExt = SetsKt.setOf(new String[]{"txt", "md", "markdown", "log", "csv", "tsv", "json", "xml", "html", "htm", "yaml", "yml", "ini", "cfg", "conf", "py", "js", "ts", "kt", "java", "c", "h", "cpp", "cs", "go", "rs", "rb", "php", "swift", "sh", "bat", "css", "sql", "rtf"});
    private static final Set<String> blockedWrite = SetsKt.setOf(new String[]{"apk", "exe", "so", "dex", "jpg", "jpeg", "png", "gif", "webp", "mp3", "mp4", "m4a", "wav", "zip", "rar", "7z", "doc", "xls", "ppt"});
    public static final int $stable = 8;

    private OfficeFiles() {
    }

    public final String read(File file, int start, int limit) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.exists()) {
            return "No existe: " + file.getAbsolutePath();
        }
        if (file.isDirectory()) {
            return listFolder(file);
        }
        try {
            String text = readPlain(file);
            stamp(file);
            List lines = kotlin.text.StringsKt.split$default(text, new char[]{'\n'}, false, 0, 6, (Object) null);
            int begin = RangesKt.coerceAtLeast(start, 1);
            int count = RangesKt.coerceIn(limit, 1, 400);
            List chunk = CollectionsKt.take(CollectionsKt.drop(lines, begin - 1), count);
            boolean more = (begin + (-1)) + chunk.size() < lines.size();
            List $this$mapIndexed$iv = chunk;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int index$iv$iv = 0;
            for (Object item$iv$iv : $this$mapIndexed$iv) {
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String text2 = text;
                String line = (String) item$iv$iv;
                destination$iv$iv.add((begin + index$iv$iv) + "|" + line);
                index$iv$iv = index$iv$iv2;
                text = text2;
                lines = lines;
            }
            String shown = CollectionsKt.joinToString$default((List) destination$iv$iv, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            String cut = shown.length() > READ_CHARS ? kotlin.text.StringsKt.take(shown, READ_CHARS) : shown;
            StringBuilder $this$read_u24lambda_u241 = new StringBuilder();
            $this$read_u24lambda_u241.append("Archivo: " + file.getAbsolutePath() + "\n");
            $this$read_u24lambda_u241.append("Las líneas van numeradas. Esos números no son del archivo.\n");
            if (more || shown.length() > READ_CHARS) {
                $this$read_u24lambda_u241.append("Hay más. Vuelve a leer con un inicio más alto.\n");
            }
            String note = $this$read_u24lambda_u241.toString();
            Intrinsics.checkNotNullExpressionValue(note, "toString(...)");
            return note + cut;
        } catch (IllegalArgumentException error) {
            String message = error.getMessage();
            return message == null ? "No pude leer " + file.getName() : message;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0105  */
    /* JADX WARN: Code duplicated, block: B:79:0x0108  */
    public final String write(File file, String raw) {
        String latin;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(raw, "raw");
        String content = stripLineNumbers(raw);
        if (kotlin.text.StringsKt.isBlank(content)) {
            return "El contenido llegó vacío. No borro el archivo.";
        }
        if (content.length() > WRITE_CHARS) {
            return "El texto es demasiado largo para guardarlo de una vez.";
        }
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String ext = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (Intrinsics.areEqual(ext, "doc")) {
            return "Usa una ruta .docx. No abras Word.";
        }
        if (Intrinsics.areEqual(ext, "xls")) {
            return "Usa una ruta .xlsx.";
        }
        if (Intrinsics.areEqual(ext, "ppt")) {
            return "Usa una ruta .pptx.";
        }
        if (blockedWrite.contains(ext)) {
            return "Ese tipo no se escribe así. Para mirarlo usa analizar_archivo.";
        }
        if (file.exists() && !file.isFile()) {
            return "Esa ruta no es un archivo.";
        }
        if (file.exists() && !fresh(file)) {
            return "Ese archivo ya existe. Léelo con leer_archivo y después escribe el contenido completo, o cambia solo un trozo con editar_archivo.";
        }
        boolean existed = file.exists();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        switch (ext) {
            case "pdf":
                writePdf(file, content);
                break;
            case "docx":
                writeDocx(file, content);
                break;
            case "pptx":
                writePptx(file, content);
                break;
            case "xlsx":
                writeXlsx(file, content);
                break;
            default:
                FilesKt.writeText(file, content, Charsets.UTF_8);
                break;
        }
        stamp(file);
        String verb = existed ? "Reemplacé" : "Creé";
        if (Intrinsics.areEqual(ext, "pdf")) {
            String $this$any$iv = content;
            boolean z = false;
            for (int i = 0; i < $this$any$iv.length(); i++) {
                char element$iv = $this$any$iv.charAt(i);
                char it = element$iv > 255 ? (char) 1 : (char) 0;
                if (it != 0) {
                    z = true;
                    if (z) {
                        latin = " El PDF usa letras latinas: los signos que no caben quedaron como ?.";
                    } else {
                        latin = "";
                    }
                }
            }
            if (z) {
                latin = " El PDF usa letras latinas: los signos que no caben quedaron como ?.";
            } else {
                latin = "";
            }
        } else {
            latin = "";
        }
        return verb + " " + file.getAbsolutePath() + ". Ya quedó guardado. No lo vuelvas a guardar." + latin;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    public final String edit(File file, String find, String replace) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(find, "find");
        Intrinsics.checkNotNullParameter(replace, "replace");
        if (find.length() == 0) {
            return "Falta el texto que hay que buscar.";
        }
        if (!file.isFile()) {
            return "No existe: " + file.getAbsolutePath();
        }
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String ext = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        try {
            String text = readPlain(file);
            int count = kotlin.text.StringsKt.split$default(text, new String[]{find}, false, 0, 6, (Object) null).size() - 1;
            if (count == 0) {
                return "No encontré ese texto exacto. Lee el archivo y copia el trozo tal cual, sin los números de línea.";
            }
            if (count > 1) {
                return "Ese texto aparece " + count + " veces. Incluye más contexto para que sea único.";
            }
            String next = kotlin.text.StringsKt.replaceFirst$default(text, find, replace, false, 4, (Object) null);
            switch (ext) {
                case "pdf":
                    writePdf(file, next);
                    break;
                case "docx":
                    writeDocx(file, next);
                    break;
                case "pptx":
                    writePptx(file, next);
                    break;
                case "xlsx":
                    writeXlsx(file, next);
                    break;
                default:
                    FilesKt.writeText(file, next, Charsets.UTF_8);
                    break;
            }
            stamp(file);
            String extra = Intrinsics.areEqual(ext, "pdf") ? " El PDF quedó como texto, sin el diseño original." : "";
            return "Cambié el trozo en " + file.getAbsolutePath() + "." + extra;
        } catch (IllegalArgumentException error) {
            String message = error.getMessage();
            return message == null ? "No pude leer " + file.getName() : message;
        }
    }

    public final String search(File root, String query, String mode) {
        int i;
        long deadline;
        char c;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mode, "mode");
        String str = mode;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "nombre";
        }
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String kind = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(kind, "toLowerCase(...)");
        if (Intrinsics.areEqual(kind, "carpeta")) {
            return listFolder(root);
        }
        String needle = kotlin.text.StringsKt.trim(query).toString();
        if (needle.length() < 2) {
            return "El texto de búsqueda es muy corto.";
        }
        if (!root.exists()) {
            return "No existe: " + root.getAbsolutePath();
        }
        ArrayList hits = new ArrayList();
        long deadline2 = System.currentTimeMillis() + ((long) 6000);
        int seenCount = 0;
        Collection arrayDeque = new ArrayDeque();
        if (root.isFile()) {
            consider(root, needle, kind, hits);
        } else {
            arrayDeque.add(root);
        }
        while ((!arrayDeque.isEmpty()) && hits.size() < 40 && seenCount < 4000 && System.currentTimeMillis() < deadline2) {
            File dir = (File) arrayDeque.removeFirst();
            File[] children = dir.listFiles();
            if (children != null) {
                int length = children.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        File child = children[i2];
                        seenCount++;
                        if (child.isDirectory()) {
                            i = length;
                            deadline = deadline2;
                            if (!kotlin.text.StringsKt.equals(child.getName(), "Android", true) || !Intrinsics.areEqual(dir, root)) {
                                String name = child.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                c = 2;
                                if (!kotlin.text.StringsKt.startsWith$default(name, ".", false, 2, (Object) null)) {
                                    Intrinsics.checkNotNull(child);
                                    arrayDeque.add(child);
                                }
                            }
                            i2++;
                            length = i;
                            deadline2 = deadline;
                        } else {
                            i = length;
                            deadline = deadline2;
                            c = 2;
                            Intrinsics.checkNotNull(child);
                            consider(child, needle, kind, hits);
                        }
                        if (hits.size() >= 40) {
                            deadline2 = deadline;
                            break;
                        }
                        i2++;
                        length = i;
                        deadline2 = deadline;
                    } else {
                        deadline2 = deadline2;
                        break;
                    }
                }
            }
        }
        if (hits.isEmpty()) {
            return "No encontré \"" + needle + "\" en " + root.getAbsolutePath() + ".";
        }
        return "Encontré " + hits.size() + " en " + root.getAbsolutePath() + ":\n" + CollectionsKt.joinToString$default(hits, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final String analyze(File file, int part) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (!file.exists()) {
            return "No existe: " + file.getAbsolutePath();
        }
        if (file.isDirectory()) {
            return listFolder(file);
        }
        stamp(file);
        Found found = extract(file);
        String text = found.getText();
        int parts = RangesKt.coerceAtLeast((text.length() + 12000) - 1, 12000) / 12000;
        int safeParts = text.length() == 0 ? 1 : parts;
        int index = RangesKt.coerceIn(part, 1, safeParts);
        String chunk = text.length() == 0 ? "" : kotlin.text.StringsKt.take(kotlin.text.StringsKt.drop(text, (index - 1) * 12000), 12000);
        StringBuilder $this$analyze_u24lambda_u244 = new StringBuilder();
        $this$analyze_u24lambda_u244.append("Archivo: " + file.getAbsolutePath() + "\n");
        int safeParts2 = safeParts;
        $this$analyze_u24lambda_u244.append("Tipo: " + found.getDetails() + ". Peso: " + INSTANCE.format(file.length()) + ".\n");
        if (!kotlin.text.StringsKt.isBlank(found.getNote())) {
            $this$analyze_u24lambda_u244.append(found.getNote()).append('\n');
        }
        if (!kotlin.text.StringsKt.isBlank(chunk)) {
            String label = safeParts2 > 1 ? "contenido (parte " + index + " de " + safeParts2 + ")" : "contenido";
            $this$analyze_u24lambda_u244.append("--- " + label + " ---\n");
            $this$analyze_u24lambda_u244.append(chunk);
            if (index < safeParts2) {
                $this$analyze_u24lambda_u244.append("\n\nHay más. Llama analizar_archivo con parte " + (index + 1) + ".");
            }
        } else if (!found.getLook()) {
            $this$analyze_u24lambda_u244.append("No tiene texto que se pueda sacar.");
        }
        $this$analyze_u24lambda_u244.append("\nResponde con lo que dice aquí. No inventes lo que no aparece.");
        String string = $this$analyze_u24lambda_u244.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean needsEyes(File file) {
        Object obj;
        Intrinsics.checkNotNullParameter(file, "file");
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String ext = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (SetsKt.setOf(new String[]{"png", "jpg", "jpeg", "webp", "gif", "bmp"}).contains(ext)) {
            return true;
        }
        if (!Intrinsics.areEqual(ext, "pdf")) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            OfficeFiles $this$needsEyes_u24lambda_u245 = this;
            obj = Result.constructor-impl($this$needsEyes_u24lambda_u245.pdfText(FilesKt.readBytes(file)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "";
        }
        String text = (String) obj;
        return text.length() < 40;
    }

    /* JADX INFO: compiled from: OfficeFiles.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/dino/prueba/OfficeFiles$Found;", "", "details", "", "text", "note", "look", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDetails", "()Ljava/lang/String;", "getLook", "()Z", "getNote", "getText", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final /* data */ class Found {
        private final String details;
        private final boolean look;
        private final String note;
        private final String text;

        public static /* synthetic */ Found copy$default(Found found, String str, String str2, String str3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = found.details;
            }
            if ((i & 2) != 0) {
                str2 = found.text;
            }
            if ((i & 4) != 0) {
                str3 = found.note;
            }
            if ((i & 8) != 0) {
                z = found.look;
            }
            return found.copy(str, str2, str3, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDetails() {
            return this.details;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getLook() {
            return this.look;
        }

        public final Found copy(String details, String text, String note, boolean look) {
            Intrinsics.checkNotNullParameter(details, "details");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(note, "note");
            return new Found(details, text, note, look);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Found)) {
                return false;
            }
            Found found = (Found) other;
            return Intrinsics.areEqual(this.details, found.details) && Intrinsics.areEqual(this.text, found.text) && Intrinsics.areEqual(this.note, found.note) && this.look == found.look;
        }

        public int hashCode() {
            return (((((this.details.hashCode() * 31) + this.text.hashCode()) * 31) + this.note.hashCode()) * 31) + Boolean.hashCode(this.look);
        }

        public String toString() {
            return "Found(details=" + this.details + ", text=" + this.text + ", note=" + this.note + ", look=" + this.look + ")";
        }

        public Found(String details, String text, String note, boolean look) {
            Intrinsics.checkNotNullParameter(details, "details");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(note, "note");
            this.details = details;
            this.text = text;
            this.note = note;
            this.look = look;
        }

        public /* synthetic */ Found(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z);
        }

        public final String getDetails() {
            return this.details;
        }

        public final boolean getLook() {
            return this.look;
        }

        public final String getNote() {
            return this.note;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:133:0x027d A[Catch: all -> 0x0326, TryCatch #1 {all -> 0x0326, blocks: (B:131:0x026d, B:133:0x027d, B:134:0x0280), top: B:178:0x026d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0280 A[Catch: all -> 0x0326, TRY_LEAVE, TryCatch #1 {all -> 0x0326, blocks: (B:131:0x026d, B:133:0x027d, B:134:0x0280), top: B:178:0x026d, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0292  */
    /* JADX WARN: Code duplicated, block: B:139:0x0294  */
    /* JADX WARN: Code duplicated, block: B:141:0x0297 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:3:0x001a, B:4:0x0021, B:130:0x0265, B:136:0x028a, B:141:0x0297, B:142:0x02ae, B:144:0x02bb, B:160:0x02ee, B:161:0x0304, B:147:0x02c5, B:148:0x02ca, B:150:0x02d0, B:155:0x02e3, B:157:0x02e7, B:169:0x032b, B:170:0x032e, B:6:0x0026, B:12:0x0038, B:9:0x002f, B:13:0x003e, B:121:0x0211, B:16:0x0047, B:129:0x024f, B:19:0x0050, B:25:0x0062, B:22:0x0059, B:26:0x0068, B:29:0x0071, B:30:0x008e, B:33:0x0097, B:106:0x01a5, B:36:0x00a0, B:125:0x022f, B:39:0x00aa, B:45:0x00be, B:42:0x00b4, B:46:0x00d5, B:49:0x00df, B:50:0x00e5, B:53:0x00ef, B:113:0x01da, B:56:0x00f9, B:59:0x0103, B:117:0x01ea, B:62:0x010d, B:65:0x0117, B:68:0x0121, B:71:0x012b, B:72:0x0131, B:75:0x013b, B:84:0x0159, B:78:0x0145, B:81:0x014f, B:85:0x015f, B:88:0x0169, B:91:0x0173, B:94:0x017d, B:97:0x0187, B:100:0x0191, B:103:0x019b, B:107:0x01c6, B:110:0x01d0, B:114:0x01e0, B:118:0x0207, B:122:0x0225, B:126:0x0245, B:131:0x026d, B:133:0x027d, B:134:0x0280, B:166:0x0328), top: B:177:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02ae A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:3:0x001a, B:4:0x0021, B:130:0x0265, B:136:0x028a, B:141:0x0297, B:142:0x02ae, B:144:0x02bb, B:160:0x02ee, B:161:0x0304, B:147:0x02c5, B:148:0x02ca, B:150:0x02d0, B:155:0x02e3, B:157:0x02e7, B:169:0x032b, B:170:0x032e, B:6:0x0026, B:12:0x0038, B:9:0x002f, B:13:0x003e, B:121:0x0211, B:16:0x0047, B:129:0x024f, B:19:0x0050, B:25:0x0062, B:22:0x0059, B:26:0x0068, B:29:0x0071, B:30:0x008e, B:33:0x0097, B:106:0x01a5, B:36:0x00a0, B:125:0x022f, B:39:0x00aa, B:45:0x00be, B:42:0x00b4, B:46:0x00d5, B:49:0x00df, B:50:0x00e5, B:53:0x00ef, B:113:0x01da, B:56:0x00f9, B:59:0x0103, B:117:0x01ea, B:62:0x010d, B:65:0x0117, B:68:0x0121, B:71:0x012b, B:72:0x0131, B:75:0x013b, B:84:0x0159, B:78:0x0145, B:81:0x014f, B:85:0x015f, B:88:0x0169, B:91:0x0173, B:94:0x017d, B:97:0x0187, B:100:0x0191, B:103:0x019b, B:107:0x01c6, B:110:0x01d0, B:114:0x01e0, B:118:0x0207, B:122:0x0225, B:126:0x0245, B:131:0x026d, B:133:0x027d, B:134:0x0280, B:166:0x0328), top: B:177:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02bb A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:3:0x001a, B:4:0x0021, B:130:0x0265, B:136:0x028a, B:141:0x0297, B:142:0x02ae, B:144:0x02bb, B:160:0x02ee, B:161:0x0304, B:147:0x02c5, B:148:0x02ca, B:150:0x02d0, B:155:0x02e3, B:157:0x02e7, B:169:0x032b, B:170:0x032e, B:6:0x0026, B:12:0x0038, B:9:0x002f, B:13:0x003e, B:121:0x0211, B:16:0x0047, B:129:0x024f, B:19:0x0050, B:25:0x0062, B:22:0x0059, B:26:0x0068, B:29:0x0071, B:30:0x008e, B:33:0x0097, B:106:0x01a5, B:36:0x00a0, B:125:0x022f, B:39:0x00aa, B:45:0x00be, B:42:0x00b4, B:46:0x00d5, B:49:0x00df, B:50:0x00e5, B:53:0x00ef, B:113:0x01da, B:56:0x00f9, B:59:0x0103, B:117:0x01ea, B:62:0x010d, B:65:0x0117, B:68:0x0121, B:71:0x012b, B:72:0x0131, B:75:0x013b, B:84:0x0159, B:78:0x0145, B:81:0x014f, B:85:0x015f, B:88:0x0169, B:91:0x0173, B:94:0x017d, B:97:0x0187, B:100:0x0191, B:103:0x019b, B:107:0x01c6, B:110:0x01d0, B:114:0x01e0, B:118:0x0207, B:122:0x0225, B:126:0x0245, B:131:0x026d, B:133:0x027d, B:134:0x0280, B:166:0x0328), top: B:177:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02c5 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:3:0x001a, B:4:0x0021, B:130:0x0265, B:136:0x028a, B:141:0x0297, B:142:0x02ae, B:144:0x02bb, B:160:0x02ee, B:161:0x0304, B:147:0x02c5, B:148:0x02ca, B:150:0x02d0, B:155:0x02e3, B:157:0x02e7, B:169:0x032b, B:170:0x032e, B:6:0x0026, B:12:0x0038, B:9:0x002f, B:13:0x003e, B:121:0x0211, B:16:0x0047, B:129:0x024f, B:19:0x0050, B:25:0x0062, B:22:0x0059, B:26:0x0068, B:29:0x0071, B:30:0x008e, B:33:0x0097, B:106:0x01a5, B:36:0x00a0, B:125:0x022f, B:39:0x00aa, B:45:0x00be, B:42:0x00b4, B:46:0x00d5, B:49:0x00df, B:50:0x00e5, B:53:0x00ef, B:113:0x01da, B:56:0x00f9, B:59:0x0103, B:117:0x01ea, B:62:0x010d, B:65:0x0117, B:68:0x0121, B:71:0x012b, B:72:0x0131, B:75:0x013b, B:84:0x0159, B:78:0x0145, B:81:0x014f, B:85:0x015f, B:88:0x0169, B:91:0x0173, B:94:0x017d, B:97:0x0187, B:100:0x0191, B:103:0x019b, B:107:0x01c6, B:110:0x01d0, B:114:0x01e0, B:118:0x0207, B:122:0x0225, B:126:0x0245, B:131:0x026d, B:133:0x027d, B:134:0x0280, B:166:0x0328), top: B:177:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x02d0 A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:3:0x001a, B:4:0x0021, B:130:0x0265, B:136:0x028a, B:141:0x0297, B:142:0x02ae, B:144:0x02bb, B:160:0x02ee, B:161:0x0304, B:147:0x02c5, B:148:0x02ca, B:150:0x02d0, B:155:0x02e3, B:157:0x02e7, B:169:0x032b, B:170:0x032e, B:6:0x0026, B:12:0x0038, B:9:0x002f, B:13:0x003e, B:121:0x0211, B:16:0x0047, B:129:0x024f, B:19:0x0050, B:25:0x0062, B:22:0x0059, B:26:0x0068, B:29:0x0071, B:30:0x008e, B:33:0x0097, B:106:0x01a5, B:36:0x00a0, B:125:0x022f, B:39:0x00aa, B:45:0x00be, B:42:0x00b4, B:46:0x00d5, B:49:0x00df, B:50:0x00e5, B:53:0x00ef, B:113:0x01da, B:56:0x00f9, B:59:0x0103, B:117:0x01ea, B:62:0x010d, B:65:0x0117, B:68:0x0121, B:71:0x012b, B:72:0x0131, B:75:0x013b, B:84:0x0159, B:78:0x0145, B:81:0x014f, B:85:0x015f, B:88:0x0169, B:91:0x0173, B:94:0x017d, B:97:0x0187, B:100:0x0191, B:103:0x019b, B:107:0x01c6, B:110:0x01d0, B:114:0x01e0, B:118:0x0207, B:122:0x0225, B:126:0x0245, B:131:0x026d, B:133:0x027d, B:134:0x0280, B:166:0x0328), top: B:177:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x02de  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ee A[Catch: Exception -> 0x032f, TryCatch #0 {Exception -> 0x032f, blocks: (B:3:0x001a, B:4:0x0021, B:130:0x0265, B:136:0x028a, B:141:0x0297, B:142:0x02ae, B:144:0x02bb, B:160:0x02ee, B:161:0x0304, B:147:0x02c5, B:148:0x02ca, B:150:0x02d0, B:155:0x02e3, B:157:0x02e7, B:169:0x032b, B:170:0x032e, B:6:0x0026, B:12:0x0038, B:9:0x002f, B:13:0x003e, B:121:0x0211, B:16:0x0047, B:129:0x024f, B:19:0x0050, B:25:0x0062, B:22:0x0059, B:26:0x0068, B:29:0x0071, B:30:0x008e, B:33:0x0097, B:106:0x01a5, B:36:0x00a0, B:125:0x022f, B:39:0x00aa, B:45:0x00be, B:42:0x00b4, B:46:0x00d5, B:49:0x00df, B:50:0x00e5, B:53:0x00ef, B:113:0x01da, B:56:0x00f9, B:59:0x0103, B:117:0x01ea, B:62:0x010d, B:65:0x0117, B:68:0x0121, B:71:0x012b, B:72:0x0131, B:75:0x013b, B:84:0x0159, B:78:0x0145, B:81:0x014f, B:85:0x015f, B:88:0x0169, B:91:0x0173, B:94:0x017d, B:97:0x0187, B:100:0x0191, B:103:0x019b, B:107:0x01c6, B:110:0x01d0, B:114:0x01e0, B:118:0x0207, B:122:0x0225, B:126:0x0245, B:131:0x026d, B:133:0x027d, B:134:0x0280, B:166:0x0328), top: B:177:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0304 A[Catch: Exception -> 0x032f, TRY_LEAVE, TryCatch #0 {Exception -> 0x032f, blocks: (B:3:0x001a, B:4:0x0021, B:130:0x0265, B:136:0x028a, B:141:0x0297, B:142:0x02ae, B:144:0x02bb, B:160:0x02ee, B:161:0x0304, B:147:0x02c5, B:148:0x02ca, B:150:0x02d0, B:155:0x02e3, B:157:0x02e7, B:169:0x032b, B:170:0x032e, B:6:0x0026, B:12:0x0038, B:9:0x002f, B:13:0x003e, B:121:0x0211, B:16:0x0047, B:129:0x024f, B:19:0x0050, B:25:0x0062, B:22:0x0059, B:26:0x0068, B:29:0x0071, B:30:0x008e, B:33:0x0097, B:106:0x01a5, B:36:0x00a0, B:125:0x022f, B:39:0x00aa, B:45:0x00be, B:42:0x00b4, B:46:0x00d5, B:49:0x00df, B:50:0x00e5, B:53:0x00ef, B:113:0x01da, B:56:0x00f9, B:59:0x0103, B:117:0x01ea, B:62:0x010d, B:65:0x0117, B:68:0x0121, B:71:0x012b, B:72:0x0131, B:75:0x013b, B:84:0x0159, B:78:0x0145, B:81:0x014f, B:85:0x015f, B:88:0x0169, B:91:0x0173, B:94:0x017d, B:97:0x0187, B:100:0x0191, B:103:0x019b, B:107:0x01c6, B:110:0x01d0, B:114:0x01e0, B:118:0x0207, B:122:0x0225, B:126:0x0245, B:131:0x026d, B:133:0x027d, B:134:0x0280, B:166:0x0328), top: B:177:0x001a, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x02e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02ca A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Found extract(File file) {
        FileInputStream fileInputStream;
        byte[] buffer;
        int count;
        int i;
        byte[] bArrCopyOf;
        byte[] bytes;
        boolean z;
        Iterable $this$count$iv;
        byte it;
        byte it2;
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String ext = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        try {
            switch (ext.hashCode()) {
                case 52316:
                    if (!ext.equals("3gp")) {
                        fileInputStream = new FileInputStream(file);
                        try {
                            FileInputStream input = fileInputStream;
                            buffer = new byte[READ_CHARS];
                            count = input.read(buffer);
                            i = 0;
                            if (count <= 0) {
                                bArrCopyOf = new byte[0];
                            } else {
                                bArrCopyOf = Arrays.copyOf(buffer, count);
                                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                            }
                            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                            bytes = bArrCopyOf;
                            if (bytes.length == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                return new Found(details(file, "Vacío"), "", null, false, 12, null);
                            }
                            $this$count$iv = ArraysKt.take(bytes, 800);
                            if (($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                                int count$iv = 0;
                                for (Object element$iv : $this$count$iv) {
                                    it = ((Number) element$iv).byteValue();
                                    if (it == 0) {
                                        it2 = 1;
                                    } else {
                                        it2 = 0;
                                    }
                                    if (it2 == 0 && (count$iv = count$iv + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                                i = count$iv;
                            }
                            return i > 1 ? new Found(details(file, "Archivo binario"), "", null, false, 12, null) : new Found(details(file, "Texto"), kotlin.text.StringsKt.take(new String(bytes, Charsets.UTF_8), 60000), null, false, 12, null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileInputStream, th);
                                throw th2;
                            }
                        }
                    }
                    return new Found(details(file, "Video"), "", "Hay que verlo. No saqué fotogramas aquí.", false, 8, null);
                case 96323:
                    if (!ext.equals("aac")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input2 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input2.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv2 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv2;
                        } else {
                            int count$iv3 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv3;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Audio"), "", "Hay que escucharlo. No saqué una transcripción aquí.", false, 8, null);
                case 97669:
                    if (!ext.equals("bmp")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input3 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input3.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv4 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv4;
                        } else {
                            int count$iv5 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv5;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Imagen"), "", null, true, 4, null);
                case 98822:
                    if (!ext.equals("csv")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input4 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input4.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv6 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv6;
                        } else {
                            int count$iv7 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv7;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Tabla"), kotlin.text.StringsKt.take(FilesKt.readText(file, Charsets.UTF_8), 60000), null, false, 12, null);
                case 99640:
                    if (!ext.equals("doc")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input5 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input5.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv8 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv8;
                        } else {
                            int count$iv9 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv9;
                        }
                        if (i > 1) {
                        }
                    }
                    return oldOffice(file);
                case 102340:
                    if (!ext.equals("gif")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input6 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input6.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv10 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv10;
                        } else {
                            int count$iv11 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Imagen"), "", null, true, 4, null);
                case 103649:
                    if (!ext.equals("htm")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input7 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input7.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv12 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv12;
                        } else {
                            int count$iv13 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv13;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Marcado"), kotlin.text.StringsKt.take(stripTags(FilesKt.readText(file, Charsets.UTF_8)), 60000), null, false, 12, null);
                case 105441:
                    if (!ext.equals("jpg")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input8 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input8.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv14 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv14;
                        } else {
                            int count$iv15 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv15;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Imagen"), "", null, true, 4, null);
                case 106458:
                    if (!ext.equals("m4a")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input9 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input9.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv16 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv16;
                        } else {
                            int count$iv17 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv17;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Audio"), "", "Hay que escucharlo. No saqué una transcripción aquí.", false, 8, null);
                case 108184:
                    if (!ext.equals("mkv")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input10 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input10.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv18 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv18;
                        } else {
                            int count$iv19 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv19;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Video"), "", "Hay que verlo. No saqué fotogramas aquí.", false, 8, null);
                case 108272:
                    if (!ext.equals("mp3")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input11 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input11.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv110 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv110;
                        } else {
                            int count$iv111 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Audio"), "", "Hay que escucharlo. No saqué una transcripción aquí.", false, 8, null);
                case 108273:
                    if (!ext.equals("mp4")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input12 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input12.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv112 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv112;
                        } else {
                            int count$iv113 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv113;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Video"), "", "Hay que verlo. No saqué fotogramas aquí.", false, 8, null);
                case 108308:
                    if (!ext.equals("mov")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input13 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input13.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv114 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv114;
                        } else {
                            int count$iv115 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv115;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Video"), "", "Hay que verlo. No saqué fotogramas aquí.", false, 8, null);
                case 109883:
                    if (!ext.equals("odp")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input14 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input14.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv116 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv116;
                        } else {
                            int count$iv117 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv117;
                        }
                        if (i > 1) {
                        }
                    }
                    return opendoc(file);
                case 109886:
                    if (!ext.equals("ods")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input15 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input15.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv118 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv118;
                        } else {
                            int count$iv119 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv119;
                        }
                        if (i > 1) {
                        }
                    }
                    return opendoc(file);
                case 109887:
                    if (!ext.equals("odt")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input16 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input16.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1110 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1110;
                        } else {
                            int count$iv1111 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111;
                        }
                        if (i > 1) {
                        }
                    }
                    return opendoc(file);
                case 109967:
                    if (!ext.equals("ogg")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input17 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input17.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1112 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1112;
                        } else {
                            int count$iv1113 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1113;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Audio"), "", "Hay que escucharlo. No saqué una transcripción aquí.", false, 8, null);
                case 110834:
                    if (ext.equals("pdf")) {
                        return pdfFound(file);
                    }
                    fileInputStream = new FileInputStream(file);
                    FileInputStream input18 = fileInputStream;
                    buffer = new byte[READ_CHARS];
                    count = input18.read(buffer);
                    i = 0;
                    if (count <= 0) {
                        bArrCopyOf = new byte[0];
                    } else {
                        bArrCopyOf = Arrays.copyOf(buffer, count);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    }
                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    bytes = bArrCopyOf;
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return new Found(details(file, "Vacío"), "", null, false, 12, null);
                    }
                    $this$count$iv = ArraysKt.take(bytes, 800);
                    if ($this$count$iv instanceof Collection) {
                        int count$iv1114 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv1114;
                    } else {
                        int count$iv1115 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv1115;
                    }
                    if (i > 1) {
                    }
                case 111145:
                    if (!ext.equals("png")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input19 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input19.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1116 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1116;
                        } else {
                            int count$iv1117 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1117;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Imagen"), "", null, true, 4, null);
                case 111220:
                    if (!ext.equals("ppt")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input110 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input110.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1118 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1118;
                        } else {
                            int count$iv1119 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1119;
                        }
                        if (i > 1) {
                        }
                    }
                    return oldOffice(file);
                case 115159:
                    if (!ext.equals("tsv")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input111 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input111.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv11110 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11110;
                        } else {
                            int count$iv11111 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11111;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Tabla"), kotlin.text.StringsKt.take(FilesKt.readText(file, Charsets.UTF_8), 60000), null, false, 12, null);
                case 117484:
                    if (!ext.equals("wav")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input112 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input112.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv11112 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11112;
                        } else {
                            int count$iv11113 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11113;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Audio"), "", "Hay que escucharlo. No saqué una transcripción aquí.", false, 8, null);
                case 118783:
                    if (!ext.equals("xls")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input113 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input113.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv11114 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11114;
                        } else {
                            int count$iv11115 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11115;
                        }
                        if (i > 1) {
                        }
                    }
                    return oldOffice(file);
                case 118807:
                    if (!ext.equals("xml")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input114 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input114.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv11116 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11116;
                        } else {
                            int count$iv11117 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11117;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Marcado"), kotlin.text.StringsKt.take(stripTags(FilesKt.readText(file, Charsets.UTF_8)), 60000), null, false, 12, null);
                case 120609:
                    if (ext.equals("zip")) {
                        return zipList(file);
                    }
                    fileInputStream = new FileInputStream(file);
                    FileInputStream input115 = fileInputStream;
                    buffer = new byte[READ_CHARS];
                    count = input115.read(buffer);
                    i = 0;
                    if (count <= 0) {
                        bArrCopyOf = new byte[0];
                    } else {
                        bArrCopyOf = Arrays.copyOf(buffer, count);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    }
                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    bytes = bArrCopyOf;
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return new Found(details(file, "Vacío"), "", null, false, 12, null);
                    }
                    $this$count$iv = ArraysKt.take(bytes, 800);
                    if ($this$count$iv instanceof Collection) {
                        int count$iv11118 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv11118;
                    } else {
                        int count$iv11119 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv11119;
                    }
                    if (i > 1) {
                    }
                case 3088949:
                    if (!ext.equals("docm")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input116 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input116.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv111110 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111110;
                        } else {
                            int count$iv111111 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111111;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Documento de Word"), readDocx(file), null, false, 12, null);
                case 3088960:
                    if (!ext.equals("docx")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input117 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input117.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv111112 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111112;
                        } else {
                            int count$iv111113 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111113;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Documento de Word"), readDocx(file), null, false, 12, null);
                case 3145576:
                    if (!ext.equals("flac")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input118 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input118.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv111114 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111114;
                        } else {
                            int count$iv111115 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111115;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Audio"), "", "Hay que escucharlo. No saqué una transcripción aquí.", false, 8, null);
                case 3213227:
                    if (!ext.equals("html")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input119 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input119.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv111116 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111116;
                        } else {
                            int count$iv111117 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111117;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Marcado"), kotlin.text.StringsKt.take(stripTags(FilesKt.readText(file, Charsets.UTF_8)), 60000), null, false, 12, null);
                case 3268712:
                    if (!ext.equals("jpeg")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input1110 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input1110.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv111118 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111118;
                        } else {
                            int count$iv111119 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv111119;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Imagen"), "", null, true, 4, null);
                case 3271912:
                    if (ext.equals("json")) {
                        return new Found(details(file, "JSON"), kotlin.text.StringsKt.take(FilesKt.readText(file, Charsets.UTF_8), 60000), null, false, 12, null);
                    }
                    fileInputStream = new FileInputStream(file);
                    FileInputStream input1111 = fileInputStream;
                    buffer = new byte[READ_CHARS];
                    count = input1111.read(buffer);
                    i = 0;
                    if (count <= 0) {
                        bArrCopyOf = new byte[0];
                    } else {
                        bArrCopyOf = Arrays.copyOf(buffer, count);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    }
                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    bytes = bArrCopyOf;
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return new Found(details(file, "Vacío"), "", null, false, 12, null);
                    }
                    $this$count$iv = ArraysKt.take(bytes, 800);
                    if ($this$count$iv instanceof Collection) {
                        int count$iv1111110 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv1111110;
                    } else {
                        int count$iv1111111 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv1111111;
                    }
                    if (i > 1) {
                    }
                case 3447929:
                    if (!ext.equals("pptm")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input1112 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input1112.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1111112 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111112;
                        } else {
                            int count$iv1111113 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111113;
                        }
                        if (i > 1) {
                        }
                    }
                    return pptx(file);
                case 3447940:
                    if (!ext.equals("pptx")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input1113 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input1113.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1111114 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111114;
                        } else {
                            int count$iv1111115 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111115;
                        }
                        if (i > 1) {
                        }
                    }
                    return pptx(file);
                case 3645337:
                    if (!ext.equals("webm")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input1114 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input1114.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1111116 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111116;
                        } else {
                            int count$iv1111117 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111117;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Video"), "", "Hay que verlo. No saqué fotogramas aquí.", false, 8, null);
                case 3645340:
                    if (!ext.equals("webp")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input1115 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input1115.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv1111118 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111118;
                        } else {
                            int count$iv1111119 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv1111119;
                        }
                        if (i > 1) {
                        }
                    }
                    return new Found(details(file, "Imagen"), "", null, true, 4, null);
                case 3682382:
                    if (!ext.equals("xlsm")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input1116 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input1116.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv11111110 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11111110;
                        } else {
                            int count$iv11111111 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11111111;
                        }
                        if (i > 1) {
                        }
                    }
                    return xlsx(file);
                case 3682393:
                    if (!ext.equals("xlsx")) {
                        fileInputStream = new FileInputStream(file);
                        FileInputStream input1117 = fileInputStream;
                        buffer = new byte[READ_CHARS];
                        count = input1117.read(buffer);
                        i = 0;
                        if (count <= 0) {
                            bArrCopyOf = new byte[0];
                        } else {
                            bArrCopyOf = Arrays.copyOf(buffer, count);
                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        }
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        bytes = bArrCopyOf;
                        if (bytes.length == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            return new Found(details(file, "Vacío"), "", null, false, 12, null);
                        }
                        $this$count$iv = ArraysKt.take(bytes, 800);
                        if ($this$count$iv instanceof Collection) {
                            int count$iv11111112 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11111112;
                        } else {
                            int count$iv11111113 = 0;
                            while (r10.hasNext()) {
                                it = ((Number) element$iv).byteValue();
                                if (it == 0) {
                                    it2 = 1;
                                } else {
                                    it2 = 0;
                                }
                                if (it2 == 0) {
                                }
                            }
                            i = count$iv11111113;
                        }
                        if (i > 1) {
                        }
                    }
                    return xlsx(file);
                default:
                    fileInputStream = new FileInputStream(file);
                    FileInputStream input1118 = fileInputStream;
                    buffer = new byte[READ_CHARS];
                    count = input1118.read(buffer);
                    i = 0;
                    if (count <= 0) {
                        bArrCopyOf = new byte[0];
                    } else {
                        bArrCopyOf = Arrays.copyOf(buffer, count);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    }
                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    bytes = bArrCopyOf;
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return new Found(details(file, "Vacío"), "", null, false, 12, null);
                    }
                    $this$count$iv = ArraysKt.take(bytes, 800);
                    if ($this$count$iv instanceof Collection) {
                        int count$iv11111114 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv11111114;
                    } else {
                        int count$iv11111115 = 0;
                        while (r10.hasNext()) {
                            it = ((Number) element$iv).byteValue();
                            if (it == 0) {
                                it2 = 1;
                            } else {
                                it2 = 0;
                            }
                            if (it2 == 0) {
                            }
                        }
                        i = count$iv11111115;
                    }
                    if (i > 1) {
                    }
            }
        } catch (Exception error) {
            String strDetails = details(file, "No pude abrirlo");
            String message = error.getMessage();
            if (message == null) {
                message = "error";
            }
            return new Found(strDetails, "", message, false, 8, null);
        }
    }

    private final String details(File file, String kind) {
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String upperCase = extension.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return kind + " " + upperCase;
    }

    private final String readPlain(File file) {
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String ext = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (Intrinsics.areEqual(ext, "docx") || Intrinsics.areEqual(ext, "docm")) {
            return readDocx(file);
        }
        if (Intrinsics.areEqual(ext, "xlsx") || Intrinsics.areEqual(ext, "xlsm")) {
            return xlsx(file).getText();
        }
        if (Intrinsics.areEqual(ext, "pptx") || Intrinsics.areEqual(ext, "pptm")) {
            return pptx(file).getText();
        }
        boolean z = false;
        if (SetsKt.setOf(new String[]{"odt", "ods", "odp"}).contains(ext)) {
            return opendoc(file).getText();
        }
        if (Intrinsics.areEqual(ext, "pdf")) {
            String text = pdfText(FilesKt.readBytes(file));
            if (kotlin.text.StringsKt.isBlank(text)) {
                throw new IllegalArgumentException("El PDF casi no tiene texto. Usa analizar_archivo.");
            }
            return text;
        }
        if (SetsKt.setOf(new String[]{"zip", "doc", "xls", "ppt"}).contains(ext)) {
            throw new IllegalArgumentException("." + ext + " no se lee como texto. Usa analizar_archivo con esta misma ruta.");
        }
        if (SetsKt.setOf(new String[]{"png", "jpg", "jpeg", "gif", "webp", "mp3", "wav", "m4a", "mp4", "mov"}).contains(ext)) {
            throw new IllegalArgumentException("Es una imagen, un audio o un video. Usa analizar_archivo con esta misma ruta.");
        }
        if (file.length() > 8000000) {
            throw new IllegalArgumentException("El archivo pesa demasiado para leerlo aquí.");
        }
        byte[] bytes = FilesKt.readBytes(file);
        Iterable $this$any$iv = ArraysKt.take(bytes, 4096);
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                byte it = ((Number) element$iv).byteValue();
                byte it2 = it == 0 ? (byte) 1 : (byte) 0;
                if (it2 != 0) {
                    z = true;
                    break;
                }
            }
        }
        if (!z) {
            return new String(bytes, Charsets.UTF_8);
        }
        throw new IllegalArgumentException("Es un archivo binario. Usa analizar_archivo con esta misma ruta.");
    }

    private final String listFolder(File dir) {
        List children;
        if (!dir.isDirectory()) {
            return "No es una carpeta: " + dir.getAbsolutePath();
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null || (children = ArraysKt.sortedWith(fileArrListFiles, ComparisonsKt.compareBy(new Function1[]{new Function1<File, Comparable<?>>() { // from class: com.dino.prueba.OfficeFiles$listFolder$children$1
            public final Comparable<?> invoke(File it) {
                return Boolean.valueOf(!it.isDirectory());
            }
        }, new Function1<File, Comparable<?>>() { // from class: com.dino.prueba.OfficeFiles$listFolder$children$2
            public final Comparable<?> invoke(File it) {
                String name = it.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase;
            }
        }}))) == null) {
            return "No pude listar " + dir.getAbsolutePath() + ".";
        }
        String lines = CollectionsKt.joinToString$default(CollectionsKt.take(children, 200), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<File, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$listFolder$lines$1
            public final CharSequence invoke(File child) {
                StringBuilder sbAppend;
                if (child.isDirectory()) {
                    sbAppend = new StringBuilder().append("carpeta\t").append(child.getName());
                } else {
                    String name = child.getName();
                    sbAppend = new StringBuilder().append("archivo\t").append(name).append("\t").append(OfficeFiles.INSTANCE.format(child.length()));
                }
                return sbAppend.toString();
            }
        }, 30, (Object) null);
        String extra = children.size() > 200 ? "\n…y " + (children.size() - 200) + " más" : "";
        return "Carpeta: " + dir.getAbsolutePath() + "\n" + lines + extra;
    }

    private final void consider(File file, String needle, String mode, List<String> hits) {
        Object obj;
        if (!Intrinsics.areEqual(mode, "contenido")) {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (kotlin.text.StringsKt.contains(name, needle, true)) {
                hits.add(file.getAbsolutePath() + "  " + format(file.length()));
                return;
            }
        }
        if (Intrinsics.areEqual(mode, "contenido")) {
            String extension = FilesKt.getExtension(file);
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String ext = extension.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
            if ((textExt.contains(ext) || SetsKt.setOf(new String[]{"docx", "pdf", "xlsx", "xlsm", "pptx", "odt", "ods", "odp"}).contains(ext)) && file.length() <= 1000000) {
                try {
                    Result.Companion companion = Result.Companion;
                    OfficeFiles $this$consider_u24lambda_u249 = this;
                    try {
                        obj = Result.constructor-impl($this$consider_u24lambda_u249.readPlain(file));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                String text = (String) obj;
                if (text == null) {
                    return;
                }
                Sequence $this$forEachIndexed$iv = kotlin.text.StringsKt.lineSequence(text);
                int index = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv = index + 1;
                    if (index < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String line = (String) item$iv;
                    if (hits.size() >= 40) {
                        return;
                    }
                    if (kotlin.text.StringsKt.contains(line, needle, true)) {
                        hits.add(file.getAbsolutePath() + ":" + (index + 1) + ": " + kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(line).toString(), 180));
                        return;
                    }
                    index = index$iv;
                }
            }
        }
    }

    private final String readDocx(File file) {
        String str = "getInputStream(...)";
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipFile zip = zipFile;
            ZipEntry entry = zip.getEntry("word/document.xml");
            if (entry == null) {
                CloseableKt.closeFinally(zipFile, (Throwable) null);
                return "";
            }
            Intrinsics.checkNotNull(entry);
            InputStream inputStream = zip.getInputStream(entry);
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String xml = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                String text = new Regex("<[^>]+>").replace(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(xml, "</w:p>", "\n", false, 4, (Object) null), "<w:tab/>", "\t", false, 4, (Object) null), "<w:br/>", "\n", false, 4, (Object) null), "<w:br />", "\n", false, 4, (Object) null), "");
                String text2 = INSTANCE.decodeXml(text);
                ArrayList extras = new ArrayList();
                Enumeration<? extends ZipEntry> enumerationEntries = zip.entries();
                Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
                Sequence $this$forEach$iv = SequencesKt.sorted(SequencesKt.filter(SequencesKt.map(SequencesKt.asSequence(CollectionsKt.iterator(enumerationEntries)), new Function1<ZipEntry, String>() { // from class: com.dino.prueba.OfficeFiles$readDocx$1$1
                    public final String invoke(ZipEntry it2) {
                        return it2.getName();
                    }
                }), new Function1<String, Boolean>() { // from class: com.dino.prueba.OfficeFiles$readDocx$1$2
                    public final Boolean invoke(String it2) {
                        Intrinsics.checkNotNull(it2);
                        return Boolean.valueOf(new Regex("word/(header|footer)\\d*\\.xml").matches(it2));
                    }
                }));
                for (Object element$iv : $this$forEach$iv) {
                    String name = (String) element$iv;
                    InputStream inputStream2 = zip.getInputStream(zip.getEntry(name));
                    Intrinsics.checkNotNullExpressionValue(inputStream2, str);
                    String str2 = str;
                    Reader inputStreamReader2 = new InputStreamReader(inputStream2, Charsets.UTF_8);
                    BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                    try {
                        BufferedReader it2 = bufferedReader2;
                        String text3 = TextStreamsKt.readText(it2);
                        CloseableKt.closeFinally(bufferedReader2, (Throwable) null);
                        String part = new Regex("<[^>]+>").replace(kotlin.text.StringsKt.replace$default(text3, "</w:p>", "\n", false, 4, (Object) null), "");
                        String clean = kotlin.text.StringsKt.trim(INSTANCE.decodeXml(part)).toString();
                        if (!kotlin.text.StringsKt.isBlank(clean)) {
                            extras.add(clean);
                        }
                        str = str2;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader2, th);
                            throw th2;
                        }
                    }
                }
                String body = kotlin.text.StringsKt.trim(new Regex("\n{3,}").replace(text2, "\n\n")).toString();
                if (!extras.isEmpty()) {
                    body = body + "\n\n--- encabezados y pies ---\n" + CollectionsKt.joinToString$default(extras, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                }
                CloseableKt.closeFinally(zipFile, (Throwable) null);
                return body;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(bufferedReader, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                CloseableKt.closeFinally(zipFile, th5);
                throw th6;
            }
        }
    }

    public final void writeDocx(File file, String text) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(text, "text");
        List listSplit = new Regex("\n\\s*\n").split(kotlin.text.StringsKt.trim(text).toString(), 0);
        if (listSplit.isEmpty()) {
            listSplit = CollectionsKt.listOf(text);
        }
        List paragraphs = listSplit;
        String body = CollectionsKt.joinToString$default(paragraphs, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$writeDocx$body$1
            public final CharSequence invoke(String paragraph) {
                Intrinsics.checkNotNullParameter(paragraph, "paragraph");
                Iterable $this$mapIndexed$iv = kotlin.text.StringsKt.split$default(paragraph, new char[]{'\n'}, false, 0, 6, (Object) null);
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                int index$iv$iv = 0;
                Iterator it = $this$mapIndexed$iv.iterator();
                while (true) {
                    String str = "";
                    if (!it.hasNext()) {
                        String pieces = CollectionsKt.joinToString$default((List) destination$iv$iv, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        return "<w:p><w:r>" + pieces + "</w:r></w:p>";
                    }
                    Object item$iv$iv = it.next();
                    int index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String line = (String) item$iv$iv;
                    if (index$iv$iv > 0) {
                        str = "<w:br/>";
                    }
                    destination$iv$iv.add(str + "<w:t xml:space=\"preserve\">" + OfficeFiles.INSTANCE.xmlEscape(line) + "</w:t>");
                    index$iv$iv = index$iv$iv2;
                }
            }
        }, 30, (Object) null);
        String document = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n<w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\"><w:body>" + body + "<w:sectPr/></w:body></w:document>";
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
        try {
            ZipOutputStream zip = zipOutputStream;
            writeDocx$lambda$16$put(zip, "[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/></Types>");
            writeDocx$lambda$16$put(zip, "_rels/.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"word/document.xml\"/></Relationships>");
            writeDocx$lambda$16$put(zip, "word/document.xml", document);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipOutputStream, th);
                throw th2;
            }
        }
    }

    private static final void writeDocx$lambda$16$put(ZipOutputStream $zip, String name, String data) throws IOException {
        $zip.putNextEntry(new ZipEntry(name));
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        $zip.write(bytes);
        $zip.closeEntry();
    }

    /* JADX WARN: Code duplicated, block: B:206:0x05be  */
    /* JADX WARN: Code duplicated, block: B:209:0x05d1 A[Catch: all -> 0x0846, TryCatch #4 {all -> 0x0846, blocks: (B:174:0x054e, B:176:0x0554, B:178:0x055a, B:182:0x0567, B:184:0x057c, B:186:0x0582, B:192:0x0592, B:216:0x05e8, B:218:0x0600, B:220:0x0606, B:222:0x0610, B:224:0x0616, B:230:0x0622, B:232:0x062b, B:233:0x063a, B:234:0x063f, B:236:0x065a, B:193:0x0599, B:195:0x05a1, B:197:0x05a7, B:199:0x05b0, B:208:0x05c1, B:209:0x05d1, B:211:0x05d9, B:237:0x0699, B:239:0x06b1, B:243:0x070f, B:254:0x0791, B:256:0x0795, B:258:0x079b, B:260:0x07e8, B:261:0x0808, B:246:0x072d, B:248:0x0759, B:250:0x075f, B:268:0x0842, B:269:0x0845, B:265:0x083f, B:146:0x044b), top: B:294:0x054e, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x05d9 A[Catch: all -> 0x0846, TryCatch #4 {all -> 0x0846, blocks: (B:174:0x054e, B:176:0x0554, B:178:0x055a, B:182:0x0567, B:184:0x057c, B:186:0x0582, B:192:0x0592, B:216:0x05e8, B:218:0x0600, B:220:0x0606, B:222:0x0610, B:224:0x0616, B:230:0x0622, B:232:0x062b, B:233:0x063a, B:234:0x063f, B:236:0x065a, B:193:0x0599, B:195:0x05a1, B:197:0x05a7, B:199:0x05b0, B:208:0x05c1, B:209:0x05d1, B:211:0x05d9, B:237:0x0699, B:239:0x06b1, B:243:0x070f, B:254:0x0791, B:256:0x0795, B:258:0x079b, B:260:0x07e8, B:261:0x0808, B:246:0x072d, B:248:0x0759, B:250:0x075f, B:268:0x0842, B:269:0x0845, B:265:0x083f, B:146:0x044b), top: B:294:0x054e, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:214:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:215:0x05e7  */
    private final Found xlsx(File file) {
        Throwable th;
        String str;
        ZipFile zipFile;
        Integer num;
        int i;
        ZipFile zipFile2;
        String str2;
        int total;
        String strDecodeXml;
        boolean z;
        List groupValues;
        List groupValues2;
        List groupValues3;
        List groupValues4;
        List groupValues5;
        List groupValues6;
        List groupValues7;
        List groupValues8;
        List groupValues9;
        ZipFile zipFile3 = new ZipFile(file);
        try {
            ZipFile zip = zipFile3;
            Enumeration<? extends ZipEntry> enumerationEntries = zip.entries();
            Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
            Set names = SequencesKt.toSet(SequencesKt.map(SequencesKt.asSequence(CollectionsKt.iterator(enumerationEntries)), new Function1<ZipEntry, String>() { // from class: com.dino.prueba.OfficeFiles$xlsx$1$names$1
                public final String invoke(ZipEntry it) {
                    return it.getName();
                }
            }));
            ArrayList shared = new ArrayList();
            ZipEntry entry = zip.getEntry("xl/sharedStrings.xml");
            String str3 = "<t[^>]*>(.*?)</t>";
            String str4 = "getInputStream(...)";
            String str5 = "";
            if (entry != null) {
                Intrinsics.checkNotNull(entry);
                InputStream inputStream = zip.getInputStream(entry);
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    String xml = text;
                    Sequence $this$forEach$iv = Regex.findAll$default(new Regex("<si[\\s>][\\s\\S]*?</si>"), xml, 0, 2, (Object) null);
                    int $i$f$forEach = 0;
                    Iterator it2 = $this$forEach$iv.iterator();
                    while (it2.hasNext()) {
                        MatchResult item = (MatchResult) it2.next();
                        Sequence $this$forEach$iv2 = $this$forEach$iv;
                        String text2 = SequencesKt.joinToString$default(Regex.findAll$default(new Regex("<t[^>]*>(.*?)</t>", RegexOption.DOT_MATCHES_ALL), item.getValue(), 0, 2, (Object) null), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<MatchResult, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$xlsx$1$1$1$text$1
                            public final CharSequence invoke(MatchResult it3) {
                                Intrinsics.checkNotNullParameter(it3, "it");
                                return OfficeFiles.INSTANCE.decodeXml((String) it3.getGroupValues().get(1));
                            }
                        }, 30, (Object) null);
                        shared.add(text2);
                        $this$forEach$iv = $this$forEach$iv2;
                        $i$f$forEach = $i$f$forEach;
                        entry = entry;
                        it2 = it2;
                        xml = xml;
                    }
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader, th2);
                        throw th3;
                    }
                }
            }
            HashMap rels = new HashMap();
            ZipEntry entry2 = zip.getEntry("xl/_rels/workbook.xml.rels");
            if (entry2 != null) {
                Intrinsics.checkNotNull(entry2);
                int i2 = 0;
                InputStream inputStream2 = zip.getInputStream(entry2);
                Intrinsics.checkNotNullExpressionValue(inputStream2, "getInputStream(...)");
                Reader inputStreamReader2 = new InputStreamReader(inputStream2, Charsets.UTF_8);
                BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                try {
                    BufferedReader it3 = bufferedReader2;
                    String text3 = TextStreamsKt.readText(it3);
                    CloseableKt.closeFinally(bufferedReader2, (Throwable) null);
                    String xml2 = text3;
                    Sequence $this$forEach$iv3 = Regex.findAll$default(new Regex("<Relationship\\b([^>]*)/?>"), xml2, 0, 2, (Object) null);
                    int $i$f$forEach2 = 0;
                    Iterator it4 = $this$forEach$iv3.iterator();
                    while (it4.hasNext()) {
                        MatchResult match = (MatchResult) it4.next();
                        Sequence $this$forEach$iv4 = $this$forEach$iv3;
                        int $i$f$forEach3 = $i$f$forEach2;
                        String attrs = (String) match.getGroupValues().get(1);
                        Iterator it5 = it4;
                        String str6 = str5;
                        int i3 = i2;
                        String xml3 = xml2;
                        MatchResult matchResultFind$default = Regex.find$default(new Regex("Id=\"([^\"]+)\""), attrs, 0, 2, (Object) null);
                        String id = (matchResultFind$default == null || (groupValues9 = matchResultFind$default.getGroupValues()) == null) ? null : (String) groupValues9.get(1);
                        if (id == null) {
                            id = str6;
                        }
                        MatchResult matchResultFind$default2 = Regex.find$default(new Regex("Target=\"([^\"]+)\""), attrs, 0, 2, (Object) null);
                        String target = (matchResultFind$default2 == null || (groupValues8 = matchResultFind$default2.getGroupValues()) == null) ? null : (String) groupValues8.get(1);
                        if (target == null) {
                            target = str6;
                        }
                        if (kotlin.text.StringsKt.startsWith$default(target, "/", false, 2, (Object) null)) {
                            target = kotlin.text.StringsKt.trimStart(target, new char[]{'/'});
                        } else if (!kotlin.text.StringsKt.startsWith$default(target, "xl/", false, 2, (Object) null)) {
                            target = "xl/" + target;
                        }
                        if (!kotlin.text.StringsKt.isBlank(id)) {
                            rels.put(id, target);
                        }
                        $this$forEach$iv3 = $this$forEach$iv4;
                        $i$f$forEach2 = $i$f$forEach3;
                        it4 = it5;
                        str5 = str6;
                        i2 = i3;
                        xml2 = xml3;
                    }
                    str = str5;
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        CloseableKt.closeFinally(bufferedReader2, th4);
                        throw th5;
                    }
                }
            } else {
                str = "";
            }
            ArrayList sheets = new ArrayList();
            ZipEntry entry3 = zip.getEntry("xl/workbook.xml");
            if (entry3 != null) {
                Intrinsics.checkNotNull(entry3);
                ZipEntry entry4 = entry3;
                int i4 = 0;
                InputStream inputStream3 = zip.getInputStream(entry4);
                Intrinsics.checkNotNullExpressionValue(inputStream3, "getInputStream(...)");
                Reader inputStreamReader3 = new InputStreamReader(inputStream3, Charsets.UTF_8);
                BufferedReader bufferedReader3 = inputStreamReader3 instanceof BufferedReader ? (BufferedReader) inputStreamReader3 : new BufferedReader(inputStreamReader3, 8192);
                try {
                    BufferedReader it6 = bufferedReader3;
                    String text4 = TextStreamsKt.readText(it6);
                    CloseableKt.closeFinally(bufferedReader3, (Throwable) null);
                    String attrs2 = text4;
                    Sequence $this$forEach$iv5 = Regex.findAll$default(new Regex("<sheet\\b([^>]*)/?>"), attrs2, 0, 2, (Object) null);
                    int $i$f$forEach4 = 0;
                    Iterator it7 = $this$forEach$iv5.iterator();
                    while (it7.hasNext()) {
                        MatchResult match2 = (MatchResult) it7.next();
                        String xml4 = attrs2;
                        ZipEntry entry5 = entry4;
                        String attrs3 = (String) match2.getGroupValues().get(1);
                        OfficeFiles officeFiles = INSTANCE;
                        int i5 = i4;
                        Sequence $this$forEach$iv6 = $this$forEach$iv5;
                        int $i$f$forEach5 = $i$f$forEach4;
                        Iterator it8 = it7;
                        MatchResult matchResultFind$default3 = Regex.find$default(new Regex("name=\"([^\"]+)\""), attrs3, 0, 2, (Object) null);
                        String str7 = (matchResultFind$default3 == null || (groupValues7 = matchResultFind$default3.getGroupValues()) == null) ? null : (String) groupValues7.get(1);
                        if (str7 == null) {
                            str7 = str;
                        }
                        String title = officeFiles.decodeXml(str7);
                        MatchResult matchResultFind$default4 = Regex.find$default(new Regex("r:id=\"([^\"]+)\""), attrs3, 0, 2, (Object) null);
                        String rid = (matchResultFind$default4 == null || (groupValues6 = matchResultFind$default4.getGroupValues()) == null) ? null : (String) groupValues6.get(1);
                        if (rid == null) {
                            rid = str;
                        }
                        String target2 = (String) rels.get(rid);
                        if (target2 == null) {
                            target2 = str;
                        }
                        if (names.contains(target2)) {
                            ArrayList arrayList = sheets;
                            String str8 = title;
                            if (kotlin.text.StringsKt.isBlank(str8)) {
                                str8 = target2;
                            }
                            arrayList.add(TuplesKt.to(str8, target2));
                        }
                        attrs2 = xml4;
                        entry4 = entry5;
                        i4 = i5;
                        $this$forEach$iv5 = $this$forEach$iv6;
                        $i$f$forEach4 = $i$f$forEach5;
                        it7 = it8;
                    }
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        CloseableKt.closeFinally(bufferedReader3, th6);
                        throw th7;
                    }
                }
            }
            if (sheets.isEmpty()) {
                Set $this$filter$iv = names;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it9 = (String) element$iv$iv;
                    Intrinsics.checkNotNull(it9);
                    Iterable $this$filter$iv2 = $this$filter$iv;
                    HashMap rels2 = rels;
                    Set names2 = names;
                    if (new Regex("xl/worksheets/sheet\\d+\\.xml").matches(it9)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv2;
                    rels = rels2;
                    names = names2;
                }
                Iterable<String> $this$forEach$iv7 = CollectionsKt.sorted((List) destination$iv$iv);
                for (String it10 : $this$forEach$iv7) {
                    Intrinsics.checkNotNull(it10);
                    sheets.add(TuplesKt.to(kotlin.text.StringsKt.substringAfterLast$default(it10, '/', (String) null, 2, (Object) null), it10));
                    $this$forEach$iv7 = $this$forEach$iv7;
                }
            }
            ArrayList blocks = new ArrayList();
            ArrayList summary = new ArrayList();
            Iterator it11 = sheets.iterator();
            while (it11.hasNext()) {
                try {
                    Pair pair = (Pair) it11.next();
                    String title2 = (String) pair.component1();
                    InputStream inputStream4 = zip.getInputStream(zip.getEntry((String) pair.component2()));
                    Intrinsics.checkNotNullExpressionValue(inputStream4, str4);
                    Reader inputStreamReader4 = new InputStreamReader(inputStream4, Charsets.UTF_8);
                    BufferedReader bufferedReader4 = inputStreamReader4 instanceof BufferedReader ? (BufferedReader) inputStreamReader4 : new BufferedReader(inputStreamReader4, 8192);
                    try {
                        BufferedReader it12 = bufferedReader4;
                        String text5 = TextStreamsKt.readText(it12);
                        CloseableKt.closeFinally(bufferedReader4, (Throwable) null);
                        String xml5 = text5;
                        ArrayList rows = new ArrayList();
                        int total2 = 0;
                        Iterator it13 = it11;
                        ZipFile zip2 = zip;
                        Sequence $this$forEach$iv8 = Regex.findAll$default(new Regex("<row[\\s>][\\s\\S]*?</row>"), xml5, 0, 2, (Object) null);
                        int $i$f$forEach6 = 0;
                        Iterator it14 = $this$forEach$iv8.iterator();
                        while (it14.hasNext()) {
                            Object element$iv = it14.next();
                            MatchResult row = (MatchResult) element$iv;
                            int total3 = total2 + 1;
                            Sequence $this$forEach$iv9 = $this$forEach$iv8;
                            if (rows.size() < 400) {
                                final SortedMap cells = MapsKt.sortedMapOf(new Pair[0]);
                                Sequence $this$forEach$iv10 = Regex.findAll$default(new Regex("<c\\b([^>]*)>([\\s\\S]*?)</c>"), row.getValue(), 0, 2, (Object) null);
                                int $i$f$forEach7 = 0;
                                Iterator it15 = $this$forEach$iv10.iterator();
                                while (it15.hasNext()) {
                                    MatchResult cell = (MatchResult) it15.next();
                                    Sequence $this$forEach$iv11 = $this$forEach$iv10;
                                    int $i$f$forEach8 = $i$f$forEach7;
                                    String attrs4 = (String) cell.getGroupValues().get(1);
                                    Iterator it16 = it15;
                                    String body = (String) cell.getGroupValues().get(2);
                                    Object element$iv2 = element$iv;
                                    int total4 = total3;
                                    MatchResult matchResultFind$default5 = Regex.find$default(new Regex("r=\"([A-Z]+)"), attrs4, 0, 2, (Object) null);
                                    String ref = (matchResultFind$default5 == null || (groupValues5 = matchResultFind$default5.getGroupValues()) == null) ? null : (String) groupValues5.get(1);
                                    if (ref == null) {
                                        ref = str;
                                    }
                                    String str9 = str3;
                                    MatchResult matchResultFind$default6 = Regex.find$default(new Regex(str3, RegexOption.DOT_MATCHES_ALL), body, 0, 2, (Object) null);
                                    String inline = (matchResultFind$default6 == null || (groupValues4 = matchResultFind$default6.getGroupValues()) == null) ? null : (String) groupValues4.get(1);
                                    zipFile = zipFile3;
                                    try {
                                        MatchResult matchResultFind$default7 = Regex.find$default(new Regex("<v>(.*?)</v>"), body, 0, 2, (Object) null);
                                        String value = (matchResultFind$default7 == null || (groupValues3 = matchResultFind$default7.getGroupValues()) == null) ? null : (String) groupValues3.get(1);
                                        if (value == null) {
                                            value = str;
                                        }
                                        MatchResult matchResultFind$default8 = Regex.find$default(new Regex("t=\"([^\"]+)\""), attrs4, 0, 2, (Object) null);
                                        String kind = (matchResultFind$default8 == null || (groupValues2 = matchResultFind$default8.getGroupValues()) == null) ? null : (String) groupValues2.get(1);
                                        if (kind == null) {
                                            kind = str;
                                        }
                                        if (inline != null) {
                                            strDecodeXml = INSTANCE.decodeXml(inline);
                                        } else if (Intrinsics.areEqual(kind, "s")) {
                                            Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(value);
                                            if (intOrNull == null) {
                                                z = false;
                                            } else {
                                                int it17 = intOrNull.intValue();
                                                int it18 = (it17 < 0 || it17 >= shared.size()) ? 0 : 1;
                                                if (it18 == 1) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                            }
                                            if (z) {
                                                Object obj = shared.get(Integer.parseInt(value));
                                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                                strDecodeXml = (String) obj;
                                            } else if (Intrinsics.areEqual(kind, "b")) {
                                                strDecodeXml = value;
                                            } else if (Intrinsics.areEqual(value, "1")) {
                                                strDecodeXml = "VERDADERO";
                                            } else {
                                                strDecodeXml = "FALSO";
                                            }
                                        } else if (Intrinsics.areEqual(kind, "b")) {
                                            strDecodeXml = value;
                                        } else if (Intrinsics.areEqual(value, "1")) {
                                            strDecodeXml = "VERDADERO";
                                        } else {
                                            strDecodeXml = "FALSO";
                                        }
                                        String value2 = strDecodeXml;
                                        MatchResult matchResultFind$default9 = Regex.find$default(new Regex("<f[^>]*>(.*?)</f>", RegexOption.DOT_MATCHES_ALL), body, 0, 2, (Object) null);
                                        String formula = (matchResultFind$default9 == null || (groupValues = matchResultFind$default9.getGroupValues()) == null) ? null : (String) groupValues.get(1);
                                        String str10 = formula;
                                        if (!(str10 == null || kotlin.text.StringsKt.isBlank(str10))) {
                                            value2 = (kotlin.text.StringsKt.isBlank(value2) ? new StringBuilder().append("=").append(formula) : new StringBuilder().append(value2).append(" (=").append(formula).append(")")).toString();
                                        }
                                        cells.put(Integer.valueOf(INSTANCE.colIndex(ref)), kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(value2, "\t", " ", false, 4, (Object) null), "\n", " ", false, 4, (Object) null));
                                        $this$forEach$iv10 = $this$forEach$iv11;
                                        $i$f$forEach7 = $i$f$forEach8;
                                        it15 = it16;
                                        element$iv = element$iv2;
                                        total3 = total4;
                                        str3 = str9;
                                        zipFile3 = zipFile;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        zipFile3 = zipFile;
                                        try {
                                            throw th;
                                        } catch (Throwable th9) {
                                            CloseableKt.closeFinally(zipFile3, th);
                                            throw th9;
                                        }
                                    }
                                }
                                zipFile2 = zipFile3;
                                str2 = str3;
                                total = total3;
                                if (!cells.isEmpty()) {
                                    int width = ((Number) cells.lastKey()).intValue() + 1;
                                    rows.add(CollectionsKt.joinToString$default(RangesKt.until(0, width), "\t", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Integer, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$xlsx$1$6$2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        public final CharSequence invoke(int it19) {
                                            String str11 = cells.get(Integer.valueOf(it19));
                                            if (str11 == null) {
                                                str11 = "";
                                            }
                                            return str11;
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            return invoke(((Number) p1).intValue());
                                        }
                                    }, 30, (Object) null));
                                }
                            } else {
                                zipFile2 = zipFile3;
                                str2 = str3;
                                total = total3;
                            }
                            it14 = it14;
                            $this$forEach$iv8 = $this$forEach$iv9;
                            $i$f$forEach6 = $i$f$forEach6;
                            str4 = str4;
                            xml5 = xml5;
                            total2 = total;
                            str3 = str2;
                            zipFile3 = zipFile2;
                        }
                        zipFile = zipFile3;
                        String str11 = str3;
                        String str12 = str4;
                        Iterator it19 = rows.iterator();
                        if (it19.hasNext()) {
                            String it20 = (String) it19.next();
                            Integer numValueOf = Integer.valueOf(kotlin.text.StringsKt.split$default(it20, new char[]{'\t'}, false, 0, 6, (Object) null).size());
                            while (true) {
                                num = numValueOf;
                                while (true) {
                                    if (!it19.hasNext()) {
                                        break;
                                    }
                                    String it21 = (String) it19.next();
                                    numValueOf = Integer.valueOf(kotlin.text.StringsKt.split$default(it21, new char[]{'\t'}, false, 0, 6, (Object) null).size());
                                    if (num.compareTo(numValueOf) < 0) {
                                    }
                                }
                            }
                            i = 0;
                        } else {
                            i = 0;
                            num = null;
                        }
                        Integer num2 = num;
                        int columns = num2 != null ? num2.intValue() : i;
                        summary.add(title2 + ": " + total2 + " filas, " + columns + " columnas");
                        String body2 = CollectionsKt.joinToString$default(rows, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                        if (total2 > 400) {
                            body2 = body2 + "\n... y " + (total2 - 400) + " filas más";
                        }
                        blocks.add("--- hoja: " + title2 + " ---\n" + body2);
                        it11 = it13;
                        zip = zip2;
                        str4 = str12;
                        str3 = str11;
                        zipFile3 = zipFile;
                    } catch (Throwable th10) {
                        zipFile = zipFile3;
                        try {
                            throw th10;
                        } catch (Throwable th11) {
                            CloseableKt.closeFinally(bufferedReader4, th10);
                            throw th11;
                        }
                    }
                } catch (Throwable th12) {
                    th = th12;
                    th = th;
                    throw th;
                }
            }
            ZipFile zipFile4 = zipFile3;
            try {
                Found found = new Found("Libro de Excel con " + sheets.size() + " hojas. " + CollectionsKt.joinToString$default(summary, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), kotlin.text.StringsKt.take(CollectionsKt.joinToString$default(blocks, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), 60000), null, false, 12, null);
                CloseableKt.closeFinally(zipFile4, (Throwable) null);
                return found;
            } catch (Throwable th13) {
                th = th13;
                zipFile3 = zipFile4;
                th = th;
                throw th;
            }
        } catch (Throwable th14) {
            th = th14;
            th = th;
            throw th;
        }
    }

    private final int colIndex(String letters) {
        if (kotlin.text.StringsKt.isBlank(letters)) {
            return 0;
        }
        int value = 0;
        int length = letters.length();
        for (int i = 0; i < length; i++) {
            value = (value * 26) + (letters.charAt(i) - 'A') + 1;
        }
        return RangesKt.coerceAtLeast(value - 1, 0);
    }

    private final Found pptx(File file) {
        String notes;
        String str = "<[^>]+>";
        String str2 = "getInputStream(...)";
        String str3 = "";
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipFile zip = zipFile;
            int i = 0;
            Enumeration<? extends ZipEntry> enumerationEntries = zip.entries();
            Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
            Sequence $this$sortedBy$iv = SequencesKt.filter(SequencesKt.map(SequencesKt.asSequence(CollectionsKt.iterator(enumerationEntries)), new Function1<ZipEntry, String>() { // from class: com.dino.prueba.OfficeFiles$pptx$1$slides$1
                public final String invoke(ZipEntry it) {
                    return it.getName();
                }
            }), new Function1<String, Boolean>() { // from class: com.dino.prueba.OfficeFiles$pptx$1$slides$2
                public final Boolean invoke(String it) {
                    Intrinsics.checkNotNull(it);
                    return Boolean.valueOf(new Regex("ppt/slides/slide\\d+\\.xml").matches(it));
                }
            });
            List slides = SequencesKt.toList(SequencesKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.dino.prueba.OfficeFiles$pptx$lambda$41$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    String value;
                    Integer intOrNull;
                    String value2;
                    Integer intOrNull2;
                    String it = (String) t;
                    Regex regex = new Regex("\\d+");
                    Intrinsics.checkNotNull(it);
                    int iIntValue = 0;
                    MatchResult matchResultFind$default = Regex.find$default(regex, it, 0, 2, (Object) null);
                    Integer numValueOf = Integer.valueOf((matchResultFind$default == null || (value2 = matchResultFind$default.getValue()) == null || (intOrNull2 = kotlin.text.StringsKt.toIntOrNull(value2)) == null) ? 0 : intOrNull2.intValue());
                    String it2 = (String) t2;
                    Regex regex2 = new Regex("\\d+");
                    Intrinsics.checkNotNull(it2);
                    MatchResult matchResultFind$default2 = Regex.find$default(regex2, it2, 0, 2, (Object) null);
                    if (matchResultFind$default2 != null && (value = matchResultFind$default2.getValue()) != null && (intOrNull = kotlin.text.StringsKt.toIntOrNull(value)) != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue));
                }
            }));
            List $this$mapIndexed$iv = slides;
            int $i$f$mapIndexed = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
            int index$iv$iv = 0;
            for (Object item$iv$iv : $this$mapIndexed$iv) {
                int index$iv$iv2 = index$iv$iv + 1;
                if (index$iv$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String name = (String) item$iv$iv;
                int i2 = i;
                InputStream inputStream = zip.getInputStream(zip.getEntry(name));
                Intrinsics.checkNotNullExpressionValue(inputStream, str2);
                Iterable $this$mapIndexed$iv2 = $this$mapIndexed$iv;
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    BufferedReader it = bufferedReader;
                    String text = TextStreamsKt.readText(it);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    String xml = kotlin.text.StringsKt.replace$default(text, "</a:p>", "\n", false, 4, (Object) null);
                    String text2 = kotlin.text.StringsKt.trim(INSTANCE.decodeXml(new Regex(str).replace(xml, str3))).toString();
                    int $i$f$mapIndexed2 = $i$f$mapIndexed;
                    String notesName = "ppt/notesSlides/notesSlide" + (index$iv$iv + 1) + ".xml";
                    ZipEntry entry = zip.getEntry(notesName);
                    if (entry != null) {
                        Intrinsics.checkNotNull(entry);
                        OfficeFiles officeFiles = INSTANCE;
                        InputStream inputStream2 = zip.getInputStream(entry);
                        Intrinsics.checkNotNullExpressionValue(inputStream2, str2);
                        Reader inputStreamReader2 = new InputStreamReader(inputStream2, Charsets.UTF_8);
                        BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                        try {
                            BufferedReader it2 = bufferedReader2;
                            String text3 = TextStreamsKt.readText(it2);
                            CloseableKt.closeFinally(bufferedReader2, (Throwable) null);
                            notes = kotlin.text.StringsKt.trim(officeFiles.decodeXml(new Regex(str).replace(kotlin.text.StringsKt.replace$default(text3, "</a:p>", "\n", false, 4, (Object) null), str3))).toString();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader2, th);
                                throw th2;
                            }
                        }
                    } else {
                        notes = null;
                    }
                    if (notes == null) {
                        notes = str3;
                    }
                    StringBuilder $this$pptx_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439 = new StringBuilder();
                    String str4 = str;
                    String str5 = str3;
                    $this$pptx_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439.append("--- diapositiva " + (index$iv$iv + 1) + " ---\n" + text2);
                    if (!kotlin.text.StringsKt.isBlank(notes)) {
                        $this$pptx_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439.append("\n(notas: " + notes + ")");
                    }
                    String string = $this$pptx_u24lambda_u2441_u24lambda_u2440_u24lambda_u2439.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    destination$iv$iv.add(string);
                    index$iv$iv = index$iv$iv2;
                    i = i2;
                    $this$mapIndexed$iv = $this$mapIndexed$iv2;
                    str = str4;
                    $i$f$mapIndexed = $i$f$mapIndexed2;
                    str3 = str5;
                    str2 = str2;
                    zip = zip;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(bufferedReader, th3);
                        throw th4;
                    }
                }
            }
            List blocks = (List) destination$iv$iv;
            Found found = new Found("Presentación de PowerPoint, " + slides.size() + " diapositivas", kotlin.text.StringsKt.take(CollectionsKt.joinToString$default(blocks, "\n\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), 60000), null, false, 12, null);
            CloseableKt.closeFinally(zipFile, (Throwable) null);
            return found;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                CloseableKt.closeFinally(zipFile, th5);
                throw th6;
            }
        }
    }

    private final Found pdfFound(File file) {
        String text = pdfText(FilesKt.readBytes(file));
        int pages = RangesKt.coerceAtLeast(SequencesKt.count(Regex.findAll$default(new Regex("/Type\\s*/Page[^s]"), new String(FilesKt.readBytes(file), Charsets.ISO_8859_1), 0, 2, (Object) null)), 1);
        String note = text.length() < 40 ? "El PDF casi no tiene texto seleccionable: parece escaneado o hecho de imágenes." : "";
        return new Found("PDF de " + pages + " páginas", kotlin.text.StringsKt.take(text, 60000), note, text.length() < 40);
    }

    private final Found opendoc(File file) {
        String kind;
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipFile zip = zipFile;
            InputStream inputStream = zip.getInputStream(zip.getEntry("content.xml"));
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                String xml = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(text, "</text:p>", "\n", false, 4, (Object) null), "</text:h>", "\n", false, 4, (Object) null), "</table:table-cell>", "\t", false, 4, (Object) null), "</table:table-row>", "\n", false, 4, (Object) null);
                String text2 = kotlin.text.StringsKt.trim(new Regex("\n{3,}").replace(INSTANCE.decodeXml(new Regex("<[^>]+>").replace(xml, "")), "\n\n")).toString();
                String extension = FilesKt.getExtension(file);
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase = extension.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "ods")) {
                    kind = "hoja de cálculo";
                } else {
                    kind = Intrinsics.areEqual(lowerCase, "odp") ? "presentación" : "documento de texto";
                }
                Found found = new Found("OpenDocument, " + kind, kotlin.text.StringsKt.take(text2, 60000), null, false, 12, null);
                CloseableKt.closeFinally(zipFile, (Throwable) null);
                return found;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(zipFile, th3);
                throw th4;
            }
        }
    }

    private final Found oldOffice(File file) {
        String kind;
        byte[] bytes = FilesKt.readBytes(file);
        List strings = SequencesKt.toList(SequencesKt.take(SequencesKt.map(Regex.findAll$default(new Regex("[\\x20-\\x7e\\xc0-\\xff]{6,}"), new String(bytes, Charsets.ISO_8859_1), 0, 2, (Object) null), new Function1<MatchResult, String>() { // from class: com.dino.prueba.OfficeFiles$oldOffice$strings$1
            public final String invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue();
            }
        }), 400));
        String extension = FilesKt.getExtension(file);
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = extension.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, "xls")) {
            kind = "Excel antiguo";
        } else {
            kind = Intrinsics.areEqual(lowerCase, "ppt") ? "PowerPoint antiguo" : "Word antiguo";
        }
        return new Found(kind, kotlin.text.StringsKt.take(CollectionsKt.joinToString$default(strings, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), 60000), "Es un formato antiguo. El modelo lo lee mejor si se manda el archivo completo.", false, 8, null);
    }

    private final Found zipList(File file) {
        ZipFile zipFile = new ZipFile(file);
        try {
            ZipFile zip = zipFile;
            Enumeration<? extends ZipEntry> enumerationEntries = zip.entries();
            Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
            String lines = SequencesKt.joinToString$default(SequencesKt.take(SequencesKt.asSequence(CollectionsKt.iterator(enumerationEntries)), 300), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<ZipEntry, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$zipList$1$lines$1
                public final CharSequence invoke(ZipEntry it) {
                    return it.getName() + "\t" + OfficeFiles.INSTANCE.format(it.getSize());
                }
            }, 30, (Object) null);
            Found found = new Found("Comprimido, " + zip.size() + " elementos", lines, null, false, 12, null);
            CloseableKt.closeFinally(zipFile, (Throwable) null);
            return found;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipFile, th);
                throw th2;
            }
        }
    }

    private final String pdfText(byte[] bytes) {
        int at;
        StringBuilder out = new StringBuilder();
        int index = 0;
        byte[] stream = "stream".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(stream, "getBytes(...)");
        byte[] end = "endstream".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(end, "getBytes(...)");
        while (index < bytes.length && (at = indexOf(bytes, stream, index)) >= 0) {
            int start = stream.length + at;
            if (start < bytes.length && bytes[start] == 13) {
                start++;
            }
            if (start < bytes.length && bytes[start] == '\n') {
                start++;
            }
            int stop = indexOf(bytes, end, start);
            if (stop < 0) {
                break;
            }
            String header = new String(ArraysKt.copyOfRange(bytes, RangesKt.coerceAtLeast(at - 300, 0), at), Charsets.ISO_8859_1);
            byte[] data = ArraysKt.copyOfRange(bytes, start, stop);
            if (kotlin.text.StringsKt.contains$default(header, "FlateDecode", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(header, "/Image", false, 2, (Object) null)) {
                byte[] bArrInflate = inflate(data);
                if (bArrInflate == null) {
                    bArrInflate = new byte[0];
                }
                byte[] data2 = bArrInflate;
                if (!(data2.length == 0)) {
                    out.append(pdfOperators(data2)).append('\n');
                }
            } else if (!kotlin.text.StringsKt.contains$default(header, "/Image", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(header, "FlateDecode", false, 2, (Object) null)) {
                out.append(pdfOperators(data)).append('\n');
            }
            index = stop + end.length;
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return kotlin.text.StringsKt.trim(new Regex("\n{3,}").replace(new Regex("[ \\t]+").replace(string, " "), "\n\n")).toString();
    }

    private final String pdfOperators(byte[] data) {
        String text = new String(data, Charsets.ISO_8859_1);
        StringBuilder out = new StringBuilder();
        int index = 0;
        while (index < text.length()) {
            if (text.charAt(index) == '(') {
                Pair<String, Integer> pdfString = readPdfString(text, index);
                String strSubstring = text.substring(((Number) pdfString.getSecond()).intValue());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String ahead = kotlin.text.StringsKt.trimStart(kotlin.text.StringsKt.take(strSubstring, 24)).toString();
                if (kotlin.text.StringsKt.startsWith$default(ahead, "Tj", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(ahead, "'", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(ahead, "\"", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(ahead, "TJ", false, 2, (Object) null) || kotlin.text.StringsKt.startsWith$default(ahead, "]", false, 2, (Object) null)) {
                    out.append((String) pdfString.getFirst());
                }
                index = ((Number) pdfString.getSecond()).intValue();
            } else {
                if (text.charAt(index) == '\n') {
                    out.append('\n');
                }
                index++;
            }
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final Pair<String, Integer> readPdfString(String text, int open) {
        char c;
        StringBuilder out = new StringBuilder();
        int index = open + 1;
        while (index < text.length()) {
            char cCharAt = text.charAt(index);
            if (cCharAt == '\\' && index + 1 < text.length()) {
                char next = text.charAt(index + 1);
                if (next == 'n') {
                    c = '\n';
                } else if (next == 'r') {
                    c = '\r';
                } else if (next == 't') {
                    c = '\t';
                } else if (next == 'b') {
                    c = '\b';
                } else {
                    c = next == 'f' ? '\f' : next;
                }
                out.append(c);
                index += 2;
            } else {
                if (cCharAt == ')') {
                    String string = out.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return TuplesKt.to(string, Integer.valueOf(index + 1));
                }
                out.append(cCharAt);
                index++;
            }
        }
        String string2 = out.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return TuplesKt.to(string2, Integer.valueOf(text.length()));
    }

    private final void writePdf(File file, String text) {
        List lines = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.replace$default(text, "\r\n", "\n", false, 4, (Object) null), new char[]{'\n'}, false, 0, 6, (Object) null);
        List listChunked = CollectionsKt.chunked(lines, 42);
        if (listChunked.isEmpty()) {
            listChunked = CollectionsKt.listOf(CollectionsKt.listOf(""));
        }
        List pages = listChunked;
        ArrayList objects = new ArrayList();
        int fontId = 3;
        Iterable $this$map$iv = CollectionsKt.getIndices(pages);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        IntIterator it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = it.nextInt();
            destination$iv$iv.add(Integer.valueOf((item$iv$iv * 2) + 4));
        }
        List pageIds = (List) destination$iv$iv;
        Iterable $this$map$iv2 = CollectionsKt.getIndices(pages);
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        IntIterator it2 = $this$map$iv2.iterator();
        while (it2.hasNext()) {
            int item$iv$iv2 = it2.nextInt();
            destination$iv$iv2.add(Integer.valueOf((item$iv$iv2 * 2) + 5));
        }
        List contentIds = (List) destination$iv$iv2;
        writePdf$add(objects, "<< /Type /Catalog /Pages 2 0 R >>");
        writePdf$add(objects, "<< /Type /Pages /Count " + pages.size() + " /Kids [" + CollectionsKt.joinToString$default(pageIds, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Integer, CharSequence>() { // from class: com.dino.prueba.OfficeFiles.writePdf.1
            public final CharSequence invoke(int it3) {
                return it3 + " 0 R";
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }
        }, 30, (Object) null) + "] >>");
        writePdf$add(objects, "<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica /Encoding /WinAnsiEncoding >>");
        List $this$forEachIndexed$iv = pages;
        int index = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = index + 1;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String stream = INSTANCE.pdfStream((List) item$iv);
            List lines2 = lines;
            OfficeFiles officeFiles = INSTANCE;
            List pages2 = pages;
            byte[] bytes = stream.getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] compressed = officeFiles.deflate(bytes);
            writePdf$add(objects, "<< /Type /Page /Parent 2 0 R /MediaBox [0 0 612 792] /Contents " + contentIds.get(index) + " 0 R /Resources << /Font << /F1 3 0 R >> >> >>");
            byte[] bytes2 = ("<< /Length " + compressed.length + " /Filter /FlateDecode >>\nstream\n").getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            byte[] bArrPlus = ArraysKt.plus(bytes2, compressed);
            byte[] bytes3 = "\nendstream".getBytes(Charsets.ISO_8859_1);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            objects.add(ArraysKt.plus(bArrPlus, bytes3));
            index = index$iv;
            lines = lines2;
            pages = pages2;
            pageIds = pageIds;
        }
        byte[] header = "%PDF-1.4\n".getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(header, "getBytes(...)");
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write(header);
        int[] offsets = new int[objects.size() + 1];
        ArrayList $this$forEachIndexed$iv2 = objects;
        int index2 = 0;
        for (Object item$iv2 : $this$forEachIndexed$iv2) {
            int index$iv2 = index2 + 1;
            if (index2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            byte[] body = (byte[]) item$iv2;
            offsets[index2 + 1] = out.size();
            byte[] header2 = header;
            byte[] bytes4 = ((index2 + 1) + " 0 obj\n").getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            byte[] bArrPlus2 = ArraysKt.plus(bytes4, body);
            int fontId2 = fontId;
            byte[] bytes5 = "\nendobj\n".getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
            byte[] wrapped = ArraysKt.plus(bArrPlus2, bytes5);
            out.write(wrapped);
            index2 = index$iv2;
            header = header2;
            fontId = fontId2;
        }
        int xrefAt = out.size();
        StringBuilder $this$writePdf_u24lambda_u2450 = new StringBuilder();
        $this$writePdf_u24lambda_u2450.append("xref\n0 " + (objects.size() + 1) + "\n");
        $this$writePdf_u24lambda_u2450.append("0000000000 65535 f \n");
        int index3 = 1;
        int size = objects.size();
        if (1 <= size) {
            while (true) {
                String str = String.format("%010d 00000 n \n", Arrays.copyOf(new Object[]{Integer.valueOf(offsets[index3])}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                $this$writePdf_u24lambda_u2450.append(str);
                if (index3 == size) {
                    break;
                } else {
                    index3++;
                }
            }
        }
        int index4 = objects.size();
        $this$writePdf_u24lambda_u2450.append("trailer << /Size " + (index4 + 1) + " /Root 1 0 R >>\nstartxref\n" + xrefAt + "\n%%EOF");
        String xref = $this$writePdf_u24lambda_u2450.toString();
        Intrinsics.checkNotNullExpressionValue(xref, "toString(...)");
        byte[] bytes6 = xref.getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
        out.write(bytes6);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        FilesKt.writeBytes(file, byteArray);
    }

    private static final boolean writePdf$add(ArrayList<byte[]> arrayList, String body) {
        byte[] bytes = body.getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return arrayList.add(bytes);
    }

    private final String pdfStream(List<String> lines) {
        String body = CollectionsKt.joinToString$default(lines, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$pdfStream$body$1
            public final CharSequence invoke(String line) {
                Intrinsics.checkNotNullParameter(line, "line");
                return "(" + OfficeFiles.INSTANCE.pdfEscape(line) + ") Tj T*\n";
            }
        }, 30, (Object) null);
        return "BT\n/F1 12 Tf\n48 760 Td\n14 TL\n" + body + "ET\n";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String pdfEscape(String line) {
        String $this$map$iv = line;
        Collection destination$iv$iv = new ArrayList($this$map$iv.length());
        for (int i = 0; i < $this$map$iv.length(); i++) {
            char item$iv$iv = $this$map$iv.charAt(i);
            char c = ' ';
            if (' ' <= item$iv$iv && item$iv$iv < 256) {
                c = item$iv$iv;
            } else if (item$iv$iv != '\t') {
                c = '?';
            }
            destination$iv$iv.add(Character.valueOf(c));
        }
        String latin = CollectionsKt.joinToString$default((List) destination$iv$iv, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(latin, "\\", "\\\\", false, 4, (Object) null), "(", "\\(", false, 4, (Object) null), ")", "\\)", false, 4, (Object) null);
    }

    private final byte[] inflate(byte[] data) {
        int count;
        Iterator it = CollectionsKt.listOf(new Boolean[]{false, true}).iterator();
        while (it.hasNext()) {
            boolean nowrap = ((Boolean) it.next()).booleanValue();
            try {
                Inflater inflater = new Inflater(nowrap);
                inflater.setInput(data);
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                byte[] buffer = new byte[8192];
                for (int guard = 0; !inflater.finished() && guard < 2000 && (count = inflater.inflate(buffer)) != 0; guard++) {
                    out.write(buffer, 0, count);
                }
                inflater.end();
                if (out.size() > 0) {
                    return out.toByteArray();
                }
                continue;
            } catch (Exception e) {
            }
        }
        return null;
    }

    private final byte[] deflate(byte[] data) {
        int count;
        Deflater deflater = new Deflater(-1, false);
        deflater.setInput(data);
        deflater.finish();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        while (!deflater.finished() && (count = deflater.deflate(buffer)) != 0) {
            out.write(buffer, 0, count);
        }
        deflater.end();
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private final int indexOf(byte[] data, byte[] needle, int from) {
        if ((needle.length == 0) || from >= data.length) {
            return -1;
        }
        for (int index = from; index <= data.length - needle.length; index++) {
            boolean match = true;
            int length = needle.length;
            for (int offset = 0; offset < length; offset++) {
                if (data[index + offset] != needle[offset]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return index;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:30:0x0112  */
    private final void writeXlsx(File file, String text) {
        List listListOf;
        Iterable $this$map$iv = kotlin.text.StringsKt.lines(kotlin.text.StringsKt.trim(text).toString());
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String line = (String) item$iv$iv;
            if (kotlin.text.StringsKt.contains$default(line, '\t', false, 2, (Object) null)) {
                listListOf = kotlin.text.StringsKt.split$default(line, new char[]{'\t'}, false, 0, 6, (Object) null);
            } else if (kotlin.text.StringsKt.contains$default(line, '|', false, 2, (Object) null)) {
                String $this$count$iv = line;
                int count$iv = 0;
                for (int i = 0; i < $this$count$iv.length(); i++) {
                    char element$iv = $this$count$iv.charAt(i);
                    char it = element$iv == '|' ? (char) 1 : (char) 0;
                    if (it != 0) {
                        count$iv++;
                    }
                }
                if (count$iv >= 2) {
                    Iterable $this$map$iv2 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.trim(line, new char[]{'|'}), new char[]{'|'}, false, 0, 6, (Object) null);
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        String it2 = (String) item$iv$iv2;
                        destination$iv$iv2.add(kotlin.text.StringsKt.trim(it2).toString());
                    }
                    listListOf = (List) destination$iv$iv2;
                } else if (kotlin.text.StringsKt.contains$default(line, ',', false, 2, (Object) null)) {
                    listListOf = kotlin.text.StringsKt.split$default(line, new char[]{','}, false, 0, 6, (Object) null);
                } else {
                    listListOf = CollectionsKt.listOf(line);
                }
            } else if (kotlin.text.StringsKt.contains$default(line, ',', false, 2, (Object) null)) {
                listListOf = kotlin.text.StringsKt.split$default(line, new char[]{','}, false, 0, 6, (Object) null);
            } else {
                listListOf = CollectionsKt.listOf(line);
            }
            destination$iv$iv.add(listListOf);
        }
        Collection collectionListOf = (List) destination$iv$iv;
        if (collectionListOf.isEmpty()) {
            collectionListOf = CollectionsKt.listOf(CollectionsKt.listOf(""));
        }
        List rows = collectionListOf;
        StringBuilder $this$writeXlsx_u24lambda_u2458 = new StringBuilder();
        int i2 = 0;
        $this$writeXlsx_u24lambda_u2458.append("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>");
        $this$writeXlsx_u24lambda_u2458.append("<worksheet xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\"><sheetData>");
        List $this$forEachIndexed$iv = rows;
        int $i$f$forEachIndexed = 0;
        int rowIndex = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv = rowIndex + 1;
            if (rowIndex < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Iterable cells = (List) item$iv;
            $this$writeXlsx_u24lambda_u2458.append("<row r=\"" + (rowIndex + 1) + "\">");
            int colIndex = 0;
            for (Object item$iv2 : cells) {
                int index$iv2 = colIndex + 1;
                if (colIndex < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List rows2 = rows;
                String value = (String) item$iv2;
                int i3 = i2;
                String ref = INSTANCE.colName(colIndex) + (rowIndex + 1);
                $this$writeXlsx_u24lambda_u2458.append("<c r=\"" + ref + "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">" + INSTANCE.xmlEscape(value) + "</t></is></c>");
                colIndex = index$iv2;
                rows = rows2;
                i2 = i3;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                $i$f$forEachIndexed = $i$f$forEachIndexed;
            }
            $this$writeXlsx_u24lambda_u2458.append("</row>");
            rowIndex = index$iv;
            rows = rows;
        }
        $this$writeXlsx_u24lambda_u2458.append("</sheetData></worksheet>");
        String sheet = $this$writeXlsx_u24lambda_u2458.toString();
        Intrinsics.checkNotNullExpressionValue(sheet, "toString(...)");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
        try {
            ZipOutputStream zip = zipOutputStream;
            writeXlsx$lambda$60$put$59(zip, "[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/><Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/></Types>");
            writeXlsx$lambda$60$put$59(zip, "_rels/.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/></Relationships>");
            writeXlsx$lambda$60$put$59(zip, "xl/workbook.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><workbook xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\"><sheets><sheet name=\"Hoja1\" sheetId=\"1\" r:id=\"rId1\"/></sheets></workbook>");
            writeXlsx$lambda$60$put$59(zip, "xl/_rels/workbook.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/></Relationships>");
            writeXlsx$lambda$60$put$59(zip, "xl/worksheets/sheet1.xml", sheet);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipOutputStream, th);
                throw th2;
            }
        }
    }

    private static final void writeXlsx$lambda$60$put$59(ZipOutputStream $zip, String name, String data) throws IOException {
        $zip.putNextEntry(new ZipEntry(name));
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        $zip.write(bytes);
        $zip.closeEntry();
    }

    private final void writePptx(File file, String text) {
        Throwable th;
        String str = "";
        List listSplit = new Regex("\n\\s*\n").split(kotlin.text.StringsKt.trim(text).toString(), 0);
        if (listSplit.isEmpty()) {
            listSplit = CollectionsKt.listOf(text);
        }
        List slides = listSplit;
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file));
        try {
            ZipOutputStream zip = zipOutputStream;
            String overrides = CollectionsKt.joinToString$default(CollectionsKt.getIndices(slides), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Integer, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$writePptx$1$overrides$1
                public final CharSequence invoke(int it) {
                    return "<Override PartName=\"/ppt/slides/slide" + (it + 1) + ".xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slide+xml\"/>";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }
            }, 30, (Object) null);
            writePptx$lambda$64$put$62(zip, "[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/ppt/presentation.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.presentation.main+xml\"/>" + overrides + "</Types>");
            writePptx$lambda$64$put$62(zip, "_rels/.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"ppt/presentation.xml\"/></Relationships>");
            String sldIds = CollectionsKt.joinToString$default(CollectionsKt.getIndices(slides), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Integer, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$writePptx$1$sldIds$1
                public final CharSequence invoke(int it) {
                    return "<p:sldId id=\"" + (it + 256) + "\" r:id=\"rId" + (it + 1) + "\"/>";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }
            }, 30, (Object) null);
            writePptx$lambda$64$put$62(zip, "ppt/presentation.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:presentation xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\"><p:sldIdLst>" + sldIds + "</p:sldIdLst></p:presentation>");
            writePptx$lambda$64$put$62(zip, "ppt/_rels/presentation.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">" + CollectionsKt.joinToString$default(CollectionsKt.getIndices(slides), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Integer, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$writePptx$1$1
                public final CharSequence invoke(int it) {
                    return "<Relationship Id=\"rId" + (it + 1) + "\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/slide\" Target=\"slides/slide" + (it + 1) + ".xml\"/>";
                }

                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }
            }, 30, (Object) null) + "</Relationships>");
            List $this$forEachIndexed$iv = slides;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    try {
                        CollectionsKt.throwIndexOverflow();
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(zipOutputStream, th);
                            throw th3;
                        }
                    }
                }
                String slide = (String) item$iv;
                String lines = CollectionsKt.joinToString$default(kotlin.text.StringsKt.lines(slide), str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.OfficeFiles$writePptx$1$2$lines$1
                    public final CharSequence invoke(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return "<a:p><a:r><a:t>" + OfficeFiles.INSTANCE.xmlEscape(it) + "</a:t></a:r></a:p>";
                    }
                }, 30, (Object) null);
                String str2 = str;
                List slides2 = slides;
                try {
                    writePptx$lambda$64$put$62(zip, "ppt/slides/slide" + (index$iv + 1) + ".xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><p:sld xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:p=\"http://schemas.openxmlformats.org/presentationml/2006/main\"><p:cSld><p:spTree><p:nvGrpSpPr><p:cNvPr id=\"1\" name=\"\"/><p:cNvGrpSpPr/><p:nvPr/></p:nvGrpSpPr><p:grpSpPr/><p:sp><p:nvSpPr><p:cNvPr id=\"2\" name=\"Texto\"/><p:cNvSpPr/><p:nvPr/></p:nvSpPr><p:spPr/><p:txBody><a:bodyPr/><a:lstStyle/>" + lines + "</p:txBody></p:sp></p:spTree></p:cSld></p:sld>");
                    index$iv = index$iv2;
                    str = str2;
                    slides = slides2;
                } catch (Throwable th4) {
                    th = th4;
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, (Throwable) null);
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static final void writePptx$lambda$64$put$62(ZipOutputStream $zip, String name, String data) throws IOException {
        $zip.putNextEntry(new ZipEntry(name));
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        $zip.write(bytes);
        $zip.closeEntry();
    }

    private final String colName(int index) {
        StringBuilder out = new StringBuilder();
        for (int n = index + 1; n > 0; n = (n - 1) / 26) {
            int rem = (n - 1) % 26;
            out.insert(0, (char) (rem + 65));
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String stripLineNumbers(String content) {
        boolean numbered;
        String it;
        boolean z = true;
        Iterable lines = kotlin.text.StringsKt.split$default(content, new char[]{'\n'}, false, 0, 6, (Object) null);
        Iterable $this$all$iv = lines;
        if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
            Iterator it2 = $this$all$iv.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    numbered = true;
                    break;
                }
                Object element$iv = it2.next();
                String line = (String) element$iv;
                if (!(kotlin.text.StringsKt.isBlank(line) || new Regex("\\s*\\d+\\|.*").matches(line))) {
                    numbered = false;
                    break;
                }
            }
        } else {
            numbered = true;
        }
        if (numbered) {
            Iterable $this$any$iv = lines;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                do {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    it = (String) element$iv2;
                } while (!kotlin.text.StringsKt.contains$default(it, '|', false, 2, (Object) null));
            } else {
                z = false;
            }
            if (z) {
                return CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.OfficeFiles.stripLineNumbers.2
                    public final CharSequence invoke(String it4) {
                        Intrinsics.checkNotNullParameter(it4, "it");
                        return new Regex("^\\s*\\d+\\|").replace(it4, "");
                    }
                }, 30, (Object) null);
            }
        }
        return content;
    }

    private final void stamp(File file) {
        HashMap<String, Long> map = seen;
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        map.put(absolutePath, Long.valueOf(file.lastModified()));
    }

    private final boolean fresh(File file) {
        Long l = seen.get(file.getAbsolutePath());
        return l != null && l.longValue() == file.lastModified();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String xmlEscape(String text) {
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(text, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String decodeXml(String text) {
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(text, "&amp;", "&", false, 4, (Object) null), "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&quot;", "\"", false, 4, (Object) null), "&apos;", "'", false, 4, (Object) null);
    }

    private final String stripTags(String raw) {
        return kotlin.text.StringsKt.trim(new Regex("\n{3,}").replace(new Regex("[ \\t]+").replace(new Regex("<[^>]+>").replace(new Regex("(?i)<br\\s*/?>|</(p|div|h\\d|li|tr)>").replace(new Regex("(?is)<(script|style)[^>]*>.*?</\\1>").replace(raw, " "), "\n"), " "), " "), "\n\n")).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String format(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        double kb = bytes / 1024.0d;
        if (kb < 1024.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(kb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        double mb = kb / 1024.0d;
        if (mb < 1024.0d) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(mb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(mb / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }
}
