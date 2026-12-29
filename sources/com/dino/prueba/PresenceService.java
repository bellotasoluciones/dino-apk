package com.dino.prueba;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import androidx.core.app.Person;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.IconCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoPresence.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b*\u0001\u0004\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J2\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\"\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016J\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0011H\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/dino/prueba/PresenceService;", "Landroid/app/Service;", "()V", "guard", "com/dino/prueba/PresenceService$guard$1", "Lcom/dino/prueba/PresenceService$guard$1;", "main", "Landroid/os/Handler;", "notification", "Landroid/app/Notification;", "name", "", "detail", "icon", "", "hangUp", "callStyle", "", "onBind", "", "intent", "Landroid/content/Intent;", "onCreate", "", "onDestroy", "onStartCommand", "flags", "startId", "onTaskRemoved", "rootIntent", "show", "note", "calling", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PresenceService extends Service {
    private static final String CHANNEL = "dino-presencia";
    private static final int NOTE = 7;
    public static final int $stable = 8;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final PresenceService$guard$1 guard = new Runnable() { // from class: com.dino.prueba.PresenceService$guard$1
        @Override // java.lang.Runnable
        public void run() {
            if (DskGuard.INSTANCE.shouldReturn()) {
                DskGuard.bringBack$default(DskGuard.INSTANCE, this.this$0, false, 2, null);
            }
            this.this$0.main.postDelayed(this, 900L);
        }
    };

    @Override // android.app.Service
    public /* bridge */ /* synthetic */ IBinder onBind(Intent p0) {
        return (IBinder) onBind(p0);
    }

    @Override // android.app.Service
    public Void onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.main.removeCallbacks(this.guard);
        this.main.postDelayed(this.guard, 900L);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.main.removeCallbacks(this.guard);
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        if (DskMode.INSTANCE.active(this)) {
            DskGuard.INSTANCE.setOn(true);
            DskGuard.INSTANCE.setVisible(false);
            DskGuard.INSTANCE.setAiLeft(false);
            DskGuard.INSTANCE.setUserLeave(false);
            DskGuard.INSTANCE.bringBack(this, true);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("name")) == null) {
            stringExtra = "Dino";
        }
        String name = stringExtra;
        String stringExtra2 = intent != null ? intent.getStringExtra("detail") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String detail = stringExtra2;
        int icon = intent != null ? intent.getIntExtra("icon", R.drawable.ic_dino) : R.drawable.ic_dino;
        String hangUp = intent != null ? intent.getStringExtra("hangUp") : null;
        boolean calling = hangUp != null;
        boolean listen = intent != null && intent.getBooleanExtra("listen", false);
        try {
            show(notification(name, detail, icon, hangUp, calling), calling || listen);
        } catch (Exception e) {
            show(notification(name, detail, icon, hangUp, false), calling || listen);
        }
        TelegramBot.INSTANCE.arrancarSiPuede(this);
        new Thread(new Runnable() { // from class: com.dino.prueba.PresenceService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PresenceService.onStartCommand$lambda$0(this.f$0);
            }
        }, "dino-red-inicio").start();
        TaskStore.INSTANCE.start(this);
        NetWatch.INSTANCE.start(this);
        DskGuard.INSTANCE.setOn(DskMode.INSTANCE.active(this));
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onStartCommand$lambda$0(PresenceService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DinoNet.INSTANCE.refresh(this$0);
    }

    private final void show(Notification note, boolean calling) {
        if (Build.VERSION.SDK_INT < 29) {
            startForeground(NOTE, note);
            return;
        }
        int type = Build.VERSION.SDK_INT >= 34 ? 1073741824 : 0;
        boolean micOk = ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") == 0;
        if (calling && micOk && Build.VERSION.SDK_INT >= 30) {
            type |= 128;
        }
        try {
            if (type == 0) {
                startForeground(NOTE, note);
            } else {
                startForeground(NOTE, note, type);
            }
        } catch (Exception e) {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(NOTE, note, 1073741824);
            } else {
                startForeground(NOTE, note);
            }
        }
    }

    private final Notification notification(String name, String detail, int icon, String hangUp, boolean callStyle) {
        NotificationManager manager = (NotificationManager) getSystemService(NotificationManager.class);
        if (manager.getNotificationChannel(CHANNEL) == null) {
            manager.createNotificationChannel(new NotificationChannel(CHANNEL, "Dino", 2));
        }
        PendingIntent open = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
        Bitmap large = BitmapFactory.decodeResource(getResources(), icon);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setLargeIcon(large).setContentTitle(name).setContentText(detail).setContentIntent(open).setOngoing(true).setOnlyAlertOnce(true).setSilent(true);
        Intrinsics.checkNotNullExpressionValue(builder, "setSilent(...)");
        if (hangUp != null) {
            PendingIntent end = PendingIntent.getBroadcast(this, 1, new Intent(DinoPresence.ACTION_HANG_UP).setPackage(getPackageName()), 201326592);
            if (callStyle) {
                Person who = new Person.Builder().setName(name).setIcon(IconCompat.createWithBitmap(large)).setImportant(true).build();
                Intrinsics.checkNotNullExpressionValue(who, "build(...)");
                builder.setStyle(NotificationCompat.CallStyle.forOngoingCall(who, end)).setCategory("call").setUsesChronometer(true);
            } else {
                builder.addAction(R.drawable.ic_stat_dino, hangUp, end);
            }
        }
        Notification notificationBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }
}
