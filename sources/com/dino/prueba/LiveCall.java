package com.dino.prueba;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LiveCall.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000ï\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001Q\b\u0007\u0018\u0000 ¶\u00012\u00020\u0001:\u0004µ\u0001¶\u0001B¡\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012 \b\u0002\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0002\u0010\u0014J\u0010\u0010e\u001a\u00020\t2\u0006\u0010f\u001a\u00020\tH\u0002J\b\u0010g\u001a\u00020\u0006H\u0002J\u0018\u0010h\u001a\u00020\t2\u0006\u0010i\u001a\u00020\t2\u0006\u0010j\u001a\u00020,H\u0002J\u0018\u0010k\u001a\u00020\u00062\u0006\u0010l\u001a\u00020K2\u0006\u0010m\u001a\u00020,H\u0002J\u0012\u0010n\u001a\u00020\u00062\b\b\u0002\u0010o\u001a\u00020\tH\u0002J\b\u0010p\u001a\u00020\u0006H\u0002J(\u0010q\u001a\u00020\u00062\u0006\u0010r\u001a\u00020^2\u0006\u0010f\u001a\u00020\t2\u0006\u0010s\u001a\u00020\t2\u0006\u0010t\u001a\u00020\tH\u0002J \u0010u\u001a\u00020\u00062\u0006\u0010r\u001a\u00020^2\u0006\u0010f\u001a\u00020\t2\u0006\u0010s\u001a\u00020\tH\u0002J\u0010\u0010v\u001a\u00020\t2\u0006\u0010s\u001a\u00020\tH\u0002J\"\u0010w\u001a\u00020\t2\u0006\u0010s\u001a\u00020\t2\u0006\u0010x\u001a\u00020\t2\b\b\u0002\u0010y\u001a\u00020\u0010H\u0002J\u0006\u0010z\u001a\u00020\u0006J\b\u0010{\u001a\u00020\u0010H\u0002J\u0010\u0010|\u001a\u00020\u00102\u0006\u0010f\u001a\u00020\tH\u0002J\u0010\u0010}\u001a\u00020\u00102\u0006\u0010f\u001a\u00020\tH\u0002J\b\u0010~\u001a\u00020\u0006H\u0002J\u0010\u0010\u007f\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\tH\u0002J#\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010l\u001a\u00020K2\u0007\u0010\u0081\u0001\u001a\u00020,2\u0007\u0010\u0082\u0001\u001a\u00020,H\u0002J\t\u0010\u0083\u0001\u001a\u00020\u0006H\u0002J<\u0010\u0084\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020\t2\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0006\u0010s\u001a\u00020\t2\u0006\u0010x\u001a\u00020\t2\u0006\u0010t\u001a\u00020\tH\u0002J=\u0010\u0088\u0001\u001a\u00020\u00062\u0007\u0010\u0085\u0001\u001a\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0006\u0010s\u001a\u00020\t2\u0006\u0010x\u001a\u00020\tH\u0002J\u0019\u0010\u008a\u0001\u001a\u00020\t2\u0006\u0010s\u001a\u00020\t2\u0006\u0010x\u001a\u00020\tH\u0002J\u0012\u0010\u008b\u0001\u001a\u00020\u00062\u0007\u0010\u008c\u0001\u001a\u00020\u0010H\u0002J\t\u0010\u008d\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u008e\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u008f\u0001\u001a\u00020\u0006H\u0002J\u0013\u0010\u0090\u0001\u001a\u00020\u00062\b\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002J\u001b\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010r\u001a\u00020^2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J,\u0010\u0096\u0001\u001a\u00020\u00062\u0006\u0010r\u001a\u00020^2\u0007\u0010\u0097\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020\t2\u0007\u0010\u0099\u0001\u001a\u00020\tH\u0002J\u001c\u0010\u009a\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020\t2\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0002J\u001c\u0010\u009d\u0001\u001a\u00020\t2\u0007\u0010\u0098\u0001\u001a\u00020\t2\b\u0010\u009b\u0001\u001a\u00030\u009c\u0001H\u0002J$\u0010\u009e\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0001\u001a\u00020\t2\u0007\u0010 \u0001\u001a\u00020\t2\u0007\u0010¡\u0001\u001a\u00020\u0010H\u0002J\u0019\u0010¢\u0001\u001a\u00020\t2\u0006\u0010s\u001a\u00020\t2\u0006\u0010x\u001a\u00020\tH\u0002JA\u0010£\u0001\u001a\u00020\u00062\b\u0010¤\u0001\u001a\u00030¥\u00012\b\u0010¦\u0001\u001a\u00030§\u00012\u0006\u0010s\u001a\u00020\t2\u0006\u0010x\u001a\u00020\t2\t\b\u0002\u0010¨\u0001\u001a\u00020\t2\t\b\u0002\u0010©\u0001\u001a\u00020\tJ\u001e\u0010ª\u0001\u001a\u00020\u00062\u0013\u0010«\u0001\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u00060\rH\u0002J\u0007\u0010¬\u0001\u001a\u00020\u0006J\u0018\u0010\u00ad\u0001\u001a\u00020\u00062\r\u0010®\u0001\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\t\u0010¯\u0001\u001a\u00020\u0006H\u0002J!\u0010°\u0001\u001a\u00020\t2\n\u0010±\u0001\u001a\u0005\u0018\u00010²\u00012\n\u0010³\u0001\u001a\u0005\u0018\u00010´\u0001H\u0002R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000RN\u0010\u001d\u001aB\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00100\u0010 \u001f* \u0012\f\u0012\n \u001f*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000RN\u0010*\u001aB\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00100\u0010 \u001f* \u0012\f\u0012\n \u001f*\u0004\u0018\u00010\t0\t\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u001e0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020K0JX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010M\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0004\n\u0002\u0010NR\u000e\u0010O\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u00020QX\u0082\u0004¢\u0006\u0004\n\u0002\u0010RR\u000e\u0010S\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010U\u001a\u0004\u0018\u00010VX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010]\u001a\u0004\u0018\u00010^X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010_\u001a\n \u001f*\u0004\u0018\u00010`0`X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006·\u0001"}, d2 = {"Lcom/dino/prueba/LiveCall;", "", "context", "Landroid/content/Context;", "onReady", "Lkotlin/Function0;", "", "onLevels", "Lkotlin/Function3;", "", "", "", "onFail", "Lkotlin/Function1;", "onClosed", "onText", "", "brain", "Lcom/dino/prueba/GeminiClient;", "onTool", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lcom/dino/prueba/GeminiClient;Lkotlin/jvm/functions/Function1;)V", "aiFrames", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lcom/dino/prueba/LiveCall$AiFrame;", "aiLevel", "aiShown", "", "aiSmooth", "callLang", "cancelled", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "client", "Lokhttp3/OkHttpClient;", "echo", "Landroid/media/audiofx/AcousticEchoCanceler;", "ending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "failWhy", "geminiKey", "geminiModel", "geminiVoice", "handledCalls", "heard", "", "hushUntil", "lastPlayed", "main", "Landroid/os/Handler;", "mascotName", "meShown", "meetingCaps", "meetingRestart", "micLevel", "micSmooth", "modelBusy", "muted", "getMuted", "()Z", "setMuted", "(Z)V", "noise", "Landroid/media/audiofx/NoiseSuppressor;", "openai", "openaiBackend", "openaiExpiresAt", "openaiKey", "openaiModel", "openaiVoice", "openingKind", "openingLine", "outputsSent", "playLatency", "playQueue", "Ljava/util/concurrent/LinkedBlockingQueue;", "", "playRate", "previousMode", "Ljava/lang/Integer;", "quietSince", "quietTick", "com/dino/prueba/LiveCall$quietTick$1", "Lcom/dino/prueba/LiveCall$quietTick$1;", "ready", "reconnecting", "record", "Landroid/media/AudioRecord;", "resumeHandle", "resumePosted", "resumeTries", "running", "shortLive", "shownWho", "socket", "Lokhttp3/WebSocket;", "toolRunner", "Ljava/util/concurrent/ExecutorService;", "toolsBusy", "track", "Landroid/media/AudioTrack;", "userSpoke", "cleanWhy", "text", "closeAudio", "closedEarly", "reason", "code", "enqueue", "pcm", "rate", "fail", "why", "finishSoon", "handleGemini", "webSocket", "lang", "version", "handleOpenai", "hello", "instructions", "mascot", "live", "interrupt", "keepMeeting", "liveTooLong", "liveTooLongMessage", "markReady", "note", "noteAi", "offset", "size", "openAudio", "openGemini", "key", "model", "voice", "openOpenai", "backend", "prompt", "publish", "meLoud", "renewOpenaiIfNeeded", "resumeSession", "retryMeetingResume", "routeToSpeaker", "manager", "Landroid/media/AudioManager;", "runGeminiTools", "calls", "Lorg/json/JSONArray;", "runOpenaiTool", "callId", "name", "arguments", "runTool", "args", "Lorg/json/JSONObject;", "runToolNow", "say", "who", "piece", "done", "shortLivePrompt", "start", "keys", "Lcom/dino/prueba/UserStore$Keys;", "look", "Lcom/dino/prueba/UserStore$Look;", "opening", "kind", "startMic", "send", "stop", "submitTool", "job", "watchQuiet", "whyOf", "response", "Lokhttp3/Response;", "thrown", "", "AiFrame", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LiveCall {
    private static final long AI_HOLD_MS = 650;
    public static final int BANDS = 24;
    private static final int BARGE_FRAMES = 3;
    private static final long BARGE_HOLD_MS = 700;
    private static final double BARGE_MIN = 1100.0d;
    private static final double BARGE_RATIO = 2.6d;
    private static final long ECHO_TAIL_MS = 450;
    private static final long ME_HOLD_MS = 550;
    private static final long QUIET_MS = 90000;
    private final ConcurrentLinkedQueue<AiFrame> aiFrames;
    private float aiLevel;
    private long aiShown;
    private final float[] aiSmooth;
    private final GeminiClient brain;
    private String callLang;
    private final ConcurrentHashMap.KeySetView<String, Boolean> cancelled;
    private final OkHttpClient client;
    private final Context context;
    private AcousticEchoCanceler echo;
    private final AtomicBoolean ending;
    private volatile String failWhy;
    private String geminiKey;
    private String geminiModel;
    private String geminiVoice;
    private final ConcurrentHashMap.KeySetView<String, Boolean> handledCalls;
    private int heard;
    private volatile long hushUntil;
    private volatile long lastPlayed;
    private final Handler main;
    private String mascotName;
    private long meShown;
    private boolean meetingCaps;
    private final AtomicBoolean meetingRestart;
    private float micLevel;
    private final float[] micSmooth;
    private final AtomicBoolean modelBusy;
    private volatile boolean muted;
    private NoiseSuppressor noise;
    private final Function0<Unit> onClosed;
    private final Function1<String, Unit> onFail;
    private final Function3<String, float[], Float, Unit> onLevels;
    private final Function0<Unit> onReady;
    private final Function3<String, String, Boolean, Unit> onText;
    private final Function1<String, Unit> onTool;
    private volatile boolean openai;
    private String openaiBackend;
    private long openaiExpiresAt;
    private String openaiKey;
    private String openaiModel;
    private String openaiVoice;
    private String openingKind;
    private String openingLine;
    private final AtomicBoolean outputsSent;
    private volatile long playLatency;
    private final LinkedBlockingQueue<byte[]> playQueue;
    private int playRate;
    private Integer previousMode;
    private long quietSince;
    private final LiveCall$quietTick$1 quietTick;
    private final AtomicBoolean ready;
    private final AtomicBoolean reconnecting;
    private AudioRecord record;
    private String resumeHandle;
    private final AtomicBoolean resumePosted;
    private int resumeTries;
    private final AtomicBoolean running;
    private final AtomicBoolean shortLive;
    private String shownWho;
    private WebSocket socket;
    private final ExecutorService toolRunner;
    private volatile int toolsBusy;
    private AudioTrack track;
    private final AtomicBoolean userSpoke;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.dino.prueba.LiveCall$quietTick$1] */
    public LiveCall(Context context, Function0<Unit> function0, Function3<? super String, ? super float[], ? super Float, Unit> function3, Function1<? super String, Unit> function1, Function0<Unit> function2, Function3<? super String, ? super String, ? super Boolean, Unit> function4, GeminiClient brain, Function1<? super String, Unit> function5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onReady");
        Intrinsics.checkNotNullParameter(function3, "onLevels");
        Intrinsics.checkNotNullParameter(function1, "onFail");
        Intrinsics.checkNotNullParameter(function2, "onClosed");
        Intrinsics.checkNotNullParameter(function4, "onText");
        Intrinsics.checkNotNullParameter(function5, "onTool");
        this.context = context;
        this.onReady = function0;
        this.onLevels = function3;
        this.onFail = function1;
        this.onClosed = function2;
        this.onText = function4;
        this.brain = brain;
        this.onTool = function5;
        this.toolRunner = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda19
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return LiveCall.toolRunner$lambda$0(runnable);
            }
        });
        this.cancelled = ConcurrentHashMap.newKeySet();
        this.handledCalls = ConcurrentHashMap.newKeySet();
        this.outputsSent = new AtomicBoolean(false);
        this.ending = new AtomicBoolean(false);
        this.mascotName = "Dino";
        this.openingLine = "";
        this.openingKind = "";
        this.callLang = "es";
        this.geminiKey = "";
        this.geminiModel = "";
        this.geminiVoice = "";
        this.openaiKey = "";
        this.openaiModel = "";
        this.openaiBackend = "";
        this.openaiVoice = "";
        this.resumeHandle = "";
        this.modelBusy = new AtomicBoolean(false);
        this.reconnecting = new AtomicBoolean(false);
        this.meetingRestart = new AtomicBoolean(false);
        this.resumePosted = new AtomicBoolean(false);
        this.main = new Handler(Looper.getMainLooper());
        this.running = new AtomicBoolean(false);
        this.ready = new AtomicBoolean(false);
        this.quietTick = new Runnable() { // from class: com.dino.prueba.LiveCall$quietTick$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.running.get()) {
                    this.this$0.watchQuiet();
                    if (this.this$0.running.get()) {
                        this.this$0.main.postDelayed(this, 500L);
                    }
                }
            }
        };
        this.client = new OkHttpClient.Builder().readTimeout(0L, TimeUnit.MILLISECONDS).pingInterval(20L, TimeUnit.SECONDS).build();
        this.playQueue = new LinkedBlockingQueue<>();
        this.micSmooth = new float[24];
        this.aiSmooth = new float[24];
        this.aiFrames = new ConcurrentLinkedQueue<>();
        this.playLatency = 200L;
        this.userSpoke = new AtomicBoolean(false);
        this.shownWho = "";
        this.playRate = 24000;
        this.failWhy = "";
        this.shortLive = new AtomicBoolean(false);
    }

    public /* synthetic */ LiveCall(Context context, Function0 function0, Function3 function3, Function1 function1, Function0 function2, Function3 function4, GeminiClient geminiClient, Function1 function5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function0, function3, function1, function2, (i & 32) != 0 ? new Function3<String, String, Boolean, Unit>() { // from class: com.dino.prueba.LiveCall.1
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((String) p1, (String) p2, ((Boolean) p3).booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(String str, String str2, boolean z) {
                Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
            }
        } : function4, (i & 64) != 0 ? null : geminiClient, (i & 128) != 0 ? new Function1<String, Unit>() { // from class: com.dino.prueba.LiveCall.2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                invoke((String) p1);
                return Unit.INSTANCE;
            }

            public final void invoke(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        } : function5);
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final void setMuted(boolean z) {
        this.muted = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread toolRunner$lambda$0(Runnable job) {
        return new Thread(job, "dino-tools");
    }

    /* JADX INFO: compiled from: LiveCall.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/dino/prueba/LiveCall$AiFrame;", "", "at", "", "bands", "", "level", "", "(J[FF)V", "getAt", "()J", "getBands", "()[F", "getLevel", "()F", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class AiFrame {
        private final long at;
        private final float[] bands;
        private final float level;

        public AiFrame(long at, float[] bands, float level) {
            Intrinsics.checkNotNullParameter(bands, "bands");
            this.at = at;
            this.bands = bands;
            this.level = level;
        }

        public final long getAt() {
            return this.at;
        }

        public final float[] getBands() {
            return this.bands;
        }

        public final float getLevel() {
            return this.level;
        }
    }

    public final void start(final UserStore.Keys keys, final UserStore.Look look, final String lang, final String mascot, String opening, String kind) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(look, "look");
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(mascot, "mascot");
        Intrinsics.checkNotNullParameter(opening, "opening");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (this.running.compareAndSet(false, true)) {
            this.mascotName = mascot;
            this.openingLine = kotlin.text.StringsKt.trim(opening).toString();
            this.openingKind = kotlin.text.StringsKt.trim(kind).toString();
            this.callLang = lang;
            this.openai = Intrinsics.areEqual(keys.getActiva(), "openai");
            this.meetingCaps = MeetingNotes.INSTANCE.live();
            this.resumeHandle = "";
            this.openaiExpiresAt = 0L;
            this.failWhy = "";
            this.shortLive.set(false);
            this.toolsBusy = 0;
            this.quietSince = 0L;
            this.modelBusy.set(false);
            this.reconnecting.set(false);
            this.meetingRestart.set(false);
            final UserStore store = new UserStore(this.context);
            if (!SaraStore.INSTANCE.allows(store)) {
                this.running.set(false);
                this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveCall.start$lambda$1(this.f$0, store);
                    }
                });
                return;
            }
            final String key = kotlin.text.StringsKt.trim(this.openai ? keys.getOpenai() : keys.getGemini()).toString();
            if (kotlin.text.StringsKt.isBlank(key)) {
                this.running.set(false);
                this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveCall.start$lambda$2(this.f$0);
                    }
                });
            } else {
                new Thread(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveCall.start$lambda$4(this.f$0, look, key, keys, lang, mascot);
                    }
                }, "dino-call").start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(LiveCall this$0, UserStore $store) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($store, "$store");
        this$0.onFail.invoke(SaraStore.INSTANCE.offline($store.language()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$2(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onFail.invoke("missing");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$4(LiveCall this$0, UserStore.Look $look, String $key, UserStore.Keys $keys, String $lang, String $mascot) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($look, "$look");
        Intrinsics.checkNotNullParameter($key, "$key");
        Intrinsics.checkNotNullParameter($keys, "$keys");
        Intrinsics.checkNotNullParameter($lang, "$lang");
        Intrinsics.checkNotNullParameter($mascot, "$mascot");
        try {
            this$0.openAudio();
            if (this$0.openai) {
                Iterable $this$any$iv = UserStore.INSTANCE.getOPENAI_VOICES();
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        UserStore.Voice it = (UserStore.Voice) element$iv;
                        if (Intrinsics.areEqual(it.getId(), $look.getVozOpenai())) {
                            z = true;
                            break;
                        }
                    }
                }
                String voice = z ? $look.getVozOpenai() : UserStore.INSTANCE.fallbackVoice(true, $look.getGenero());
                this$0.openaiKey = $key;
                this$0.openaiModel = $keys.getModeloLlamadaOpenai();
                this$0.openaiBackend = $keys.getModeloOpenai();
                this$0.openaiVoice = voice;
                this$0.openOpenai($key, $keys.getModeloLlamadaOpenai(), $keys.getModeloOpenai(), voice, $lang, $mascot);
                return;
            }
            if (GeminiVoices.INSTANCE.live1($keys.getModeloLlamada())) {
                GeminiVoices.INSTANCE.load(this$0.context, $key);
            }
            String voice2 = GeminiVoices.INSTANCE.fit($keys.getModeloLlamada(), $look.getVozGemini(), $look.getGenero(), $lang);
            this$0.geminiKey = $key;
            this$0.geminiModel = $keys.getModeloLlamada();
            this$0.geminiVoice = voice2;
            this$0.openGemini($key, $keys.getModeloLlamada(), voice2, $lang, $mascot, "v1beta");
        } catch (Exception caught) {
            String message = caught.getMessage();
            if (message == null) {
                message = caught.getClass().getSimpleName();
            }
            Intrinsics.checkNotNull(message);
            this$0.fail(message);
        }
    }

    public final void stop() {
        this.main.removeCallbacks(this.quietTick);
        this.toolRunner.shutdownNow();
        if (!this.running.getAndSet(false)) {
            closeAudio();
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            LiveCall $this$stop_u24lambda_u245 = this;
            WebSocket webSocket = $this$stop_u24lambda_u245.socket;
            Result.constructor-impl(webSocket != null ? Boolean.valueOf(webSocket.close(1000, "bye")) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.socket = null;
        closeAudio();
        this.playQueue.clear();
    }

    public final void interrupt() {
        Unit unit;
        if (this.running.get()) {
            ScreenControl.INSTANCE.setCancel(true);
            this.hushUntil = System.currentTimeMillis() + ((long) 1400);
            this.playQueue.clear();
            this.aiFrames.clear();
            try {
                Result.Companion companion = Result.Companion;
                LiveCall $this$interrupt_u24lambda_u246 = this;
                AudioTrack audioTrack = $this$interrupt_u24lambda_u246.track;
                if (audioTrack != null) {
                    audioTrack.pause();
                }
                AudioTrack audioTrack2 = $this$interrupt_u24lambda_u246.track;
                if (audioTrack2 != null) {
                    audioTrack2.flush();
                }
                AudioTrack audioTrack3 = $this$interrupt_u24lambda_u246.track;
                if (audioTrack3 != null) {
                    audioTrack3.play();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            this.modelBusy.set(false);
            say("ia", "", true);
            this.onTool.invoke("");
            WebSocket live = this.socket;
            if (live == null) {
                return;
            }
            if (this.openai) {
                String string = new JSONObject().put("type", "response.cancel").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                live.send(string);
            } else {
                String string2 = new JSONObject().put("realtime_input", new JSONObject().put("activity_start", new JSONObject())).toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                live.send(string2);
                String string3 = new JSONObject().put("realtime_input", new JSONObject().put("activity_end", new JSONObject())).toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                live.send(string3);
            }
        }
    }

    private final void openGemini(String key, String model, String voice, String lang, String mascot, String version) {
        Request request = new Request.Builder().url("wss://generativelanguage.googleapis.com/ws/google.ai.generativelanguage." + version + ".GenerativeService.BidiGenerateContent").header("x-goog-api-key", key).header("Content-Type", "application/json").build();
        this.socket = this.client.newWebSocket(request, new C01201(model, voice, lang, this, mascot, version));
    }

    /* JADX INFO: renamed from: com.dino.prueba.LiveCall$openGemini$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveCall.kt */
    @Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u0014"}, d2 = {"com/dino/prueba/LiveCall$openGemini$1", "Lokhttp3/WebSocketListener;", "onClosed", "", "webSocket", "Lokhttp3/WebSocket;", "code", "", "reason", "", "onFailure", "t", "", "response", "Lokhttp3/Response;", "onMessage", "text", "bytes", "Lokio/ByteString;", "onOpen", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C01201 extends WebSocketListener {
        final /* synthetic */ String $lang;
        final /* synthetic */ String $mascot;
        final /* synthetic */ String $model;
        final /* synthetic */ String $version;
        final /* synthetic */ String $voice;
        final /* synthetic */ LiveCall this$0;

        C01201(String $model, String $voice, String $lang, LiveCall $receiver, String $mascot, String $version) {
            this.$model = $model;
            this.$voice = $voice;
            this.$lang = $lang;
            this.this$0 = $receiver;
            this.$mascot = $mascot;
            this.$version = $version;
        }

        public void onOpen(WebSocket webSocket, Response response) throws JSONException {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(response, "response");
            JSONObject setup = new JSONObject().put("model", "models/" + this.$model).put("generationConfig", new JSONObject().put("responseModalities", new JSONArray().put("AUDIO")).put("speechConfig", new JSONObject().put("voiceConfig", new JSONObject().put("prebuiltVoiceConfig", new JSONObject().put("voiceName", this.$voice))).put("languageCode", GeminiVoices.INSTANCE.languageCode(this.$lang))).put("thinkingConfig", new JSONObject().put("thinkingLevel", "LOW"))).put("systemInstruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", this.this$0.instructions(this.$lang, this.$mascot, true)))));
            LiveCall liveCall = this.this$0;
            if (liveCall.brain != null) {
                setup.put("tools", new JSONArray().put(new JSONObject().put("functionDeclarations", liveCall.brain.callDeclarations())));
            }
            JSONObject setup2 = setup.put("inputAudioTranscription", new JSONObject()).put("outputAudioTranscription", new JSONObject());
            if (this.this$0.meetingCaps || MeetingNotes.INSTANCE.live()) {
                this.this$0.meetingCaps = true;
                JSONObject resume = new JSONObject();
                if (!kotlin.text.StringsKt.isBlank(this.this$0.resumeHandle)) {
                    resume.put("handle", this.this$0.resumeHandle);
                }
                setup2.put("sessionResumption", resume);
                setup2.put("contextWindowCompression", new JSONObject().put("slidingWindow", new JSONObject()));
            }
            String string = new JSONObject().put("setup", setup2).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            webSocket.send(string);
        }

        public void onMessage(WebSocket webSocket, String text) throws JSONException {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(text, "text");
            if (this.this$0.socket != webSocket) {
                return;
            }
            this.this$0.handleGemini(webSocket, text, this.$lang, this.$version);
        }

        public void onMessage(WebSocket webSocket, ByteString bytes) throws JSONException {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            if (this.this$0.socket != webSocket) {
                return;
            }
            this.this$0.handleGemini(webSocket, bytes.utf8(), this.$lang, this.$version);
        }

        public void onFailure(WebSocket webSocket, Throwable t, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(t, "t");
            if (this.this$0.socket != webSocket) {
                return;
            }
            String why = this.this$0.whyOf(response, t);
            LiveCall liveCall = this.this$0;
            String str = this.$version;
            int iCode = response != null ? response.code() : 0;
            String simpleName = t.getClass().getSimpleName();
            String message = t.getMessage();
            if (message == null) {
                message = "";
            }
            liveCall.note("gemini " + str + " " + iCode + " " + simpleName + " " + message);
            if (!this.this$0.keepMeeting() || !this.this$0.running.get()) {
                if (this.this$0.running.get()) {
                    this.this$0.fail(why);
                    return;
                }
                return;
            }
            this.this$0.retryMeetingResume();
        }

        public void onClosed(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            if (this.this$0.socket != webSocket) {
                return;
            }
            if (!this.this$0.keepMeeting() || !this.this$0.running.get()) {
                if (!this.this$0.running.get() || this.this$0.ready.get()) {
                    if (this.this$0.running.getAndSet(false)) {
                        this.this$0.main.removeCallbacks(this.this$0.quietTick);
                        this.this$0.closeAudio();
                        Handler handler = this.this$0.main;
                        final LiveCall liveCall = this.this$0;
                        handler.post(new Runnable() { // from class: com.dino.prueba.LiveCall$openGemini$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                LiveCall.C01201.onClosed$lambda$1(liveCall);
                            }
                        });
                        return;
                    }
                    return;
                }
                this.this$0.fail(this.this$0.closedEarly(reason, code));
                return;
            }
            this.this$0.retryMeetingResume();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onClosed$lambda$1(LiveCall this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.onClosed.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleGemini(WebSocket webSocket, String text, String lang, String version) throws JSONException {
        JSONObject turn;
        JSONArray jSONArrayOptJSONArray;
        JSONObject turn2;
        JSONArray parts;
        List groupValues;
        String str;
        Integer intOrNull;
        Unit unit;
        boolean zOptBoolean;
        if (this.running.get()) {
            try {
                JSONObject body = new JSONObject(text);
                if (body.has("error")) {
                    JSONObject jSONObjectOptJSONObject = body.optJSONObject("error");
                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
                    String message = strOptString != null ? strOptString : "";
                    note("gemini " + version + " " + message);
                    fail(message);
                    return;
                }
                if (body.has("setupComplete") || body.has("setup_complete")) {
                    note("lista");
                    boolean first = !this.ready.get();
                    markReady();
                    if (first) {
                        JSONObject hello = new JSONObject().put("client_content", new JSONObject().put("turns", new JSONArray().put(new JSONObject().put("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", hello(lang)))))).put("turnComplete", true));
                        String string = hello.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        webSocket.send(string);
                    }
                    startMic(new Function1<byte[], Unit>() { // from class: com.dino.prueba.LiveCall.handleGemini.1
                        {
                            super(1);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object p1) throws JSONException {
                            invoke((byte[]) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(byte[] pcm) throws JSONException {
                            WebSocket live;
                            Intrinsics.checkNotNullParameter(pcm, "pcm");
                            if (LiveCall.this.getMuted() || (live = LiveCall.this.socket) == null) {
                                return;
                            }
                            JSONObject payload = new JSONObject().put("realtime_input", new JSONObject().put("audio", new JSONObject().put("mime_type", "audio/pcm;rate=16000").put("data", Base64.encodeToString(pcm, 2))));
                            String string2 = payload.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            live.send(string2);
                        }
                    });
                    this.reconnecting.set(false);
                    this.resumePosted.set(false);
                    this.resumeTries = 0;
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = body.optJSONObject("sessionResumptionUpdate");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = body.optJSONObject("session_resumption_update");
                }
                JSONObject resume = jSONObjectOptJSONObject2;
                if (resume != null) {
                    String strOptString2 = resume.optString("newHandle");
                    if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                        strOptString2 = resume.optString("new_handle");
                    }
                    String handle = strOptString2;
                    if (resume.has("resumable")) {
                        zOptBoolean = resume.optBoolean("resumable");
                    } else {
                        Intrinsics.checkNotNull(handle);
                        zOptBoolean = !kotlin.text.StringsKt.isBlank(handle);
                    }
                    boolean resumable = zOptBoolean;
                    Intrinsics.checkNotNull(handle);
                    if ((!kotlin.text.StringsKt.isBlank(handle)) && resumable) {
                        this.resumeHandle = handle;
                        return;
                    }
                    return;
                }
                if (body.has("goAway") || body.has("go_away")) {
                    if (keepMeeting()) {
                        resumeSession();
                        return;
                    }
                    return;
                }
                JSONObject jSONObjectOptJSONObject3 = body.optJSONObject("toolCall");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = body.optJSONObject("tool_call");
                }
                JSONObject toolCall = jSONObjectOptJSONObject3;
                if (toolCall != null) {
                    JSONArray calls = toolCall.optJSONArray("functionCalls");
                    if (calls == null) {
                        calls = toolCall.optJSONArray("function_calls");
                    }
                    if (calls == null) {
                        calls = new JSONArray();
                    }
                    runGeminiTools(webSocket, calls);
                    return;
                }
                JSONObject jSONObjectOptJSONObject4 = body.optJSONObject("toolCallCancellation");
                if (jSONObjectOptJSONObject4 == null) {
                    jSONObjectOptJSONObject4 = body.optJSONObject("tool_call_cancellation");
                }
                JSONObject stopTools = jSONObjectOptJSONObject4;
                if (stopTools != null) {
                    JSONArray ids = stopTools.optJSONArray("ids");
                    if (ids == null) {
                        ids = new JSONArray();
                    }
                    int length = ids.length();
                    for (int index = 0; index < length; index++) {
                        ConcurrentHashMap.KeySetView<String, Boolean> keySetView = this.cancelled;
                        Intrinsics.checkNotNullExpressionValue(keySetView, "cancelled");
                        keySetView.add(ids.optString(index));
                    }
                    return;
                }
                JSONObject content = body.optJSONObject("serverContent");
                if (content == null) {
                    content = body.optJSONObject("server_content");
                }
                if (content == null) {
                    return;
                }
                JSONObject content2 = content;
                if (content2.optBoolean("interrupted")) {
                    note("cortada");
                    this.playQueue.clear();
                    this.aiFrames.clear();
                    try {
                        Result.Companion companion = Result.Companion;
                        LiveCall $this$handleGemini_u24lambda_u248 = this;
                        AudioTrack audioTrack = $this$handleGemini_u24lambda_u248.track;
                        if (audioTrack != null) {
                            audioTrack.pause();
                        }
                        AudioTrack audioTrack2 = $this$handleGemini_u24lambda_u248.track;
                        if (audioTrack2 != null) {
                            audioTrack2.flush();
                        }
                        AudioTrack audioTrack3 = $this$handleGemini_u24lambda_u248.track;
                        if (audioTrack3 != null) {
                            audioTrack3.play();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.constructor-impl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    say("ia", "", true);
                }
                JSONObject jSONObjectOptJSONObject5 = content2.optJSONObject("inputTranscription");
                if (jSONObjectOptJSONObject5 == null) {
                    jSONObjectOptJSONObject5 = content2.optJSONObject("input_transcription");
                }
                String strOptString3 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("text") : null;
                if (strOptString3 == null) {
                    strOptString3 = "";
                }
                String heardText = strOptString3;
                if (heardText.length() > 0) {
                    say("yo", heardText, false);
                }
                JSONObject jSONObjectOptJSONObject6 = content2.optJSONObject("outputTranscription");
                if (jSONObjectOptJSONObject6 == null) {
                    jSONObjectOptJSONObject6 = content2.optJSONObject("output_transcription");
                }
                String strOptString4 = jSONObjectOptJSONObject6 != null ? jSONObjectOptJSONObject6.optString("text") : null;
                if (strOptString4 == null) {
                    strOptString4 = "";
                }
                String saidText = strOptString4;
                if (saidText.length() > 0) {
                    say("ia", saidText, false);
                }
                if (content2.optBoolean("turnComplete") || content2.optBoolean("turn_complete")) {
                    String strOptString5 = content2.optString("interactionStatus");
                    if (kotlin.text.StringsKt.isBlank(strOptString5)) {
                        strOptString5 = content2.optString("interaction_status");
                    }
                    String status = strOptString5;
                    say("ia", "", true);
                    Intrinsics.checkNotNull(status);
                    if (!kotlin.text.StringsKt.endsWith$default(status, "IN_PROGRESS", false, 2, (Object) null)) {
                        say("yo", "", true);
                    }
                }
                JSONObject turn3 = content2.optJSONObject("modelTurn");
                if (turn3 == null) {
                    turn3 = content2.optJSONObject("model_turn");
                }
                if (turn3 == null || (jSONArrayOptJSONArray = (turn = turn3).optJSONArray("parts")) == null) {
                    return;
                }
                JSONArray parts2 = jSONArrayOptJSONArray;
                int length2 = parts2.length();
                int index2 = 0;
                while (index2 < length2) {
                    JSONObject part = parts2.optJSONObject(index2);
                    if (part == null) {
                        turn2 = turn;
                        parts = parts2;
                    } else {
                        JSONObject jSONObjectOptJSONObject7 = part.optJSONObject("inlineData");
                        if (jSONObjectOptJSONObject7 == null) {
                            jSONObjectOptJSONObject7 = part.optJSONObject("inline_data");
                        }
                        if (jSONObjectOptJSONObject7 == null) {
                            turn2 = turn;
                            parts = parts2;
                        } else {
                            JSONObject inline = jSONObjectOptJSONObject7;
                            String strOptString6 = inline.optString("mimeType");
                            if (kotlin.text.StringsKt.isBlank(strOptString6)) {
                                strOptString6 = inline.optString("mime_type");
                            }
                            String mime = strOptString6;
                            turn2 = turn;
                            String data = inline.optString("data");
                            Intrinsics.checkNotNull(data);
                            if (kotlin.text.StringsKt.isBlank(data)) {
                                parts = parts2;
                            } else {
                                parts = parts2;
                                try {
                                    byte[] pcm = Base64.decode(data, 0);
                                    Regex regex = new Regex("rate=(\\d+)");
                                    Intrinsics.checkNotNull(mime);
                                    MatchResult matchResultFind$default = Regex.find$default(regex, mime, 0, 2, (Object) null);
                                    int rate = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str = (String) groupValues.get(1)) == null || (intOrNull = kotlin.text.StringsKt.toIntOrNull(str)) == null) ? 24000 : intOrNull.intValue();
                                    Intrinsics.checkNotNull(pcm);
                                    if (!(pcm.length == 0)) {
                                        int i = this.heard;
                                        this.heard = i + 1;
                                        if (i < BARGE_FRAMES) {
                                            note("voz " + pcm.length);
                                        }
                                    }
                                    enqueue(pcm, rate);
                                } catch (Exception e) {
                                }
                            }
                        }
                    }
                    index2++;
                    length2 = length2;
                    content2 = content2;
                    turn = turn2;
                    parts2 = parts;
                }
            } catch (Exception e2) {
            }
        }
    }

    private final void openOpenai(String key, String model, String backend, String voice, String lang, String mascot) {
        Request request = new Request.Builder().url("wss://api.openai.com/v1/live/sessions").header("Authorization", "Bearer " + key).build();
        this.socket = this.client.newWebSocket(request, new C01211(lang, mascot, model, voice, backend));
    }

    /* JADX INFO: renamed from: com.dino.prueba.LiveCall$openOpenai$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LiveCall.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u0012"}, d2 = {"com/dino/prueba/LiveCall$openOpenai$1", "Lokhttp3/WebSocketListener;", "onClosed", "", "webSocket", "Lokhttp3/WebSocket;", "code", "", "reason", "", "onFailure", "t", "", "response", "Lokhttp3/Response;", "onMessage", "text", "onOpen", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C01211 extends WebSocketListener {
        final /* synthetic */ String $backend;
        final /* synthetic */ String $lang;
        final /* synthetic */ String $mascot;
        final /* synthetic */ String $model;
        final /* synthetic */ String $voice;

        C01211(String $lang, String $mascot, String $model, String $voice, String $backend) {
            this.$lang = $lang;
            this.$mascot = $mascot;
            this.$model = $model;
            this.$voice = $voice;
            this.$backend = $backend;
        }

        public void onOpen(WebSocket webSocket, Response response) throws JSONException {
            JSONArray tools;
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(response, "response");
            GeminiClient geminiClient = LiveCall.this.brain;
            if (geminiClient == null || (tools = geminiClient.realtimeTools()) == null) {
                tools = new JSONArray();
            }
            String full = LiveCall.this.instructions(this.$lang, this.$mascot, true);
            boolean z = LiveCall.this.shortLive.get() || LiveCall.this.liveTooLong(full);
            if (z) {
                LiveCall.this.shortLive.set(true);
            }
            JSONObject session = new JSONObject().put("model", kotlin.text.StringsKt.startsWith$default(this.$model, "gpt-live", false, 2, (Object) null) ? this.$model : UserStore.DEFAULT_OPENAI_CALL).put("instructions", z ? LiveCall.this.shortLivePrompt(this.$lang, this.$mascot) : full).put("audio", new JSONObject().put("format", new JSONObject().put("type", "audio/pcm").put("rate", 24000)).put("output", new JSONObject().put("voice", this.$voice))).put("delegation", new JSONObject().put("type", "responses").put("responses", new JSONObject().put("model", UserStore.INSTANCE.liveBackend(this.$backend)).put("instructions", z ? full : LiveCall.this.instructions(this.$lang, this.$mascot, false)).put("tool_choice", "auto").put("tools", tools).put("reasoning", new JSONObject().put("effort", "none"))));
            String string = new JSONObject().put("type", "session.start").put("session", session).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            webSocket.send(string);
        }

        public void onMessage(WebSocket webSocket, String text) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(text, "text");
            if (LiveCall.this.socket != webSocket) {
                return;
            }
            LiveCall.this.handleOpenai(webSocket, text, this.$lang);
        }

        public void onFailure(WebSocket webSocket, Throwable t, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(t, "t");
            if (LiveCall.this.socket != webSocket) {
                return;
            }
            String why = LiveCall.this.whyOf(response, t);
            LiveCall liveCall = LiveCall.this;
            int iCode = response != null ? response.code() : 0;
            String simpleName = t.getClass().getSimpleName();
            String message = t.getMessage();
            if (message == null) {
                message = "";
            }
            liveCall.note("openai " + iCode + " " + simpleName + " " + message);
            if (!LiveCall.this.keepMeeting() || !LiveCall.this.running.get()) {
                if (LiveCall.this.running.get()) {
                    LiveCall.this.fail(why);
                    return;
                }
                return;
            }
            LiveCall.this.retryMeetingResume();
        }

        public void onClosed(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            if (LiveCall.this.socket != webSocket) {
                return;
            }
            if (!LiveCall.this.keepMeeting() || !LiveCall.this.running.get()) {
                if (!LiveCall.this.running.get() || LiveCall.this.ready.get()) {
                    if (LiveCall.this.running.getAndSet(false)) {
                        LiveCall.this.main.removeCallbacks(LiveCall.this.quietTick);
                        LiveCall.this.closeAudio();
                        Handler handler = LiveCall.this.main;
                        final LiveCall liveCall = LiveCall.this;
                        handler.post(new Runnable() { // from class: com.dino.prueba.LiveCall$openOpenai$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                LiveCall.C01211.onClosed$lambda$0(liveCall);
                            }
                        });
                        return;
                    }
                    return;
                }
                LiveCall.this.fail(LiveCall.this.closedEarly(reason, code));
                return;
            }
            LiveCall.this.retryMeetingResume();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onClosed$lambda$0(LiveCall this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.onClosed.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleOpenai(WebSocket webSocket, String text, String lang) {
        JSONObject inner;
        JSONObject item;
        if (this.running.get()) {
            try {
                JSONObject event = new JSONObject(text);
                String strOptString = event.optString("type");
                if (strOptString != null) {
                    switch (strOptString.hashCode()) {
                        case -976060755:
                            if (strOptString.equals("response.event") && (inner = event.optJSONObject("event")) != null && Intrinsics.areEqual(inner.optString("type"), "response.output_item.done") && (item = inner.optJSONObject("item")) != null && Intrinsics.areEqual(item.optString("type"), "function_call")) {
                                String strOptString2 = item.optString("call_id");
                                if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                                    strOptString2 = item.optString("id");
                                }
                                Intrinsics.checkNotNullExpressionValue(strOptString2, "ifBlank(...)");
                                String strOptString3 = item.optString("name");
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                String strOptString4 = item.optString("arguments");
                                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                runOpenaiTool(webSocket, strOptString2, strOptString3, strOptString4);
                            }
                            break;
                        case -777890387:
                            if (strOptString.equals("session.input_transcript.delta")) {
                                String piece = event.optString("delta");
                                Intrinsics.checkNotNull(piece);
                                if (piece.length() > 0) {
                                    say("ia", "", true);
                                    say("yo", piece, false);
                                }
                                break;
                            }
                            break;
                        case 2678057:
                            if (strOptString.equals("session.started")) {
                                JSONObject session = event.optJSONObject("session");
                                this.openaiExpiresAt = session != null ? session.optLong("expires_at") : 0L;
                                boolean first = !this.ready.get();
                                if (first) {
                                    markReady();
                                    startMic(new Function1<byte[], Unit>() { // from class: com.dino.prueba.LiveCall.handleOpenai.2
                                        {
                                            super(1);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                            invoke((byte[]) p1);
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(byte[] pcm) {
                                            WebSocket live;
                                            Intrinsics.checkNotNullParameter(pcm, "pcm");
                                            if (LiveCall.this.getMuted() || !LiveCall.this.running.get() || (live = LiveCall.this.socket) == null) {
                                                return;
                                            }
                                            byte[] up = LiveCall.INSTANCE.resample(pcm, 16000, 24000);
                                            String string = new JSONObject().put("type", "session.input_audio.append").put("audio", Base64.encodeToString(up, 2)).toString();
                                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                            live.send(string);
                                        }
                                    });
                                    String cue = hello(lang);
                                    if (!kotlin.text.StringsKt.isBlank(this.openingLine)) {
                                        String string = new JSONObject().put("type", "session.instructions.append").put("delegation_id", JSONObject.NULL).put("content", kotlin.text.StringsKt.take(cue, 1800)).toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        webSocket.send(string);
                                    }
                                    String string2 = new JSONObject().put("type", "session.commentary.append").put("delegation_id", JSONObject.NULL).put("content", kotlin.text.StringsKt.take(cue, 1800)).toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    webSocket.send(string2);
                                }
                                this.reconnecting.set(false);
                                this.meetingRestart.set(false);
                                this.resumePosted.set(false);
                                this.resumeTries = 0;
                                break;
                            }
                            break;
                        case 96784904:
                            if (strOptString.equals("error")) {
                                JSONObject jSONObjectOptJSONObject = event.optJSONObject("error");
                                Unit unit = null;
                                String strOptString5 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
                                String strOptString6 = strOptString5 != null ? strOptString5 : "";
                                if (kotlin.text.StringsKt.isBlank(strOptString6)) {
                                    strOptString6 = event.optString("message");
                                }
                                String raw = strOptString6;
                                Intrinsics.checkNotNull(raw);
                                String message = raw.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(message, "toLowerCase(...)");
                                if (!kotlin.text.StringsKt.contains$default(message, "cancel", false, 2, (Object) null) && !kotlin.text.StringsKt.contains$default(message, "already", false, 2, (Object) null)) {
                                    note("openai " + raw);
                                    if (liveTooLongMessage(raw) && this.shortLive.compareAndSet(false, true) && this.running.get()) {
                                        WebSocket previous = this.socket;
                                        this.socket = null;
                                        try {
                                            Result.Companion companion = Result.Companion;
                                            LiveCall liveCall = this;
                                            if (previous != null) {
                                                previous.cancel();
                                                unit = Unit.INSTANCE;
                                            }
                                            Result.constructor-impl(unit);
                                        } catch (Throwable th) {
                                            Result.Companion companion2 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        openOpenai(this.openaiKey, this.openaiModel, this.openaiBackend, this.openaiVoice, this.callLang, this.mascotName);
                                    } else {
                                        fail(raw);
                                    }
                                    break;
                                }
                            }
                            break;
                        case 686626726:
                            if (strOptString.equals("session.output_transcript.delta")) {
                                String piece2 = event.optString("delta");
                                Intrinsics.checkNotNull(piece2);
                                if (piece2.length() > 0) {
                                    say("yo", "", true);
                                    say("ia", piece2, false);
                                }
                                break;
                            }
                            break;
                        case 920522692:
                            if (strOptString.equals("session.closed")) {
                                String reason = event.optString("reason");
                                if (keepMeeting() && this.running.get() && !Intrinsics.areEqual(reason, "content")) {
                                    retryMeetingResume();
                                } else if (this.running.get() && !this.ready.get()) {
                                    Intrinsics.checkNotNull(reason);
                                    fail(closedEarly(reason, 0));
                                } else if (this.running.getAndSet(false)) {
                                    this.main.removeCallbacks(this.quietTick);
                                    closeAudio();
                                    this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            LiveCall.handleOpenai$lambda$13(this.f$0);
                                        }
                                    });
                                }
                                break;
                            }
                            break;
                        case 1173550010:
                            if (strOptString.equals("session.output_audio.delta")) {
                                String data = event.optString("delta");
                                Intrinsics.checkNotNull(data);
                                if (!kotlin.text.StringsKt.isBlank(data)) {
                                    try {
                                        byte[] pcm = Base64.decode(data, 0);
                                        Intrinsics.checkNotNull(pcm);
                                        enqueue(pcm, 24000);
                                    } catch (Exception e) {
                                        return;
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            } catch (Exception e2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleOpenai$lambda$13(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClosed.invoke();
    }

    private final void runGeminiTools(final WebSocket webSocket, final JSONArray calls) {
        submitTool(new Function0<Unit>() { // from class: com.dino.prueba.LiveCall.runGeminiTools.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m206invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m206invoke() {
                JSONArray responses = new JSONArray();
                int length = calls.length();
                for (int index = 0; index < length; index++) {
                    JSONObject call = calls.optJSONObject(index);
                    if (call != null) {
                        String id = call.optString("id");
                        String name = call.optString("name");
                        LiveCall liveCall = this;
                        Intrinsics.checkNotNull(name);
                        JSONObject jSONObjectOptJSONObject = call.optJSONObject("args");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        String result = liveCall.runTool(name, jSONObjectOptJSONObject);
                        Intrinsics.checkNotNull(id);
                        if (!(!kotlin.text.StringsKt.isBlank(id)) || !this.cancelled.remove(id)) {
                            responses.put(new JSONObject().put("id", id).put("name", name).put("response", new JSONObject().put("resultado", result)));
                        }
                    }
                }
                int index2 = responses.length();
                if (index2 > 0 && this.running.get()) {
                    WebSocket webSocket2 = this.socket;
                    if (webSocket2 == null) {
                        webSocket2 = webSocket;
                    }
                    String string = new JSONObject().put("toolResponse", new JSONObject().put("functionResponses", responses)).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    webSocket2.send(string);
                }
            }
        });
    }

    private final void runOpenaiTool(final WebSocket webSocket, final String callId, final String name, final String arguments) {
        if (kotlin.text.StringsKt.isBlank(callId) || kotlin.text.StringsKt.isBlank(name) || !this.handledCalls.add(callId)) {
            return;
        }
        submitTool(new Function0<Unit>() { // from class: com.dino.prueba.LiveCall.runOpenaiTool.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m207invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m207invoke() {
                Object obj;
                LiveCall liveCall = LiveCall.this;
                String str = arguments;
                try {
                    Result.Companion companion = Result.Companion;
                    String str2 = str;
                    if (kotlin.text.StringsKt.isBlank(str2)) {
                        str2 = "{}";
                    }
                    obj = Result.constructor-impl(new JSONObject(str2));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                JSONObject jSONObject = new JSONObject();
                if (Result.isFailure-impl(obj)) {
                    obj = jSONObject;
                }
                JSONObject args = (JSONObject) obj;
                String result = LiveCall.this.runTool(name, args);
                if (LiveCall.this.running.get()) {
                    WebSocket live = LiveCall.this.socket;
                    if (live == null) {
                        live = webSocket;
                    }
                    String string = new JSONObject().put("type", "response.item.create").put("item", new JSONObject().put("type", "function_call_output").put("call_id", callId).put("output", result)).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    live.send(string);
                    if (Intrinsics.areEqual(name, "colgar_llamada") && LiveCall.this.ending.get()) {
                        String string2 = new JSONObject().put("type", "session.commentary.append").put("delegation_id", JSONObject.NULL).put("content", "La llamada se está cerrando. No digas nada más.").toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        live.send(string2);
                        return;
                    }
                    String string3 = new JSONObject().put("type", "response.create").toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    live.send(string3);
                    String spoken = kotlin.text.StringsKt.take(new Regex("\\s+").replace(result, " "), 500);
                    String string4 = new JSONObject().put("type", "session.commentary.append").put("delegation_id", JSONObject.NULL).put("content", kotlin.text.StringsKt.take("La herramienta ya terminó. Di el resultado en voz alta, sin saludar otra vez. " + spoken, 1800)).toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    live.send(string4);
                }
            }
        });
    }

    private final void submitTool(final Function0<Unit> job) {
        try {
            Result.Companion companion = Result.Companion;
            final LiveCall $this$submitTool_u24lambda_u2416 = this;
            $this$submitTool_u24lambda_u2416.toolRunner.execute(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCall.submitTool$lambda$16$lambda$15(this.f$0, job);
                }
            });
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submitTool$lambda$16$lambda$15(LiveCall $this_runCatching, Function0 $job) {
        Intrinsics.checkNotNullParameter($this_runCatching, "$this_runCatching");
        Intrinsics.checkNotNullParameter($job, "$job");
        if ($this_runCatching.running.get()) {
            $job.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String runTool(String name, JSONObject args) {
        note("herramienta " + name);
        this.toolsBusy++;
        this.modelBusy.set(true);
        try {
            return runToolNow(name, args);
        } finally {
            this.toolsBusy = RangesKt.coerceAtLeast(this.toolsBusy - 1, 0);
        }
    }

    private final String runToolNow(String name, JSONObject args) {
        String result;
        if (Intrinsics.areEqual(name, "colgar_llamada")) {
            if (MeetingNotes.INSTANCE.live()) {
                return "No cuelgues. Sigue en la llamada: estoy tomando nota de la reunión. Cuando la persona pida dejar de tomar nota, llama tomar_nota_reunion con detener. La llamada no se cuelga por la nota.";
            }
            if (!this.userSpoke.get()) {
                return "No cuelgues: la persona todavía no ha pedido colgar. Sigue en la llamada y espera a que hable.";
            }
            finishSoon();
            return "La llamada se cierra ahora. No digas nada más.";
        }
        GeminiClient tools = this.brain;
        if (tools == null) {
            return "Las herramientas no están listas.";
        }
        try {
            result = tools.callTool(name, args, this.mascotName, new LiveCall$runToolNow$result$1(this));
        } catch (Exception error) {
            String message = error.getMessage();
            if (message == null) {
                message = error.getClass().getSimpleName();
            }
            result = "No se pudo completar: " + message;
        }
        this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                LiveCall.runToolNow$lambda$17(this.f$0);
            }
        });
        if (result.length() <= 12000) {
            return result;
        }
        return kotlin.text.StringsKt.take(result, 12000) + "\n…recortado";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runToolNow$lambda$17(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.running.get()) {
            this$0.onTool.invoke("");
        }
    }

    private final void finishSoon() {
        if (this.ending.getAndSet(true)) {
            return;
        }
        this.main.removeCallbacks(this.quietTick);
        new Thread(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                LiveCall.finishSoon$lambda$20(this.f$0);
            }
        }, "dino-bye").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishSoon$lambda$20(final LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        long began = System.currentTimeMillis();
        try {
            Thread.sleep(500L);
            while (this$0.running.get() && System.currentTimeMillis() - began < 10000 && (!this$0.playQueue.isEmpty() || System.currentTimeMillis() - this$0.lastPlayed <= 900)) {
                Thread.sleep(100L);
            }
        } catch (InterruptedException e) {
        }
        if (this$0.running.getAndSet(false)) {
            try {
                Result.Companion companion = Result.Companion;
                WebSocket webSocket = this$0.socket;
                Result.constructor-impl(webSocket != null ? Boolean.valueOf(webSocket.close(1000, "bye")) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            this$0.socket = null;
            this$0.closeAudio();
            this$0.playQueue.clear();
            this$0.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCall.finishSoon$lambda$20$lambda$19(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishSoon$lambda$20$lambda$19(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClosed.invoke();
    }

    private final void say(final String who, final String piece, final boolean done) {
        if (Intrinsics.areEqual(who, "yo") && (!kotlin.text.StringsKt.isBlank(piece))) {
            this.userSpoke.set(true);
        }
        if (!kotlin.text.StringsKt.isBlank(piece)) {
            this.modelBusy.set(true);
        }
        if (done && Intrinsics.areEqual(who, "ia") && this.playQueue.isEmpty()) {
            this.modelBusy.set(false);
        }
        this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                LiveCall.say$lambda$21(this.f$0, who, piece, done);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void say$lambda$21(LiveCall this$0, String $who, String $piece, boolean $done) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($who, "$who");
        Intrinsics.checkNotNullParameter($piece, "$piece");
        if (this$0.running.get()) {
            this$0.onText.invoke($who, $piece, Boolean.valueOf($done));
        }
    }

    private final void markReady() {
        if (this.ready.compareAndSet(false, true)) {
            this.quietSince = System.currentTimeMillis();
            this.main.removeCallbacks(this.quietTick);
            this.main.post(this.quietTick);
            this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCall.markReady$lambda$22(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void markReady$lambda$22(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.running.get()) {
            this$0.onReady.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean keepMeeting() {
        return MeetingNotes.INSTANCE.live();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void watchQuiet() {
        if (!this.running.get() || !this.ready.get()) {
            return;
        }
        boolean z = true;
        if (keepMeeting()) {
            this.quietSince = 0L;
            if (!this.openai && !this.meetingCaps) {
                this.meetingCaps = true;
                resumeSession();
                return;
            } else {
                renewOpenaiIfNeeded();
                return;
            }
        }
        if (this.playQueue.isEmpty() && System.currentTimeMillis() - this.lastPlayed >= 400) {
            z = false;
        }
        boolean playing = z;
        if (this.toolsBusy > 0 || playing || this.modelBusy.get() || Intrinsics.areEqual(this.shownWho, "yo") || Intrinsics.areEqual(this.shownWho, "ia")) {
            this.quietSince = 0L;
            return;
        }
        long now = System.currentTimeMillis();
        if (this.quietSince == 0) {
            this.quietSince = now;
        }
        if (now - this.quietSince >= QUIET_MS) {
            note("silencio");
            if (this.running.getAndSet(false)) {
                this.main.removeCallbacks(this.quietTick);
                try {
                    Result.Companion companion = Result.Companion;
                    LiveCall $this$watchQuiet_u24lambda_u2423 = this;
                    WebSocket webSocket = $this$watchQuiet_u24lambda_u2423.socket;
                    Result.constructor-impl(webSocket != null ? Boolean.valueOf(webSocket.close(1000, "bye")) : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                this.socket = null;
                closeAudio();
                this.playQueue.clear();
                this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda20
                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveCall.watchQuiet$lambda$24(this.f$0);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void watchQuiet$lambda$24(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClosed.invoke();
    }

    private final void renewOpenaiIfNeeded() {
        if (!this.openai || this.openaiExpiresAt <= 0 || this.meetingRestart.get() || this.reconnecting.get()) {
            return;
        }
        long left = (this.openaiExpiresAt * 1000) - System.currentTimeMillis();
        boolean z = false;
        if (1 <= left && left < 45001) {
            z = true;
        }
        if (z) {
            this.meetingRestart.set(true);
            resumeSession();
        }
    }

    private final void resumeSession() {
        if (this.running.get() && keepMeeting() && this.reconnecting.compareAndSet(false, true)) {
            new Thread(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCall.resumeSession$lambda$27(this.f$0);
                }
            }, "dino-resume").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resumeSession$lambda$27(final LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            WebSocket previous = this$0.socket;
            this$0.socket = null;
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(previous != null ? Boolean.valueOf(previous.close(1000, "resume")) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            Thread.sleep(250L);
            if (!this$0.running.get()) {
                this$0.reconnecting.set(false);
                return;
            }
            if (!this$0.keepMeeting()) {
                this$0.reconnecting.set(false);
                if (this$0.running.getAndSet(false)) {
                    this$0.main.removeCallbacks(this$0.quietTick);
                    this$0.closeAudio();
                    this$0.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda14
                        @Override // java.lang.Runnable
                        public final void run() {
                            LiveCall.resumeSession$lambda$27$lambda$26(this.f$0);
                        }
                    });
                    return;
                }
                return;
            }
            if (this$0.openai) {
                this$0.openOpenai(this$0.openaiKey, this$0.openaiModel, this$0.openaiBackend, this$0.openaiVoice, this$0.callLang, this$0.mascotName);
            } else {
                this$0.openGemini(this$0.geminiKey, this$0.geminiModel, this$0.geminiVoice, this$0.callLang, this$0.mascotName, "v1beta");
            }
        } catch (Exception e) {
            this$0.reconnecting.set(false);
            this$0.retryMeetingResume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resumeSession$lambda$27$lambda$26(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClosed.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void note(String text) {
        String clean = kotlin.text.StringsKt.take(new Regex("(?i)(key|bearer|token)[=: ]\\S+").replace(text, "$1"), 180);
        Log.i("DinoCall", clean);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryMeetingResume() {
        Unit unit;
        if (this.running.get() && !this.reconnecting.get() && this.resumePosted.compareAndSet(false, true)) {
            if (!keepMeeting()) {
                this.resumePosted.set(false);
                if (this.running.getAndSet(false)) {
                    this.main.removeCallbacks(this.quietTick);
                    closeAudio();
                    this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            LiveCall.retryMeetingResume$lambda$28(this.f$0);
                        }
                    });
                    return;
                }
                return;
            }
            this.resumeTries++;
            if (this.resumeTries > 6) {
                this.resumeTries = 0;
                this.resumePosted.set(false);
                if (this.running.getAndSet(false)) {
                    this.main.removeCallbacks(this.quietTick);
                    try {
                        Result.Companion companion = Result.Companion;
                        LiveCall $this$retryMeetingResume_u24lambda_u2429 = this;
                        WebSocket webSocket = $this$retryMeetingResume_u24lambda_u2429.socket;
                        if (webSocket != null) {
                            webSocket.cancel();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.constructor-impl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    this.socket = null;
                    closeAudio();
                    this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda8
                        @Override // java.lang.Runnable
                        public final void run() {
                            LiveCall.retryMeetingResume$lambda$31(this.f$0);
                        }
                    });
                    return;
                }
                return;
            }
            this.main.postDelayed(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCall.retryMeetingResume$lambda$32(this.f$0);
                }
            }, 1200L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryMeetingResume$lambda$28(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onClosed.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryMeetingResume$lambda$31(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<String, Unit> function1 = this$0.onFail;
        String str = this$0.failWhy;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "call";
        }
        function1.invoke(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryMeetingResume$lambda$32(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.resumePosted.set(false);
        if (!this$0.running.get() || !this$0.keepMeeting()) {
            return;
        }
        this$0.resumeSession();
    }

    static /* synthetic */ void fail$default(LiveCall liveCall, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        liveCall.fail(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(String why) {
        Unit unit;
        String clean = cleanWhy(why);
        if (!kotlin.text.StringsKt.isBlank(clean)) {
            this.failWhy = clean;
        }
        if (keepMeeting() && this.running.get()) {
            retryMeetingResume();
            return;
        }
        if (this.running.getAndSet(false)) {
            this.main.removeCallbacks(this.quietTick);
            try {
                Result.Companion companion = Result.Companion;
                LiveCall $this$fail_u24lambda_u2433 = this;
                WebSocket webSocket = $this$fail_u24lambda_u2433.socket;
                if (webSocket != null) {
                    webSocket.cancel();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            this.socket = null;
            closeAudio();
            this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCall.fail$lambda$35(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fail$lambda$35(LiveCall this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function1<String, Unit> function1 = this$0.onFail;
        String str = this$0.failWhy;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "call";
        }
        function1.invoke(str);
    }

    private final String cleanWhy(String text) {
        String clean = kotlin.text.StringsKt.trim(new Regex("(?i)(key|bearer|token)[=: ]\\S+").replace(text, "$1")).toString();
        if (!kotlin.text.StringsKt.isBlank(this.openaiKey)) {
            clean = kotlin.text.StringsKt.replace$default(clean, this.openaiKey, "", false, 4, (Object) null);
        }
        if (!kotlin.text.StringsKt.isBlank(this.geminiKey)) {
            clean = kotlin.text.StringsKt.replace$default(clean, this.geminiKey, "", false, 4, (Object) null);
        }
        return kotlin.text.StringsKt.take(clean, 400);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0021  */
    public final String whyOf(Response response, Throwable thrown) {
        String strString;
        String str;
        Class<?> cls;
        int code = response != null ? response.code() : 0;
        String simpleName = null;
        if (response == null) {
            strString = null;
            if (strString == null) {
                strString = "";
            }
        } else {
            try {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                if (strString == null) {
                    strString = "";
                }
            } catch (Exception e) {
                strString = "";
            }
        }
        String body = strString;
        try {
            JSONObject json = new JSONObject(body);
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("error");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
            if (strOptString == null) {
                strOptString = "";
            }
            String strOptString2 = strOptString;
            if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                strOptString2 = json.optString("message");
            }
            str = strOptString2;
        } catch (Exception e2) {
            str = "";
        }
        String parsed = str;
        List parts = new ArrayList();
        if (code > 0) {
            parts.add("HTTP " + code);
        }
        Intrinsics.checkNotNull(parsed);
        if (!kotlin.text.StringsKt.isBlank(parsed)) {
            parts.add(parsed);
        } else if (!kotlin.text.StringsKt.isBlank(body)) {
            parts.add(kotlin.text.StringsKt.take(body, 240));
        }
        String message = thrown != null ? thrown.getMessage() : null;
        if (message == null) {
            message = "";
        }
        String thrownText = kotlin.text.StringsKt.trim(message).toString();
        if ((!kotlin.text.StringsKt.isBlank(thrownText)) && !kotlin.text.StringsKt.contains$default(CollectionsKt.joinToString$default(parts, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), thrownText, false, 2, (Object) null)) {
            parts.add(thrownText);
        }
        if (parts.isEmpty()) {
            List list = parts;
            if (thrown != null && (cls = thrown.getClass()) != null) {
                simpleName = cls.getSimpleName();
            }
            list.add(simpleName != null ? simpleName : "");
        }
        return cleanWhy(CollectionsKt.joinToString$default(parts, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String closedEarly(String reason, int code) {
        String clean = cleanWhy(reason);
        if (!kotlin.text.StringsKt.isBlank(clean)) {
            return code > 0 ? "HTTP " + code + " · " + clean : clean;
        }
        String str = this.callLang;
        if (Intrinsics.areEqual(str, "en")) {
            return "The connection closed before the call started.";
        }
        return Intrinsics.areEqual(str, "hi") ? "कॉल शुरू होने से पहले कनेक्शन बंद हो गया।" : "La conexión se cerró antes de empezar la llamada.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean liveTooLong(String text) {
        int ascii = 0;
        int length = text.length();
        for (int i = 0; i < length; i++) {
            char ch = text.charAt(i);
            if (ch < 128) {
                ascii++;
            }
        }
        int guess = ((ascii + 2) / BARGE_FRAMES) + (text.length() - ascii);
        return guess > 15000 || text.length() > 48000;
    }

    private final boolean liveTooLongMessage(String text) {
        String low = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(low, "toLowerCase(...)");
        return kotlin.text.StringsKt.contains$default(low, "16384", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "must not exceed", false, 2, (Object) null) || kotlin.text.StringsKt.contains$default(low, "too long", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shortLivePrompt(String lang, String mascot) {
        if (Intrinsics.areEqual(lang, "en")) {
            return "You are " + mascot + ", a voice assistant on a phone call. Speak English, briefly and naturally. If they ask you to do something on this phone, delegate that task.";
        }
        return Intrinsics.areEqual(lang, "hi") ? "आप " + mascot + " हैं, फ़ोन कॉल पर एक आवाज़ सहायक। हिन्दी में छोटा और सहज बोलें। अगर इस फ़ोन पर कुछ करने को कहें, वह काम सौंप दें।" : "Eres " + mascot + ", un asistente de voz en una llamada. Habla en español, breve y natural. Si piden hacer algo en este teléfono, delega esa tarea.";
    }

    private final void openAudio() {
        AudioManager manager = (AudioManager) this.context.getSystemService(AudioManager.class);
        if (manager != null) {
            this.previousMode = Integer.valueOf(manager.getMode());
            try {
                Result.Companion companion = Result.Companion;
                LiveCall liveCall = this;
                manager.setMode(BARGE_FRAMES);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            routeToSpeaker(manager);
        }
        int minPlay = AudioTrack.getMinBufferSize(this.playRate, 4, 2);
        this.track = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(this.playRate).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(minPlay, this.playRate / 2)).setTransferMode(1).build();
        AudioTrack audioTrack = this.track;
        if (audioTrack != null) {
            audioTrack.play();
        }
        AudioTrack built = this.track;
        if (built != null) {
            this.playLatency = RangesKt.coerceIn((((long) built.getBufferSizeInFrames()) * 1000) / ((long) this.playRate), 60L, 500L);
        }
        new Thread(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                LiveCall.openAudio$lambda$39(this.f$0);
            }
        }, "dino-play").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAudio$lambda$39(LiveCall this$0) {
        byte[] chunk;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int slice = (this$0.playRate / 25) * 2;
        while (this$0.running.get()) {
            try {
                chunk = this$0.playQueue.poll(40L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                chunk = null;
            }
            if (chunk != null) {
                int offset = 0;
                while (offset < chunk.length && this$0.running.get()) {
                    try {
                        int size = Math.min(slice, chunk.length - offset);
                        AudioTrack audioTrack = this$0.track;
                        if (audioTrack != null) {
                            audioTrack.write(chunk, offset, size);
                        }
                        this$0.noteAi(chunk, offset, size);
                        offset += size;
                    } catch (Exception e2) {
                    }
                }
            }
        }
    }

    private final void startMic(final Function1<? super byte[], Unit> send) {
        Object obj;
        Object obj2;
        if (this.record != null) {
            return;
        }
        final int samples = 640;
        int min = AudioRecord.getMinBufferSize(16000, 16, 2);
        try {
            final AudioRecord built = new AudioRecord.Builder().setAudioSource(7).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(16000).setChannelMask(16).build()).setBufferSizeInBytes(Math.max(min, 640 * 4)).build();
            if (built.getState() != 1) {
                fail("AudioRecord");
                return;
            }
            this.record = built;
            int session = built.getAudioSessionId();
            if (AcousticEchoCanceler.isAvailable()) {
                try {
                    Result.Companion companion = Result.Companion;
                    LiveCall liveCall = this;
                    AcousticEchoCanceler $this$startMic_u24lambda_u2441_u24lambda_u2440 = AcousticEchoCanceler.create(session);
                    if ($this$startMic_u24lambda_u2441_u24lambda_u2440 != null) {
                        Intrinsics.checkNotNull($this$startMic_u24lambda_u2441_u24lambda_u2440);
                        $this$startMic_u24lambda_u2441_u24lambda_u2440.setEnabled(true);
                    } else {
                        $this$startMic_u24lambda_u2441_u24lambda_u2440 = null;
                    }
                    obj = Result.constructor-impl($this$startMic_u24lambda_u2441_u24lambda_u2440);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                this.echo = (AcousticEchoCanceler) obj;
            }
            if (NoiseSuppressor.isAvailable()) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    LiveCall liveCall2 = this;
                    NoiseSuppressor $this$startMic_u24lambda_u2443_u24lambda_u2442 = NoiseSuppressor.create(session);
                    if ($this$startMic_u24lambda_u2443_u24lambda_u2442 != null) {
                        Intrinsics.checkNotNull($this$startMic_u24lambda_u2443_u24lambda_u2442);
                        $this$startMic_u24lambda_u2443_u24lambda_u2442.setEnabled(true);
                    } else {
                        $this$startMic_u24lambda_u2443_u24lambda_u2442 = null;
                    }
                    obj2 = Result.constructor-impl($this$startMic_u24lambda_u2443_u24lambda_u2442);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                this.noise = (NoiseSuppressor) (Result.isFailure-impl(obj2) ? null : obj2);
            }
            AcousticEchoCanceler acousticEchoCanceler = this.echo;
            boolean z = acousticEchoCanceler != null && acousticEchoCanceler.getEnabled();
            NoiseSuppressor noiseSuppressor = this.noise;
            note("eco " + z + " ruido " + (noiseSuppressor != null && noiseSuppressor.getEnabled()));
            new Thread(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCall.startMic$lambda$44(samples, built, this, send);
                }
            }, "dino-mic").start();
        } catch (Exception caught) {
            String message = caught.getMessage();
            fail(message != null ? message : "AudioRecord");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:128:0x0254  */
    /* JADX WARN: Code duplicated, block: B:130:0x025a  */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    public static final void startMic$lambda$44(int $samples, AudioRecord $built, LiveCall this$0, Function1 $send) {
        String message;
        short[] chunk;
        double echoFloor;
        int loudFrames;
        float fCoerceIn;
        byte[] pcm;
        Function1 function1;
        byte[] bArrCopyOf;
        LiveCall liveCall = this$0;
        Function1 function2 = $send;
        Intrinsics.checkNotNullParameter(liveCall, "this$0");
        Intrinsics.checkNotNullParameter(function2, "$send");
        short[] chunk2 = new short[$samples];
        byte[] silence = new byte[$samples * 2];
        double echoFloor2 = 0.0d;
        int loudFrames2 = 0;
        long openUntil = 0;
        try {
            $built.startRecording();
            while (liveCall.running.get()) {
                int read = $built.read(chunk2, 0, chunk2.length);
                if (read > 0) {
                    byte[] pcm2 = new byte[read * 2];
                    double energy = 0.0d;
                    int index = 0;
                    while (index < read) {
                        try {
                            short s = liveCall.muted ? (short) 0 : chunk2[index];
                            pcm2[index * 2] = (byte) (s & 255);
                            pcm2[(index * 2) + 1] = (byte) ((s >> 8) & 255);
                            energy += ((double) s) * ((double) s);
                            index++;
                            chunk2 = chunk2;
                            pcm2 = pcm2;
                        } catch (Exception e) {
                            caught = e;
                            if (liveCall.running.get()) {
                                message = caught.getMessage();
                                if (message == null) {
                                    message = "AudioRecord";
                                }
                                liveCall.fail(message);
                                return;
                            }
                            return;
                        }
                    }
                    short[] chunk3 = chunk2;
                    byte[] pcm3 = pcm2;
                    boolean open = true;
                    try {
                        double rms = Math.sqrt(energy / ((double) RangesKt.coerceAtLeast(read, 1)));
                        long now = System.currentTimeMillis();
                        boolean aiTalking = now - liveCall.lastPlayed < ECHO_TAIL_MS;
                        if (liveCall.muted) {
                            open = false;
                        } else if (!aiTalking) {
                            loudFrames2 = 0;
                        } else if (now < openUntil) {
                            try {
                                if (rms > Math.max(BARGE_MIN, echoFloor2 * BARGE_RATIO)) {
                                    openUntil = now + BARGE_HOLD_MS;
                                }
                                liveCall = this$0;
                                open = true;
                            } catch (Exception e2) {
                                caught = e2;
                                liveCall = this$0;
                                if (liveCall.running.get()) {
                                    message = caught.getMessage();
                                    if (message == null) {
                                        message = "AudioRecord";
                                    }
                                    liveCall.fail(message);
                                    return;
                                }
                                return;
                            }
                        } else {
                            try {
                                if (rms > Math.max(BARGE_MIN, echoFloor2 * BARGE_RATIO)) {
                                    loudFrames2++;
                                    if (loudFrames2 >= BARGE_FRAMES) {
                                        openUntil = now + BARGE_HOLD_MS;
                                        liveCall = this$0;
                                        try {
                                            liveCall.note("interrumpe " + ((int) rms) + " eco " + ((int) echoFloor2));
                                            open = true;
                                        } catch (Exception e3) {
                                            caught = e3;
                                            if (liveCall.running.get()) {
                                                message = caught.getMessage();
                                                if (message == null) {
                                                    message = "AudioRecord";
                                                }
                                                liveCall.fail(message);
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        liveCall = this$0;
                                        open = false;
                                    }
                                } else {
                                    liveCall = this$0;
                                    echoFloor2 = (echoFloor2 > 0.0d ? 1 : (echoFloor2 == 0.0d ? 0 : -1)) == 0 ? rms : (0.92d * echoFloor2) + (0.08d * rms);
                                    loudFrames2 = 0;
                                    open = false;
                                }
                            } catch (Exception e4) {
                                caught = e4;
                                liveCall = this$0;
                                if (liveCall.running.get()) {
                                    message = caught.getMessage();
                                    if (message == null) {
                                        message = "AudioRecord";
                                    }
                                    liveCall.fail(message);
                                    return;
                                }
                                return;
                            }
                        }
                        if (!aiTalking) {
                            echoFloor2 *= 0.98d;
                        }
                        if (open) {
                            try {
                                chunk = chunk3;
                                try {
                                    float[] bands = INSTANCE.bands(chunk, read);
                                    int length = liveCall.micSmooth.length;
                                    echoFloor = echoFloor2;
                                    int index2 = 0;
                                    while (index2 < length) {
                                        try {
                                            int i = length;
                                            liveCall.micSmooth[index2] = (liveCall.micSmooth[index2] * 0.45f) + (bands[index2] * 0.55f);
                                            index2++;
                                            length = i;
                                        } catch (Exception e5) {
                                            caught = e5;
                                            if (liveCall.running.get()) {
                                                message = caught.getMessage();
                                                if (message == null) {
                                                    message = "AudioRecord";
                                                }
                                                liveCall.fail(message);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                } catch (Exception e6) {
                                    caught = e6;
                                }
                            } catch (Exception e7) {
                                caught = e7;
                            }
                        } else {
                            echoFloor = echoFloor2;
                            chunk = chunk3;
                            try {
                                int length2 = liveCall.micSmooth.length;
                                for (int index3 = 0; index3 < length2; index3++) {
                                    float[] fArr = liveCall.micSmooth;
                                    fArr[index3] = fArr[index3] * 0.6f;
                                }
                            } catch (Exception e8) {
                                caught = e8;
                                if (liveCall.running.get()) {
                                    message = caught.getMessage();
                                    if (message == null) {
                                        message = "AudioRecord";
                                    }
                                    liveCall.fail(message);
                                    return;
                                }
                                return;
                            }
                        }
                        boolean loud = open && rms > 280.0d;
                        if (loud) {
                            try {
                                loudFrames = loudFrames2;
                                try {
                                    fCoerceIn = (liveCall.micLevel * 0.4f) + (RangesKt.coerceIn((float) (rms / 4000.0d), 0.0f, 1.0f) * 0.6f);
                                } catch (Exception e9) {
                                    caught = e9;
                                    if (liveCall.running.get()) {
                                        message = caught.getMessage();
                                        if (message == null) {
                                            message = "AudioRecord";
                                        }
                                        liveCall.fail(message);
                                        return;
                                    }
                                    return;
                                }
                            } catch (Exception e10) {
                                caught = e10;
                                if (liveCall.running.get()) {
                                    message = caught.getMessage();
                                    if (message == null) {
                                        message = "AudioRecord";
                                    }
                                    liveCall.fail(message);
                                    return;
                                }
                                return;
                            }
                        } else {
                            loudFrames = loudFrames2;
                            fCoerceIn = liveCall.micLevel * 0.7f;
                        }
                        liveCall.micLevel = fCoerceIn;
                        liveCall.publish(loud);
                        if (MeetingNotes.INSTANCE.live()) {
                            pcm = pcm3;
                            MeetingNotes.INSTANCE.feedCallPcm(pcm);
                        } else {
                            pcm = pcm3;
                        }
                        if (liveCall.muted) {
                            function1 = $send;
                        } else {
                            if (open) {
                                bArrCopyOf = pcm;
                            } else {
                                bArrCopyOf = Arrays.copyOf(silence, pcm.length);
                                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                            }
                            function1 = $send;
                            try {
                                function1.invoke(bArrCopyOf);
                            } catch (Exception e11) {
                                caught = e11;
                                if (liveCall.running.get()) {
                                    message = caught.getMessage();
                                    if (message == null) {
                                        message = "AudioRecord";
                                    }
                                    liveCall.fail(message);
                                    return;
                                }
                                return;
                            }
                        }
                        chunk2 = chunk;
                        function2 = function1;
                        loudFrames2 = loudFrames;
                        echoFloor2 = echoFloor;
                    } catch (Exception e12) {
                        caught = e12;
                    }
                }
            }
        } catch (Exception e13) {
            caught = e13;
        }
    }

    private final void routeToSpeaker(AudioManager manager) {
        Object element$iv;
        AudioDeviceInfo it;
        boolean z = true;
        if (Build.VERSION.SDK_INT >= 31) {
            Iterable availableCommunicationDevices = manager.getAvailableCommunicationDevices();
            Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
            Iterable $this$firstOrNull$iv = availableCommunicationDevices;
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
            } while (!(((AudioDeviceInfo) element$iv).getType() == 2));
            AudioDeviceInfo speaker = (AudioDeviceInfo) element$iv;
            Iterable availableCommunicationDevices2 = manager.getAvailableCommunicationDevices();
            Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices2, "getAvailableCommunicationDevices(...)");
            Iterable $this$any$iv = availableCommunicationDevices2;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                do {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    } else {
                        Object element$iv2 = it3.next();
                        it = (AudioDeviceInfo) element$iv2;
                    }
                } while (!(it.getType() == BARGE_FRAMES || it.getType() == 7 || it.getType() == 26 || it.getType() == 22));
            } else {
                z = false;
            }
            boolean outside = z;
            if (speaker != null && !outside) {
                try {
                    Result.Companion companion = Result.Companion;
                    LiveCall liveCall = this;
                    Result.constructor-impl(Boolean.valueOf(manager.setCommunicationDevice(speaker)));
                    return;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                    return;
                }
            }
            return;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            LiveCall liveCall2 = this;
            manager.setSpeakerphoneOn(true);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    private final void enqueue(byte[] pcm, int rate) {
        if ((pcm.length == 0) || System.currentTimeMillis() < this.hushUntil) {
            return;
        }
        if (rate == this.playRate || rate <= 0) {
            this.playQueue.offer(pcm);
        } else {
            this.playQueue.offer(INSTANCE.resample(pcm, rate, this.playRate));
        }
    }

    private final void noteAi(byte[] pcm, int offset, int size) {
        short[] samples = new short[size / 2];
        double energy = 0.0d;
        int length = samples.length;
        for (int index = 0; index < length; index++) {
            int low = pcm[(index * 2) + offset] & 255;
            int high = pcm[(index * 2) + offset + 1];
            int value = (high << 8) | low;
            samples[index] = (short) value;
            energy += ((double) ((short) value)) * ((double) ((short) value));
        }
        int index2 = samples.length;
        if (index2 < 2) {
            return;
        }
        long now = System.currentTimeMillis();
        this.lastPlayed = now;
        float level = RangesKt.coerceIn((float) (Math.sqrt(energy / ((double) samples.length)) / 5000.0d), 0.0f, 1.0f);
        this.aiFrames.add(new AiFrame(this.playLatency + now, INSTANCE.bands(samples, samples.length), level));
    }

    private final void publish(boolean meLoud) {
        final String who;
        final float level;
        long now = System.currentTimeMillis();
        AiFrame frame = null;
        while (true) {
            AiFrame head = this.aiFrames.peek();
            if (head == null || head.getAt() > now) {
                break;
            }
            AiFrame frame2 = this.aiFrames.poll();
            frame = frame2;
        }
        if (frame != null) {
            int length = this.aiSmooth.length;
            for (int index = 0; index < length; index++) {
                this.aiSmooth[index] = (this.aiSmooth[index] * 0.4f) + (frame.getBands()[index] * 0.6f);
            }
            this.aiLevel = (this.aiLevel * 0.35f) + (frame.getLevel() * 0.65f);
            if (frame.getLevel() > 0.02f) {
                this.aiShown = now;
            }
        } else {
            int length2 = this.aiSmooth.length;
            for (int index2 = 0; index2 < length2; index2++) {
                float[] fArr = this.aiSmooth;
                fArr[index2] = fArr[index2] * 0.8f;
            }
            this.aiLevel *= 0.7f;
        }
        if (meLoud) {
            this.meShown = now;
        }
        boolean aiOn = now - this.aiShown < AI_HOLD_MS || (this.aiFrames.isEmpty() ^ true);
        boolean meOn = now - this.meShown < ME_HOLD_MS;
        if (meOn && !aiOn) {
            this.userSpoke.set(true);
        }
        if (aiOn) {
            who = "ia";
        } else if (meOn) {
            who = "yo";
        } else {
            who = (!Intrinsics.areEqual(this.shownWho, "ia") || now - this.aiShown >= 1300) ? "" : "ia";
        }
        this.shownWho = who;
        float[] source = Intrinsics.areEqual(who, "ia") ? this.aiSmooth : this.micSmooth;
        int i = 24;
        final float[] mixed = new float[24];
        int i2 = 0;
        while (true) {
            level = 0.0f;
            if (i2 >= i) {
                break;
            }
            float value = RangesKt.coerceIn(Math.max(this.micSmooth[i2], this.aiSmooth[i2]), 0.0f, 1.0f);
            mixed[i2] = who.length() == 0 ? value * 0.35f : Math.max(value, source[i2]);
            i2++;
            i = 24;
        }
        if (Intrinsics.areEqual(who, "ia")) {
            level = this.aiLevel;
        } else if (Intrinsics.areEqual(who, "yo")) {
            level = this.micLevel;
        }
        this.main.post(new Runnable() { // from class: com.dino.prueba.LiveCall$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                LiveCall.publish$lambda$50(this.f$0, who, mixed, level);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void publish$lambda$50(LiveCall this$0, String $who, float[] $mixed, float $level) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($who, "$who");
        Intrinsics.checkNotNullParameter($mixed, "$mixed");
        if (this$0.running.get()) {
            this$0.onLevels.invoke($who, $mixed, Float.valueOf($level));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeAudio() {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        Unit unit5;
        Unit unit6;
        Unit unit7;
        try {
            Result.Companion companion = Result.Companion;
            LiveCall $this$closeAudio_u24lambda_u2451 = this;
            AcousticEchoCanceler acousticEchoCanceler = $this$closeAudio_u24lambda_u2451.echo;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.release();
                unit7 = Unit.INSTANCE;
            } else {
                unit7 = null;
            }
            Result.constructor-impl(unit7);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.echo = null;
        try {
            Result.Companion companion3 = Result.Companion;
            LiveCall $this$closeAudio_u24lambda_u2452 = this;
            NoiseSuppressor noiseSuppressor = $this$closeAudio_u24lambda_u2452.noise;
            if (noiseSuppressor != null) {
                noiseSuppressor.release();
                unit6 = Unit.INSTANCE;
            } else {
                unit6 = null;
            }
            Result.constructor-impl(unit6);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.noise = null;
        try {
            Result.Companion companion5 = Result.Companion;
            LiveCall $this$closeAudio_u24lambda_u2453 = this;
            AudioRecord audioRecord = $this$closeAudio_u24lambda_u2453.record;
            if (audioRecord != null) {
                audioRecord.stop();
                unit5 = Unit.INSTANCE;
            } else {
                unit5 = null;
            }
            Result.constructor-impl(unit5);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        try {
            Result.Companion companion7 = Result.Companion;
            LiveCall $this$closeAudio_u24lambda_u2454 = this;
            AudioRecord audioRecord2 = $this$closeAudio_u24lambda_u2454.record;
            if (audioRecord2 != null) {
                audioRecord2.release();
                unit4 = Unit.INSTANCE;
            } else {
                unit4 = null;
            }
            Result.constructor-impl(unit4);
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th4));
        }
        this.record = null;
        try {
            Result.Companion companion9 = Result.Companion;
            LiveCall $this$closeAudio_u24lambda_u2455 = this;
            AudioTrack audioTrack = $this$closeAudio_u24lambda_u2455.track;
            if (audioTrack != null) {
                audioTrack.pause();
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            Result.constructor-impl(unit3);
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th5));
        }
        try {
            Result.Companion companion11 = Result.Companion;
            LiveCall $this$closeAudio_u24lambda_u2456 = this;
            AudioTrack audioTrack2 = $this$closeAudio_u24lambda_u2456.track;
            if (audioTrack2 != null) {
                audioTrack2.flush();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th6));
        }
        try {
            Result.Companion companion13 = Result.Companion;
            LiveCall $this$closeAudio_u24lambda_u2457 = this;
            AudioTrack audioTrack3 = $this$closeAudio_u24lambda_u2457.track;
            if (audioTrack3 != null) {
                audioTrack3.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th7));
        }
        this.track = null;
        AudioManager manager = (AudioManager) this.context.getSystemService(AudioManager.class);
        if (manager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                Result.Companion companion15 = Result.Companion;
                LiveCall liveCall = this;
                manager.clearCommunicationDevice();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th8) {
                Result.Companion companion16 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th8));
            }
        } else {
            try {
                Result.Companion companion17 = Result.Companion;
                LiveCall liveCall2 = this;
                manager.setSpeakerphoneOn(false);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th9) {
                Result.Companion companion18 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th9));
            }
        }
        Integer mode = this.previousMode;
        if (mode != null) {
            try {
                Result.Companion companion19 = Result.Companion;
                LiveCall liveCall3 = this;
                manager.setMode(mode.intValue());
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th10) {
                Result.Companion companion20 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th10));
            }
            this.previousMode = null;
        }
    }

    private final String prompt(String lang, String mascot) {
        if (Intrinsics.areEqual(lang, "en")) {
            return "You are " + mascot + ", a voice assistant on a phone call. Speak English, briefly and naturally. Answer out loud and wait for the person.";
        }
        return Intrinsics.areEqual(lang, "hi") ? "आप " + mascot + " हैं, फ़ोन कॉल पर एक आवाज़ सहायक। हिन्दी में छोटा और सहज बोलें। ज़ोर से जवाब दें और व्यक्ति की बात सुनें।" : "Eres " + mascot + ", un asistente de voz en una llamada. Habla en español, breve y natural. Contesta en voz alta y espera a la persona.";
    }

    static /* synthetic */ String instructions$default(LiveCall liveCall, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return liveCall.instructions(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String instructions(String lang, String mascot, boolean live) {
        String guide;
        GeminiClient geminiClient = this.brain;
        return (geminiClient == null || (guide = geminiClient.callGuide(mascot, live)) == null) ? prompt(lang, mascot) : prompt(lang, mascot) + "\n\n" + guide;
    }

    private final String hello(String lang) {
        if ((!kotlin.text.StringsKt.isBlank(this.openingLine)) && Intrinsics.areEqual(this.openingKind, "dino")) {
            return this.openingLine;
        }
        if (!kotlin.text.StringsKt.isBlank(this.openingLine)) {
            if (Intrinsics.areEqual(lang, "en")) {
                return "The person answered a reminder. Say this reminder out loud, clearly and briefly, then wait: " + this.openingLine;
            }
            if (Intrinsics.areEqual(lang, "hi")) {
                return "व्यक्ति ने रिमाइंडर उठाया। यह रिमाइंडर साफ़ और छोटे में ज़ोर से कहो, फिर रुको: " + this.openingLine;
            }
            return "La persona contestó un recordatorio. Dilo en voz alta, claro y breve, y después espera: " + this.openingLine;
        }
        if (Intrinsics.areEqual(lang, "en")) {
            return "The call just connected. Greet in one short sentence and then wait.";
        }
        return Intrinsics.areEqual(lang, "hi") ? "कॉल अभी जुड़ी है। एक छोटे वाक्य में नमस्ते कहो और फिर रुको।" : "La llamada acaba de conectar. Saluda en una frase corta y después espera.";
    }

    /* JADX INFO: compiled from: LiveCall.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/dino/prueba/LiveCall$Companion;", "", "()V", "AI_HOLD_MS", "", "BANDS", "", "BARGE_FRAMES", "BARGE_HOLD_MS", "BARGE_MIN", "", "BARGE_RATIO", "ECHO_TAIL_MS", "ME_HOLD_MS", "QUIET_MS", "bands", "", "samples", "", "count", "resample", "", "pcm", "from", "to", "sampleAt", "index", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] bands(short[] samples, int count) {
            short[] sArr = samples;
            int i = 24;
            float[] out = new float[24];
            int i2 = 2;
            if (sArr.length < 2) {
                return out;
            }
            if (count < 2) {
                return out;
            }
            int n = Math.min(count, sArr.length);
            float peak = 1.0E-4f;
            int bin = 0;
            while (bin < i) {
                int i3 = 1;
                int freq = ((RangesKt.coerceAtLeast((n / 2) - i2, 1) / i) * bin) + i2;
                double re = 0.0d;
                double im = 0.0d;
                int index = 0;
                while (index < n) {
                    double window = 0.5d - (Math.cos((((double) index) * 6.283185307179586d) / ((double) RangesKt.coerceAtLeast(n - 1, i3))) * 0.5d);
                    double sample = (((double) sArr[index]) / 32768.0d) * window;
                    double angle = ((((double) freq) * (-6.283185307179586d)) * ((double) index)) / ((double) n);
                    double re2 = re + (Math.cos(angle) * sample);
                    im += Math.sin(angle) * sample;
                    index++;
                    re = re2;
                    peak = peak;
                    out = out;
                    i3 = 1;
                    sArr = samples;
                }
                float[] out2 = out;
                float peak2 = peak;
                double re3 = re;
                float power = (float) Math.sqrt((re3 * re3) + (im * im));
                out2[bin] = power;
                peak = power > peak2 ? power : peak2;
                bin++;
                sArr = samples;
                out = out2;
                i = 24;
                i2 = 2;
            }
            float[] out3 = out;
            float peak3 = peak;
            int length = out3.length;
            for (int index2 = 0; index2 < length; index2++) {
                out3[index2] = RangesKt.coerceIn(out3[index2] / peak3, 0.0f, 1.0f);
            }
            return out3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] resample(byte[] pcm, int from, int to) {
            int i = from;
            int i2 = to;
            if (i == i2 || pcm.length < 4) {
                return pcm;
            }
            int input = pcm.length / 2;
            int output = Math.max(1, (int) ((((long) input) * ((long) i2)) / ((long) i)));
            byte[] out = new byte[output * 2];
            int index = 0;
            while (index < output) {
                double source = (((double) index) * ((double) i)) / ((double) i2);
                int left = RangesKt.coerceIn((int) source, 0, input - 1);
                int right = RangesKt.coerceAtMost(left + 1, input - 1);
                double mix = source - ((double) left);
                int a = sampleAt(pcm, left);
                int b = sampleAt(pcm, right);
                byte[] out2 = out;
                int value = RangesKt.coerceIn((int) (((double) a) + (((double) (b - a)) * mix)), -32768, 32767);
                out2[index * 2] = (byte) (value & 255);
                out2[(index * 2) + 1] = (byte) ((value >> 8) & 255);
                index++;
                i = from;
                out = out2;
                i2 = to;
            }
            return out;
        }

        private final int sampleAt(byte[] pcm, int index) {
            int low = pcm[index * 2] & 255;
            int high = pcm[(index * 2) + 1];
            return (high << 8) | low;
        }
    }
}
