package com.dino.prueba;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MeetingNotes.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000Å\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\"\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004\u0081\u0001\u0082\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010F\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020IJ\u0018\u0010J\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u0006H\u0002J\u000e\u0010L\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000bJ\u0010\u0010M\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000bH\u0002J\u0010\u0010N\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000bH\u0002J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010O\u001a\u00020PJ\u0010\u0010Q\u001a\u00020R2\u0006\u0010G\u001a\u00020\u000bH\u0002J\u0018\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u0006H\u0002J\u0010\u0010W\u001a\u00020\u00062\u0006\u0010K\u001a\u00020\u0006H\u0002J\u0010\u0010X\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000bH\u0002J\u0018\u0010Y\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020\u000fH\u0002J,\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00060\\2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020\u00062\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00060\\H\u0002J$\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00060\\2\u0006\u0010]\u001a\u00020\u00062\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00060\\H\u0002J\u000e\u0010`\u001a\u00020&2\u0006\u0010a\u001a\u00020bJ\u0018\u0010c\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020\u000fH\u0002J \u0010d\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010a\u001a\u00020b2\u0006\u0010Z\u001a\u00020\u000fH\u0002J\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010G\u001a\u00020\u000bJ\u0018\u0010e\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010f\u001a\u00020bH\u0002J\u0006\u0010g\u001a\u00020\u000fJ\u0010\u0010h\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000bH\u0002J\u0006\u0010i\u001a\u00020\u0006J\u0010\u0010j\u001a\u00020&2\u0006\u0010k\u001a\u00020bH\u0002J\b\u0010l\u001a\u00020&H\u0002J\u0006\u0010m\u001a\u00020&J \u0010n\u001a\u00020\u00062\u0006\u0010o\u001a\u00020\u00062\u0006\u0010p\u001a\u00020\u00062\u0006\u0010q\u001a\u00020\u000fH\u0002J\u0010\u0010r\u001a\u00020P2\u0006\u0010a\u001a\u00020bH\u0002J\u0006\u0010s\u001a\u00020tJ\u0018\u0010u\u001a\u00020&2\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010v\u001a\u00020\u000fH\u0002J\u0018\u0010w\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020IH\u0002J\u0010\u0010x\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000bH\u0002J\u0010\u0010y\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000bH\u0002J\b\u0010z\u001a\u00020&H\u0002J\u0018\u0010{\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020\u0006H\u0002J\u0010\u0010|\u001a\u00020&2\u0006\u0010}\u001a\u00020 H\u0002J\u0006\u0010~\u001a\u00020&J\u000e\u0010@\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u000bJ\u0011\u0010\u007f\u001a\u00020b2\u0007\u0010\u0080\u0001\u001a\u00020bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\"\u0010$\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00101\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\u000e\u00104\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020\u000609X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<09X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010A\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060B09X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010C\u001a\n \u0019*\u0004\u0018\u00010D0DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0083\u0001"}, d2 = {"Lcom/dino/prueba/MeetingNotes;", "", "()V", "CHUNK_MS", "", "LIVE_CHANNEL", "", "LIVE_ID", "", "MAX_SECONDS", "appCtx", "Landroid/content/Context;", "bars", "", "callActive", "", "getCallActive", "()Z", "setCallActive", "(Z)V", "callFeeding", "capture", "Ljava/lang/Thread;", "clock", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "extracting", "heard", "lastBuffer", "lastExtract", "lastNoted", "level", "", "limitTick", "com/dino/prueba/MeetingNotes$limitTick$1", "Lcom/dino/prueba/MeetingNotes$limitTick$1;", "listener", "Lkotlin/Function0;", "", "getListener", "()Lkotlin/jvm/functions/Function0;", "setListener", "(Lkotlin/jvm/functions/Function0;)V", "listening", "liveId", "lock", "main", "Landroid/os/Handler;", "notedStamp", "onStarted", "getOnStarted", "setOnStarted", "partial", "pcm", "Ljava/io/ByteArrayOutputStream;", "pcmLock", "pending", "", "phase", "points", "Lcom/dino/prueba/MeetingNotes$Point;", "recorder", "Landroid/media/AudioRecord;", "startedAt", "title", "transcript", "Lkotlin/Pair;", "work", "Ljava/util/concurrent/ExecutorService;", "writingUntil", "act", "context", "args", "Lorg/json/JSONObject;", "addPoint", "text", "beginListen", "captureLoop", "clearLive", "seconds", "", "current", "Ljava/io/File;", "ensure", "manager", "Landroid/app/NotificationManager;", "name", "escape", "extractAsync", "extractNow", "force", "extractPoints", "", "chunk", "previos", "fallbackPoints", "feedCallPcm", "raw", "", "flushChunk", "hearChunk", "ingest", "bytes", "live", "maybeExtract", "noteId", "paintBars", "buffer", "ping", "releaseCallFeed", "render", "noteTitle", "summary", "done", "rmsOf", "shot", "Lcom/dino/prueba/MeetingNotes$Shot;", "showLive", "noted", "start", "status", "stop", "stopCapture", "summarize", "synthBars", "levelNow", "takeFromCall", "wavOf", "pcmBytes", "Point", "Shot", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MeetingNotes {
    public static final int $stable;
    private static final long CHUNK_MS = 20000;
    private static final String LIVE_CHANNEL = "dino-reunion";
    private static final int LIVE_ID = 44;
    private static final int MAX_SECONDS = 7200;
    private static Context appCtx;
    private static final float[] bars;
    private static volatile boolean callActive;
    private static volatile boolean callFeeding;
    private static Thread capture;
    private static volatile boolean extracting;
    private static int heard;
    private static long lastBuffer;
    private static long lastExtract;
    private static float level;
    private static volatile Function0<Unit> listener;
    private static boolean listening;
    private static long notedStamp;
    private static volatile Function0<Unit> onStarted;
    private static final List<String> pending;
    private static final List<Point> points;
    private static AudioRecord recorder;
    private static long startedAt;
    private static final List<Pair<String, String>> transcript;
    private static long writingUntil;
    public static final MeetingNotes INSTANCE = new MeetingNotes();
    private static final Object lock = new Object();
    private static final ExecutorService work = Executors.newSingleThreadExecutor();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final DateTimeFormatter clock = DateTimeFormatter.ofPattern("HH:mm");
    private static final Object pcmLock = new Object();
    private static final ByteArrayOutputStream pcm = new ByteArrayOutputStream();
    private static String liveId = "";
    private static String title = "Reunión";
    private static String lastNoted = "";
    private static String phase = "escuchando";
    private static String partial = "";
    private static final MeetingNotes$limitTick$1 limitTick = new MeetingNotes$limitTick$1();

    /* JADX INFO: compiled from: MeetingNotes.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/dino/prueba/MeetingNotes$Point;", "", "hora", "", "texto", "(Ljava/lang/String;Ljava/lang/String;)V", "getHora", "()Ljava/lang/String;", "getTexto", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Point {
        public static final int $stable = 0;
        private final String hora;
        private final String texto;

        public static /* synthetic */ Point copy$default(Point point, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = point.hora;
            }
            if ((i & 2) != 0) {
                str2 = point.texto;
            }
            return point.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getHora() {
            return this.hora;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTexto() {
            return this.texto;
        }

        public final Point copy(String hora, String texto) {
            Intrinsics.checkNotNullParameter(hora, "hora");
            Intrinsics.checkNotNullParameter(texto, "texto");
            return new Point(hora, texto);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Point)) {
                return false;
            }
            Point point = (Point) other;
            return Intrinsics.areEqual(this.hora, point.hora) && Intrinsics.areEqual(this.texto, point.texto);
        }

        public int hashCode() {
            return (this.hora.hashCode() * 31) + this.texto.hashCode();
        }

        public String toString() {
            return "Point(hora=" + this.hora + ", texto=" + this.texto + ")";
        }

        public Point(String hora, String texto) {
            Intrinsics.checkNotNullParameter(hora, "hora");
            Intrinsics.checkNotNullParameter(texto, "texto");
            this.hora = hora;
            this.texto = texto;
        }

        public final String getHora() {
            return this.hora;
        }

        public final String getTexto() {
            return this.texto;
        }
    }

    private MeetingNotes() {
    }

    /* JADX INFO: compiled from: MeetingNotes.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0002\u0010\u0018J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0016HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\tHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0010HÆ\u0003J\t\u0010:\u001a\u00020\u0012HÆ\u0003J\u0097\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0005HÆ\u0001J\u0013\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u0012HÖ\u0001J\t\u0010?\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010 R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&¨\u0006@"}, d2 = {"Lcom/dino/prueba/MeetingNotes$Shot;", "", "live", "", "title", "", "elapsed", "", "level", "", "points", "", "Lcom/dino/prueba/MeetingNotes$Point;", "lines", "partial", "bars", "", "heard", "", "writing", "last", "notedStamp", "", "phase", "(ZLjava/lang/String;DFLjava/util/List;Ljava/util/List;Ljava/lang/String;[FIZLjava/lang/String;JLjava/lang/String;)V", "getBars", "()[F", "getElapsed", "()D", "getHeard", "()I", "getLast", "()Ljava/lang/String;", "getLevel", "()F", "getLines", "()Ljava/util/List;", "getLive", "()Z", "getNotedStamp", "()J", "getPartial", "getPhase", "getPoints", "getTitle", "getWriting", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Shot {
        public static final int $stable = 8;
        private final float[] bars;
        private final double elapsed;
        private final int heard;
        private final String last;
        private final float level;
        private final List<Point> lines;
        private final boolean live;
        private final long notedStamp;
        private final String partial;
        private final String phase;
        private final List<Point> points;
        private final String title;
        private final boolean writing;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLive() {
            return this.live;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final boolean getWriting() {
            return this.writing;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getLast() {
            return this.last;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final long getNotedStamp() {
            return this.notedStamp;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getPhase() {
            return this.phase;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getElapsed() {
            return this.elapsed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final float getLevel() {
            return this.level;
        }

        public final List<Point> component5() {
            return this.points;
        }

        public final List<Point> component6() {
            return this.lines;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getPartial() {
            return this.partial;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final float[] getBars() {
            return this.bars;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getHeard() {
            return this.heard;
        }

        public final Shot copy(boolean live, String title, double elapsed, float level, List<Point> points, List<Point> lines, String partial, float[] bars, int heard, boolean writing, String last, long notedStamp, String phase) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(points, "points");
            Intrinsics.checkNotNullParameter(lines, "lines");
            Intrinsics.checkNotNullParameter(partial, "partial");
            Intrinsics.checkNotNullParameter(bars, "bars");
            Intrinsics.checkNotNullParameter(last, "last");
            Intrinsics.checkNotNullParameter(phase, "phase");
            return new Shot(live, title, elapsed, level, points, lines, partial, bars, heard, writing, last, notedStamp, phase);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Shot)) {
                return false;
            }
            Shot shot = (Shot) other;
            return this.live == shot.live && Intrinsics.areEqual(this.title, shot.title) && Double.compare(this.elapsed, shot.elapsed) == 0 && Float.compare(this.level, shot.level) == 0 && Intrinsics.areEqual(this.points, shot.points) && Intrinsics.areEqual(this.lines, shot.lines) && Intrinsics.areEqual(this.partial, shot.partial) && Intrinsics.areEqual(this.bars, shot.bars) && this.heard == shot.heard && this.writing == shot.writing && Intrinsics.areEqual(this.last, shot.last) && this.notedStamp == shot.notedStamp && Intrinsics.areEqual(this.phase, shot.phase);
        }

        public int hashCode() {
            return (((((((((((((((((((((((Boolean.hashCode(this.live) * 31) + this.title.hashCode()) * 31) + Double.hashCode(this.elapsed)) * 31) + Float.hashCode(this.level)) * 31) + this.points.hashCode()) * 31) + this.lines.hashCode()) * 31) + this.partial.hashCode()) * 31) + Arrays.hashCode(this.bars)) * 31) + Integer.hashCode(this.heard)) * 31) + Boolean.hashCode(this.writing)) * 31) + this.last.hashCode()) * 31) + Long.hashCode(this.notedStamp)) * 31) + this.phase.hashCode();
        }

        public String toString() {
            return "Shot(live=" + this.live + ", title=" + this.title + ", elapsed=" + this.elapsed + ", level=" + this.level + ", points=" + this.points + ", lines=" + this.lines + ", partial=" + this.partial + ", bars=" + Arrays.toString(this.bars) + ", heard=" + this.heard + ", writing=" + this.writing + ", last=" + this.last + ", notedStamp=" + this.notedStamp + ", phase=" + this.phase + ")";
        }

        public Shot(boolean live, String title, double elapsed, float level, List<Point> list, List<Point> list2, String partial, float[] bars, int heard, boolean writing, String last, long notedStamp, String phase) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(list, "points");
            Intrinsics.checkNotNullParameter(list2, "lines");
            Intrinsics.checkNotNullParameter(partial, "partial");
            Intrinsics.checkNotNullParameter(bars, "bars");
            Intrinsics.checkNotNullParameter(last, "last");
            Intrinsics.checkNotNullParameter(phase, "phase");
            this.live = live;
            this.title = title;
            this.elapsed = elapsed;
            this.level = level;
            this.points = list;
            this.lines = list2;
            this.partial = partial;
            this.bars = bars;
            this.heard = heard;
            this.writing = writing;
            this.last = last;
            this.notedStamp = notedStamp;
            this.phase = phase;
        }

        public final boolean getLive() {
            return this.live;
        }

        public final String getTitle() {
            return this.title;
        }

        public final double getElapsed() {
            return this.elapsed;
        }

        public final float getLevel() {
            return this.level;
        }

        public final List<Point> getPoints() {
            return this.points;
        }

        public final List<Point> getLines() {
            return this.lines;
        }

        public final String getPartial() {
            return this.partial;
        }

        public final float[] getBars() {
            return this.bars;
        }

        public final int getHeard() {
            return this.heard;
        }

        public final boolean getWriting() {
            return this.writing;
        }

        public final String getLast() {
            return this.last;
        }

        public final long getNotedStamp() {
            return this.notedStamp;
        }

        public final String getPhase() {
            return this.phase;
        }
    }

    static {
        float[] fArr = new float[24];
        for (int i = 0; i < 24; i++) {
            fArr[i] = 0.08f;
        }
        bars = fArr;
        points = new ArrayList();
        pending = new ArrayList();
        transcript = new ArrayList();
        $stable = 8;
    }

    public final Function0<Unit> getOnStarted() {
        return onStarted;
    }

    public final void setOnStarted(Function0<Unit> function0) {
        onStarted = function0;
    }

    public final boolean getCallActive() {
        return callActive;
    }

    public final void setCallActive(boolean z) {
        callActive = z;
    }

    public final Function0<Unit> getListener() {
        return listener;
    }

    public final void setListener(Function0<Unit> function0) {
        listener = function0;
    }

    public final boolean live() {
        return listening;
    }

    public final String noteId() {
        return liveId;
    }

    public final int heard(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (listening) {
            return points.size();
        }
        File file = current(context);
        if (!file.exists()) {
            return 0;
        }
        Sequence $this$count$iv = kotlin.text.StringsKt.lineSequence(FilesKt.readText(file, Charsets.UTF_8));
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            String it = (String) element$iv;
            if (kotlin.text.StringsKt.startsWith$default(it, "* ", false, 2, (Object) null) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final String title(Context context) {
        List groupValues;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (listening && (!kotlin.text.StringsKt.isBlank(title))) {
            return title;
        }
        File file = current(context);
        if (!file.exists()) {
            return "";
        }
        String string = null;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("titulo=(.*)"), FilesKt.readText(file, Charsets.UTF_8), 0, 2, (Object) null);
        if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = (String) groupValues.get(1)) != null) {
            string = kotlin.text.StringsKt.trim(str).toString();
        }
        return string == null ? "" : string;
    }

    public final Shot shot() {
        Shot shot;
        synchronized (lock) {
            int i = 0;
            double elapsed = startedAt > 0 ? RangesKt.coerceAtLeast((System.currentTimeMillis() - startedAt) / 1000.0d, 0.0d) : 0.0d;
            boolean z = listening;
            String str = title;
            float f = level;
            List list = CollectionsKt.toList(points);
            Iterable $this$map$iv = transcript;
            int $i$f$map = 0;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Pair it = (Pair) item$iv$iv;
                destination$iv$iv.add(new Point((String) it.getFirst(), (String) it.getSecond()));
                $this$map$iv = $this$map$iv;
                $i$f$map = $i$f$map;
                i = i;
            }
            ArrayList arrayList = (List) destination$iv$iv;
            String str2 = partial;
            float[] fArr = bars;
            float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            shot = new Shot(z, str, elapsed, f, list, arrayList, str2, fArrCopyOf, heard, System.currentTimeMillis() < writingUntil || Intrinsics.areEqual(phase, "resumiendo"), lastNoted, notedStamp, phase);
        }
        return shot;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String act(Context context, JSONObject args) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        String strOptString = args.optString("accion");
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -1293665946:
                    if (strOptString.equals("estado")) {
                        return status(context);
                    }
                    break;
                case 1557845417:
                    if (strOptString.equals("detener")) {
                        return stop(context);
                    }
                    break;
                case 1947835643:
                    if (strOptString.equals("iniciar")) {
                        return start(context, args);
                    }
                    break;
            }
        }
        return "No conozco esa acción de la reunión.";
    }

    private final String start(Context context, JSONObject args) throws JSONException {
        if (!args.optBoolean("confirmado")) {
            return "La persona todavía no confirmó que sea una nota de reunión.";
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") != 0) {
            return "Falta el permiso del micrófono para tomar nota de la reunión.";
        }
        if (listening) {
            return "Ya estoy tomando nota de la reunión.";
        }
        String strOptString = args.optString("titulo");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "Reunión";
        }
        String nextTitle = strOptString;
        NoteStore noteStore = NoteStore.INSTANCE;
        JSONObject jSONObjectPut = new JSONObject().put("titulo", nextTitle).put("carpeta", "Reuniones");
        Intrinsics.checkNotNull(nextTitle);
        JSONObject jSONObjectPut2 = jSONObjectPut.put("contenido", render(nextTitle, "", false));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        JSONObject note = noteStore.create(context, jSONObjectPut2);
        synchronized (lock) {
            String strOptString2 = note.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            liveId = strOptString2;
            title = nextTitle;
            startedAt = System.currentTimeMillis();
            lastExtract = startedAt;
            listening = true;
            callFeeding = callActive;
            pcm.reset();
            phase = "escuchando";
            level = 0.0f;
            writingUntil = 0L;
            notedStamp = 0L;
            lastNoted = "";
            heard = 0;
            extracting = false;
            lastBuffer = 0L;
            partial = "";
            ArraysKt.fill$default(bars, 0.08f, 0, 0, 6, (Object) null);
            points.clear();
            pending.clear();
            transcript.clear();
            Unit unit = Unit.INSTANCE;
        }
        File file = current(context);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeText(file, "titulo=" + nextTitle + "\nid=" + liveId + "\ninicio=" + startedAt + "\n", Charsets.UTF_8);
        Context app = context.getApplicationContext();
        appCtx = app;
        main.removeCallbacks(limitTick);
        main.postDelayed(limitTick, 5000L);
        Intrinsics.checkNotNull(app);
        showLive(app, false);
        MeetingPanel.INSTANCE.show(app);
        ping();
        final Function0<Unit> function0 = onStarted;
        if (function0 != null) {
            main.post(new Runnable() { // from class: com.dino.prueba.MeetingNotes$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            beginListen(app);
        }
        return "Estoy tomando nota de «" + nextTitle + "». Sigue en la llamada, no cuelgues. Cuando la persona diga que terminó o que dejes de tomar nota, llama detener.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String stop(Context context) throws Throwable {
        byte[] leftover;
        JSONObject jSONObjectCreate;
        List groupValues;
        String str;
        List groupValues2;
        String str2;
        if (!listening && !current(context).exists()) {
            return "No estoy tomando nota de una reunión.";
        }
        listening = false;
        callFeeding = false;
        phase = "resumiendo";
        main.removeCallbacks(limitTick);
        ping();
        stopCapture();
        synchronized (pcmLock) {
            leftover = pcm.toByteArray();
            pcm.reset();
        }
        Context app = context.getApplicationContext();
        if (leftover.length >= 3200) {
            Intrinsics.checkNotNull(app);
            Intrinsics.checkNotNull(leftover);
            hearChunk(app, leftover, true);
        }
        long waitUntil = System.currentTimeMillis() + 12000;
        while (extracting && System.currentTimeMillis() < waitUntil) {
            Thread.sleep(80L);
        }
        File file = current(context);
        String raw = file.exists() ? FilesKt.readText(file, Charsets.UTF_8) : "";
        String str3 = title;
        String string = null;
        if (kotlin.text.StringsKt.isBlank(str3)) {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("titulo=(.*)"), raw, 0, 2, (Object) null);
            String string2 = (matchResultFind$default == null || (groupValues2 = matchResultFind$default.getGroupValues()) == null || (str2 = (String) groupValues2.get(1)) == null) ? null : kotlin.text.StringsKt.trim(str2).toString();
            if (string2 == null) {
                string2 = "";
            }
            String str4 = string2;
            if (kotlin.text.StringsKt.isBlank(str4)) {
                str4 = "Reunión";
            }
            str3 = str4;
        }
        String noteTitle = str3;
        String str5 = liveId;
        if (kotlin.text.StringsKt.isBlank(str5)) {
            MatchResult matchResultFind$default2 = Regex.find$default(new Regex("id=(.*)"), raw, 0, 2, (Object) null);
            if (matchResultFind$default2 != null && (groupValues = matchResultFind$default2.getGroupValues()) != null && (str = (String) groupValues.get(1)) != null) {
                string = kotlin.text.StringsKt.trim(str).toString();
            }
            str5 = string == null ? "" : string;
        }
        String id = str5;
        Intrinsics.checkNotNull(app);
        String summary = summarize(app, noteTitle);
        String body = render(noteTitle, summary, true);
        if ((!kotlin.text.StringsKt.isBlank(id)) && NoteStore.INSTANCE.get(context, id) != null) {
            NoteStore noteStore = NoteStore.INSTANCE;
            JSONObject jSONObjectPut = new JSONObject().put("titulo", noteTitle).put("carpeta", "Reuniones").put("contenido", body);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            jSONObjectCreate = noteStore.update(context, id, jSONObjectPut);
        } else {
            NoteStore noteStore2 = NoteStore.INSTANCE;
            JSONObject jSONObjectPut2 = new JSONObject().put("titulo", noteTitle).put("carpeta", "Reuniones").put("contenido", body);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            jSONObjectCreate = noteStore2.create(context, jSONObjectPut2);
        }
        JSONObject note = jSONObjectCreate;
        synchronized (lock) {
            liveId = "";
            startedAt = 0L;
            phase = "escuchando";
            level = 0.0f;
            writingUntil = 0L;
            partial = "";
            ArraysKt.fill$default(bars, 0.08f, 0, 0, 6, (Object) null);
            pending.clear();
            Unit unit = Unit.INSTANCE;
        }
        file.delete();
        clearLive(app);
        MeetingPanel.INSTANCE.close();
        NotePanel notePanel = NotePanel.INSTANCE;
        String strOptString = note.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        notePanel.show(context, strOptString, "fecha");
        ping();
        String strOptString2 = note.optString("id");
        NoteStore noteStore3 = NoteStore.INSTANCE;
        String strOptString3 = note.optString("contenido");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        return "Dejé de tomar nota. Quedó en Reuniones, id " + strOptString2 + ".\n" + noteStore3.plain(strOptString3);
    }

    private final String status(Context context) {
        if (!listening && !current(context).exists()) {
            return "No estoy tomando nota de una reunión.";
        }
        int count = points.size();
        String str = lastNoted;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "(nada aún)";
        }
        String last = str;
        int minutes = startedAt > 0 ? (int) ((System.currentTimeMillis() - startedAt) / 60000) : 0;
        if (listening) {
            return "Tomando nota de «" + title + "» hace " + minutes + " min; llevo " + count + " puntos importantes. Último: " + last;
        }
        return "La nota está pausada. Llevo " + count + " puntos.";
    }

    public final void beginListen(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (listening && !callFeeding) {
            Thread thread = capture;
            boolean z = false;
            if (thread != null && thread.isAlive()) {
                z = true;
            }
            if (z) {
                return;
            }
            final Context app = context.getApplicationContext();
            appCtx = app;
            Thread it = new Thread(new Runnable() { // from class: com.dino.prueba.MeetingNotes$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    MeetingNotes.beginListen$lambda$12(app);
                }
            }, "dino-reunion-mic");
            it.start();
            capture = it;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginListen$lambda$12(Context $app) {
        MeetingNotes meetingNotes = INSTANCE;
        Intrinsics.checkNotNull($app);
        meetingNotes.captureLoop($app);
    }

    public final void takeFromCall() {
        if (listening) {
            callFeeding = true;
            stopCapture();
        }
    }

    public final void releaseCallFeed() {
        Context app;
        callFeeding = false;
        if (listening && (app = appCtx) != null) {
            beginListen(app);
        }
    }

    public final void feedCallPcm(byte[] raw) {
        Context app;
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (listening && callFeeding) {
            if ((raw.length == 0) || (app = appCtx) == null) {
                return;
            }
            ingest(app, raw);
        }
    }

    private final void stopCapture() {
        Unit unit;
        Unit unit2;
        Thread thread = capture;
        capture = null;
        try {
            Result.Companion companion = Result.Companion;
            MeetingNotes meetingNotes = this;
            AudioRecord audioRecord = recorder;
            if (audioRecord != null) {
                audioRecord.stop();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (thread != null && thread != Thread.currentThread()) {
            try {
                Result.Companion companion3 = Result.Companion;
                MeetingNotes meetingNotes2 = this;
                thread.join(1500L);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        try {
            Result.Companion companion5 = Result.Companion;
            MeetingNotes meetingNotes3 = this;
            AudioRecord audioRecord2 = recorder;
            if (audioRecord2 != null) {
                audioRecord2.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        recorder = null;
    }

    private final void captureLoop(final Context context) {
        int min = AudioRecord.getMinBufferSize(16000, 16, 2);
        AudioRecord built = new AudioRecord.Builder().setAudioSource(1).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(16000).setChannelMask(16).build()).setBufferSizeInBytes(Math.max(min, 640 * 4)).build();
        recorder = built;
        short[] chunk = new short[640];
        try {
            built.startRecording();
            while (listening) {
                if (startedAt > 0 && System.currentTimeMillis() - startedAt >= 7200000) {
                    work.execute(new Runnable() { // from class: com.dino.prueba.MeetingNotes$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            MeetingNotes.captureLoop$lambda$17(context);
                        }
                    });
                    break;
                }
                int read = built.read(chunk, 0, chunk.length);
                if (read > 0) {
                    if (callFeeding) {
                        break;
                    }
                    byte[] bytes = new byte[read * 2];
                    for (int index = 0; index < read; index++) {
                        short s = chunk[index];
                        bytes[index * 2] = (byte) (s & 255);
                        bytes[(index * 2) + 1] = (byte) ((s >> 8) & 255);
                    }
                    ingest(context, bytes);
                }
            }
            try {
                Result.Companion companion = Result.Companion;
                MeetingNotes meetingNotes = this;
                built.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                MeetingNotes meetingNotes2 = this;
                built.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (recorder != built) {
                return;
            }
        } catch (Exception e) {
            try {
                Result.Companion companion5 = Result.Companion;
                built.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            try {
                Result.Companion companion7 = Result.Companion;
                built.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            if (recorder != built) {
                return;
            }
        } catch (Throwable th5) {
            try {
                Result.Companion companion9 = Result.Companion;
                built.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion10 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th6));
            }
            try {
                Result.Companion companion11 = Result.Companion;
                built.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th7) {
                Result.Companion companion12 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th7));
            }
            if (recorder != built) {
                throw th5;
            }
            recorder = null;
            throw th5;
        }
        recorder = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureLoop$lambda$17(Context $context) throws Throwable {
        Intrinsics.checkNotNullParameter($context, "$context");
        INSTANCE.stop($context);
    }

    private final void ingest(Context context, byte[] bytes) {
        if (bytes.length < 2) {
            return;
        }
        double rms = rmsOf(bytes);
        level = RangesKt.coerceIn((float) (rms / 4000.0d), 0.05f, 1.0f);
        lastBuffer = System.currentTimeMillis();
        paintBars(bytes);
        synchronized (pcmLock) {
            pcm.write(bytes);
            Unit unit = Unit.INSTANCE;
        }
        if (System.currentTimeMillis() - lastExtract >= CHUNK_MS) {
            flushChunk(context, false);
        }
        ping();
    }

    private final void flushChunk(final Context context, final boolean force) {
        final byte[] raw;
        synchronized (pcmLock) {
            raw = pcm.toByteArray();
            pcm.reset();
        }
        lastExtract = System.currentTimeMillis();
        if (raw.length >= 3200 || force) {
            work.execute(new Runnable() { // from class: com.dino.prueba.MeetingNotes$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    MeetingNotes.flushChunk$lambda$22(context, raw, force);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void flushChunk$lambda$22(Context $context, byte[] $raw, boolean $force) throws Throwable {
        Intrinsics.checkNotNullParameter($context, "$context");
        MeetingNotes meetingNotes = INSTANCE;
        Context applicationContext = $context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Intrinsics.checkNotNull($raw);
        meetingNotes.hearChunk(applicationContext, $raw, $force);
    }

    private final void hearChunk(Context context, byte[] raw, boolean force) throws Throwable {
        Object obj;
        if (raw.length < 3200) {
            return;
        }
        double rms = rmsOf(raw);
        if (force || rms >= 180.0d) {
            if (!force || rms >= 80.0d) {
                synchronized (lock) {
                    try {
                        if (!extracting || force) {
                            extracting = true;
                            Unit unit = Unit.INSTANCE;
                            synchronized (lock) {
                                try {
                                    Iterable $this$map$iv = CollectionsKt.takeLast(points, 15);
                                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                    for (Object item$iv$iv : $this$map$iv) {
                                        try {
                                            Point it = (Point) item$iv$iv;
                                            destination$iv$iv.add(it.getTexto());
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    }
                                    List previos = (List) destination$iv$iv;
                                    try {
                                        Result.Companion companion = Result.Companion;
                                        MeetingNotes $this$hearChunk_u24lambda_u2427 = this;
                                        obj = Result.constructor-impl(new GeminiClient(new UserStore(context), new PhoneTools(context)).hearMeeting($this$hearChunk_u24lambda_u2427.wavOf(raw), previos));
                                    } catch (Throwable th2) {
                                        Result.Companion companion2 = Result.Companion;
                                        obj = Result.constructor-impl(ResultKt.createFailure(th2));
                                    }
                                    if (Result.isFailure-impl(obj)) {
                                        obj = null;
                                    }
                                    JSONObject heardJson = (JSONObject) obj;
                                    String strOptString = heardJson != null ? heardJson.optString("texto") : null;
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                    String said = kotlin.text.StringsKt.trim(strOptString).toString();
                                    ArrayList arrayList = new ArrayList();
                                    JSONArray list = heardJson != null ? heardJson.optJSONArray("puntos") : null;
                                    if (list == null) {
                                        list = new JSONArray();
                                    }
                                    int length = list.length();
                                    for (int i = 0; i < length; i++) {
                                        String strOptString2 = list.optString(i);
                                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                        String point = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(strOptString2).toString(), new char[]{'-', 8226, ' '});
                                        if (!kotlin.text.StringsKt.isBlank(point)) {
                                            arrayList.add(point);
                                        }
                                    }
                                    if (!kotlin.text.StringsKt.isBlank(said)) {
                                        String stamp = LocalTime.now().format(clock);
                                        synchronized (lock) {
                                            heard++;
                                            transcript.add(TuplesKt.to(stamp, said));
                                            partial = "";
                                            lastNoted = said;
                                            notedStamp = System.currentTimeMillis();
                                            writingUntil = notedStamp + 4200;
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                        FilesKt.appendText(current(context), "- " + said + "\n", Charsets.UTF_8);
                                    }
                                    Iterable $this$forEach$iv = arrayList.isEmpty() ^ true ? arrayList : fallbackPoints(said, previos);
                                    for (Object element$iv : $this$forEach$iv) {
                                        INSTANCE.addPoint(context, (String) element$iv);
                                        $this$forEach$iv = $this$forEach$iv;
                                    }
                                    String id = liveId;
                                    if (!kotlin.text.StringsKt.isBlank(id)) {
                                        try {
                                            Result.Companion companion3 = Result.Companion;
                                            MeetingNotes $this$hearChunk_u24lambda_u2430 = this;
                                            NoteStore noteStore = NoteStore.INSTANCE;
                                            try {
                                                JSONObject jSONObjectPut = new JSONObject().put("contenido", $this$hearChunk_u24lambda_u2430.render(title, "", false));
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                                Result.constructor-impl(noteStore.update(context, id, jSONObjectPut));
                                            } catch (Throwable th3) {
                                                th = th3;
                                                Result.Companion companion4 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                    synchronized (lock) {
                                        extracting = false;
                                        Unit unit3 = Unit.INSTANCE;
                                    }
                                    if (listening) {
                                        boolean z = true;
                                        if (!(!kotlin.text.StringsKt.isBlank(said)) && !(!arrayList.isEmpty())) {
                                            z = false;
                                        }
                                        showLive(context, z);
                                    }
                                    ping();
                                    return;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        } else {
                            try {
                                synchronized (pcmLock) {
                                    pcm.write(raw);
                                    Unit unit4 = Unit.INSTANCE;
                                }
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                    throw th;
                }
            }
        }
    }

    private final double rmsOf(byte[] raw) {
        int count = raw.length / 2;
        if (count <= 0) {
            return 0.0d;
        }
        double energy = 0.0d;
        for (int index = 0; index < count; index++) {
            int lo = raw[index * 2] & 255;
            int hi = raw[(index * 2) + 1];
            int sample = (short) ((hi << 8) | lo);
            energy += ((double) sample) * ((double) sample);
        }
        return Math.sqrt(energy / ((double) count));
    }

    private final byte[] wavOf(byte[] pcmBytes) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] bytes = "RIFF".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        out.write(bytes);
        wavOf$writeInt(out, pcmBytes.length + 36);
        byte[] bytes2 = "WAVE".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        out.write(bytes2);
        byte[] bytes3 = "fmt ".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        out.write(bytes3);
        wavOf$writeInt(out, 16);
        wavOf$writeShort(out, 1);
        wavOf$writeShort(out, 1);
        wavOf$writeInt(out, 16000);
        wavOf$writeInt(out, 16000 * 2);
        wavOf$writeShort(out, 2);
        wavOf$writeShort(out, 16);
        byte[] bytes4 = "data".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        out.write(bytes4);
        wavOf$writeInt(out, pcmBytes.length);
        out.write(pcmBytes);
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private static final void wavOf$writeInt(ByteArrayOutputStream out, int value) {
        out.write(value & 255);
        out.write((value >> 8) & 255);
        out.write((value >> 16) & 255);
        out.write((value >> 24) & 255);
    }

    private static final void wavOf$writeShort(ByteArrayOutputStream out, int value) {
        out.write(value & 255);
        out.write((value >> 8) & 255);
    }

    private final void paintBars(byte[] buffer) {
        int i;
        int i2 = 2;
        int count = buffer.length / 2;
        short[] samples = new short[count];
        int index = 0;
        while (true) {
            i = 1;
            if (index >= count) {
                break;
            }
            int lo = buffer[index * 2] & 255;
            int hi = buffer[(index * 2) + 1];
            samples[index] = (short) ((hi << 8) | lo);
            index++;
        }
        int index2 = 24;
        float[] next = new float[24];
        int n = RangesKt.coerceAtLeast(count, 2);
        float peak = 1.0E-4f;
        int bin = 0;
        while (bin < index2) {
            int freq = ((RangesKt.coerceAtLeast((n / 2) - i2, i) / index2) * bin) + i2;
            double re = 0.0d;
            double im = 0.0d;
            int index3 = 0;
            while (index3 < n) {
                float[] next2 = next;
                double window = 0.5d - (Math.cos((((double) index3) * 6.283185307179586d) / ((double) RangesKt.coerceAtLeast(n - 1, i))) * 0.5d);
                double sample = (((double) samples[index3]) / 32768.0d) * window;
                short[] samples2 = samples;
                double angle = ((((double) freq) * (-6.283185307179586d)) * ((double) index3)) / ((double) n);
                re += Math.cos(angle) * sample;
                im += Math.sin(angle) * sample;
                index3++;
                count = count;
                next = next2;
                samples = samples2;
                i = 1;
            }
            int count2 = count;
            short[] samples3 = samples;
            float[] next3 = next;
            float power = (float) Math.sqrt((re * re) + (im * im));
            next3[bin] = power;
            if (power > peak) {
                peak = power;
            }
            bin++;
            count = count2;
            next = next3;
            samples = samples3;
            i2 = 2;
            index2 = 24;
            i = 1;
        }
        float[] next4 = next;
        synchronized (lock) {
            int length = bars.length;
            for (int index4 = 0; index4 < length; index4++) {
                float wanted = RangesKt.coerceIn(next4[index4] / peak, 0.06f, 1.0f);
                float[] fArr = bars;
                fArr[index4] = fArr[index4] + ((wanted - bars[index4]) * 0.45f);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void synthBars(float levelNow) {
        double t = System.currentTimeMillis() / 180.0d;
        synchronized (lock) {
            int length = bars.length;
            for (int index = 0; index < length; index++) {
                float wave = (float) Math.abs(Math.sin((((double) index) * 0.55d) + t));
                float wanted = RangesKt.coerceIn((((0.72f * wave) + 0.28f) * levelNow) + 0.08f, 0.06f, 1.0f);
                float[] fArr = bars;
                fArr[index] = fArr[index] + ((wanted - bars[index]) * 0.4f);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    private final void maybeExtract(Context context) {
        boolean z;
        synchronized (lock) {
            z = true;
            if (!(!pending.isEmpty()) || extracting) {
                z = false;
            } else if (System.currentTimeMillis() - lastExtract < CHUNK_MS) {
                int length = 0;
                for (String it : pending) {
                    length += it.length();
                }
                if (length < 280) {
                    z = false;
                }
            }
        }
        boolean due = z;
        if (due) {
            extractAsync(context);
        }
    }

    private final void extractAsync(final Context context) {
        work.execute(new Runnable() { // from class: com.dino.prueba.MeetingNotes$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                MeetingNotes.extractAsync$lambda$36(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void extractAsync$lambda$36(Context $context) {
        Intrinsics.checkNotNullParameter($context, "$context");
        MeetingNotes meetingNotes = INSTANCE;
        Context applicationContext = $context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        meetingNotes.extractNow(applicationContext, false);
    }

    private final void extractNow(Context context, boolean force) {
        Object objFallbackPoints;
        Ref.ObjectRef previos = new Ref.ObjectRef();
        synchronized (lock) {
            if (extracting) {
                return;
            }
            if (pending.isEmpty()) {
                return;
            }
            if (!force && System.currentTimeMillis() - lastExtract < 4000) {
                int length = 0;
                for (String it : pending) {
                    length += it.length();
                }
                if (length < 280) {
                    return;
                }
            }
            extracting = true;
            String strJoinToString$default = CollectionsKt.joinToString$default(pending, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            Iterable $this$map$iv = CollectionsKt.takeLast(points, 15);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Point it2 = (Point) item$iv$iv;
                destination$iv$iv.add(it2.getTexto());
            }
            previos.element = (List) destination$iv$iv;
            pending.clear();
            lastExtract = System.currentTimeMillis();
            Unit unit = Unit.INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                MeetingNotes $this$extractNow_u24lambda_u2440 = this;
                objFallbackPoints = Result.constructor-impl($this$extractNow_u24lambda_u2440.extractPoints(context, strJoinToString$default, (List) previos.element));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objFallbackPoints = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.exceptionOrNull-impl(objFallbackPoints) != null) {
                objFallbackPoints = INSTANCE.fallbackPoints(strJoinToString$default, (List) previos.element);
            }
            Iterable found = (List) objFallbackPoints;
            Iterable $this$forEach$iv = found;
            for (Object element$iv : $this$forEach$iv) {
                String point = (String) element$iv;
                INSTANCE.addPoint(context, point);
            }
            synchronized (lock) {
                extracting = false;
                Unit unit2 = Unit.INSTANCE;
            }
            if (listening) {
                showLive(context, !((Collection) found).isEmpty());
            }
            ping();
        }
    }

    private final List<String> extractPoints(Context context, String chunk, List<String> previos) throws JSONException {
        Object obj;
        String strJoinToString$default = CollectionsKt.joinToString$default(previos, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.MeetingNotes$extractPoints$before$1
            public final CharSequence invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return "- " + it;
            }
        }, 30, (Object) null);
        if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "(ninguno)";
        }
        String before = strJoinToString$default;
        String prompt = kotlin.text.StringsKt.trimIndent("\n            Este texto es un tramo de una reunión.\n            1) Limpia lo dicho, sin muletillas.\n            2) Saca solo los puntos importantes nuevos: decisiones, tareas con responsable, fechas, cifras, acuerdos, problemas.\n            Cada punto en una frase corta. No repitas los que ya están anotados. Si no hay nada importante, lista vacía.\n            Responde solo JSON: {\"texto\":\"...\",\"puntos\":[\"...\"]}\n\n            Puntos ya anotados:\n            " + before + "\n\n            Tramo:\n            " + chunk + "\n        ");
        String raw = new GeminiClient(new UserStore(context), new PhoneTools(context)).complete(prompt);
        String it = kotlin.text.StringsKt.substringBeforeLast$default(kotlin.text.StringsKt.substringAfter$default(raw, "{", (String) null, 2, (Object) null), "}", (String) null, 2, (Object) null);
        String json = kotlin.text.StringsKt.isBlank(it) ? raw : "{" + it + "}";
        try {
            Result.Companion companion = Result.Companion;
            MeetingNotes meetingNotes = this;
            obj = Result.constructor-impl(new JSONObject(json));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        JSONObject data = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
        if (data == null) {
            return fallbackPoints(chunk, previos);
        }
        JSONArray list = data.optJSONArray("puntos");
        if (list == null) {
            list = new JSONArray();
        }
        List out = new ArrayList();
        int length = list.length();
        for (int i = 0; i < length; i++) {
            String strOptString = list.optString(i);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String point = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.trim(strOptString).toString(), new char[]{'-', 8226, ' '});
            if (!kotlin.text.StringsKt.isBlank(point)) {
                out.add(point);
            }
        }
        return CollectionsKt.take(out, 5);
    }

    private final List<String> fallbackPoints(String chunk, List<String> previos) {
        String clean = kotlin.text.StringsKt.trim(chunk).toString();
        if (clean.length() < 24) {
            return CollectionsKt.emptyList();
        }
        List<String> $this$any$iv = previos;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (kotlin.text.StringsKt.equals(it, clean, true)) {
                    z = true;
                    break;
                }
            }
        }
        return z ? CollectionsKt.emptyList() : CollectionsKt.listOf(kotlin.text.StringsKt.take(clean, 180));
    }

    private final void addPoint(Context context, String text) {
        boolean z;
        String point = kotlin.text.StringsKt.trim(text).toString();
        if (kotlin.text.StringsKt.isBlank(point)) {
            return;
        }
        String stamp = LocalTime.now().format(clock);
        synchronized (lock) {
            Iterable $this$any$iv = points;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        Point it2 = (Point) element$iv;
                        if (kotlin.text.StringsKt.equals(it2.getTexto(), point, true)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return;
            }
            List<Point> list = points;
            Intrinsics.checkNotNull(stamp);
            list.add(new Point(stamp, point));
            lastNoted = point;
            notedStamp = System.currentTimeMillis();
            writingUntil = notedStamp + 4200;
            Unit unit = Unit.INSTANCE;
            FilesKt.appendText(current(context), "* " + stamp + " " + point + "\n", Charsets.UTF_8);
            String id = liveId;
            if (!kotlin.text.StringsKt.isBlank(id)) {
                try {
                    Result.Companion companion = Result.Companion;
                    MeetingNotes $this$addPoint_u24lambda_u2450 = this;
                    NoteStore noteStore = NoteStore.INSTANCE;
                    JSONObject jSONObjectPut = new JSONObject().put("contenido", $this$addPoint_u24lambda_u2450.render(title, "", false));
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    Result.constructor-impl(noteStore.update(context, id, jSONObjectPut));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            showLive(context, true);
            ping();
            main.postDelayed(new Runnable() { // from class: com.dino.prueba.MeetingNotes$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    MeetingNotes.addPoint$lambda$51();
                }
            }, 4250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addPoint$lambda$51() {
        INSTANCE.ping();
    }

    private final String summarize(Context context, String noteTitle) {
        List lines;
        List noted;
        Object obj;
        synchronized (lock) {
            lines = CollectionsKt.toList(transcript);
        }
        synchronized (lock) {
            Iterable $this$map$iv = points;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Point it = (Point) item$iv$iv;
                destination$iv$iv.add(it.getTexto());
            }
            noted = (List) destination$iv$iv;
        }
        if (lines.isEmpty() && noted.isEmpty()) {
            return "";
        }
        String transcriptText = CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.dino.prueba.MeetingNotes$summarize$transcriptText$1
            public final CharSequence invoke(Pair<String, String> pair) {
                Intrinsics.checkNotNullParameter(pair, "it");
                return "[" + pair.getFirst() + "] " + pair.getSecond();
            }
        }, 30, (Object) null);
        String strJoinToString$default = CollectionsKt.joinToString$default(noted, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<String, CharSequence>() { // from class: com.dino.prueba.MeetingNotes$summarize$prompt$1
            public final CharSequence invoke(String it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return "- " + it2;
            }
        }, 30, (Object) null);
        if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "(ninguno)";
        }
        String str = transcriptText;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "(sin voz)";
        }
        String prompt = kotlin.text.StringsKt.trimIndent("\n            Reunión: " + noteTitle + "\n\n            Puntos anotados durante la reunión:\n            " + ((Object) strJoinToString$default) + "\n\n            Transcripción:\n            " + ((Object) str) + "\n\n            Escribe en el idioma de la reunión, en markdown simple, exactamente estas secciones:\n            '## Resumen' (3 a 6 frases), '## Decisiones' (lista), '## Pendientes' (lista con responsable y fecha si se dijeron)\n            y '## Otros puntos' (lista). Si una sección no tiene nada, pon 'Nada.'\n        ");
        try {
            Result.Companion companion = Result.Companion;
            MeetingNotes meetingNotes = this;
            obj = Result.constructor-impl(new GeminiClient(new UserStore(context), new PhoneTools(context)).complete(prompt));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "";
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String render(String noteTitle, String summary, boolean done) {
        ChronoLocalDateTime<LocalDate> chronoLocalDateTimeNow;
        List noted;
        List heardLines;
        String body;
        if (startedAt > 0) {
            chronoLocalDateTimeNow = Instant.ofEpochMilli(startedAt).atZone(ZoneId.systemDefault()).toLocalDateTime();
        } else {
            chronoLocalDateTimeNow = LocalDateTime.now();
        }
        LocalDateTime localDateTime = chronoLocalDateTimeNow;
        StringBuilder $this$render_u24lambda_u2458 = new StringBuilder();
        $this$render_u24lambda_u2458.append("Reunión del " + localDateTime.toLocalDate() + " · inicio " + localDateTime.toLocalTime().format(clock));
        if (done) {
            $this$render_u24lambda_u2458.append(" · fin " + LocalTime.now().format(clock));
        }
        String meta = $this$render_u24lambda_u2458.toString();
        Intrinsics.checkNotNullExpressionValue(meta, "toString(...)");
        List parts = CollectionsKt.mutableListOf(new String[]{"<p class=\"meta\">" + escape(meta) + "</p>"});
        if (true ^ kotlin.text.StringsKt.isBlank(summary)) {
            parts.add(NoteStore.INSTANCE.toHtml(kotlin.text.StringsKt.trim(summary).toString()));
        }
        parts.add("<h2>Puntos importantes" + (done ? "" : " (durante la reunión)") + "</h2>");
        synchronized (lock) {
            noted = CollectionsKt.toList(points);
        }
        if (noted.isEmpty()) {
            parts.add("<p><em>Todavía nada importante.</em></p>");
        } else {
            parts.add("<ul>" + CollectionsKt.joinToString$default(noted, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Point, CharSequence>() { // from class: com.dino.prueba.MeetingNotes.render.1
                public final CharSequence invoke(Point it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return "<li><span class=\"hora\">" + MeetingNotes.INSTANCE.escape(it.getHora()) + "</span> " + MeetingNotes.INSTANCE.escape(it.getTexto()) + "</li>";
                }
            }, 30, (Object) null) + "</ul>");
        }
        synchronized (lock) {
            heardLines = CollectionsKt.toList(transcript);
        }
        if (heardLines.isEmpty()) {
            body = "<p><em>Todavía no hay audio con voz.</em></p>";
        } else {
            body = CollectionsKt.joinToString$default(heardLines, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Pair<? extends String, ? extends String>, CharSequence>() { // from class: com.dino.prueba.MeetingNotes$render$body$1
                public final CharSequence invoke(Pair<String, String> pair) {
                    Intrinsics.checkNotNullParameter(pair, "it");
                    return "<p class=\"tramo\"><span class=\"hora\">" + MeetingNotes.INSTANCE.escape((String) pair.getFirst()) + "</span> " + MeetingNotes.INSTANCE.escape((String) pair.getSecond()) + "</p>";
                }
            }, 30, (Object) null);
        }
        parts.add("<details><summary>Transcripción completa</summary>" + body + "</details>");
        return CollectionsKt.joinToString$default(parts, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final void showLive(Context context, boolean noted) {
        NotificationManager notificationManager;
        if (listening && (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) != null) {
            MeetingTexts meetingTextsOf = MeetingTexts.INSTANCE.of(new UserStore(context).language());
            NotesTexts notesTextsOf = NotesTexts.INSTANCE.of(new UserStore(context).language());
            ensure(notificationManager, meetingTextsOf.getChannel());
            int size = points.size();
            String strFill = (noted && (kotlin.text.StringsKt.isBlank(lastNoted) ^ true)) ? meetingTextsOf.fill(meetingTextsOf.getNoted(), TuplesKt.to("text", lastNoted)) : clock(shot().getElapsed()) + " · " + (size == 1 ? notesTextsOf.getMeetingOnePoint() : notesTextsOf.fill(notesTextsOf.getMeetingPoints(), TuplesKt.to("count", String.valueOf(size))));
            NotificationCompat.Builder builderAddAction = new NotificationCompat.Builder(context, LIVE_CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(noted ? meetingTextsOf.fill(meetingTextsOf.getNoted(), TuplesKt.to("text", kotlin.text.StringsKt.take(lastNoted, 42))) : notesTextsOf.getMeetingLive()).setContentText(strFill).setStyle(new NotificationCompat.BigTextStyle().bigText(strFill)).setContentIntent(PendingIntent.getActivity(context, LIVE_ID, new Intent(context, (Class<?>) MainActivity.class).addFlags(536870912).putExtra("meeting", true), 201326592)).setOngoing(true).setOnlyAlertOnce(!noted).setSilent(!noted).setShowWhen(true).setUsesChronometer(true).setWhen(startedAt).setCategory("progress").setPriority(noted ? 1 : 0).setVisibility(1).addAction(0, meetingTextsOf.getStop(), PendingIntent.getBroadcast(context, 45, new Intent(context, (Class<?>) MeetingActionReceiver.class).putExtra("accion", "detener"), 201326592));
            Intrinsics.checkNotNullExpressionValue(builderAddAction, "addAction(...)");
            notificationManager.notify(LIVE_ID, builderAddAction.build());
        }
    }

    private final void clearLive(Context context) {
        NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        manager.cancel(LIVE_ID);
    }

    private final void ensure(NotificationManager manager, String name) {
        if (manager.getNotificationChannel(LIVE_CHANNEL) == null) {
            NotificationChannel channel = new NotificationChannel(LIVE_CHANNEL, name, 3);
            channel.setSound(null, null);
            channel.enableVibration(false);
            manager.createNotificationChannel(channel);
        }
    }

    private final void ping() {
        main.post(new Runnable() { // from class: com.dino.prueba.MeetingNotes$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MeetingNotes.ping$lambda$61();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ping$lambda$61() {
        Function0<Unit> function0 = listener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final String clock(double seconds) {
        StringBuilder sbAppend;
        int whole = RangesKt.coerceAtLeast((int) seconds, 0);
        int hours = whole / 3600;
        int minutes = (whole % 3600) / 60;
        int secs = whole % 60;
        Function1 pad = new Function1<Integer, String>() { // from class: com.dino.prueba.MeetingNotes$clock$pad$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final String invoke(int value) {
                return kotlin.text.StringsKt.padStart(String.valueOf(value), 2, '0');
            }
        };
        Object objInvoke = pad.invoke(Integer.valueOf(minutes));
        Object objInvoke2 = pad.invoke(Integer.valueOf(secs));
        if (hours > 0) {
            sbAppend = new StringBuilder();
            sbAppend = sbAppend.append(hours).append(":");
        } else {
            sbAppend = new StringBuilder();
        }
        return sbAppend.append(objInvoke).append(":").append(objInvoke2).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String escape(String text) {
        return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(text, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
    }

    private final File current(Context context) {
        return new File(context.getFilesDir(), "user/reunion-actual.txt");
    }
}
