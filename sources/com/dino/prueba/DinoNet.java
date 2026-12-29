package com.dino.prueba;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.provider.Settings;
import android.webkit.MimeTypeMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DinoNet.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001:\fè\u0001é\u0001ê\u0001ë\u0001ì\u0001í\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010V\u001a\u0002022\u0006\u0010W\u001a\u00020\u001fJ(\u0010X\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010Y\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u0004H\u0002J\u0018\u0010\\\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010]\u001a\u00020^H\u0002J\u0010\u0010_\u001a\u0002022\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0016\u0010`\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010a\u001a\u00020\u001bJ\u001e\u0010b\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010a\u001a\u00020\u001b2\u0006\u0010c\u001a\u00020\u001bJ\b\u0010d\u001a\u000202H\u0002J\u0018\u0010e\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u0006H\u0002J\u000e\u0010g\u001a\u0002022\u0006\u0010W\u001a\u00020\u001fJ\u0006\u0010h\u001a\u000202J\u0006\u0010i\u001a\u000202J\u0006\u0010j\u001a\u000202J\u000e\u0010k\u001a\u0002022\u0006\u0010W\u001a\u00020\u001fJ\u001e\u0010l\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010m\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u0004J\u001e\u0010n\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u0004J\u0010\u0010o\u001a\u00020p2\u0006\u0010W\u001a\u00020\u001fH\u0002J\u000e\u0010q\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001fJ\u000e\u0010r\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001fJ\u0010\u0010s\u001a\u00020p2\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0018\u0010t\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010u\u001a\u00020vH\u0002J\u001e\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00040x2\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010y\u001a\u00020vH\u0002J \u0010z\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u00042\u0006\u0010{\u001a\u00020pH\u0002J\u001e\u0010|\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u00042\u0006\u0010u\u001a\u00020vJ\u001a\u0010}\u001a\u0004\u0018\u00010~2\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010m\u001a\u00020\u0004H\u0002J\"\u0010\u007f\u001a\u0002002\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u0002002\u0007\u0010\u0081\u0001\u001a\u00020\u0004H\u0002J\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u00010v2\u0006\u0010W\u001a\u00020\u001fH\u0002J\u001b\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0085\u0001\u001a\u00020\u0004H\u0002J\u0011\u0010\u0086\u0001\u001a\u00020p2\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0017\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030\u0089\u00010\u0088\u00012\u0006\u0010W\u001a\u00020\u001fJ\u000f\u0010\u008a\u0001\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001fJ\u000f\u0010\u008b\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001fJ\u001c\u0010\u008c\u0001\u001a\u0004\u0018\u00010~2\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u000200H\u0002J\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010~2\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u0004H\u0002J\u0016\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0088\u00012\u0006\u0010W\u001a\u00020\u001fJ\u0011\u0010\u008f\u0001\u001a\u00020p2\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0019\u0010\u0090\u0001\u001a\u00020\u00042\u000e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0088\u0001H\u0002J\u0019\u0010\u0092\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010O\u001a\u00020PH\u0002J\u001a\u0010\u0093\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0094\u0001\u001a\u00020RH\u0002J2\u0010\u0095\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0096\u00012\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0097\u0001\u001a\u00020~2\u0007\u0010\u0098\u0001\u001a\u00020\bH\u0002J\"\u0010\u0099\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010Z\u001a\u00020\u00042\u0007\u0010\u009a\u0001\u001a\u00020\u0004H\u0002J#\u0010\u009b\u0001\u001a\u0004\u0018\u00010^2\u000e\u0010\u009c\u0001\u001a\t\u0012\u0004\u0012\u00020^0\u0088\u00012\u0006\u0010Z\u001a\u00020\u0004H\u0002J\u0011\u0010\u009d\u0001\u001a\u0002002\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0011\u0010\u009e\u0001\u001a\u00020p2\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0019\u0010\u009f\u0001\u001a\n U*\u0004\u0018\u000100002\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0011\u0010 \u0001\u001a\u00020\u00042\u0006\u0010m\u001a\u00020\u0004H\u0002J\u000f\u0010¡\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001fJ\u000f\u0010¢\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001fJ\t\u0010£\u0001\u001a\u00020\u0004H\u0002JH\u0010¤\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u00062\u0007\u0010¥\u0001\u001a\u00020\u00042\u0007\u0010¦\u0001\u001a\u00020\u00042\u001b\u0010§\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0096\u00010\u0088\u0001H\u0002J\u001a\u0010¨\u0001\u001a\u0002002\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u000200H\u0002J#\u0010©\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u0002002\u0007\u0010\u0094\u0001\u001a\u00020NH\u0002J!\u0010ª\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010«\u0001\u001a\u00020\u00062\u0007\u0010¬\u0001\u001a\u00020\u0004J#\u0010\u00ad\u0001\u001a\u0002002\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u0002002\u0007\u0010\u0081\u0001\u001a\u00020\u0004H\u0002J#\u0010®\u0001\u001a\u0002002\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0080\u0001\u001a\u0002002\u0007\u0010\u0081\u0001\u001a\u00020\u0004H\u0002J$\u0010¯\u0001\u001a\u00020N2\u0007\u0010\u0081\u0001\u001a\u00020\u00042\u0007\u0010°\u0001\u001a\u00020\u00062\u0007\u0010±\u0001\u001a\u00020\u0006H\u0002J\u0007\u0010²\u0001\u001a\u00020\u0004J\u0017\u0010³\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010]\u001a\u00020^J\u001b\u0010´\u0001\u001a\u00020^2\u0007\u0010µ\u0001\u001a\u0002002\u0007\u0010¶\u0001\u001a\u000201H\u0002J\u000f\u0010·\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001fJ6\u0010¸\u0001\u001a\u00020\b2\u0007\u0010\u0094\u0001\u001a\u00020N2\b\u0010¹\u0001\u001a\u00030º\u00012\u0007\u0010»\u0001\u001a\u00020\u00042\u0006\u0010m\u001a\u00020\u00042\u0007\u0010¼\u0001\u001a\u00020\bH\u0002J\u001a\u0010½\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0097\u0001\u001a\u00020~H\u0002J\u0012\u0010¾\u0001\u001a\u0002002\u0007\u0010\u0094\u0001\u001a\u00020NH\u0002J\u001c\u0010¿\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u0094\u0001\u001a\u00020N2\u0007\u0010À\u0001\u001a\u00020\u0006H\u0002J\u0012\u0010Á\u0001\u001a\u00020\u00062\u0007\u0010\u0094\u0001\u001a\u00020NH\u0002J\u0011\u0010Â\u0001\u001a\u0002002\u0006\u0010{\u001a\u00020pH\u0002J\u000f\u0010Ã\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001fJ\u0019\u0010Ä\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010]\u001a\u00020^H\u0002J\u0017\u0010Å\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u0004J\"\u0010Æ\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0097\u0001\u001a\u00020~2\u0006\u0010[\u001a\u00020\u0004H\u0002J\u001b\u0010Ç\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020\u0004H\u0002J\u0011\u0010È\u0001\u001a\u00020\u00042\u0006\u0010m\u001a\u00020\u0004H\u0002J\u0017\u0010É\u0001\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010u\u001a\u00020vJ!\u0010Ê\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020~0\u0088\u0001H\u0002J\u0017\u0010Ë\u0001\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010m\u001a\u00020\u0004J\u0018\u0010Ì\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010Í\u0001\u001a\u00020\u001bJ.\u0010Î\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0098\u0001\u001a\u00020\b2\u0014\u0010Ï\u0001\u001a\u000f\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u0002020Ð\u0001J%\u0010Ñ\u0001\u001a\u0002022\u0007\u0010\u0094\u0001\u001a\u00020R2\b\u0010Ò\u0001\u001a\u00030\u0084\u00012\u0007\u0010Ó\u0001\u001a\u000201H\u0002J#\u0010Ô\u0001\u001a\u00020\u00042\u0007\u0010Õ\u0001\u001a\u00020\u001f2\u0007\u0010\u0097\u0001\u001a\u00020~2\u0006\u0010[\u001a\u00020\u0004H\u0002J\u001f\u0010Ö\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u00042\u0006\u0010c\u001a\u00020\u001bJ\u0011\u0010×\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001fH\u0002J\t\u0010Ø\u0001\u001a\u000202H\u0002J\u001b\u0010Ù\u0001\u001a\u00020\u00042\u0007\u0010Õ\u0001\u001a\u00020\u001f2\u0007\u0010\u0097\u0001\u001a\u00020~H\u0002J\u0010\u0010Ú\u0001\u001a\t\u0012\u0004\u0012\u0002010\u0088\u0001H\u0002J\u0012\u0010Û\u0001\u001a\u00030Ü\u00012\u0006\u0010W\u001a\u00020\u001fH\u0002J\u0018\u0010Ý\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010Þ\u0001\u001a\u000200J,\u0010ß\u0001\u001a\u00020~2\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010\u0097\u0001\u001a\u00020~2\u0007\u0010\u0080\u0001\u001a\u0002002\u0007\u0010\u0081\u0001\u001a\u00020\u0004H\u0002J\u0011\u0010à\u0001\u001a\u00020p2\u0006\u0010{\u001a\u00020pH\u0002J!\u0010á\u0001\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010y\u001a\u00020v2\u0006\u0010m\u001a\u00020\u0004H\u0002J\u0017\u0010â\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020\u0004J\u000f\u0010ã\u0001\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001fJ\u001a\u0010ä\u0001\u001a\u0002002\u0006\u0010W\u001a\u00020\u001f2\u0007\u0010å\u0001\u001a\u000200H\u0002J\u001b\u0010æ\u0001\u001a\u0002022\u0007\u0010\u0094\u0001\u001a\u00020N2\u0007\u0010µ\u0001\u001a\u000200H\u0002J\u001a\u0010ç\u0001\u001a\u0002022\u0006\u0010{\u001a\u00020p2\u0007\u0010µ\u0001\u001a\u000200H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R/\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010 \u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R/\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u0011\u001a\u0004\u0018\u00010&8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010-\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00106\u001a\b\u0018\u000107R\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u0011\u001a\u0004\u0018\u0001098F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010\u0019\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R/\u0010@\u001a\u0004\u0018\u00010&2\b\u0010\u0011\u001a\u0004\u0018\u00010&8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010\u0019\u001a\u0004\bA\u0010)\"\u0004\bB\u0010+R\u000e\u0010D\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010E\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010\u0019\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u000e\u0010K\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010S\u001a\n U*\u0004\u0018\u00010T0TX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006î\u0001"}, d2 = {"Lcom/dino/prueba/DinoNet;", "", "()V", "CHANNEL", "", "CHUNK", "", "FILE_MAX", "", "HISTORY_KEEP", "MARK", "NOTE_ACTION", "NOTE_DOING", "NOTE_FILE", "NOTE_PAIR", "TCP_PORT", "UDP_PORT", "<set-?>", "Lcom/dino/prueba/DinoNet$ActionAsk;", "actionAsk", "getActionAsk", "()Lcom/dino/prueba/DinoNet$ActionAsk;", "setActionAsk", "(Lcom/dino/prueba/DinoNet$ActionAsk;)V", "actionAsk$delegate", "Landroidx/compose/runtime/MutableState;", "actionBusy", "", "announcer", "Ljava/lang/Thread;", "app", "Landroid/content/Context;", "doing", "getDoing", "()Ljava/lang/String;", "setDoing", "(Ljava/lang/String;)V", "doing$delegate", "Lcom/dino/prueba/DinoNet$Transfer;", "envio", "getEnvio", "()Lcom/dino/prueba/DinoNet$Transfer;", "setEnvio", "(Lcom/dino/prueba/DinoNet$Transfer;)V", "envio$delegate", "listeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lkotlin/Function2;", "Lorg/json/JSONObject;", "Ljava/net/InetAddress;", "", "lock", "main", "Landroid/os/Handler;", "multicast", "Landroid/net/wifi/WifiManager$MulticastLock;", "Landroid/net/wifi/WifiManager;", "Lcom/dino/prueba/DinoNet$PairAsk;", "pairAsk", "getPairAsk", "()Lcom/dino/prueba/DinoNet$PairAsk;", "setPairAsk", "(Lcom/dino/prueba/DinoNet$PairAsk;)V", "pairAsk$delegate", "recibo", "getRecibo", "setRecibo", "recibo$delegate", "recvBusy", "revision", "getRevision", "()I", "setRevision", "(I)V", "revision$delegate", "scanning", "sendCancel", "sendSocket", "Ljava/net/Socket;", "server", "Ljava/net/ServerSocket;", "udp", "Ljava/net/DatagramSocket;", "workers", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "abrirRecibido", "context", "addHistory", "sentido", "nombre", "pedido", "alreadyLinked", "peer", "Lcom/dino/prueba/DinoNet$Peer;", "announce", "answerAction", "accept", "answerPair", "confirm", "bump", "cancel", "id", "cancelAction", "cancelarEnvio", "cerrarEnvio", "cerrarRecibo", "clearInbox", "command", "name", "commandId", "defaultInbox", "Ljava/io/File;", "deviceId", "deviceName", "dir", "displayName", "uri", "Landroid/net/Uri;", "docNames", "", "tree", "enviarArchivo", "file", "enviarUri", "findLink", "Lcom/dino/prueba/DinoNet$Link;", "handle", "request", "ip", "heldInbox", "hello", "", "kind", "histFile", "history", "", "Lcom/dino/prueba/DinoNet$HistoryItem;", "inboxCustom", "inboxLabel", "linkFrom", "linkOf", "links", "linksFile", "listed", "all", "listenTcp", "listenUdp", "socket", "locate", "Lkotlin/Pair;", "link", "millis", "mandarArchivo", "ruta", "matchPeer", "found", "me", "meFile", "meInfo", "mimeOf", "myId", "myName", "newKey", "notify", "title", "body", "actions", "onAction", "onFile", "onNotice", "what", "code", "onPair", "onSync", "open", "port", "timeout", "osName", "pair", "peerOf", "data", "address", "promptLine", "pullFile", "output", "Ljava/io/OutputStream;", "who", "total", "putLink", "read", "readExact", "size", "readInt", "readJson", "refresh", "rememberAddress", "remove", "runRemote", "rutaDePedido", "safeName", "saveInbox", "saveLinks", "saveName", "saveVisible", "on", "scan", "onFound", "Lkotlin/Function1;", "send", "bytes", "to", "sendCommand", "ctx", "setConfirm", "start", "stop", "syncLink", "targets", "texts", "Lcom/dino/prueba/DinoNetTexts;", "tool", "args", "touchLink", "unique", "uniqueDoc", "unpair", "visible", "withMe", "reply", "write", "writeJson", "ActionAsk", "HistoryItem", "Link", "PairAsk", "Peer", "Transfer", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DinoNet {
    private static final String CHANNEL = "dino-otros";
    private static final int CHUNK = 65536;
    private static final long FILE_MAX = 419430400;
    private static final int HISTORY_KEEP = 20;
    private static final String MARK = "DINO1";
    private static final int NOTE_ACTION = 4781;
    private static final int NOTE_DOING = 4782;
    private static final int NOTE_FILE = 4783;
    private static final int NOTE_PAIR = 4780;
    private static final int TCP_PORT = 47801;
    private static final int UDP_PORT = 47800;
    private static volatile boolean actionBusy;
    private static Thread announcer;
    private static Context app;
    private static WifiManager.MulticastLock multicast;
    private static volatile boolean recvBusy;
    private static volatile boolean scanning;
    private static volatile boolean sendCancel;
    private static volatile Socket sendSocket;
    private static ServerSocket server;
    private static DatagramSocket udp;
    public static final DinoNet INSTANCE = new DinoNet();
    private static final Handler main = new Handler(Looper.getMainLooper());
    private static final ExecutorService workers = Executors.newCachedThreadPool(new ThreadFactory() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda6
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return DinoNet.workers$lambda$1(runnable);
        }
    });
    private static final Object lock = new Object();

    /* JADX INFO: renamed from: pairAsk$delegate, reason: from kotlin metadata */
    private static final MutableState pairAsk = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);

    /* JADX INFO: renamed from: actionAsk$delegate, reason: from kotlin metadata */
    private static final MutableState actionAsk = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);

    /* JADX INFO: renamed from: doing$delegate, reason: from kotlin metadata */
    private static final MutableState doing = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);

    /* JADX INFO: renamed from: envio$delegate, reason: from kotlin metadata */
    private static final MutableState envio = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);

    /* JADX INFO: renamed from: recibo$delegate, reason: from kotlin metadata */
    private static final MutableState recibo = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);

    /* JADX INFO: renamed from: revision$delegate, reason: from kotlin metadata */
    private static final MutableState revision = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
    private static final CopyOnWriteArrayList<Function2<JSONObject, InetAddress, Unit>> listeners = new CopyOnWriteArrayList<>();
    public static final int $stable = 8;

    private DinoNet() {
    }

    /* JADX INFO: compiled from: DinoNet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lcom/dino/prueba/DinoNet$Peer;", "", "id", "", "nombre", "equipo", "so", "ip", "puerto", "", "equipoId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getEquipo", "()Ljava/lang/String;", "getEquipoId", "getId", "getIp", "getNombre", "getPuerto", "()I", "getSo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Peer {
        public static final int $stable = 0;
        private final String equipo;
        private final String equipoId;
        private final String id;
        private final String ip;
        private final String nombre;
        private final int puerto;
        private final String so;

        public static /* synthetic */ Peer copy$default(Peer peer, String str, String str2, String str3, String str4, String str5, int i, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = peer.id;
            }
            if ((i2 & 2) != 0) {
                str2 = peer.nombre;
            }
            String str7 = str2;
            if ((i2 & 4) != 0) {
                str3 = peer.equipo;
            }
            String str8 = str3;
            if ((i2 & 8) != 0) {
                str4 = peer.so;
            }
            String str9 = str4;
            if ((i2 & 16) != 0) {
                str5 = peer.ip;
            }
            String str10 = str5;
            if ((i2 & 32) != 0) {
                i = peer.puerto;
            }
            int i3 = i;
            if ((i2 & 64) != 0) {
                str6 = peer.equipoId;
            }
            return peer.copy(str, str7, str8, str9, str10, i3, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNombre() {
            return this.nombre;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEquipo() {
            return this.equipo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSo() {
            return this.so;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getIp() {
            return this.ip;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getPuerto() {
            return this.puerto;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getEquipoId() {
            return this.equipoId;
        }

        public final Peer copy(String id, String nombre, String equipo, String so, String ip, int puerto, String equipoId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(equipo, "equipo");
            Intrinsics.checkNotNullParameter(so, "so");
            Intrinsics.checkNotNullParameter(ip, "ip");
            Intrinsics.checkNotNullParameter(equipoId, "equipoId");
            return new Peer(id, nombre, equipo, so, ip, puerto, equipoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Peer)) {
                return false;
            }
            Peer peer = (Peer) other;
            return Intrinsics.areEqual(this.id, peer.id) && Intrinsics.areEqual(this.nombre, peer.nombre) && Intrinsics.areEqual(this.equipo, peer.equipo) && Intrinsics.areEqual(this.so, peer.so) && Intrinsics.areEqual(this.ip, peer.ip) && this.puerto == peer.puerto && Intrinsics.areEqual(this.equipoId, peer.equipoId);
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.nombre.hashCode()) * 31) + this.equipo.hashCode()) * 31) + this.so.hashCode()) * 31) + this.ip.hashCode()) * 31) + Integer.hashCode(this.puerto)) * 31) + this.equipoId.hashCode();
        }

        public String toString() {
            return "Peer(id=" + this.id + ", nombre=" + this.nombre + ", equipo=" + this.equipo + ", so=" + this.so + ", ip=" + this.ip + ", puerto=" + this.puerto + ", equipoId=" + this.equipoId + ")";
        }

        public Peer(String id, String nombre, String equipo, String so, String ip, int puerto, String equipoId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(equipo, "equipo");
            Intrinsics.checkNotNullParameter(so, "so");
            Intrinsics.checkNotNullParameter(ip, "ip");
            Intrinsics.checkNotNullParameter(equipoId, "equipoId");
            this.id = id;
            this.nombre = nombre;
            this.equipo = equipo;
            this.so = so;
            this.ip = ip;
            this.puerto = puerto;
            this.equipoId = equipoId;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Peer(String str, String str2, String str3, String str4, String str5, int i, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            String str7;
            if ((i2 & 64) == 0) {
                str7 = str6;
            } else {
                str7 = "";
            }
            this(str, str2, str3, str4, str5, i, str7);
        }

        public final String getId() {
            return this.id;
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getEquipo() {
            return this.equipo;
        }

        public final String getSo() {
            return this.so;
        }

        public final String getIp() {
            return this.ip;
        }

        public final int getPuerto() {
            return this.puerto;
        }

        public final String getEquipoId() {
            return this.equipoId;
        }
    }

    /* JADX INFO: compiled from: DinoNet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\fHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006)"}, d2 = {"Lcom/dino/prueba/DinoNet$Link;", "", "id", "", "nombre", "equipo", "so", "clave", "confirmar", "", "ip", "puerto", "", "equipoId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;)V", "getClave", "()Ljava/lang/String;", "getConfirmar", "()Z", "getEquipo", "getEquipoId", "getId", "getIp", "getNombre", "getPuerto", "()I", "getSo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Link {
        public static final int $stable = 0;
        private final String clave;
        private final boolean confirmar;
        private final String equipo;
        private final String equipoId;
        private final String id;
        private final String ip;
        private final String nombre;
        private final int puerto;
        private final String so;

        public static /* synthetic */ Link copy$default(Link link, String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i, String str7, int i2, Object obj) {
            return link.copy((i2 & 1) != 0 ? link.id : str, (i2 & 2) != 0 ? link.nombre : str2, (i2 & 4) != 0 ? link.equipo : str3, (i2 & 8) != 0 ? link.so : str4, (i2 & 16) != 0 ? link.clave : str5, (i2 & 32) != 0 ? link.confirmar : z, (i2 & 64) != 0 ? link.ip : str6, (i2 & 128) != 0 ? link.puerto : i, (i2 & 256) != 0 ? link.equipoId : str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNombre() {
            return this.nombre;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getEquipo() {
            return this.equipo;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSo() {
            return this.so;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getClave() {
            return this.clave;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getConfirmar() {
            return this.confirmar;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getIp() {
            return this.ip;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getPuerto() {
            return this.puerto;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getEquipoId() {
            return this.equipoId;
        }

        public final Link copy(String id, String nombre, String equipo, String so, String clave, boolean confirmar, String ip, int puerto, String equipoId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(equipo, "equipo");
            Intrinsics.checkNotNullParameter(so, "so");
            Intrinsics.checkNotNullParameter(clave, "clave");
            Intrinsics.checkNotNullParameter(ip, "ip");
            Intrinsics.checkNotNullParameter(equipoId, "equipoId");
            return new Link(id, nombre, equipo, so, clave, confirmar, ip, puerto, equipoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Link)) {
                return false;
            }
            Link link = (Link) other;
            return Intrinsics.areEqual(this.id, link.id) && Intrinsics.areEqual(this.nombre, link.nombre) && Intrinsics.areEqual(this.equipo, link.equipo) && Intrinsics.areEqual(this.so, link.so) && Intrinsics.areEqual(this.clave, link.clave) && this.confirmar == link.confirmar && Intrinsics.areEqual(this.ip, link.ip) && this.puerto == link.puerto && Intrinsics.areEqual(this.equipoId, link.equipoId);
        }

        public int hashCode() {
            return (((((((((((((((this.id.hashCode() * 31) + this.nombre.hashCode()) * 31) + this.equipo.hashCode()) * 31) + this.so.hashCode()) * 31) + this.clave.hashCode()) * 31) + Boolean.hashCode(this.confirmar)) * 31) + this.ip.hashCode()) * 31) + Integer.hashCode(this.puerto)) * 31) + this.equipoId.hashCode();
        }

        public String toString() {
            return "Link(id=" + this.id + ", nombre=" + this.nombre + ", equipo=" + this.equipo + ", so=" + this.so + ", clave=" + this.clave + ", confirmar=" + this.confirmar + ", ip=" + this.ip + ", puerto=" + this.puerto + ", equipoId=" + this.equipoId + ")";
        }

        public Link(String id, String nombre, String equipo, String so, String clave, boolean confirmar, String ip, int puerto, String equipoId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(equipo, "equipo");
            Intrinsics.checkNotNullParameter(so, "so");
            Intrinsics.checkNotNullParameter(clave, "clave");
            Intrinsics.checkNotNullParameter(ip, "ip");
            Intrinsics.checkNotNullParameter(equipoId, "equipoId");
            this.id = id;
            this.nombre = nombre;
            this.equipo = equipo;
            this.so = so;
            this.clave = clave;
            this.confirmar = confirmar;
            this.ip = ip;
            this.puerto = puerto;
            this.equipoId = equipoId;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Link(String str, String str2, String str3, String str4, String str5, boolean z, String str6, int i, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            String str8;
            if ((i2 & 256) == 0) {
                str8 = str7;
            } else {
                str8 = "";
            }
            this(str, str2, str3, str4, str5, z, str6, i, str8);
        }

        public final String getId() {
            return this.id;
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getEquipo() {
            return this.equipo;
        }

        public final String getSo() {
            return this.so;
        }

        public final String getClave() {
            return this.clave;
        }

        public final boolean getConfirmar() {
            return this.confirmar;
        }

        public final String getIp() {
            return this.ip;
        }

        public final int getPuerto() {
            return this.puerto;
        }

        public final String getEquipoId() {
            return this.equipoId;
        }
    }

    /* JADX INFO: compiled from: DinoNet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/dino/prueba/DinoNet$PairAsk;", "", "id", "", "nombre", "equipo", "so", "equipoId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "answer", "", "getAnswer", "()Ljava/lang/Boolean;", "setAnswer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "confirmar", "getConfirmar", "()Z", "setConfirmar", "(Z)V", "getEquipo", "()Ljava/lang/String;", "getEquipoId", "getId", "latch", "Ljava/util/concurrent/CountDownLatch;", "getLatch", "()Ljava/util/concurrent/CountDownLatch;", "getNombre", "getSo", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PairAsk {
        public static final int $stable = 8;
        private volatile Boolean answer;
        private volatile boolean confirmar;
        private final String equipo;
        private final String equipoId;
        private final String id;
        private final CountDownLatch latch;
        private final String nombre;
        private final String so;

        public PairAsk(String id, String nombre, String equipo, String so, String equipoId) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(equipo, "equipo");
            Intrinsics.checkNotNullParameter(so, "so");
            Intrinsics.checkNotNullParameter(equipoId, "equipoId");
            this.id = id;
            this.nombre = nombre;
            this.equipo = equipo;
            this.so = so;
            this.equipoId = equipoId;
            this.confirmar = true;
            this.latch = new CountDownLatch(1);
        }

        public /* synthetic */ PairAsk(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i & 16) != 0 ? "" : str5);
        }

        public final String getEquipo() {
            return this.equipo;
        }

        public final String getEquipoId() {
            return this.equipoId;
        }

        public final String getId() {
            return this.id;
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getSo() {
            return this.so;
        }

        public final Boolean getAnswer() {
            return this.answer;
        }

        public final void setAnswer(Boolean bool) {
            this.answer = bool;
        }

        public final boolean getConfirmar() {
            return this.confirmar;
        }

        public final void setConfirmar(boolean z) {
            this.confirmar = z;
        }

        public final CountDownLatch getLatch() {
            return this.latch;
        }
    }

    /* JADX INFO: compiled from: DinoNet.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00068F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, d2 = {"Lcom/dino/prueba/DinoNet$ActionAsk;", "", "nombre", "", "pedido", "pide", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "answer", "getAnswer", "()Ljava/lang/Boolean;", "setAnswer", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "cancelled", "getCancelled", "()Z", "setCancelled", "(Z)V", "<set-?>", "ejecutando", "getEjecutando", "setEjecutando", "ejecutando$delegate", "Landroidx/compose/runtime/MutableState;", "execLatch", "Ljava/util/concurrent/CountDownLatch;", "getExecLatch", "()Ljava/util/concurrent/CountDownLatch;", "latch", "getLatch", "getNombre", "()Ljava/lang/String;", "getPedido", "getPide", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ActionAsk {
        public static final int $stable = 8;
        private volatile Boolean answer;
        private volatile boolean cancelled;

        /* JADX INFO: renamed from: ejecutando$delegate, reason: from kotlin metadata */
        private final MutableState ejecutando;
        private final CountDownLatch execLatch;
        private final CountDownLatch latch;
        private final String nombre;
        private final String pedido;
        private final boolean pide;

        public ActionAsk(String nombre, String pedido, boolean pide) {
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(pedido, "pedido");
            this.nombre = nombre;
            this.pedido = pedido;
            this.pide = pide;
            this.ejecutando = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(!this.pide), (SnapshotMutationPolicy) null, 2, (Object) null);
            this.latch = new CountDownLatch(1);
            this.execLatch = new CountDownLatch(1);
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getPedido() {
            return this.pedido;
        }

        public final boolean getPide() {
            return this.pide;
        }

        public final Boolean getAnswer() {
            return this.answer;
        }

        public final void setAnswer(Boolean bool) {
            this.answer = bool;
        }

        public final boolean getCancelled() {
            return this.cancelled;
        }

        public final void setCancelled(boolean z) {
            this.cancelled = z;
        }

        public final boolean getEjecutando() {
            State $this$getValue$iv = this.ejecutando;
            return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
        }

        public final void setEjecutando(boolean z) {
            MutableState $this$setValue$iv = this.ejecutando;
            Object value$iv = Boolean.valueOf(z);
            $this$setValue$iv.setValue(value$iv);
        }

        public final CountDownLatch getLatch() {
            return this.latch;
        }

        public final CountDownLatch getExecLatch() {
            return this.execLatch;
        }
    }

    /* JADX INFO: compiled from: DinoNet.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/dino/prueba/DinoNet$HistoryItem;", "", "cuando", "", "fecha", "", "sentido", "nombre", "pedido", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCuando", "()J", "getFecha", "()Ljava/lang/String;", "getNombre", "getPedido", "getSentido", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class HistoryItem {
        public static final int $stable = 0;
        private final long cuando;
        private final String fecha;
        private final String nombre;
        private final String pedido;
        private final String sentido;

        public static /* synthetic */ HistoryItem copy$default(HistoryItem historyItem, long j, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                j = historyItem.cuando;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = historyItem.fecha;
            }
            String str5 = str;
            if ((i & 4) != 0) {
                str2 = historyItem.sentido;
            }
            String str6 = str2;
            if ((i & 8) != 0) {
                str3 = historyItem.nombre;
            }
            String str7 = str3;
            if ((i & 16) != 0) {
                str4 = historyItem.pedido;
            }
            return historyItem.copy(j2, str5, str6, str7, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getCuando() {
            return this.cuando;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFecha() {
            return this.fecha;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSentido() {
            return this.sentido;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNombre() {
            return this.nombre;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPedido() {
            return this.pedido;
        }

        public final HistoryItem copy(long cuando, String fecha, String sentido, String nombre, String pedido) {
            Intrinsics.checkNotNullParameter(fecha, "fecha");
            Intrinsics.checkNotNullParameter(sentido, "sentido");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(pedido, "pedido");
            return new HistoryItem(cuando, fecha, sentido, nombre, pedido);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HistoryItem)) {
                return false;
            }
            HistoryItem historyItem = (HistoryItem) other;
            return this.cuando == historyItem.cuando && Intrinsics.areEqual(this.fecha, historyItem.fecha) && Intrinsics.areEqual(this.sentido, historyItem.sentido) && Intrinsics.areEqual(this.nombre, historyItem.nombre) && Intrinsics.areEqual(this.pedido, historyItem.pedido);
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.cuando) * 31) + this.fecha.hashCode()) * 31) + this.sentido.hashCode()) * 31) + this.nombre.hashCode()) * 31) + this.pedido.hashCode();
        }

        public String toString() {
            return "HistoryItem(cuando=" + this.cuando + ", fecha=" + this.fecha + ", sentido=" + this.sentido + ", nombre=" + this.nombre + ", pedido=" + this.pedido + ")";
        }

        public HistoryItem(long cuando, String fecha, String sentido, String nombre, String pedido) {
            Intrinsics.checkNotNullParameter(fecha, "fecha");
            Intrinsics.checkNotNullParameter(sentido, "sentido");
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(pedido, "pedido");
            this.cuando = cuando;
            this.fecha = fecha;
            this.sentido = sentido;
            this.nombre = nombre;
            this.pedido = pedido;
        }

        public final long getCuando() {
            return this.cuando;
        }

        public final String getFecha() {
            return this.fecha;
        }

        public final String getSentido() {
            return this.sentido;
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getPedido() {
            return this.pedido;
        }
    }

    /* JADX INFO: compiled from: DinoNet.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006 "}, d2 = {"Lcom/dino/prueba/DinoNet$Transfer;", "", "nombre", "", "archivo", "hecho", "", "total", "estado", "ruta", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V", "getArchivo", "()Ljava/lang/String;", "getEstado", "getHecho", "()J", "getNombre", "getRuta", "getTotal", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Transfer {
        public static final int $stable = 0;
        private final String archivo;
        private final String estado;
        private final long hecho;
        private final String nombre;
        private final String ruta;
        private final long total;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNombre() {
            return this.nombre;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getArchivo() {
            return this.archivo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getHecho() {
            return this.hecho;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTotal() {
            return this.total;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getEstado() {
            return this.estado;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getRuta() {
            return this.ruta;
        }

        public final Transfer copy(String nombre, String archivo, long hecho, long total, String estado, String ruta) {
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(archivo, "archivo");
            Intrinsics.checkNotNullParameter(estado, "estado");
            Intrinsics.checkNotNullParameter(ruta, "ruta");
            return new Transfer(nombre, archivo, hecho, total, estado, ruta);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Transfer)) {
                return false;
            }
            Transfer transfer = (Transfer) other;
            return Intrinsics.areEqual(this.nombre, transfer.nombre) && Intrinsics.areEqual(this.archivo, transfer.archivo) && this.hecho == transfer.hecho && this.total == transfer.total && Intrinsics.areEqual(this.estado, transfer.estado) && Intrinsics.areEqual(this.ruta, transfer.ruta);
        }

        public int hashCode() {
            return (((((((((this.nombre.hashCode() * 31) + this.archivo.hashCode()) * 31) + Long.hashCode(this.hecho)) * 31) + Long.hashCode(this.total)) * 31) + this.estado.hashCode()) * 31) + this.ruta.hashCode();
        }

        public String toString() {
            return "Transfer(nombre=" + this.nombre + ", archivo=" + this.archivo + ", hecho=" + this.hecho + ", total=" + this.total + ", estado=" + this.estado + ", ruta=" + this.ruta + ")";
        }

        public Transfer(String nombre, String archivo, long hecho, long total, String estado, String ruta) {
            Intrinsics.checkNotNullParameter(nombre, "nombre");
            Intrinsics.checkNotNullParameter(archivo, "archivo");
            Intrinsics.checkNotNullParameter(estado, "estado");
            Intrinsics.checkNotNullParameter(ruta, "ruta");
            this.nombre = nombre;
            this.archivo = archivo;
            this.hecho = hecho;
            this.total = total;
            this.estado = estado;
            this.ruta = ruta;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Transfer(String str, String str2, long j, long j2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str5;
            if ((i & 32) == 0) {
                str5 = str4;
            } else {
                str5 = "";
            }
            this(str, str2, j, j2, str3, str5);
        }

        public final String getNombre() {
            return this.nombre;
        }

        public final String getArchivo() {
            return this.archivo;
        }

        public final long getHecho() {
            return this.hecho;
        }

        public final long getTotal() {
            return this.total;
        }

        public final String getEstado() {
            return this.estado;
        }

        public final String getRuta() {
            return this.ruta;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread workers$lambda$1(Runnable job) {
        Thread $this$workers_u24lambda_u241_u24lambda_u240 = new Thread(job, "dino-red");
        $this$workers_u24lambda_u241_u24lambda_u240.setDaemon(true);
        return $this$workers_u24lambda_u241_u24lambda_u240;
    }

    private final void setPairAsk(PairAsk pairAsk2) {
        MutableState $this$setValue$iv = pairAsk;
        $this$setValue$iv.setValue(pairAsk2);
    }

    public final PairAsk getPairAsk() {
        State $this$getValue$iv = pairAsk;
        return (PairAsk) $this$getValue$iv.getValue();
    }

    private final void setActionAsk(ActionAsk actionAsk2) {
        MutableState $this$setValue$iv = actionAsk;
        $this$setValue$iv.setValue(actionAsk2);
    }

    public final ActionAsk getActionAsk() {
        State $this$getValue$iv = actionAsk;
        return (ActionAsk) $this$getValue$iv.getValue();
    }

    private final void setDoing(String str) {
        MutableState $this$setValue$iv = doing;
        $this$setValue$iv.setValue(str);
    }

    public final String getDoing() {
        State $this$getValue$iv = doing;
        return (String) $this$getValue$iv.getValue();
    }

    private final void setEnvio(Transfer transfer) {
        MutableState $this$setValue$iv = envio;
        $this$setValue$iv.setValue(transfer);
    }

    public final Transfer getEnvio() {
        State $this$getValue$iv = envio;
        return (Transfer) $this$getValue$iv.getValue();
    }

    private final void setRecibo(Transfer transfer) {
        MutableState $this$setValue$iv = recibo;
        $this$setValue$iv.setValue(transfer);
    }

    public final Transfer getRecibo() {
        State $this$getValue$iv = recibo;
        return (Transfer) $this$getValue$iv.getValue();
    }

    private final void setRevision(int i) {
        MutableState $this$setValue$iv = revision;
        Object value$iv = Integer.valueOf(i);
        $this$setValue$iv.setValue(value$iv);
    }

    public final int getRevision() {
        State $this$getValue$iv = revision;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    private final File dir(Context context) {
        File $this$dir_u24lambda_u242 = new File(new File(context.getFilesDir(), "user"), "dinos");
        $this$dir_u24lambda_u242.mkdirs();
        return $this$dir_u24lambda_u242;
    }

    private final File meFile(Context context) {
        return new File(dir(context), "yo.json");
    }

    private final File linksFile(Context context) {
        return new File(dir(context), "vinculados.json");
    }

    private final File histFile(Context context) {
        return new File(dir(context), "historial.json");
    }

    private final JSONObject readJson(File file) {
        try {
            return file.exists() ? new JSONObject(FilesKt.readText(file, Charsets.UTF_8)) : new JSONObject();
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private final void writeJson(File file, JSONObject data) throws JSONException {
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        File tmp = new File(file.getParentFile(), file.getName() + ".tmp");
        FilesKt.writeText(tmp, data.toString(2) + "\n", Charsets.UTF_8);
        if (!tmp.renameTo(file)) {
            FilesKt.writeText(file, data.toString(2) + "\n", Charsets.UTF_8);
            tmp.delete();
        }
    }

    private final JSONObject me(Context context) {
        JSONObject data;
        synchronized (lock) {
            data = INSTANCE.readJson(INSTANCE.meFile(context));
            String strOptString = data.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                data.put("id", UUID.randomUUID().toString());
                INSTANCE.writeJson(INSTANCE.meFile(context), data);
            }
        }
        return data;
    }

    public final String myId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = me(context).optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public final String myName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = me(context).optString("nombre");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return kotlin.text.StringsKt.trim(strOptString).toString();
    }

    public final boolean visible(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return me(context).optBoolean("visible", false);
    }

    public final String deviceName(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            obj = Result.constructor-impl(Settings.Global.getString(context.getContentResolver(), "device_name"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        String named = kotlin.text.StringsKt.trim(str).toString();
        if (!kotlin.text.StringsKt.isBlank(named)) {
            return named;
        }
        String maker = Build.MANUFACTURER;
        if (maker == null) {
            maker = "";
        }
        if (maker.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char it = maker.charAt(0);
            String strValueOf = String.valueOf(it);
            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            StringBuilder sbAppend = sb.append((Object) upperCase);
            String strSubstring = maker.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            maker = sbAppend.append(strSubstring).toString();
        }
        String str2 = Build.MODEL;
        String model = str2 != null ? str2 : "";
        return kotlin.text.StringsKt.startsWith(model, maker, true) ? model : kotlin.text.StringsKt.trim(maker + " " + model).toString();
    }

    public final String osName() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public final String deviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PhoneId.INSTANCE.id(context);
    }

    public final boolean saveName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        String clean = kotlin.text.StringsKt.take(new Regex("\\s+").replace(kotlin.text.StringsKt.trim(name).toString(), " "), 40);
        if (clean.length() < 2) {
            return false;
        }
        synchronized (lock) {
            JSONObject data = INSTANCE.me(context);
            data.put("nombre", clean);
            INSTANCE.writeJson(INSTANCE.meFile(context), data);
            Unit unit = Unit.INSTANCE;
        }
        bump();
        refresh(context);
        return true;
    }

    private final File defaultInbox(Context context) {
        File $this$defaultInbox_u24lambda_u247 = new File(dir(context), "recibidos");
        $this$defaultInbox_u24lambda_u247.mkdirs();
        return $this$defaultInbox_u24lambda_u247;
    }

    private final Uri heldInbox(Context context) {
        Object obj;
        String strOptString = me(context).optString("reciboUri");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String raw = kotlin.text.StringsKt.trim(strOptString).toString();
        if (kotlin.text.StringsKt.isBlank(raw)) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            obj = Result.constructor-impl(Uri.parse(raw));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        Uri uri = (Uri) obj;
        if (uri == null) {
            return null;
        }
        Iterable persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
        Intrinsics.checkNotNullExpressionValue(persistedUriPermissions, "getPersistedUriPermissions(...)");
        Iterable $this$any$iv = persistedUriPermissions;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                UriPermission it = (UriPermission) element$iv;
                if (Intrinsics.areEqual(it.getUri(), uri) && it.isWritePermission()) {
                    z = true;
                    break;
                }
            }
        }
        boolean held = z;
        if (held) {
            return uri;
        }
        return null;
    }

    public final boolean inboxCustom(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return heldInbox(context) != null;
    }

    public final String inboxLabel(Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = heldInbox(context);
        if (uri == null) {
            String absolutePath = defaultInbox(context).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            obj = Result.constructor-impl(DocumentsContract.getTreeDocumentId(uri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String id = (String) obj;
        if (id == null) {
            id = "";
        }
        String pretty = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.substringAfter(id, ':', id), new char[]{'/'});
        String str = pretty;
        if (kotlin.text.StringsKt.isBlank(str)) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = string;
        }
        return str;
    }

    public final boolean saveInbox(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            context.getContentResolver().takePersistableUriPermission(uri, 3);
            String strOptString = me(context).optString("reciboUri");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String old = kotlin.text.StringsKt.trim(strOptString).toString();
            if ((!kotlin.text.StringsKt.isBlank(old)) && !Intrinsics.areEqual(old, uri.toString())) {
                try {
                    Result.Companion companion = Result.Companion;
                    DinoNet dinoNet = this;
                    context.getContentResolver().releasePersistableUriPermission(Uri.parse(old), 3);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            synchronized (lock) {
                JSONObject data = INSTANCE.me(context);
                data.put("reciboUri", uri.toString());
                INSTANCE.writeJson(INSTANCE.meFile(context), data);
                Unit unit = Unit.INSTANCE;
            }
            bump();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public final void clearInbox(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strOptString = me(context).optString("reciboUri");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String old = kotlin.text.StringsKt.trim(strOptString).toString();
        if (!kotlin.text.StringsKt.isBlank(old)) {
            try {
                Result.Companion companion = Result.Companion;
                DinoNet dinoNet = this;
                context.getContentResolver().releasePersistableUriPermission(Uri.parse(old), 3);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        synchronized (lock) {
            JSONObject data = INSTANCE.me(context);
            data.remove("reciboUri");
            INSTANCE.writeJson(INSTANCE.meFile(context), data);
            Unit unit = Unit.INSTANCE;
        }
        bump();
    }

    public final void saveVisible(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (lock) {
            JSONObject data = INSTANCE.me(context);
            data.put("visible", on);
            INSTANCE.writeJson(INSTANCE.meFile(context), data);
            Unit unit = Unit.INSTANCE;
        }
        bump();
        refresh(context);
    }

    public final List<HistoryItem> history(Context context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject data = readJson(histFile(context));
        JSONArray list = data.optJSONArray("lista");
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList out = new ArrayList();
        JSONArray kept = new JSONArray();
        int index = 0;
        for (int length = list.length(); index < length && out.size() < HISTORY_KEEP; length = length) {
            JSONObject item = list.optJSONObject(index);
            if (item != null) {
                String strOptString = item.optString("pedido");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String pedido = kotlin.text.StringsKt.trim(strOptString).toString();
                if (!kotlin.text.StringsKt.isBlank(pedido)) {
                    kept.put(item);
                    long jOptLong = item.optLong("cuando");
                    String strOptString2 = item.optString("fecha");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = item.optString("sentido");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = item.optString("nombre");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    out.add(new HistoryItem(jOptLong, strOptString2, strOptString3, strOptString4, pedido));
                }
            }
            index++;
        }
        if (list.length() != kept.length()) {
            data.put("lista", kept);
            writeJson(histFile(context), data);
        }
        return out;
    }

    private final void addHistory(Context context, String sentido, String nombre, String pedido) throws Throwable {
        String text = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(pedido).toString(), 4000);
        if (kotlin.text.StringsKt.isBlank(text)) {
            return;
        }
        synchronized (lock) {
            try {
                JSONObject data = INSTANCE.readJson(INSTANCE.histFile(context));
                JSONArray old = data.optJSONArray("lista");
                if (old == null) {
                    old = new JSONArray();
                } else {
                    Intrinsics.checkNotNull(old);
                }
                long now = System.currentTimeMillis();
                String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date(now));
                JSONArray next = new JSONArray();
                try {
                    try {
                        next.put(new JSONObject().put("cuando", now).put("fecha", fecha).put("sentido", sentido).put("nombre", nombre).put("pedido", text));
                        int keep = Math.min(old.length(), 19);
                        for (int index = 0; index < keep; index++) {
                            next.put(old.opt(index));
                        }
                        data.put("lista", next);
                        INSTANCE.writeJson(INSTANCE.histFile(context), data);
                        Unit unit = Unit.INSTANCE;
                        bump();
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final List<Link> links(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONArray list = readJson(linksFile(context)).optJSONArray("lista");
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList out = new ArrayList();
        int index = 0;
        for (int length = list.length(); index < length; length = length) {
            JSONObject item = list.optJSONObject(index);
            if (item != null) {
                String id = item.optString("id");
                Intrinsics.checkNotNull(id);
                if (!kotlin.text.StringsKt.isBlank(id)) {
                    String strOptString = item.optString("nombre");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String strOptString2 = item.optString("equipo");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strOptString3 = item.optString("so");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    String strOptString4 = item.optString("clave");
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                    boolean zOptBoolean = item.optBoolean("confirmar", true);
                    String strOptString5 = item.optString("ip");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    int iOptInt = item.optInt("puerto", TCP_PORT);
                    String strOptString6 = item.optString("equipoId");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    out.add(new Link(id, strOptString, strOptString2, strOptString3, strOptString4, zOptBoolean, strOptString5, iOptInt, strOptString6));
                }
            }
            index++;
            list = list;
        }
        return out;
    }

    private final void saveLinks(Context context, List<Link> links) {
        synchronized (lock) {
            JSONArray list = new JSONArray();
            List<Link> $this$forEach$iv = links;
            for (Object element$iv : $this$forEach$iv) {
                Link link = (Link) element$iv;
                list.put(new JSONObject().put("id", link.getId()).put("nombre", link.getNombre()).put("equipo", link.getEquipo()).put("so", link.getSo()).put("clave", link.getClave()).put("confirmar", link.getConfirmar()).put("ip", link.getIp()).put("puerto", link.getPuerto()).put("equipoId", link.getEquipoId()));
            }
            DinoNet dinoNet = INSTANCE;
            File fileLinksFile = INSTANCE.linksFile(context);
            JSONObject jSONObjectPut = new JSONObject().put("lista", list);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            dinoNet.writeJson(fileLinksFile, jSONObjectPut);
            INSTANCE.bump();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void putLink(Context context, Link link) {
        Iterable $this$filterNot$iv = links(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Link it = (Link) element$iv$iv;
            boolean z = true;
            if (!Intrinsics.areEqual(it.getId(), link.getId()) && (!(!kotlin.text.StringsKt.isBlank(link.getEquipoId())) || !Intrinsics.areEqual(it.getEquipoId(), link.getEquipoId()))) {
                z = false;
            }
            if (!z) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        saveLinks(context, CollectionsKt.plus((List) destination$iv$iv, link));
    }

    private final Link linkOf(Context context, String id) {
        Object obj = null;
        if (kotlin.text.StringsKt.isBlank(id)) {
            return null;
        }
        Iterable $this$firstOrNull$iv = links(context);
        for (Object element$iv : $this$firstOrNull$iv) {
            Link it = (Link) element$iv;
            boolean z = true;
            if (!Intrinsics.areEqual(it.getId(), id) && (!(!kotlin.text.StringsKt.isBlank(it.getEquipoId())) || !Intrinsics.areEqual(it.getEquipoId(), id))) {
                z = false;
            }
            if (z) {
                obj = element$iv;
                break;
            }
        }
        return (Link) obj;
    }

    private final Link linkFrom(Context context, JSONObject request) {
        String strOptString = request.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Link byId = linkOf(context, strOptString);
        if (byId != null) {
            return byId;
        }
        String equipo = request.optString("equipoId");
        Intrinsics.checkNotNull(equipo);
        Object obj = null;
        if (kotlin.text.StringsKt.isBlank(equipo)) {
            return null;
        }
        Iterable $this$firstOrNull$iv = links(context);
        for (Object element$iv : $this$firstOrNull$iv) {
            Link it = (Link) element$iv;
            if (Intrinsics.areEqual(it.getEquipoId(), equipo)) {
                obj = element$iv;
                break;
            }
        }
        return (Link) obj;
    }

    private final boolean alreadyLinked(Context context, Peer peer) {
        Iterable $this$any$iv = links(context);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            Link it = (Link) element$iv;
            if (Intrinsics.areEqual(it.getId(), peer.getId()) || ((kotlin.text.StringsKt.isBlank(peer.getEquipoId()) ^ true) && Intrinsics.areEqual(it.getEquipoId(), peer.getEquipoId()))) {
                return true;
            }
        }
        return false;
    }

    public final void setConfirm(Context context, String id, boolean confirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$map$iv = links(context);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Link it = (Link) item$iv$iv;
            destination$iv$iv.add(Intrinsics.areEqual(it.getId(), id) ? Link.copy$default(it, null, null, null, null, null, confirm, null, 0, null, 479, null) : it);
        }
        saveLinks(context, (List) destination$iv$iv);
    }

    public final void remove(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$filterNot$iv = links(context);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Link it = (Link) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        saveLinks(context, (List) destination$iv$iv);
    }

    private final void bump() {
        main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                DinoNet.bump$lambda$26();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bump$lambda$26() {
        DinoNet dinoNet = INSTANCE;
        dinoNet.setRevision(dinoNet.getRevision() + 1);
    }

    private final DinoNetTexts texts(Context context) {
        return DinoNetTexts.INSTANCE.of(new UserStore(context).language());
    }

    public final void refresh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context ctx = context.getApplicationContext();
        app = ctx;
        Intrinsics.checkNotNull(ctx);
        boolean wanted = true;
        boolean named = !kotlin.text.StringsKt.isBlank(myName(ctx));
        if (!named || (!visible(ctx) && !(!links(ctx).isEmpty()))) {
            wanted = false;
        }
        if (wanted) {
            start(ctx);
        } else {
            if (!named || scanning) {
                return;
            }
            stop();
        }
    }

    private final synchronized void start(final Context context) {
        Object obj;
        Object obj2;
        WifiManager.MulticastLock $this$start_u24lambda_u2428_u24lambda_u2427;
        if (udp != null) {
            return;
        }
        Object obj3 = null;
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            WifiManager wifi = (WifiManager) context.getSystemService(WifiManager.class);
            if (wifi == null || ($this$start_u24lambda_u2428_u24lambda_u2427 = wifi.createMulticastLock("dino-red")) == null) {
                $this$start_u24lambda_u2428_u24lambda_u2427 = null;
            } else {
                Intrinsics.checkNotNull($this$start_u24lambda_u2428_u24lambda_u2427);
                $this$start_u24lambda_u2428_u24lambda_u2427.setReferenceCounted(false);
                $this$start_u24lambda_u2428_u24lambda_u2427.acquire();
            }
            multicast = $this$start_u24lambda_u2428_u24lambda_u2427;
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            DinoNet dinoNet2 = this;
            DatagramSocket $this$start_u24lambda_u2430_u24lambda_u2429 = new DatagramSocket((SocketAddress) null);
            $this$start_u24lambda_u2430_u24lambda_u2429.setReuseAddress(true);
            $this$start_u24lambda_u2430_u24lambda_u2429.setBroadcast(true);
            $this$start_u24lambda_u2430_u24lambda_u2429.bind(new InetSocketAddress(UDP_PORT));
            obj = Result.constructor-impl($this$start_u24lambda_u2430_u24lambda_u2429);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        final DatagramSocket socket = (DatagramSocket) obj;
        if (socket == null) {
            return;
        }
        udp = socket;
        workers.execute(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DinoNet.start$lambda$31(context, socket);
            }
        });
        try {
            Result.Companion companion5 = Result.Companion;
            DinoNet dinoNet3 = this;
            ServerSocket $this$start_u24lambda_u2433_u24lambda_u2432 = new ServerSocket();
            $this$start_u24lambda_u2433_u24lambda_u2432.setReuseAddress(true);
            $this$start_u24lambda_u2433_u24lambda_u2432.bind(new InetSocketAddress(TCP_PORT));
            obj2 = Result.constructor-impl($this$start_u24lambda_u2433_u24lambda_u2432);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (!Result.isFailure-impl(obj2)) {
            obj3 = obj2;
        }
        final ServerSocket tcp = (ServerSocket) obj3;
        server = tcp;
        if (tcp != null) {
            workers.execute(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet.start$lambda$34(context, tcp);
                }
            });
        }
        Thread $this$start_u24lambda_u2436 = new Thread(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DinoNet.start$lambda$35(socket, context);
            }
        }, "dino-aviso");
        $this$start_u24lambda_u2436.setDaemon(true);
        announcer = $this$start_u24lambda_u2436;
        $this$start_u24lambda_u2436.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$31(Context $context, DatagramSocket $socket) throws JSONException {
        Intrinsics.checkNotNullParameter($context, "$context");
        Intrinsics.checkNotNullParameter($socket, "$socket");
        INSTANCE.listenUdp($context, $socket);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$34(Context $context, ServerSocket $tcp) {
        Intrinsics.checkNotNullParameter($context, "$context");
        INSTANCE.listenTcp($context, $tcp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$35(DatagramSocket $socket, Context $context) throws JSONException {
        Intrinsics.checkNotNullParameter($socket, "$socket");
        Intrinsics.checkNotNullParameter($context, "$context");
        while (udp == $socket) {
            if (INSTANCE.visible($context)) {
                INSTANCE.announce($context);
            }
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    private final synchronized void stop() {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Thread thread = announcer;
        if (thread != null) {
            thread.interrupt();
        }
        announcer = null;
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            DatagramSocket datagramSocket = udp;
            if (datagramSocket != null) {
                datagramSocket.close();
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            Result.constructor-impl(unit3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        udp = null;
        try {
            Result.Companion companion3 = Result.Companion;
            DinoNet dinoNet2 = this;
            ServerSocket serverSocket = server;
            if (serverSocket != null) {
                serverSocket.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        server = null;
        try {
            Result.Companion companion5 = Result.Companion;
            DinoNet dinoNet3 = this;
            WifiManager.MulticastLock multicastLock = multicast;
            if (multicastLock != null) {
                multicastLock.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        multicast = null;
    }

    private final byte[] hello(Context context, String kind) throws JSONException {
        JSONObject data = new JSONObject().put("dino", MARK).put("tipo", kind).put("id", myId(context)).put("nombre", myName(context)).put("equipo", deviceName(context)).put("so", osName()).put("equipoId", deviceId(context)).put("puerto", TCP_PORT);
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    private final List<InetAddress> targets() {
        LinkedHashSet out = new LinkedHashSet();
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            out.add(InetAddress.getByName("255.255.255.255"));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            DinoNet dinoNet2 = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
            Iterator it = CollectionsKt.iterator(networkInterfaces);
            while (it.hasNext()) {
                NetworkInterface net = (NetworkInterface) it.next();
                if (net.isUp() && !net.isLoopback()) {
                    for (InterfaceAddress addr : net.getInterfaceAddresses()) {
                        InetAddress it2 = addr.getBroadcast();
                        if (it2 != null) {
                            Intrinsics.checkNotNull(it2);
                            out.add(it2);
                        }
                    }
                }
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return CollectionsKt.toList(out);
    }

    private final void send(DatagramSocket socket, byte[] bytes, InetAddress to) {
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            socket.send(new DatagramPacket(bytes, bytes.length, to, UDP_PORT));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void announce(Context context) throws JSONException {
        DatagramSocket socket = udp;
        if (socket == null) {
            return;
        }
        byte[] bytes = hello(context, "aqui");
        Iterable $this$forEach$iv = targets();
        for (Object element$iv : $this$forEach$iv) {
            InetAddress it = (InetAddress) element$iv;
            INSTANCE.send(socket, bytes, it);
        }
    }

    private final void listenUdp(Context context, DatagramSocket socket) throws JSONException {
        Object obj;
        byte[] buffer = new byte[2048];
        while (udp == socket) {
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            try {
                socket.receive(packet);
                try {
                    Result.Companion companion = Result.Companion;
                    DinoNet dinoNet = this;
                    byte[] data = packet.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    obj = Result.constructor-impl(new JSONObject(new String(data, 0, packet.getLength(), Charsets.UTF_8)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                JSONObject data2 = (JSONObject) obj;
                if (data2 != null && Intrinsics.areEqual(data2.optString("dino"), MARK) && !Intrinsics.areEqual(data2.optString("id"), myId(context))) {
                    if (Intrinsics.areEqual(data2.optString("tipo"), "busca") && visible(context) && (!kotlin.text.StringsKt.isBlank(myName(context)))) {
                        byte[] bArrHello = hello(context, "aqui");
                        InetAddress address = packet.getAddress();
                        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
                        send(socket, bArrHello, address);
                    }
                    if (Intrinsics.areEqual(data2.optString("tipo"), "aqui")) {
                        InetAddress address2 = packet.getAddress();
                        Intrinsics.checkNotNullExpressionValue(address2, "getAddress(...)");
                        rememberAddress(context, peerOf(data2, address2));
                        Iterable $this$forEach$iv = listeners;
                        for (Object element$iv : $this$forEach$iv) {
                            Function2 it = (Function2) element$iv;
                            DinoNet dinoNet2 = INSTANCE;
                            try {
                                Result.Companion companion3 = Result.Companion;
                                InetAddress address3 = packet.getAddress();
                                Intrinsics.checkNotNullExpressionValue(address3, "getAddress(...)");
                                it.invoke(data2, address3);
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion4 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th2));
                            }
                        }
                    }
                }
            } catch (Exception e) {
                if (udp != socket) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Peer peerOf(JSONObject data, InetAddress address) {
        String strOptString = data.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strOptString2 = data.optString("nombre");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = data.optString("equipo");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = data.optString("so");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String hostAddress = address.getHostAddress();
        if (hostAddress == null) {
            hostAddress = "";
        }
        int iOptInt = data.optInt("puerto", TCP_PORT);
        String strOptString5 = data.optString("equipoId");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        return new Peer(strOptString, strOptString2, strOptString3, strOptString4, hostAddress, iOptInt, strOptString5);
    }

    public final void scan(Context context, long millis, Function1<? super Peer, Unit> onFound) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onFound, "onFound");
        Context ctx = context.getApplicationContext();
        Intrinsics.checkNotNull(ctx);
        if (kotlin.text.StringsKt.isBlank(myName(ctx)) || !visible(ctx)) {
            return;
        }
        scanning = true;
        refresh(ctx);
        DatagramSocket socket = udp;
        if (socket == null) {
            scanning = false;
            return;
        }
        ConcurrentHashMap.KeySetView seen = ConcurrentHashMap.newKeySet();
        Function2 hear = new DinoNet$scan$hear$1(seen, ctx, onFound);
        listeners.add(hear);
        long until = System.currentTimeMillis() + millis;
        byte[] ask = hello(ctx, "busca");
        while (System.currentTimeMillis() < until) {
            try {
                Iterable $this$forEach$iv = targets();
                for (Object element$iv : $this$forEach$iv) {
                    InetAddress it = (InetAddress) element$iv;
                    INSTANCE.send(socket, ask, it);
                }
                try {
                    Thread.sleep(700L);
                } catch (InterruptedException e) {
                }
            } catch (Throwable th) {
                listeners.remove(hear);
                throw th;
            }
        }
        listeners.remove(hear);
        scanning = false;
        refresh(ctx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rememberAddress(Context context, Peer peer) {
        Object element$iv;
        boolean z;
        Link linkLinkOf = linkOf(context, peer.getId());
        if (linkLinkOf == null) {
            Iterable $this$firstOrNull$iv = links(context);
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                Link it2 = (Link) element$iv;
                z = true;
                if (!(!kotlin.text.StringsKt.isBlank(peer.getEquipoId())) || !Intrinsics.areEqual(it2.getEquipoId(), peer.getEquipoId())) {
                    z = false;
                }
            } while (!z);
            linkLinkOf = (Link) element$iv;
            if (linkLinkOf == null) {
                return;
            }
        }
        Link link = linkLinkOf;
        if (Intrinsics.areEqual(link.getId(), peer.getId()) && Intrinsics.areEqual(link.getIp(), peer.getIp()) && link.getPuerto() == peer.getPuerto() && Intrinsics.areEqual(link.getNombre(), peer.getNombre()) && Intrinsics.areEqual(link.getEquipoId(), peer.getEquipoId())) {
            return;
        }
        String id = peer.getId();
        if (kotlin.text.StringsKt.isBlank(id)) {
            id = link.getId();
        }
        String str = id;
        String ip = peer.getIp();
        int puerto = peer.getPuerto();
        String nombre = peer.getNombre();
        if (kotlin.text.StringsKt.isBlank(nombre)) {
            nombre = link.getNombre();
        }
        String str2 = nombre;
        String equipo = peer.getEquipo();
        if (kotlin.text.StringsKt.isBlank(equipo)) {
            equipo = link.getEquipo();
        }
        String str3 = equipo;
        String so = peer.getSo();
        if (kotlin.text.StringsKt.isBlank(so)) {
            so = link.getSo();
        }
        String str4 = so;
        String equipoId = peer.getEquipoId();
        if (kotlin.text.StringsKt.isBlank(equipoId)) {
            equipoId = link.getEquipoId();
        }
        putLink(context, Link.copy$default(link, str, str2, str3, str4, null, false, ip, puerto, equipoId, 48, null));
    }

    private final Pair<String, Integer> locate(final Context context, final Link link, long millis) throws JSONException {
        refresh(context);
        DatagramSocket socket = udp;
        if (socket == null) {
            return null;
        }
        byte[] ask = hello(context, "busca");
        final AtomicReference found = new AtomicReference(null);
        final CountDownLatch latch = new CountDownLatch(1);
        Function2<JSONObject, InetAddress, Unit> function2 = new Function2<JSONObject, InetAddress, Unit>() { // from class: com.dino.prueba.DinoNet$locate$hear$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                invoke((JSONObject) p1, (InetAddress) p2);
                return Unit.INSTANCE;
            }

            public final void invoke(JSONObject data, InetAddress address) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(address, "address");
                boolean sameId = Intrinsics.areEqual(data.optString("id"), link.getId());
                boolean sameDevice = (kotlin.text.StringsKt.isBlank(link.getEquipoId()) ^ true) && Intrinsics.areEqual(data.optString("equipoId"), link.getEquipoId());
                if (sameId || sameDevice) {
                    DinoNet.INSTANCE.rememberAddress(context, DinoNet.INSTANCE.peerOf(data, address));
                    AtomicReference<Pair<String, Integer>> atomicReference = found;
                    String hostAddress = address.getHostAddress();
                    if (hostAddress == null) {
                        hostAddress = "";
                    }
                    atomicReference.set(TuplesKt.to(hostAddress, Integer.valueOf(data.optInt("puerto", 47801))));
                    latch.countDown();
                }
            }
        };
        listeners.add(function2);
        try {
            long until = System.currentTimeMillis() + millis;
            while (System.currentTimeMillis() < until) {
                Iterable $this$forEach$iv = targets();
                for (Object element$iv : $this$forEach$iv) {
                    InetAddress it = (InetAddress) element$iv;
                    INSTANCE.send(socket, ask, it);
                    $this$forEach$iv = $this$forEach$iv;
                }
                if (latch.await(700L, TimeUnit.MILLISECONDS)) {
                    break;
                }
            }
            listeners.remove(function2);
            return (Pair) found.get();
        } catch (Throwable th) {
            listeners.remove(function2);
            throw th;
        }
    }

    private final void write(Socket socket, JSONObject data) throws IOException {
        String string = data.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        DataOutputStream out = new DataOutputStream(socket.getOutputStream());
        out.writeInt(bytes.length);
        out.write(bytes);
        out.flush();
    }

    private final byte[] readExact(Socket socket, int size) throws IOException {
        InputStream input = socket.getInputStream();
        byte[] bytes = new byte[size];
        int got = 0;
        while (got < size) {
            int n = input.read(bytes, got, size - got);
            if (n < 0) {
                throw new IllegalStateException("conexion cerrada");
            }
            got += n;
        }
        return bytes;
    }

    private final int readInt(Socket socket) {
        return ByteBuffer.wrap(readExact(socket, 4)).getInt();
    }

    private final JSONObject read(Socket socket) {
        int size = readInt(socket);
        if (size <= 0 || size > 1000000) {
            throw new IllegalStateException("mensaje raro");
        }
        return new JSONObject(new String(readExact(socket, size), Charsets.UTF_8));
    }

    private final void listenTcp(final Context context, ServerSocket server2) {
        while (server == server2) {
            try {
                final Socket client = server2.accept();
                workers.execute(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda19
                    @Override // java.lang.Runnable
                    public final void run() {
                        DinoNet.listenTcp$lambda$58(client, context);
                    }
                });
            } catch (Exception e) {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listenTcp$lambda$58(Socket $client, Context $context) {
        Intrinsics.checkNotNullParameter($context, "$context");
        Socket socket = $client;
        try {
            Socket socket2 = socket;
            DinoNet $this$listenTcp_u24lambda_u2458_u24lambda_u2457_u24lambda_u2456 = INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                socket2.setSoTimeout(120000);
                Intrinsics.checkNotNull(socket2);
                JSONObject request = $this$listenTcp_u24lambda_u2458_u24lambda_u2457_u24lambda_u2456.read(socket2);
                if (Intrinsics.areEqual(request.optString("dino"), MARK) && Intrinsics.areEqual(request.optString("tipo"), "archivo")) {
                    $this$listenTcp_u24lambda_u2458_u24lambda_u2457_u24lambda_u2456.onFile($context, request, socket2);
                } else {
                    String hostAddress = socket2.getInetAddress().getHostAddress();
                    if (hostAddress == null) {
                        hostAddress = "";
                    }
                    $this$listenTcp_u24lambda_u2458_u24lambda_u2457_u24lambda_u2456.write(socket2, $this$listenTcp_u24lambda_u2458_u24lambda_u2457_u24lambda_u2456.handle($context, request, hostAddress));
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(socket, (Throwable) null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(socket, th2);
                throw th3;
            }
        }
    }

    private final JSONObject meInfo(Context context) {
        return new JSONObject().put("id", myId(context)).put("nombre", myName(context)).put("equipo", deviceName(context)).put("so", osName()).put("equipoId", deviceId(context));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final JSONObject handle(Context context, JSONObject request, String ip) throws JSONException {
        if (!Intrinsics.areEqual(request.optString("dino"), MARK)) {
            JSONObject jSONObjectPut = new JSONObject().put("ok", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        String strOptString = request.optString("tipo");
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -1423457305:
                    if (strOptString.equals("accion")) {
                        return onAction(context, request);
                    }
                    break;
                case -948578624:
                    if (strOptString.equals("quitar")) {
                        Link link = linkFrom(context, request);
                        if (link != null && Intrinsics.areEqual(link.getClave(), request.optString("clave"))) {
                            touchLink(context, link, request, ip);
                            remove(context, link.getId());
                        }
                        JSONObject jSONObjectPut2 = new JSONObject().put("ok", true);
                        Intrinsics.checkNotNull(jSONObjectPut2);
                        return jSONObjectPut2;
                    }
                    break;
                case 3545755:
                    if (strOptString.equals("sync")) {
                        return onSync(context, request, ip);
                    }
                    break;
                case 1436022960:
                    if (strOptString.equals("vincular")) {
                        return onPair(context, request, ip);
                    }
                    break;
            }
        }
        JSONObject jSONObjectPut3 = new JSONObject().put("ok", false);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    private final Link touchLink(Context context, Link link, JSONObject request, String ip) {
        String strOptString = request.optString("nombre");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = request.optString("nombreDino");
        }
        Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
        String nombre = kotlin.text.StringsKt.trim(strOptString).toString();
        String strOptString2 = request.optString("equipo");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String equipo = kotlin.text.StringsKt.trim(strOptString2).toString();
        String strOptString3 = request.optString("so");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String so = kotlin.text.StringsKt.trim(strOptString3).toString();
        String strOptString4 = request.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        String id = kotlin.text.StringsKt.trim(strOptString4).toString();
        String strOptString5 = request.optString("equipoId");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        String equipoId = kotlin.text.StringsKt.trim(strOptString5).toString();
        String id2 = id;
        if (kotlin.text.StringsKt.isBlank(id2)) {
            id2 = link.getId();
        }
        String str = id2;
        String nombre2 = nombre;
        if (kotlin.text.StringsKt.isBlank(nombre2)) {
            nombre2 = link.getNombre();
        }
        String str2 = nombre2;
        String equipo2 = equipo;
        if (kotlin.text.StringsKt.isBlank(equipo2)) {
            equipo2 = link.getEquipo();
        }
        String str3 = equipo2;
        String so2 = so;
        if (kotlin.text.StringsKt.isBlank(so2)) {
            so2 = link.getSo();
        }
        String str4 = so2;
        String equipoId2 = equipoId;
        if (kotlin.text.StringsKt.isBlank(equipoId2)) {
            equipoId2 = link.getEquipoId();
        }
        String str5 = equipoId2;
        String ip2 = ip;
        if (kotlin.text.StringsKt.isBlank(ip2)) {
            ip2 = link.getIp();
        }
        Link next = Link.copy$default(link, str, str2, str3, str4, null, false, ip2, 0, str5, 176, null);
        if (!Intrinsics.areEqual(next, link)) {
            putLink(context, next);
        }
        return next;
    }

    private final JSONObject onSync(Context context, JSONObject request, String ip) throws JSONException {
        Link link = linkFrom(context, request);
        if (link == null || kotlin.text.StringsKt.isBlank(link.getClave()) || !Intrinsics.areEqual(link.getClave(), request.optString("clave"))) {
            JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("motivo", "no_vinculado");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        touchLink(context, link, request, ip);
        JSONObject jSONObjectPut2 = meInfo(context).put("ok", true);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    private final JSONObject withMe(Context context, JSONObject reply) throws JSONException {
        JSONObject me = meInfo(context);
        reply.put("id", me.optString("id"));
        reply.put("nombre", me.optString("nombre"));
        reply.put("equipo", me.optString("equipo"));
        reply.put("so", me.optString("so"));
        reply.put("equipoId", me.optString("equipoId"));
        return reply;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0139  */
    private final JSONObject onPair(Context context, JSONObject request, String ip) throws JSONException, InterruptedException {
        boolean z;
        String str;
        DinoNetTexts t = texts(context);
        String id = request.optString("id");
        String strOptString = request.optString("nombre");
        if (kotlin.text.StringsKt.isBlank(strOptString)) {
            strOptString = "?";
        }
        String name = strOptString;
        Intrinsics.checkNotNull(id);
        if (kotlin.text.StringsKt.isBlank(id) || kotlin.text.StringsKt.isBlank(myName(context))) {
            JSONObject jSONObjectPut = new JSONObject().put("ok", false);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        if (getPairAsk() != null) {
            JSONObject jSONObjectPut2 = new JSONObject().put("ok", false).put("motivo", "ocupado");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            return jSONObjectPut2;
        }
        Intrinsics.checkNotNull(name);
        String strOptString2 = request.optString("equipo");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String strOptString3 = request.optString("so");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        String strOptString4 = request.optString("equipoId");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        final PairAsk ask = new PairAsk(id, name, strOptString2, strOptString3, strOptString4);
        main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DinoNet.onPair$lambda$67(ask);
            }
        });
        notify(context, NOTE_PAIR, t.getPairTitle(), DinoNetTextsKt.dinoFill(t.getPairBody(), TuplesKt.to("name", name), TuplesKt.to("device", ask.getEquipo()), TuplesKt.to("os", ask.getSo())), CollectionsKt.listOf(new Pair[]{TuplesKt.to(t.getAcceptFree(), "libre"), TuplesKt.to(t.getAcceptAsk(), "confirmar"), TuplesKt.to(t.getDeny(), "no")}));
        boolean answered = ask.getLatch().await(90L, TimeUnit.SECONDS);
        main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                DinoNet.onPair$lambda$68(ask);
            }
        });
        cancel(context, NOTE_PAIR);
        if (answered) {
            z = Intrinsics.areEqual(ask.getAnswer(), true);
        }
        boolean accepted = z;
        if (accepted) {
            String equipo = ask.getEquipo();
            String so = ask.getSo();
            String strOptString5 = request.optString("clave");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            str = "ok";
            putLink(context, new Link(id, name, equipo, so, strOptString5, ask.getConfirmar(), ip, request.optInt("puerto", TCP_PORT), ask.getEquipoId()));
        } else {
            str = "ok";
        }
        JSONObject jSONObjectPut3 = meInfo(context).put(str, accepted);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPair$lambda$67(PairAsk $ask) {
        Intrinsics.checkNotNullParameter($ask, "$ask");
        INSTANCE.setPairAsk($ask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPair$lambda$68(PairAsk $ask) {
        Intrinsics.checkNotNullParameter($ask, "$ask");
        if (INSTANCE.getPairAsk() == $ask) {
            INSTANCE.setPairAsk(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0271  */
    /* JADX WARN: Code duplicated, block: B:57:0x0275  */
    private final JSONObject onAction(final Context context, JSONObject request) throws Throwable {
        final ActionAsk ask;
        String result;
        DinoNetTexts t = texts(context);
        Link link = linkFrom(context, request);
        if (link != null && !kotlin.text.StringsKt.isBlank(link.getClave()) && Intrinsics.areEqual(link.getClave(), request.optString("clave"))) {
            final Link current = touchLink(context, link, request, link.getIp());
            String strOptString = request.optString("pedido");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            final String pedido = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString).toString(), 4000);
            if (kotlin.text.StringsKt.isBlank(pedido)) {
                JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("motivo", "vacio");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return withMe(context, jSONObjectPut);
            }
            if (actionBusy || getActionAsk() != null) {
                JSONObject jSONObjectPut2 = new JSONObject().put("ok", false).put("motivo", "ocupado");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                return withMe(context, jSONObjectPut2);
            }
            actionBusy = true;
            addHistory(context, "recibido", current.getNombre(), pedido);
            final ActionAsk ask2 = new ActionAsk(current.getNombre(), pedido, current.getConfirmar());
            main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda26
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet.onAction$lambda$69(ask2);
                }
            });
            notify(context, NOTE_ACTION, DinoNetTextsKt.dinoFill(t.getConnectedWho(), TuplesKt.to("name", current.getNombre())), pedido, current.getConfirmar() ? CollectionsKt.listOf(new Pair[]{TuplesKt.to(t.getAllow(), "si"), TuplesKt.to(t.getCancel(), "no")}) : CollectionsKt.listOf(TuplesKt.to(t.getCancel(), "no")));
            String str = "cancelado";
            if (current.getConfirmar()) {
                boolean answered = ask2.getLatch().await(90L, TimeUnit.SECONDS);
                cancel(context, NOTE_ACTION);
                if (ask2.getCancelled() || !Intrinsics.areEqual(ask2.getAnswer(), true)) {
                    actionBusy = false;
                    main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            DinoNet.onAction$lambda$70(ask2);
                        }
                    });
                    if (!ask2.getCancelled() && !Intrinsics.areEqual(ask2.getAnswer(), false)) {
                        str = !answered ? "sin_respuesta" : "denegado";
                    }
                    String motivo = str;
                    JSONObject jSONObjectPut3 = new JSONObject().put("ok", false).put("motivo", motivo);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                    return withMe(context, jSONObjectPut3);
                }
                ask = ask2;
            } else {
                ask = ask2;
                if (ask.getCancelled()) {
                    actionBusy = false;
                    main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            DinoNet.onAction$lambda$71(ask);
                        }
                    });
                    cancel(context, NOTE_ACTION);
                    JSONObject jSONObjectPut4 = new JSONObject().put("ok", false).put("motivo", "cancelado");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                    return withMe(context, jSONObjectPut4);
                }
            }
            ask.setEjecutando(true);
            main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet.onAction$lambda$72(ask, current);
                }
            });
            notify(context, NOTE_DOING, DinoNetTextsKt.dinoFill(t.getDoingTitle(), TuplesKt.to("name", current.getNombre())), pedido, CollectionsKt.listOf(TuplesKt.to(t.getCancel(), "no")));
            final String[] resultBox = new String[1];
            final Exception[] errorBox = new Exception[1];
            final ActionAsk actionAsk2 = ask;
            workers.execute(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet.onAction$lambda$75(resultBox, context, current, pedido, errorBox, actionAsk2);
                }
            });
            ask.getExecLatch().await();
            if (ask.getCancelled()) {
                JSONObject jSONObjectPut5 = new JSONObject().put("ok", false).put("motivo", "cancelado");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
                return withMe(context, jSONObjectPut5);
            }
            Exception it = errorBox[0];
            if (it != null) {
                String message = it.getMessage();
                if (message == null) {
                    message = it.getClass().getSimpleName();
                }
                result = "No se pudo completar: " + message;
                if (result == null) {
                    result = resultBox[0];
                    if (result == null) {
                        result = "";
                    }
                }
            } else {
                result = resultBox[0];
                if (result == null) {
                    result = "";
                }
            }
            JSONObject jSONObjectPut6 = new JSONObject().put("ok", true).put("resultado", kotlin.text.StringsKt.take(result, 12000));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
            return withMe(context, jSONObjectPut6);
        }
        JSONObject jSONObjectPut7 = new JSONObject().put("ok", false).put("motivo", "no_vinculado");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, "put(...)");
        return withMe(context, jSONObjectPut7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAction$lambda$69(ActionAsk $ask) {
        Intrinsics.checkNotNullParameter($ask, "$ask");
        INSTANCE.setActionAsk($ask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAction$lambda$70(ActionAsk $ask) {
        Intrinsics.checkNotNullParameter($ask, "$ask");
        if (INSTANCE.getActionAsk() == $ask) {
            INSTANCE.setActionAsk(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAction$lambda$71(ActionAsk $ask) {
        Intrinsics.checkNotNullParameter($ask, "$ask");
        if (INSTANCE.getActionAsk() == $ask) {
            INSTANCE.setActionAsk(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAction$lambda$72(ActionAsk $ask, Link $current) {
        Intrinsics.checkNotNullParameter($ask, "$ask");
        Intrinsics.checkNotNullParameter($current, "$current");
        INSTANCE.setActionAsk($ask);
        INSTANCE.setDoing($current.getNombre());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAction$lambda$75(String[] $resultBox, final Context $context, Link $current, String $pedido, Exception[] $errorBox, final ActionAsk $ask) {
        Handler handler;
        Runnable runnable;
        Intrinsics.checkNotNullParameter($resultBox, "$resultBox");
        Intrinsics.checkNotNullParameter($context, "$context");
        Intrinsics.checkNotNullParameter($current, "$current");
        Intrinsics.checkNotNullParameter($pedido, "$pedido");
        Intrinsics.checkNotNullParameter($errorBox, "$errorBox");
        Intrinsics.checkNotNullParameter($ask, "$ask");
        try {
            try {
                $resultBox[0] = INSTANCE.runRemote($context, $current, $pedido);
                actionBusy = false;
                $ask.getExecLatch().countDown();
                main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        DinoNet.onAction$lambda$75$lambda$73($ask);
                    }
                });
                INSTANCE.cancel($context, NOTE_ACTION);
                handler = main;
                runnable = new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        DinoNet.onAction$lambda$75$lambda$74($context);
                    }
                };
            } catch (Exception error) {
                $errorBox[0] = error;
                actionBusy = false;
                $ask.getExecLatch().countDown();
                main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        DinoNet.onAction$lambda$75$lambda$73($ask);
                    }
                });
                INSTANCE.cancel($context, NOTE_ACTION);
                handler = main;
                runnable = new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda17
                    @Override // java.lang.Runnable
                    public final void run() {
                        DinoNet.onAction$lambda$75$lambda$74($context);
                    }
                };
            }
            handler.postDelayed(runnable, 4000L);
        } catch (Throwable th) {
            actionBusy = false;
            $ask.getExecLatch().countDown();
            main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet.onAction$lambda$75$lambda$73($ask);
                }
            });
            INSTANCE.cancel($context, NOTE_ACTION);
            main.postDelayed(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet.onAction$lambda$75$lambda$74($context);
                }
            }, 4000L);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAction$lambda$75$lambda$73(ActionAsk $ask) {
        Intrinsics.checkNotNullParameter($ask, "$ask");
        if (INSTANCE.getActionAsk() == $ask) {
            INSTANCE.setActionAsk(null);
        }
        INSTANCE.setDoing("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAction$lambda$75$lambda$74(Context $context) {
        Intrinsics.checkNotNullParameter($context, "$context");
        INSTANCE.cancel($context, NOTE_DOING);
    }

    private final String runRemote(Context context, Link link, String pedido) {
        UserStore store = new UserStore(context);
        GeminiClient client = new GeminiClient(store, new PhoneTools(context));
        client.setRemoteFrom(link.getNombre() + " (" + link.getEquipo() + ", " + link.getSo() + ")");
        String who = BootReceiverKt.mascotKind(store.mascot()).getLabel();
        return (String) BuildersKt.runBlocking$default((CoroutineContext) null, new C01011(client, pedido, who, null), 1, (Object) null);
    }

    /* JADX INFO: renamed from: com.dino.prueba.DinoNet$runRemote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DinoNet.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.dino.prueba.DinoNet$runRemote$1", f = "DinoNet.kt", i = {}, l = {845}, m = "invokeSuspend", n = {}, s = {})
    static final class C01011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ GeminiClient $client;
        final /* synthetic */ String $pedido;
        final /* synthetic */ String $who;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C01011(GeminiClient geminiClient, String str, String str2, Continuation<? super C01011> continuation) {
            super(2, continuation);
            this.$client = geminiClient;
            this.$pedido = str;
            this.$who = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C01011(this.$client, this.$pedido, this.$who, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GeminiClient geminiClient = this.$client;
                    List listListOf = CollectionsKt.listOf(TuplesKt.to("user", this.$pedido));
                    String str = this.$who;
                    this.label = 1;
                    Object objAsk = geminiClient.ask(listListOf, (8 & 2) != 0 ? "Dino" : str, (8 & 4) != 0 ? CollectionsKt.emptyList() : null, (8 & 8) != 0 ? false : false, new Function1<String, Unit>() { // from class: com.dino.prueba.DinoNet.runRemote.1.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                            invoke((String) p1);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                        }
                    }, (Continuation) this);
                    return objAsk == coroutine_suspended ? coroutine_suspended : objAsk;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void answerPair(Context context, boolean accept, boolean confirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        PairAsk ask = getPairAsk();
        if (ask == null) {
            return;
        }
        ask.setAnswer(Boolean.valueOf(accept));
        ask.setConfirmar(confirm);
        setPairAsk(null);
        cancel(context, NOTE_PAIR);
        ask.getLatch().countDown();
    }

    public final void answerAction(Context context, boolean accept) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!accept) {
            cancelAction(context);
            return;
        }
        ActionAsk ask = getActionAsk();
        if (ask == null || !ask.getPide() || ask.getAnswer() != null || ask.getCancelled()) {
            return;
        }
        ask.setAnswer(true);
        ask.setEjecutando(true);
        cancel(context, NOTE_ACTION);
        ask.getLatch().countDown();
    }

    public final void cancelAction(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ActionAsk ask = getActionAsk();
        if (ask == null) {
            return;
        }
        ask.setCancelled(true);
        ask.setAnswer(false);
        setActionAsk(null);
        setDoing("");
        cancel(context, NOTE_ACTION);
        cancel(context, NOTE_DOING);
        ask.getLatch().countDown();
        ask.getExecLatch().countDown();
    }

    public final void cerrarEnvio() {
        Transfer envio2 = getEnvio();
        if (!Intrinsics.areEqual(envio2 != null ? envio2.getEstado() : null, "run")) {
            setEnvio(null);
        }
    }

    public final void cerrarRecibo() {
        Transfer recibo2 = getRecibo();
        if (!Intrinsics.areEqual(recibo2 != null ? recibo2.getEstado() : null, "run")) {
            setRecibo(null);
        }
    }

    public final void cancelarEnvio() {
        Unit unit;
        sendCancel = true;
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            Socket socket = sendSocket;
            if (socket != null) {
                socket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void abrirRecibido(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Transfer recibo2 = getRecibo();
        String path = recibo2 != null ? recibo2.getRuta() : null;
        if (path == null) {
            path = "";
        }
        if (kotlin.text.StringsKt.isBlank(path)) {
            return;
        }
        if (kotlin.text.StringsKt.startsWith$default(path, "content://", false, 2, (Object) null)) {
            Uri uri = Uri.parse(path);
            Intent intent = new Intent("android.intent.action.VIEW");
            String type = context.getContentResolver().getType(uri);
            Intent intent2 = intent.setDataAndType(uri, type != null ? type : "*/*").addFlags(268435457);
            Intrinsics.checkNotNullExpressionValue(intent2, "addFlags(...)");
            try {
                Result.Companion companion = Result.Companion;
                DinoNet dinoNet = this;
                context.startActivity(intent2);
                Result.constructor-impl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return;
            }
        }
        File file = new File(path);
        if (file.isFile()) {
            Uri uri2 = FileProvider.getUriForFile(context, context.getPackageName() + ".files", file);
            Intent intent3 = new Intent("android.intent.action.VIEW");
            String type2 = context.getContentResolver().getType(uri2);
            Intent intent4 = intent3.setDataAndType(uri2, type2 != null ? type2 : "*/*").addFlags(268435457);
            Intrinsics.checkNotNullExpressionValue(intent4, "addFlags(...)");
            try {
                Result.Companion companion3 = Result.Companion;
                DinoNet dinoNet2 = this;
                context.startActivity(intent4);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
    }

    private final String newKey() {
        byte[] bytes = new byte[24];
        new SecureRandom().nextBytes(bytes);
        return ArraysKt.joinToString$default(bytes, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Byte, CharSequence>() { // from class: com.dino.prueba.DinoNet.newKey.1
            public final CharSequence invoke(byte it) {
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).byteValue());
            }
        }, 30, (Object) null);
    }

    private final Socket open(String ip, int port, int timeout) throws IOException {
        Socket socket = new Socket();
        socket.connect(new InetSocketAddress(ip, port), 5000);
        socket.setSoTimeout(timeout);
        return socket;
    }

    public final String pair(Context context, Peer peer) throws JSONException {
        Object element$iv;
        Link it;
        String str = "ocupado";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(peer, "peer");
        Context ctx = context.getApplicationContext();
        Intrinsics.checkNotNull(ctx);
        if (alreadyLinked(ctx, peer)) {
            Link existing = linkOf(ctx, peer.getId());
            if (existing == null) {
                Iterable $this$firstOrNull$iv = links(ctx);
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                    it = (Link) element$iv;
                } while (!((kotlin.text.StringsKt.isBlank(peer.getEquipoId()) ^ true) && Intrinsics.areEqual(it.getEquipoId(), peer.getEquipoId())));
                existing = (Link) element$iv;
            }
            if (existing != null) {
                String synced = syncLink(ctx, existing);
                if (Intrinsics.areEqual(synced, "ok")) {
                    return "ya";
                }
                if (!Intrinsics.areEqual(synced, "no_vinculado")) {
                    return synced;
                }
            }
        }
        String key = newKey();
        try {
            Socket socketOpen = open(peer.getIp(), peer.getPuerto(), 100000);
            try {
                Socket socket = socketOpen;
                DinoNet dinoNet = INSTANCE;
                JSONObject jSONObjectPut = INSTANCE.meInfo(ctx).put("dino", MARK).put("tipo", "vincular").put("clave", key).put("puerto", TCP_PORT);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                dinoNet.write(socket, jSONObjectPut);
                JSONObject reply = INSTANCE.read(socket);
                if (!reply.optBoolean("ok")) {
                    if (!Intrinsics.areEqual(reply.optString("motivo"), "ocupado")) {
                        str = "denegado";
                    }
                    CloseableKt.closeFinally(socketOpen, (Throwable) null);
                    return str;
                }
                DinoNet dinoNet2 = INSTANCE;
                String id = peer.getId();
                String strOptString = reply.optString("nombre");
                if (kotlin.text.StringsKt.isBlank(strOptString)) {
                    strOptString = peer.getNombre();
                }
                Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                String str2 = strOptString;
                String strOptString2 = reply.optString("equipo");
                if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                    strOptString2 = peer.getEquipo();
                }
                Intrinsics.checkNotNullExpressionValue(strOptString2, "ifBlank(...)");
                String str3 = strOptString2;
                String strOptString3 = reply.optString("so");
                if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                    strOptString3 = peer.getSo();
                }
                Intrinsics.checkNotNullExpressionValue(strOptString3, "ifBlank(...)");
                String str4 = strOptString3;
                String ip = peer.getIp();
                int puerto = peer.getPuerto();
                String strOptString4 = reply.optString("equipoId");
                if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                    strOptString4 = peer.getEquipoId();
                }
                Intrinsics.checkNotNullExpressionValue(strOptString4, "ifBlank(...)");
                dinoNet2.putLink(ctx, new Link(id, str2, str3, str4, key, true, ip, puerto, strOptString4));
                CloseableKt.closeFinally(socketOpen, (Throwable) null);
                return "ok";
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(socketOpen, th);
                    throw th2;
                }
            }
        } catch (SocketTimeoutException e) {
            return "sin_respuesta";
        } catch (Exception e2) {
            return "fallo";
        }
    }

    private final String syncLink(Context ctx, Link link) throws JSONException {
        String ip;
        Socket socket;
        Throwable th;
        refresh(ctx);
        Pair<String, Integer> pairLocate = locate(ctx, link, 4000L);
        if (pairLocate == null || (ip = (String) pairLocate.getFirst()) == null) {
            ip = link.getIp();
        }
        int port = pairLocate != null ? ((Number) pairLocate.getSecond()).intValue() : link.getPuerto();
        if (kotlin.text.StringsKt.isBlank(ip)) {
            return "fallo";
        }
        try {
            try {
                Socket socketOpen = open(ip, port, 12000);
                try {
                    Socket socket2 = socketOpen;
                    DinoNet dinoNet = INSTANCE;
                    JSONObject jSONObjectPut = INSTANCE.meInfo(ctx).put("dino", MARK).put("tipo", "sync").put("clave", link.getClave()).put("puerto", TCP_PORT);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    dinoNet.write(socket2, jSONObjectPut);
                    JSONObject reply = INSTANCE.read(socket2);
                    try {
                        if (!reply.optBoolean("ok")) {
                            String str = Intrinsics.areEqual(reply.optString("motivo"), "no_vinculado") ? "no_vinculado" : "fallo";
                            try {
                                CloseableKt.closeFinally(socketOpen, (Throwable) null);
                                return str;
                            } catch (Exception e) {
                                return "fallo";
                            }
                        }
                        DinoNet dinoNet2 = INSTANCE;
                        String strOptString = reply.optString("id");
                        if (kotlin.text.StringsKt.isBlank(strOptString)) {
                            strOptString = link.getId();
                        }
                        String str2 = strOptString;
                        String strOptString2 = reply.optString("nombre");
                        if (kotlin.text.StringsKt.isBlank(strOptString2)) {
                            strOptString2 = link.getNombre();
                        }
                        String str3 = strOptString2;
                        String strOptString3 = reply.optString("equipo");
                        if (kotlin.text.StringsKt.isBlank(strOptString3)) {
                            strOptString3 = link.getEquipo();
                        }
                        String str4 = strOptString3;
                        String strOptString4 = reply.optString("so");
                        if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                            strOptString4 = link.getSo();
                        }
                        String str5 = strOptString4;
                        String strOptString5 = reply.optString("equipoId");
                        if (kotlin.text.StringsKt.isBlank(strOptString5)) {
                            strOptString5 = link.getEquipoId();
                        }
                        String str6 = strOptString5;
                        Intrinsics.checkNotNull(str2);
                        Intrinsics.checkNotNull(str3);
                        Intrinsics.checkNotNull(str4);
                        Intrinsics.checkNotNull(str5);
                        Intrinsics.checkNotNull(str6);
                        try {
                            dinoNet2.putLink(ctx, Link.copy$default(link, str2, str3, str4, str5, null, false, ip, port, str6, 48, null));
                            CloseableKt.closeFinally(socketOpen, (Throwable) null);
                            return "ok";
                        } catch (Throwable th2) {
                            socket = socketOpen;
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        socket = socketOpen;
                    }
                } catch (Throwable th4) {
                    socket = socketOpen;
                    th = th4;
                }
                try {
                    throw th;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(socket, th);
                    throw th5;
                }
            } catch (Exception e2) {
            }
        } catch (Exception e3) {
            return "fallo";
        }
    }

    public final void unpair(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        final Context ctx = context.getApplicationContext();
        Intrinsics.checkNotNull(ctx);
        final Link link = linkOf(ctx, id);
        if (link == null) {
            return;
        }
        remove(ctx, id);
        workers.execute(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DinoNet.unpair$lambda$94(ctx, link);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unpair$lambda$94(Context $ctx, Link $link) throws JSONException {
        Intrinsics.checkNotNullParameter($link, "$link");
        DinoNet dinoNet = INSTANCE;
        Intrinsics.checkNotNull($ctx);
        Pair<String, Integer> pairLocate = dinoNet.locate($ctx, $link, 2500L);
        if (pairLocate == null) {
            pairLocate = TuplesKt.to($link.getIp(), Integer.valueOf($link.getPuerto()));
        }
        if (kotlin.text.StringsKt.isBlank((CharSequence) pairLocate.getFirst())) {
            return;
        }
        DinoNet $this$unpair_u24lambda_u2494_u24lambda_u2493 = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            Socket socketOpen = $this$unpair_u24lambda_u2494_u24lambda_u2493.open((String) pairLocate.getFirst(), ((Number) pairLocate.getSecond()).intValue(), 8000);
            try {
                Socket socket = socketOpen;
                JSONObject jSONObjectPut = new JSONObject().put("dino", MARK).put("tipo", "quitar").put("id", $this$unpair_u24lambda_u2494_u24lambda_u2493.myId($ctx)).put("equipoId", $this$unpair_u24lambda_u2494_u24lambda_u2493.deviceId($ctx)).put("clave", $link.getClave());
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                $this$unpair_u24lambda_u2494_u24lambda_u2493.write(socket, jSONObjectPut);
                JSONObject jSONObject = $this$unpair_u24lambda_u2494_u24lambda_u2493.read(socket);
                CloseableKt.closeFinally(socketOpen, (Throwable) null);
                Result.constructor-impl(jSONObject);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(socketOpen, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0125  */
    private final Link findLink(Context context, String name) {
        Object element$iv;
        Object element$iv2;
        Object element$iv3;
        boolean z;
        String lowerCase;
        String lowerCase2;
        Link it;
        String wanted = kotlin.text.StringsKt.trim(name).toString();
        if (kotlin.text.StringsKt.isBlank(wanted)) {
            return null;
        }
        List all = links(context);
        List $this$firstOrNull$iv = all;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Link) element$iv;
        } while (!(Intrinsics.areEqual(it.getId(), wanted) || ((kotlin.text.StringsKt.isBlank(it.getEquipoId()) ^ true) && Intrinsics.areEqual(it.getEquipoId(), wanted))));
        Link it3 = (Link) element$iv;
        if (it3 != null) {
            return it3;
        }
        String low = wanted.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(low, "toLowerCase(...)");
        List $this$firstOrNull$iv2 = all;
        Iterator it4 = $this$firstOrNull$iv2.iterator();
        do {
            if (!it4.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it4.next();
            lowerCase2 = ((Link) element$iv2).getNombre().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        } while (!Intrinsics.areEqual(lowerCase2, low));
        Link link = (Link) element$iv2;
        if (link == null) {
            List $this$firstOrNull$iv3 = all;
            Iterator it5 = $this$firstOrNull$iv3.iterator();
            do {
                if (!it5.hasNext()) {
                    element$iv3 = null;
                    break;
                }
                element$iv3 = it5.next();
                lowerCase = ((Link) element$iv3).getEquipo().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } while (!Intrinsics.areEqual(lowerCase, low));
            link = (Link) element$iv3;
            if (link == null) {
                List $this$filter$iv = all;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Link it6 = (Link) element$iv$iv;
                    String lowerCase3 = it6.getNombre().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    String wanted2 = wanted;
                    List all2 = all;
                    if (kotlin.text.StringsKt.contains$default(lowerCase3, low, false, 2, (Object) null)) {
                        z = true;
                    } else {
                        String lowerCase4 = it6.getNombre().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        if (kotlin.text.StringsKt.contains$default(low, lowerCase4, false, 2, (Object) null)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    wanted = wanted2;
                    all = all2;
                }
                return (Link) CollectionsKt.singleOrNull((List) destination$iv$iv);
            }
        }
        return link;
    }

    private final String listed(List<Link> all) {
        return CollectionsKt.joinToString$default(all, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Link, CharSequence>() { // from class: com.dino.prueba.DinoNet.listed.1
            public final CharSequence invoke(Link it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String equipoId = it.getEquipoId();
                if (kotlin.text.StringsKt.isBlank(equipoId)) {
                    equipoId = it.getId();
                }
                String ident = equipoId;
                return it.getNombre() + " (" + it.getEquipo() + ", " + it.getSo() + ", id " + ident + ")";
            }
        }, 30, (Object) null);
    }

    public final String command(Context context, String name, String pedido) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pedido, "pedido");
        Context ctx = context.getApplicationContext();
        Intrinsics.checkNotNull(ctx);
        List<Link> listLinks = links(ctx);
        if (listLinks.isEmpty()) {
            return "No hay otros Dinos vinculados. La persona tiene que abrir Ajustes, Conexiones, guardar su nombre, buscar y agregar el otro Dino.";
        }
        String list = listed(listLinks);
        if (kotlin.text.StringsKt.isBlank(name)) {
            return "Dinos vinculados: " + list + ". Vuelve a llamar con el id de ese dispositivo.";
        }
        if (kotlin.text.StringsKt.isBlank(pedido)) {
            return "Falta el pedido: qué tiene que hacer el otro Dino.";
        }
        Link link = findLink(ctx, name);
        if (link == null) {
            return "No hay un Dino vinculado con «" + name + "». Los vinculados son: " + list + ".";
        }
        String ruta = rutaDePedido(ctx, pedido);
        return ruta != null ? mandarArchivo(ctx, link.getId(), ruta) : sendCommand(ctx, link, pedido);
    }

    public final String commandId(Context context, String id, String pedido) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(pedido, "pedido");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Link link = linkOf(applicationContext, id);
        if (link == null) {
            return "Ese Dino ya no está vinculado.";
        }
        if (kotlin.text.StringsKt.isBlank(pedido)) {
            return "Falta el pedido: qué tiene que hacer el otro Dino.";
        }
        Context ctx = context.getApplicationContext();
        Intrinsics.checkNotNull(ctx);
        String ruta = rutaDePedido(ctx, pedido);
        return ruta != null ? mandarArchivo(ctx, link.getId(), ruta) : sendCommand(ctx, link, pedido);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x024e A[Catch: all -> 0x026b, TRY_LEAVE, TryCatch #1 {all -> 0x026b, blocks: (B:16:0x005d, B:18:0x00ef, B:21:0x00fc, B:22:0x0101, B:25:0x010e, B:27:0x0116, B:31:0x0148, B:30:0x0131, B:32:0x0185, B:34:0x018d, B:38:0x0198, B:41:0x01a2, B:42:0x01c1, B:45:0x01cb, B:46:0x01e8, B:49:0x01f1, B:50:0x020d, B:52:0x0215, B:53:0x022d, B:56:0x0236, B:57:0x024e), top: B:73:0x005d }] */
    private final String sendCommand(Context ctx, Link link, String pedido) throws JSONException {
        String ip;
        String str;
        refresh(ctx);
        Pair<String, Integer> pairLocate = locate(ctx, link, 4000L);
        if (pairLocate == null || (ip = (String) pairLocate.getFirst()) == null) {
            ip = link.getIp();
        }
        int port = pairLocate != null ? ((Number) pairLocate.getSecond()).intValue() : link.getPuerto();
        if (kotlin.text.StringsKt.isBlank(ip)) {
            return link.getNombre() + " no aparece en la red. Tiene que estar prendido, en la misma red y con Dino abierto o en la barra.";
        }
        try {
            Socket socketOpen = open(ip, port, 240000);
            try {
                Socket socket = socketOpen;
                DinoNet dinoNet = INSTANCE;
                JSONObject jSONObjectPut = new JSONObject().put("dino", MARK).put("tipo", "accion").put("id", INSTANCE.myId(ctx)).put("clave", link.getClave()).put("equipoId", INSTANCE.deviceId(ctx)).put("nombre", INSTANCE.myName(ctx)).put("equipo", INSTANCE.deviceName(ctx)).put("so", INSTANCE.osName()).put("pedido", pedido);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                dinoNet.write(socket, jSONObjectPut);
                INSTANCE.addHistory(ctx, "enviado", link.getNombre(), pedido);
                JSONObject reply = INSTANCE.read(socket);
                String strOptString = reply.optString("nombre");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (!kotlin.text.StringsKt.isBlank(strOptString)) {
                    Link fresh = INSTANCE.linkOf(ctx, link.getId());
                    if (fresh == null) {
                        fresh = link;
                    }
                    INSTANCE.touchLink(ctx, fresh, reply, ip);
                }
                Link named = INSTANCE.linkOf(ctx, link.getId());
                if (named == null) {
                    named = link;
                }
                if (reply.optBoolean("ok")) {
                    str = "Respuesta de " + named.getNombre() + " (" + named.getEquipo() + ", " + named.getSo() + (kotlin.text.StringsKt.isBlank(named.getEquipoId()) ? "" : ", id " + named.getEquipoId()) + "):\n" + reply.optString("resultado");
                } else {
                    String strOptString2 = reply.optString("motivo");
                    if (strOptString2 != null) {
                        switch (strOptString2) {
                            case "ocupado":
                                str = named.getNombre() + " tiene otra pregunta pendiente. Intenta en un momento.";
                                break;
                            case "no_vinculado":
                                str = named.getNombre() + " ya no tiene vinculado a este Dino. Hay que volver a vincularlo desde Conexiones.";
                                break;
                            case "cancelado":
                                str = "La persona de " + named.getNombre() + " canceló esa acción.";
                                break;
                            case "denegado":
                                str = "La persona de " + named.getNombre() + " no aceptó esa acción.";
                                break;
                            case "sin_respuesta":
                                str = "Nadie contestó en " + named.getNombre() + " si se permitía la acción.";
                                break;
                            default:
                                str = named.getNombre() + " no pudo hacer el pedido.";
                                break;
                        }
                    } else {
                        str = named.getNombre() + " no pudo hacer el pedido.";
                    }
                }
                CloseableKt.closeFinally(socketOpen, (Throwable) null);
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(socketOpen, th);
                    throw th2;
                }
            }
        } catch (SocketTimeoutException e) {
            return link.getNombre() + " tardó demasiado en contestar.";
        } catch (Exception e2) {
            return "No pude conectar con " + link.getNombre() + ". Revisa que esté prendido y en la misma red.";
        }
    }

    public final void enviarUri(Context context, final String id, final Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(uri, "uri");
        final Context ctx = context.getApplicationContext();
        workers.execute(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                DinoNet.enviarUri$lambda$105(ctx, uri, id);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarUri$lambda$105(Context $ctx, Uri $uri, String $id) {
        Intrinsics.checkNotNullParameter($uri, "$uri");
        Intrinsics.checkNotNullParameter($id, "$id");
        DinoNet dinoNet = INSTANCE;
        Intrinsics.checkNotNull($ctx);
        final String name = dinoNet.displayName($ctx, $uri);
        File $this$enviarUri_u24lambda_u24105_u24lambda_u24101 = new File(INSTANCE.dir($ctx), "envio");
        $this$enviarUri_u24lambda_u24105_u24lambda_u24101.mkdirs();
        File copy = new File($this$enviarUri_u24lambda_u24105_u24lambda_u24101, INSTANCE.safeName(name));
        try {
            try {
                InputStream inputStreamOpenInputStream = $ctx.getContentResolver().openInputStream($uri);
                if (inputStreamOpenInputStream == null) {
                    throw new IllegalStateException("archivo");
                }
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream input = inputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream(copy);
                    try {
                        FileOutputStream output = fileOutputStream;
                        ByteStreamsKt.copyTo$default(input, output, 0, 2, (Object) null);
                        CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        INSTANCE.enviarArchivo($ctx, $id, copy);
                        copy.delete();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStream, th3);
                        throw th4;
                    }
                }
            } catch (Exception e) {
                main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        DinoNet.enviarUri$lambda$105$lambda$104(name);
                    }
                });
            }
        } catch (Throwable th5) {
            copy.delete();
            throw th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarUri$lambda$105$lambda$104(String $name) {
        Intrinsics.checkNotNullParameter($name, "$name");
        INSTANCE.setEnvio(new Transfer("", $name, 0L, 0L, "error", null, 32, null));
    }

    /* JADX WARN: Code duplicated, block: B:221:0x04dd A[Catch: all -> 0x04e8, TryCatch #8 {all -> 0x04e8, blocks: (B:219:0x04d3, B:221:0x04dd, B:223:0x04e4), top: B:240:0x04d3 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x04e3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r2v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v73, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r36v0, types: [com.dino.prueba.DinoNet] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    private final String enviarArchivo(Context context, String id, final File file) throws Throwable {
        String ip;
        Throwable th;
        String str;
        String str2;
        ?? r15;
        Socket socket;
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        FileInputStream fileInputStream;
        Throwable th2;
        Unit unit5;
        String str3 = " a ";
        String str4 = "cancelado";
        final Link linkLinkOf = linkOf(context, id);
        final long length = file.length();
        String str5 = ".";
        String str6 = "No pude mandar ";
        if (linkLinkOf == null || !file.isFile() || length <= 0 || length > FILE_MAX) {
            main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    DinoNet.enviarArchivo$lambda$106(linkLinkOf, file, length);
                }
            });
            return "No pude mandar " + file.getName() + ".";
        }
        Transfer envio2 = getEnvio();
        if (Intrinsics.areEqual(envio2 != null ? envio2.getEstado() : null, "run")) {
            return "Ya hay un archivo en camino. Espera a que termine.";
        }
        sendCancel = false;
        main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                DinoNet.enviarArchivo$lambda$107(linkLinkOf, file, length);
            }
        });
        refresh(context);
        Pair<String, Integer> pairLocate = locate(context, linkLinkOf, 4000L);
        if (pairLocate == null || (ip = (String) pairLocate.getFirst()) == null) {
            ip = linkLinkOf.getIp();
        }
        String str7 = ip;
        int iIntValue = pairLocate != null ? ((Number) pairLocate.getSecond()).intValue() : linkLinkOf.getPuerto();
        ?? r6 = 0;
        r6 = 0;
        try {
            if (kotlin.text.StringsKt.isBlank(str7)) {
                str = "No pude mandar ";
                str7 = "cancelado";
                str2 = ".";
                try {
                    throw new IllegalStateException("red");
                } catch (Exception e) {
                    e = e;
                    r15 = 0;
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                Socket socketOpen = open(str7, iIntValue, 40000);
                try {
                    sendSocket = socketOpen;
                    try {
                        JSONObject jSONObjectPut = new JSONObject().put("dino", MARK).put("tipo", "archivo").put("id", myId(context)).put("clave", linkLinkOf.getClave()).put("equipoId", deviceId(context)).put("nombreDino", myName(context)).put("equipo", deviceName(context)).put("so", osName()).put("nombre", file.getName()).put("tamano", length);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                        write(socketOpen, jSONObjectPut);
                        JSONObject jSONObject = read(socketOpen);
                        ?? OptBoolean = jSONObject.optBoolean("ok");
                        try {
                            try {
                                if (OptBoolean == 0) {
                                    throw new IllegalStateException(jSONObject.optString("motivo"));
                                }
                                socketOpen.setSoTimeout(40000);
                                DataOutputStream dataOutputStream = new DataOutputStream(socketOpen.getOutputStream());
                                Ref.LongRef longRef = new Ref.LongRef();
                                try {
                                    FileInputStream fileInputStream2 = new FileInputStream(file);
                                    try {
                                        FileInputStream fileInputStream3 = fileInputStream2;
                                        fileInputStream = fileInputStream2;
                                        try {
                                            byte[] bArr = new byte[CHUNK];
                                            socketOpen = socketOpen;
                                            while (!sendCancel) {
                                                str2 = str5;
                                                FileInputStream fileInputStream4 = fileInputStream3;
                                                try {
                                                    int i = fileInputStream4.read(bArr);
                                                    fileInputStream3 = fileInputStream4;
                                                    if (i > 0) {
                                                        try {
                                                            dataOutputStream.writeInt(i);
                                                            String str8 = str6;
                                                            try {
                                                                dataOutputStream.write(bArr, 0, i);
                                                                JSONObject jSONObject2 = jSONObject;
                                                                try {
                                                                    byte[] bArr2 = bArr;
                                                                    DataOutputStream dataOutputStream2 = dataOutputStream;
                                                                    try {
                                                                        longRef.element += (long) i;
                                                                        final long j = longRef.element;
                                                                        Socket socket2 = socketOpen;
                                                                        try {
                                                                            Ref.LongRef longRef2 = longRef;
                                                                            fileInputStream = fileInputStream;
                                                                            String str9 = str4;
                                                                            String str10 = str3;
                                                                            try {
                                                                                main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda23
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        DinoNet.enviarArchivo$lambda$109$lambda$108(linkLinkOf, file, j, length);
                                                                                    }
                                                                                });
                                                                                dataOutputStream = dataOutputStream2;
                                                                                fileInputStream = fileInputStream;
                                                                                jSONObject = jSONObject2;
                                                                                str5 = str2;
                                                                                str3 = str10;
                                                                                bArr = bArr2;
                                                                                longRef = longRef2;
                                                                                str4 = str9;
                                                                                socketOpen = socket2;
                                                                                str6 = str8;
                                                                            } catch (Throwable th4) {
                                                                                th2 = th4;
                                                                            }
                                                                        } catch (Throwable th5) {
                                                                            fileInputStream = fileInputStream;
                                                                            th2 = th5;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        fileInputStream = fileInputStream;
                                                                        th2 = th6;
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    fileInputStream = fileInputStream;
                                                                    th2 = th7;
                                                                }
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                th2 = th;
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                        }
                                                    } else {
                                                        Socket socket3 = socketOpen;
                                                        str = str6;
                                                        String str11 = str4;
                                                        String str12 = str3;
                                                        DataOutputStream dataOutputStream3 = dataOutputStream;
                                                        fileInputStream = fileInputStream;
                                                        try {
                                                            Unit unit6 = Unit.INSTANCE;
                                                            try {
                                                                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                                                                dataOutputStream3.writeInt(0);
                                                                dataOutputStream3.flush();
                                                                OptBoolean = socket3;
                                                                try {
                                                                    try {
                                                                        if (!read(OptBoolean).optBoolean("ok")) {
                                                                            throw new IllegalStateException("corte");
                                                                        }
                                                                        try {
                                                                            main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda24
                                                                                @Override // java.lang.Runnable
                                                                                public final void run() {
                                                                                    DinoNet.enviarArchivo$lambda$110(linkLinkOf, file, length);
                                                                                }
                                                                            });
                                                                            String str13 = "Mandé " + file.getName() + str12 + linkLinkOf.getNombre() + ". En los dos dispositivos se vio la barra de progreso.";
                                                                            sendSocket = null;
                                                                            try {
                                                                                Result.Companion companion = Result.Companion;
                                                                                if (OptBoolean != 0) {
                                                                                    OptBoolean.close();
                                                                                    unit5 = Unit.INSTANCE;
                                                                                } else {
                                                                                    unit5 = null;
                                                                                }
                                                                                Result.constructor-impl(unit5);
                                                                            } catch (Throwable th10) {
                                                                                Result.Companion companion2 = Result.Companion;
                                                                                Result.constructor-impl(ResultKt.createFailure(th10));
                                                                            }
                                                                            return str13;
                                                                        } catch (Exception e2) {
                                                                            e = e2;
                                                                        }
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                    }
                                                                } catch (Exception e4) {
                                                                    e = e4;
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    th = th;
                                                                    r6 = OptBoolean;
                                                                    sendSocket = null;
                                                                    Result.Companion companion3 = Result.Companion;
                                                                    socket = (Socket) r6;
                                                                    if (socket != null) {
                                                                        socket.close();
                                                                        unit = Unit.INSTANCE;
                                                                    } else {
                                                                        unit = null;
                                                                    }
                                                                    Result.constructor-impl(unit);
                                                                    throw th;
                                                                }
                                                                str3 = str12;
                                                                r15 = OptBoolean;
                                                                str7 = str11;
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                str3 = str12;
                                                                r15 = socket3;
                                                                str7 = str11;
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                r6 = socket3;
                                                            }
                                                        } catch (Throwable th13) {
                                                            th2 = th13;
                                                        }
                                                    }
                                                } catch (Throwable th14) {
                                                    fileInputStream = fileInputStream;
                                                    th2 = th14;
                                                }
                                                try {
                                                    throw th2;
                                                } catch (Throwable th15) {
                                                    CloseableKt.closeFinally(fileInputStream, th2);
                                                    throw th15;
                                                }
                                            }
                                            fileInputStream = fileInputStream;
                                            try {
                                                try {
                                                    throw new IllegalStateException(str4);
                                                } catch (Throwable th16) {
                                                    th = th16;
                                                    th2 = th;
                                                    throw th2;
                                                }
                                            } catch (Throwable th17) {
                                                th = th17;
                                            }
                                        } catch (Throwable th18) {
                                            th = th18;
                                            fileInputStream = fileInputStream;
                                            th2 = th;
                                        }
                                    } catch (Throwable th19) {
                                        th = th19;
                                        fileInputStream = fileInputStream2;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    str = "No pude mandar ";
                                    str7 = "cancelado";
                                    str2 = ".";
                                    r15 = socketOpen;
                                } catch (Throwable th20) {
                                    th = th20;
                                    r6 = socketOpen;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                r15 = OptBoolean;
                            }
                        } catch (Throwable th21) {
                            th = th21;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        str = "No pude mandar ";
                        str7 = "cancelado";
                        str2 = ".";
                        r15 = socketOpen;
                    } catch (Throwable th22) {
                        th = th22;
                        r6 = socketOpen;
                    }
                } catch (Exception e9) {
                    e = e9;
                    str = "No pude mandar ";
                    str7 = "cancelado";
                    str2 = ".";
                    r15 = socketOpen;
                } catch (Throwable th23) {
                    th = th23;
                    r6 = socketOpen;
                }
                Exception exc = e;
                try {
                    final String str14 = sendCancel ? str7 : "error";
                    Transfer envio3 = getEnvio();
                    final long hecho = envio3 != null ? envio3.getHecho() : 0L;
                    main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda25
                        @Override // java.lang.Runnable
                        public final void run() {
                            DinoNet.enviarArchivo$lambda$111(linkLinkOf, file, hecho, length, str14);
                        }
                    });
                    if (sendCancel) {
                        String str15 = "Se canceló el envío de " + file.getName() + str2;
                        sendSocket = null;
                        try {
                            Result.Companion companion4 = Result.Companion;
                            Socket socket4 = (Socket) r15;
                            if (socket4 != null) {
                                socket4.close();
                                unit4 = Unit.INSTANCE;
                            } else {
                                unit4 = null;
                            }
                            Result.constructor-impl(unit4);
                        } catch (Throwable th24) {
                            Result.Companion companion5 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th24));
                        }
                        return str15;
                    }
                    if (Intrinsics.areEqual(exc.getMessage(), "no_vinculado")) {
                        String str16 = linkLinkOf.getNombre() + " sigue vinculado, pero rechazó el envío. Hay que quitar el vínculo y volver a vincular los dos dispositivos.";
                        sendSocket = null;
                        try {
                            Result.Companion companion6 = Result.Companion;
                            Socket socket5 = (Socket) r15;
                            if (socket5 != null) {
                                socket5.close();
                                unit3 = Unit.INSTANCE;
                            } else {
                                unit3 = null;
                            }
                            Result.constructor-impl(unit3);
                        } catch (Throwable th25) {
                            Result.Companion companion7 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th25));
                        }
                        return str16;
                    }
                    String str17 = str + file.getName() + str3 + linkLinkOf.getNombre() + ". El vínculo sigue ahí: revisa que el otro Dino esté abierto y en la misma red.";
                    sendSocket = null;
                    try {
                        Result.Companion companion8 = Result.Companion;
                        Socket socket6 = (Socket) r15;
                        if (socket6 != null) {
                            socket6.close();
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        Result.constructor-impl(unit2);
                    } catch (Throwable th26) {
                        Result.Companion companion9 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th26));
                    }
                    return str17;
                } catch (Throwable th27) {
                    th = th27;
                    r6 = r15;
                }
            }
        } catch (Exception e10) {
            e = e10;
            str = "No pude mandar ";
            str7 = "cancelado";
            str2 = ".";
            r15 = 0;
        } catch (Throwable th28) {
            th = th28;
        }
        sendSocket = null;
        try {
            Result.Companion companion10 = Result.Companion;
            socket = (Socket) r6;
            if (socket != null) {
                socket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
            throw th;
        } catch (Throwable th29) {
            Result.Companion companion11 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th29));
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarArchivo$lambda$106(Link $link, File $file, long $total) {
        Intrinsics.checkNotNullParameter($file, "$file");
        DinoNet dinoNet = INSTANCE;
        String nombre = $link != null ? $link.getNombre() : null;
        if (nombre == null) {
            nombre = "";
        }
        String name = $file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dinoNet.setEnvio(new Transfer(nombre, name, 0L, $total, "error", null, 32, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarArchivo$lambda$107(Link $link, File $file, long $total) {
        Intrinsics.checkNotNullParameter($file, "$file");
        DinoNet dinoNet = INSTANCE;
        String nombre = $link.getNombre();
        String name = $file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dinoNet.setEnvio(new Transfer(nombre, name, 0L, $total, "run", null, 32, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarArchivo$lambda$109$lambda$108(Link $link, File $file, long $done, long $total) {
        Intrinsics.checkNotNullParameter($file, "$file");
        DinoNet dinoNet = INSTANCE;
        String nombre = $link.getNombre();
        String name = $file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dinoNet.setEnvio(new Transfer(nombre, name, $done, $total, "run", null, 32, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarArchivo$lambda$110(Link $link, File $file, long $total) {
        Intrinsics.checkNotNullParameter($file, "$file");
        DinoNet dinoNet = INSTANCE;
        String nombre = $link.getNombre();
        String name = $file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dinoNet.setEnvio(new Transfer(nombre, name, $total, $total, "ok", null, 32, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enviarArchivo$lambda$111(Link $link, File $file, long $done, long $total, String $state) {
        Intrinsics.checkNotNullParameter($file, "$file");
        Intrinsics.checkNotNullParameter($state, "$state");
        DinoNet dinoNet = INSTANCE;
        String nombre = $link.getNombre();
        String name = $file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        dinoNet.setEnvio(new Transfer(nombre, name, $done, $total, $state, null, 32, null));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x032d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0330 A[Catch: all -> 0x03a2, Exception -> 0x03af, TryCatch #37 {Exception -> 0x03af, all -> 0x03a2, blocks: (B:108:0x0316, B:112:0x034c, B:111:0x0330), top: B:220:0x0316 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0450 A[Catch: all -> 0x0454, TRY_ENTER, TryCatch #31 {all -> 0x0454, blocks: (B:164:0x0450, B:169:0x045f, B:174:0x0483, B:173:0x0479, B:175:0x0486, B:146:0x03e6, B:147:0x03eb, B:148:0x03ec, B:149:0x03fb, B:150:0x03fc, B:151:0x040d, B:170:0x0464), top: B:216:0x00e9, inners: #11 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x045f A[Catch: all -> 0x0454, TRY_LEAVE, TryCatch #31 {all -> 0x0454, blocks: (B:164:0x0450, B:169:0x045f, B:174:0x0483, B:173:0x0479, B:175:0x0486, B:146:0x03e6, B:147:0x03eb, B:148:0x03ec, B:149:0x03fb, B:150:0x03fc, B:151:0x040d, B:170:0x0464), top: B:216:0x00e9, inners: #11 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.dino.prueba.DinoNet$Link] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r38v0, types: [com.dino.prueba.DinoNet] */
    /* JADX WARN: Type inference failed for: r41v0, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r5v1, types: [kotlin.jvm.internal.Ref$LongRef] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.net.Socket] */
    /* JADX WARN: Type inference failed for: r9v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8 */
    private final void onFile(Context context, JSONObject request, Socket socket) throws Throwable {
        ?? r9;
        File file;
        Uri uri;
        String str;
        ?? r10;
        Object obj;
        String str2;
        String str3;
        Object obj2;
        Throwable th;
        final String absolutePath;
        File file2;
        Uri uri2;
        String str4;
        OutputStream outputStream;
        Throwable th2;
        Unit unit;
        ?? r15 = socket;
        ?? LinkFrom = linkFrom(context, request);
        String str5 = "motivo";
        String str6 = "put(...)";
        if (LinkFrom == 0 || kotlin.text.StringsKt.isBlank(LinkFrom.getClave()) || !Intrinsics.areEqual(LinkFrom.getClave(), request.optString("clave"))) {
            JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("motivo", "no_vinculado");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            write(r15, jSONObjectPut);
            return;
        }
        final Link link = touchLink(context, LinkFrom, request, LinkFrom.getIp());
        String strOptString = request.optString("nombre");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        final String strSafeName = safeName(strOptString);
        final long jOptLong = request.optLong("tamano");
        if (jOptLong <= 0 || jOptLong > FILE_MAX) {
            JSONObject jSONObjectPut2 = new JSONObject().put("ok", false).put("motivo", "tamano");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            write(r15, jSONObjectPut2);
            return;
        }
        if (recvBusy) {
            JSONObject jSONObjectPut3 = new JSONObject().put("ok", false).put("motivo", "ocupado");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
            write(r15, jSONObjectPut3);
            return;
        }
        recvBusy = true;
        DinoNetTexts dinoNetTextsTexts = texts(context);
        main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                DinoNet.onFile$lambda$113(link, strSafeName, jOptLong);
            }
        });
        notify(context, NOTE_FILE, DinoNetTextsKt.dinoFill(dinoNetTextsTexts.getReceiving(), TuplesKt.to("name", link.getNombre())), strSafeName, CollectionsKt.emptyList());
        JSONObject jSONObjectPut4 = new JSONObject().put("ok", true);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
        write(r15, jSONObjectPut4);
        Uri uriHeldInbox = heldInbox(context);
        socket = new Ref.LongRef();
        try {
            try {
                r15.setSoTimeout(40000);
                if (uriHeldInbox != null) {
                    file = null;
                    uri = null;
                    str3 = "ok";
                    obj2 = "put(...)";
                    str = "motivo";
                    str2 = strSafeName;
                    try {
                        String strUniqueDoc = uniqueDoc(context, uriHeldInbox, str2);
                        Uri uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), DocumentsContract.buildDocumentUriUsingTree(uriHeldInbox, DocumentsContract.getTreeDocumentId(uriHeldInbox)), mimeOf(strUniqueDoc), strUniqueDoc + ".parte");
                        try {
                            if (uriCreateDocument == null) {
                                throw new IllegalStateException("carpeta");
                            }
                            uri = uriCreateDocument;
                            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriCreateDocument);
                            if (outputStreamOpenOutputStream != null) {
                                try {
                                    OutputStream outputStream2 = outputStreamOpenOutputStream;
                                    try {
                                        outputStream = outputStream2;
                                        try {
                                            ((Ref.LongRef) socket).element = INSTANCE.pullFile(socket, outputStream2, link.getNombre(), str2, jOptLong);
                                            Unit unit2 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(outputStream, (Throwable) null);
                                            unit = Unit.INSTANCE;
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            try {
                                                throw th2;
                                            } catch (Throwable th4) {
                                                CloseableKt.closeFinally(outputStream, th2);
                                                throw th4;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        outputStream = outputStream2;
                                        th2 = th5;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    str5 = str2;
                                    LinkFrom = socket;
                                    str6 = str3;
                                    r15 = obj2;
                                    uriHeldInbox = null;
                                    socket = socket;
                                } catch (Throwable th6) {
                                    th = th6;
                                    r9 = 0;
                                }
                            } else {
                                unit = null;
                            }
                            if (unit == null) {
                                throw new IllegalStateException("carpeta");
                            }
                            if (((Ref.LongRef) socket).element != jOptLong) {
                                throw new IllegalStateException("incompleto");
                            }
                            Uri uriRenameDocument = DocumentsContract.renameDocument(context.getContentResolver(), uriCreateDocument, strUniqueDoc);
                            if (uriRenameDocument == null) {
                                uriRenameDocument = uriCreateDocument;
                            }
                            try {
                                uri2 = null;
                                absolutePath = uriRenameDocument.toString();
                                file2 = null;
                                final String str7 = str2;
                                main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda13
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DinoNet.onFile$lambda$116(link, str7, jOptLong, absolutePath);
                                    }
                                });
                                String savedIn = dinoNetTextsTexts.getSavedIn();
                                if (uriHeldInbox == null) {
                                    str4 = absolutePath;
                                } else {
                                    str4 = inboxLabel(context) + "/" + str2;
                                }
                                Intrinsics.checkNotNull(str4);
                                str5 = str2;
                                LinkFrom = socket;
                                notify(context, NOTE_FILE, savedIn, str4, CollectionsKt.emptyList());
                                str6 = str3;
                                JSONObject jSONObjectPut5 = new JSONObject().put(str6, true);
                                r15 = obj2;
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, (String) r15);
                                socket = socket;
                                write(socket, jSONObjectPut5);
                                recvBusy = false;
                                return;
                            } catch (Exception e2) {
                                e = e2;
                                str5 = str2;
                                LinkFrom = socket;
                                str6 = str3;
                                r15 = obj2;
                                uriHeldInbox = null;
                                socket = socket;
                                uri = null;
                            } catch (Throwable th7) {
                                th = th7;
                                r9 = 0;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        str5 = str2;
                        LinkFrom = socket;
                        str6 = str3;
                        r15 = obj2;
                        uriHeldInbox = null;
                        socket = socket;
                    } catch (Throwable th8) {
                        th = th8;
                        r9 = 0;
                    }
                    if (file != null) {
                        file.delete();
                    }
                    if (uri != null) {
                        Uri uri3 = uri;
                        DinoNet dinoNet = INSTANCE;
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(Boolean.valueOf(DocumentsContract.deleteDocument(context.getContentResolver(), uri3)));
                        Result.box-impl(obj);
                    }
                    final String str8 = str5;
                    final ?? r4 = LinkFrom;
                    ?? r8 = socket;
                    r10 = uriHeldInbox;
                    main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda14
                        @Override // java.lang.Runnable
                        public final void run() {
                            DinoNet.onFile$lambda$119(link, str8, r4, jOptLong);
                        }
                    });
                    Result.Companion companion2 = Result.Companion;
                    JSONObject jSONObjectPut6 = new JSONObject().put(str6, r10).put(str, "corte");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, (String) r15);
                    write(r8, jSONObjectPut6);
                    Result.constructor-impl(Unit.INSTANCE);
                    recvBusy = r10;
                    return;
                }
                try {
                    File fileDefaultInbox = defaultInbox(context);
                    str2 = strSafeName;
                    file = null;
                    try {
                        File fileUnique = unique(new File(fileDefaultInbox, str2));
                        uri = null;
                        try {
                            File file3 = new File(fileDefaultInbox, fileUnique.getName() + ".parte");
                            try {
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                                    try {
                                        str3 = "ok";
                                        obj2 = "put(...)";
                                        str = "motivo";
                                        try {
                                            ((Ref.LongRef) socket).element = INSTANCE.pullFile(socket, fileOutputStream, link.getNombre(), str2, jOptLong);
                                            Unit unit3 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                            if (((Ref.LongRef) socket).element != jOptLong) {
                                                throw new IllegalStateException("incompleto");
                                            }
                                            if (!file3.renameTo(fileUnique)) {
                                                FilesKt.copyTo$default(file3, fileUnique, true, 0, 4, (Object) null);
                                                file3.delete();
                                            }
                                            absolutePath = fileUnique.getAbsolutePath();
                                            file2 = file3;
                                            uri2 = null;
                                            try {
                                                final String str9 = str2;
                                                main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda13
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        DinoNet.onFile$lambda$116(link, str9, jOptLong, absolutePath);
                                                    }
                                                });
                                                String savedIn2 = dinoNetTextsTexts.getSavedIn();
                                                if (uriHeldInbox == null) {
                                                    str4 = absolutePath;
                                                } else {
                                                    str4 = inboxLabel(context) + "/" + str2;
                                                }
                                                Intrinsics.checkNotNull(str4);
                                                str5 = str2;
                                                LinkFrom = socket;
                                                try {
                                                    try {
                                                        notify(context, NOTE_FILE, savedIn2, str4, CollectionsKt.emptyList());
                                                        str6 = str3;
                                                        try {
                                                            JSONObject jSONObjectPut7 = new JSONObject().put(str6, true);
                                                            r15 = obj2;
                                                            try {
                                                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, (String) r15);
                                                                socket = socket;
                                                                try {
                                                                    write(socket, jSONObjectPut7);
                                                                    recvBusy = false;
                                                                    return;
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    uriHeldInbox = null;
                                                                    file = file2;
                                                                    uri = uri2;
                                                                    if (file != null) {
                                                                        file.delete();
                                                                    }
                                                                    if (uri != null) {
                                                                        Uri uri4 = uri;
                                                                        DinoNet dinoNet2 = INSTANCE;
                                                                        try {
                                                                            Result.Companion companion3 = Result.Companion;
                                                                            obj = Result.constructor-impl(Boolean.valueOf(DocumentsContract.deleteDocument(context.getContentResolver(), uri4)));
                                                                        } catch (Throwable th9) {
                                                                            Result.Companion companion4 = Result.Companion;
                                                                            obj = Result.constructor-impl(ResultKt.createFailure(th9));
                                                                        }
                                                                        Result.box-impl(obj);
                                                                    }
                                                                    final String str10 = str5;
                                                                    final Ref.LongRef r5 = LinkFrom;
                                                                    ?? r11 = socket;
                                                                    r10 = uriHeldInbox;
                                                                    try {
                                                                        main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda14
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                DinoNet.onFile$lambda$119(link, str10, r5, jOptLong);
                                                                            }
                                                                        });
                                                                        try {
                                                                            Result.Companion companion5 = Result.Companion;
                                                                            JSONObject jSONObjectPut8 = new JSONObject().put(str6, r10).put(str, "corte");
                                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut8, (String) r15);
                                                                            write(r11, jSONObjectPut8);
                                                                            Result.constructor-impl(Unit.INSTANCE);
                                                                        } catch (Throwable th10) {
                                                                            Result.Companion companion6 = Result.Companion;
                                                                            Result.constructor-impl(ResultKt.createFailure(th10));
                                                                        }
                                                                        recvBusy = r10;
                                                                        return;
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        r9 = r10;
                                                                        recvBusy = r9;
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    r9 = 0;
                                                                    recvBusy = r9;
                                                                    throw th;
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                socket = socket;
                                                            }
                                                        } catch (Exception e7) {
                                                            e = e7;
                                                            r15 = obj2;
                                                            uriHeldInbox = null;
                                                            file = file2;
                                                            uri = uri2;
                                                            if (file != null) {
                                                                file.delete();
                                                            }
                                                            if (uri != null) {
                                                                Uri uri5 = uri;
                                                                DinoNet dinoNet3 = INSTANCE;
                                                                Result.Companion companion7 = Result.Companion;
                                                                obj = Result.constructor-impl(Boolean.valueOf(DocumentsContract.deleteDocument(context.getContentResolver(), uri5)));
                                                                Result.box-impl(obj);
                                                            }
                                                            final String str11 = str5;
                                                            final Ref.LongRef r6 = LinkFrom;
                                                            ?? r12 = socket;
                                                            r10 = uriHeldInbox;
                                                            main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda14
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    DinoNet.onFile$lambda$119(link, str11, r6, jOptLong);
                                                                }
                                                            });
                                                            Result.Companion companion8 = Result.Companion;
                                                            JSONObject jSONObjectPut9 = new JSONObject().put(str6, r10).put(str, "corte");
                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, (String) r15);
                                                            write(r12, jSONObjectPut9);
                                                            Result.constructor-impl(Unit.INSTANCE);
                                                            recvBusy = r10;
                                                            return;
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        socket = socket;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    str6 = str3;
                                                }
                                            } catch (Exception e9) {
                                                e = e9;
                                                str5 = str2;
                                                LinkFrom = socket;
                                                str6 = str3;
                                                r15 = obj2;
                                                uriHeldInbox = null;
                                                socket = socket;
                                                file = file2;
                                                uri = uri2;
                                            } catch (Throwable th14) {
                                                th = th14;
                                                r9 = 0;
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            try {
                                                throw th;
                                            } catch (Throwable th16) {
                                                CloseableKt.closeFinally(fileOutputStream, th);
                                                throw th16;
                                            }
                                        }
                                    } catch (Throwable th17) {
                                        str3 = "ok";
                                        obj2 = "put(...)";
                                        str = "motivo";
                                        th = th17;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    file = file3;
                                    str5 = str2;
                                    LinkFrom = socket;
                                    str6 = str3;
                                    r15 = obj2;
                                    uriHeldInbox = null;
                                    socket = socket;
                                } catch (Throwable th18) {
                                    th = th18;
                                    r9 = 0;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                str = "motivo";
                                file = file3;
                                str5 = str2;
                                LinkFrom = socket;
                                str6 = "ok";
                                r15 = "put(...)";
                                uriHeldInbox = null;
                                socket = socket;
                            } catch (Throwable th19) {
                                th = th19;
                                r9 = 0;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            str = "motivo";
                            str5 = str2;
                            LinkFrom = socket;
                            str6 = "ok";
                            r15 = "put(...)";
                            uriHeldInbox = null;
                            socket = socket;
                        } catch (Throwable th20) {
                            th = th20;
                            r9 = 0;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        uri = null;
                        str = "motivo";
                        str5 = str2;
                        LinkFrom = socket;
                        str6 = "ok";
                        r15 = "put(...)";
                        uriHeldInbox = null;
                        socket = socket;
                    } catch (Throwable th21) {
                        th = th21;
                        r9 = 0;
                    }
                } catch (Exception e14) {
                    e = e14;
                    file = null;
                    uri = null;
                    str = "motivo";
                    str5 = strSafeName;
                    LinkFrom = socket;
                    str6 = "ok";
                    r15 = "put(...)";
                    uriHeldInbox = null;
                    socket = socket;
                } catch (Throwable th22) {
                    th = th22;
                    r9 = 0;
                }
            } catch (Throwable th23) {
                th = th23;
                r10 = uriHeldInbox;
                r9 = r10;
                recvBusy = r9;
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            file = null;
            uri = null;
            str = "motivo";
            str5 = strSafeName;
            LinkFrom = socket;
            socket = r15;
            r15 = "put(...)";
            str6 = "ok";
            uriHeldInbox = null;
        } catch (Throwable th24) {
            th = th24;
            r9 = 0;
        }
        recvBusy = r9;
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFile$lambda$113(Link $link, String $name, long $total) {
        Intrinsics.checkNotNullParameter($link, "$link");
        Intrinsics.checkNotNullParameter($name, "$name");
        INSTANCE.setRecibo(new Transfer($link.getNombre(), $name, 0L, $total, "run", null, 32, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFile$lambda$116(Link $link, String $name, long $total, String $saved) {
        Intrinsics.checkNotNullParameter($link, "$link");
        Intrinsics.checkNotNullParameter($name, "$name");
        DinoNet dinoNet = INSTANCE;
        String nombre = $link.getNombre();
        Intrinsics.checkNotNull($saved);
        dinoNet.setRecibo(new Transfer(nombre, $name, $total, $total, "ok", $saved));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFile$lambda$119(Link $link, String $name, Ref.LongRef $got, long $total) {
        Intrinsics.checkNotNullParameter($link, "$link");
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter($got, "$got");
        INSTANCE.setRecibo(new Transfer($link.getNombre(), $name, $got.element, $total, "error", null, 32, null));
    }

    private final long pullFile(Socket socket, OutputStream output, final String who, final String name, final long total) throws IOException {
        final long got = 0;
        while (true) {
            int size = readInt(socket);
            if (size != 0) {
                if (size < 0 || size > 256000) {
                    throw new IllegalStateException("trozo");
                }
                byte[] chunk = readExact(socket, size);
                output.write(chunk);
                got += (long) size;
                if (got > total) {
                    throw new IllegalStateException("tamano");
                }
                main.post(new Runnable() { // from class: com.dino.prueba.DinoNet$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        DinoNet.pullFile$lambda$121(who, name, got, total);
                    }
                });
            } else {
                return got;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pullFile$lambda$121(String $who, String $name, long $done, long $total) {
        Intrinsics.checkNotNullParameter($who, "$who");
        Intrinsics.checkNotNullParameter($name, "$name");
        INSTANCE.setRecibo(new Transfer($who, $name, $done, $total, "run", null, 32, null));
    }

    private final String mimeOf(String name) {
        String strSubstringAfterLast = kotlin.text.StringsKt.substringAfterLast(name, '.', "");
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String ext = strSubstringAfterLast.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
        return mimeTypeFromExtension == null ? "application/octet-stream" : mimeTypeFromExtension;
    }

    private final String uniqueDoc(Context context, Uri tree, String name) {
        Set<String> setDocNames = docNames(context, tree);
        if (!setDocNames.contains(name)) {
            return name;
        }
        String stem = kotlin.text.StringsKt.substringBeforeLast(name, '.', name);
        String suffix = (kotlin.text.StringsKt.contains$default(name, '.', false, 2, (Object) null) && (!kotlin.text.StringsKt.isBlank(kotlin.text.StringsKt.substringAfterLast$default(name, '.', (String) null, 2, (Object) null)))) ? "." + kotlin.text.StringsKt.substringAfterLast$default(name, '.', (String) null, 2, (Object) null) : "";
        for (int index = 2; index < 1000; index++) {
            String candidate = stem + " (" + index + ")" + suffix;
            if (!setDocNames.contains(candidate)) {
                return candidate;
            }
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return stem + "-" + kotlin.text.StringsKt.take(string, 6) + suffix;
    }

    private final Set<String> docNames(Context context, Uri tree) {
        Uri children = DocumentsContract.buildChildDocumentsUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree));
        HashSet names = new HashSet();
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            Cursor cursorQuery = context.getContentResolver().query(children, new String[]{"_display_name"}, null, null, null);
            Unit unit = null;
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    while (cursor2.moveToNext()) {
                        HashSet hashSet = names;
                        String string = cursor2.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        hashSet.add(string);
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, (Throwable) null);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            }
            Result.constructor-impl(unit);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        return names;
    }

    private final String displayName(Context context, Uri uri) {
        Object obj;
        String lastPathSegment;
        String string;
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery == null) {
                string = null;
            } else {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    string = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                    CloseableKt.closeFinally(cursor, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursor, th);
                        throw th2;
                    }
                }
            }
            obj = Result.constructor-impl(string);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        String named = (String) (Result.isFailure-impl(obj) ? null : obj);
        if (named == null) {
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                lastPathSegment = "archivo";
            }
        } else {
            lastPathSegment = named;
        }
        return safeName(lastPathSegment);
    }

    private final String safeName(String name) {
        String name2 = new File(name).getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        String base = kotlin.text.StringsKt.trim(new Regex("[<>:\"/\\\\|?*\\u0000-\\u001f]").replace(name2, "_"), new char[]{' ', '.'});
        String str = base;
        if (kotlin.text.StringsKt.isBlank(str)) {
            str = "archivo";
        }
        return kotlin.text.StringsKt.take(str, 180);
    }

    private final File unique(File file) {
        if (!file.exists()) {
            return file;
        }
        String stem = FilesKt.getNameWithoutExtension(file);
        String suffix = kotlin.text.StringsKt.isBlank(FilesKt.getExtension(file)) ? "" : "." + FilesKt.getExtension(file);
        for (int index = 2; index < 1000; index++) {
            File candidate = new File(file.getParentFile(), stem + " (" + index + ")" + suffix);
            if (!candidate.exists()) {
                return candidate;
            }
        }
        File parentFile = file.getParentFile();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new File(parentFile, stem + "-" + kotlin.text.StringsKt.take(string, 6) + suffix);
    }

    public final String promptLine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<Link> listLinks = links(context);
        String list = CollectionsKt.joinToString$default(listLinks, "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<Link, CharSequence>() { // from class: com.dino.prueba.DinoNet$promptLine$list$1
            public final CharSequence invoke(DinoNet.Link it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String nombre = it.getNombre();
                String equipo = it.getEquipo();
                String so = it.getSo();
                String equipoId = it.getEquipoId();
                if (kotlin.text.StringsKt.isBlank(equipoId)) {
                    equipoId = it.getId();
                }
                return nombre + ": " + equipo + ", " + so + ", id " + ((Object) equipoId);
            }
        }, 30, (Object) null);
        String extra = listLinks.isEmpty() ? "Todavía no hay otros Dinos vinculados. " : "Otros Dinos vinculados en esta red: " + list + ". ";
        return extra + "El id no cambia aunque cambie el nombre. Para Conexiones usa la herramienta conexiones: listar, buscar, vincular, quitar, permisos, pedir, archivo, visible o nombre. Si hay un Dino vinculado y la persona pide mandar un archivo a ese dispositivo, usa conexiones con accion archivo y la ruta. No mandes el archivo como una instrucción con pedir ni con otro_dino. Si la persona quiere usar otro Dino y no dijo el nombre, pregúntale a qué nombre conectarte y espera a que lo confirme. Cuando lo confirme, mira si ya está vinculado. Si no lo está, busca y vincúlalo: el otro dispositivo tiene que aceptar. Cuando ya esté vinculado, pregunta qué acción quiere, salvo que ya la haya dicho. otro_dino también puede mandar un pedido a uno ya vinculado. Ese otro Dino tiene sus propias herramientas según su sistema: en Android son las de un teléfono; en Windows o Mac, archivos, comandos y pantalla de ese computador. Pide el resultado, no los pasos.";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:96:0x0283  */
    /* JADX WARN: Code restructure failed: missing block: B:166:?, code lost:
    
        return ((java.lang.Object) r10) + " quedó vinculado en los dos dispositivos.";
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:?, code lost:
    
        return ((java.lang.Object) r10) + " no contestó.";
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ea, code lost:
    
        if (r7.equals("sin_respuesta") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x021f, code lost:
    
        if (r7.equals("ya") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0228, code lost:
    
        if (r7.equals("ok") != false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x022a, code lost:
    
        r10 = r6.getNombre();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0234, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r10) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0236, code lost:
    
        r10 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0252, code lost:
    
        if (r7.equals("ocupado") == false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0255, code lost:
    
        r10 = r6.getNombre();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x025f, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r10) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0261, code lost:
    
        r10 = r8;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String tool(android.content.Context r22, org.json.JSONObject r23) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dino.prueba.DinoNet.tool(android.content.Context, org.json.JSONObject):java.lang.String");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0093  */
    private final String rutaDePedido(Context context, String pedido) {
        boolean z;
        Object obj = null;
        if (!new Regex("manda|mandar|mandale|mándale|envia|envía|enviar|enviarle|send|pasa|pasar|भेज", RegexOption.IGNORE_CASE).containsMatchIn(pedido)) {
            return null;
        }
        Iterable candidatos = CollectionsKt.plus(CollectionsKt.plus(SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("[\"']([^\"']+)[\"']"), pedido, 0, 2, (Object) null), new Function1<MatchResult, String>() { // from class: com.dino.prueba.DinoNet$rutaDePedido$candidatos$1
            public final String invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return (String) it.getGroupValues().get(1);
            }
        })), SequencesKt.map(Regex.findAll$default(new Regex("(?:descargas|documentos|escritorio|downloads|documents|desktop)[/\\\\][^\\s,;]+", RegexOption.IGNORE_CASE), pedido, 0, 2, (Object) null), new Function1<MatchResult, String>() { // from class: com.dino.prueba.DinoNet$rutaDePedido$candidatos$2
            public final String invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue();
            }
        })), SequencesKt.map(Regex.findAll$default(new Regex("[\\w.\\-]+\\.[A-Za-z0-9]{1,8}"), pedido, 0, 2, (Object) null), new Function1<MatchResult, String>() { // from class: com.dino.prueba.DinoNet$rutaDePedido$candidatos$3
            public final String invoke(MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue();
            }
        }));
        Iterable $this$firstOrNull$iv = candidatos;
        for (Object element$iv : $this$firstOrNull$iv) {
            String it = (String) element$iv;
            File fileFileFor = new PhoneTools(context).fileFor(it);
            if (fileFileFor != null) {
                z = true;
                if (!fileFileFor.isFile()) {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                obj = element$iv;
                break;
            }
        }
        return (String) obj;
    }

    private final String mandarArchivo(Context context, String nombre, String ruta) {
        Link link;
        List<Link> listLinks = links(context);
        if (listLinks.isEmpty()) {
            return "No hay Dinos vinculados. Pregunta el nombre, busca y vincula primero.";
        }
        if (kotlin.text.StringsKt.isBlank(nombre)) {
            if (listLinks.size() != 1) {
                return "Falta el nombre. Vinculados: " + listed(listLinks);
            }
            link = (Link) CollectionsKt.first(listLinks);
        } else {
            link = findLink(context, nombre);
            if (link == null) {
                return "«" + nombre + "» no está vinculado. Primero hay que vincularlo.";
            }
        }
        File file = new PhoneTools(context).fileFor(ruta);
        if (file != null) {
            if (!file.isFile()) {
                file = null;
            }
            if (file == null) {
                return "No encontré ese archivo en este teléfono. Busca la ruta y vuelve a mandarlo.";
            }
            return enviarArchivo(context, link.getId(), file);
        }
        return "No encontré ese archivo en este teléfono. Busca la ruta y vuelve a mandarlo.";
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x011a  */
    private final Peer matchPeer(List<Peer> found, String nombre) {
        Object element$iv;
        boolean z;
        boolean z2;
        Peer it;
        String wanted = kotlin.text.StringsKt.trim(nombre).toString();
        if (kotlin.text.StringsKt.isBlank(wanted)) {
            return null;
        }
        List<Peer> $this$firstOrNull$iv = found;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Peer) element$iv;
        } while (!(Intrinsics.areEqual(it.getId(), wanted) || ((kotlin.text.StringsKt.isBlank(it.getEquipoId()) ^ true) && Intrinsics.areEqual(it.getEquipoId(), wanted))));
        Peer it3 = (Peer) element$iv;
        if (it3 != null) {
            return it3;
        }
        String low = wanted.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(low, "toLowerCase(...)");
        List<Peer> $this$singleOrNull$iv = found;
        Object single$iv = null;
        boolean found$iv = false;
        Iterator it4 = $this$singleOrNull$iv.iterator();
        while (true) {
            if (!it4.hasNext()) {
                if (!found$iv) {
                    single$iv = null;
                    break;
                }
                break;
            }
            Object element$iv2 = it4.next();
            Peer it5 = (Peer) element$iv2;
            String lowerCase = it5.getNombre().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, low)) {
                z2 = true;
            } else {
                String lowerCase2 = it5.getEquipo().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase2, low)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                if (found$iv) {
                    single$iv = null;
                    break;
                }
                single$iv = element$iv2;
                found$iv = true;
            }
        }
        Peer it6 = (Peer) single$iv;
        if (it6 != null) {
            return it6;
        }
        List<Peer> $this$filter$iv = found;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Peer it7 = (Peer) element$iv$iv;
            String lowerCase3 = it7.getNombre().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
            String wanted2 = wanted;
            if (kotlin.text.StringsKt.contains$default(lowerCase3, low, false, 2, (Object) null)) {
                z = true;
            } else {
                String lowerCase4 = it7.getNombre().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                if (kotlin.text.StringsKt.contains$default(low, lowerCase4, false, 2, (Object) null)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            wanted = wanted2;
        }
        return (Peer) CollectionsKt.singleOrNull((List) destination$iv$iv);
    }

    private final void notify(Context context, int id, String title, String body, List<Pair<String, String>> actions) {
        Context context2 = context;
        NotificationManager manager = (NotificationManager) context2.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        if (manager.getNotificationChannel(CHANNEL) == null) {
            manager.createNotificationChannel(new NotificationChannel(CHANNEL, texts(context).getChannel(), 4));
        }
        PendingIntent open = PendingIntent.getActivity(context2, id, new Intent(context2, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context2, CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(title).setContentText(body).setStyle(new NotificationCompat.BigTextStyle().bigText(body)).setContentIntent(open).setPriority(1).setCategory("msg").setAutoCancel(actions.isEmpty()).setOngoing(true ^ actions.isEmpty());
        Intrinsics.checkNotNullExpressionValue(builder, "setOngoing(...)");
        List<Pair<String, String>> $this$forEachIndexed$iv = actions;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index$iv2 = index$iv + 1;
            if (index$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) item$iv;
            String label = (String) pair.component1();
            String code = (String) pair.component2();
            Intent intent = new Intent(context2, (Class<?>) DinoNetReceiver.class).setAction("com.dino.prueba.DINO_RED").putExtra("que", id).putExtra("code", code);
            Intrinsics.checkNotNullExpressionValue(intent, "putExtra(...)");
            PendingIntent pending = PendingIntent.getBroadcast(context2, (id * 10) + index$iv, intent, 201326592);
            builder.addAction(0, label, pending);
            context2 = context;
            index$iv = index$iv2;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv;
        }
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            manager.notify(id, builder.build());
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void cancel(Context context, int id) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            DinoNet dinoNet = this;
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(id);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void onNotice(Context context, int what, String code) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(code, "code");
        switch (what) {
            case NOTE_PAIR /* 4780 */:
                switch (code.hashCode()) {
                    case -804109583:
                        if (code.equals("confirmar")) {
                            answerPair(context, true, true);
                            break;
                        }
                        break;
                    case 3521:
                        if (code.equals("no")) {
                            answerPair(context, false, true);
                            break;
                        }
                        break;
                    case 102966136:
                        if (code.equals("libre")) {
                            answerPair(context, true, false);
                        }
                        break;
                }
                break;
            case NOTE_ACTION /* 4781 */:
                if (!Intrinsics.areEqual(code, "si")) {
                    cancelAction(context);
                } else {
                    answerAction(context, true);
                }
                break;
            case NOTE_DOING /* 4782 */:
                cancelAction(context);
                break;
        }
    }
}
