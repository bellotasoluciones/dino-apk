package com.dino.prueba;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DinoAlerts.kt */
/* JADX INFO: loaded from: /mnt/data/dino-dex/classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ0\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016J\u001e\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004J\u0016\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/dino/prueba/DinoAlerts;", "", "()V", "CALL_CHANNEL", "", "CHANNEL", "REMINDER_NOTE", "", "clearReminder", "", "context", "Landroid/content/Context;", "ensure", "manager", "Landroid/app/NotificationManager;", "id", "name", "importance", "ensureCall", "reminderNote", "Landroid/app/Notification;", "card", "Lcom/dino/prueba/ReminderCard;", "show", "title", "body", "showReminder", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DinoAlerts {
    public static final int $stable = 0;
    private static final String CALL_CHANNEL = "dino-recordatorio-arriba";
    private static final String CHANNEL = "dino-avisos-sonido";
    public static final DinoAlerts INSTANCE = new DinoAlerts();
    public static final int REMINDER_NOTE = 41;

    private DinoAlerts() {
    }

    public final void show(Context context, String title, String body) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        ensure(context, manager, CHANNEL, Texts.INSTANCE.of(new UserStore(context).language()).getAlertChannel(), 4);
        PendingIntent open = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class).addFlags(536870912), 201326592);
        Notification note = new NotificationCompat.Builder(context, CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(title).setContentText(body).setStyle(new NotificationCompat.BigTextStyle().bigText(body)).setContentIntent(open).setAutoCancel(true).setPriority(1).setDefaults(0).setSound((Uri) null).build();
        Intrinsics.checkNotNullExpressionValue(note, "build(...)");
        manager.notify((int) (System.currentTimeMillis() % ((long) 100000)), note);
    }

    public final void showReminder(Context context, ReminderCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        manager.notify(41, reminderNote(context, card));
    }

    public final Notification reminderNote(Context context, ReminderCard card) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(card, "card");
        NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        ReminderCallTexts copy = ReminderCallTexts.INSTANCE.of(new UserStore(context).language());
        if (manager != null) {
            ensureCall(manager, copy.getIncoming());
        }
        PendingIntent open = PendingIntent.getActivity(context, 7, new Intent(context, (Class<?>) MainActivity.class).addFlags(603979776).putExtra("reminder", true), 201326592);
        Iterable $this$filter$iv = CollectionsKt.listOf(new String[]{card.getWhenText(), card.getNote()});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it = (String) element$iv$iv;
            if (!kotlin.text.StringsKt.isBlank(it)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv, " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (kotlin.text.StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = card.getTitle();
        }
        String body = strJoinToString$default;
        Notification notificationBuild = new NotificationCompat.Builder(context, CALL_CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(copy.getIncoming() + ": " + card.getTitle()).setContentText(body).setStyle(new NotificationCompat.BigTextStyle().bigText(body)).setContentIntent(open).setFullScreenIntent(open, true).setCategory("call").setPriority(2).setOngoing(true).setAutoCancel(false).setOnlyAlertOnce(false).setVisibility(1).setDefaults(-1).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final void clearReminder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            DinoAlerts dinoAlerts = this;
            ReminderCallService.INSTANCE.clear(context);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        final NotificationManager manager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        ReminderCallTexts copy = ReminderCallTexts.INSTANCE.of(new UserStore(context).language());
        Notification done = new NotificationCompat.Builder(context, CALL_CHANNEL).setSmallIcon(R.drawable.ic_stat_dino).setContentTitle(copy.getIncoming()).setOngoing(false).setAutoCancel(true).setTimeoutAfter(1L).build();
        Intrinsics.checkNotNullExpressionValue(done, "build(...)");
        manager.notify(41, done);
        manager.cancel(41);
        manager.cancel(null, 41);
        manager.deleteNotificationChannel("dino-recordatorio");
        manager.deleteNotificationChannel(CALL_CHANNEL);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.dino.prueba.DinoAlerts$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DinoAlerts.clearReminder$lambda$3(manager);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearReminder$lambda$3(NotificationManager $manager) {
        Intrinsics.checkNotNullParameter($manager, "$manager");
        $manager.cancel(41);
    }

    private final void ensureCall(NotificationManager manager, String name) {
        if (manager.getNotificationChannel(CALL_CHANNEL) != null) {
            return;
        }
        NotificationChannel channel = new NotificationChannel(CALL_CHANNEL, name, 4);
        channel.enableVibration(true);
        channel.setShowBadge(true);
        channel.setLockscreenVisibility(1);
        manager.createNotificationChannel(channel);
    }

    private final void ensure(Context context, NotificationManager manager, String id, String name, int importance) {
        if (manager.getNotificationChannel(id) == null) {
            manager.createNotificationChannel(new NotificationChannel(id, name, importance));
        }
    }
}
