package com.tombayley.volumepanel.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.service.ScreenshotService;
import defpackage.ce3;
import defpackage.ee3;
import defpackage.lb1;
import defpackage.lg2;
import defpackage.q7;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ScreenshotService extends Service {
    public static ScreenshotService b;
    public Bitmap a;

    /* JADX WARN: Removed duplicated region for block: B:33:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ce3 a() {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tombayley.volumepanel.service.ScreenshotService.a():ce3");
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        b = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        intent.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            ee3.g();
            ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(lb1.B(getString(R.string.permission_screen_capture_blur)));
        }
        final int i3 = 0;
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) MainActivity.class), 67108864);
        lg2 lg2Var = new lg2(this, "VolumeBlurService");
        lg2Var.e = lg2.b(getString(R.string.permission_screen_capture_blur));
        lg2Var.o.icon = R.drawable.ic_blur;
        lg2Var.g = activity;
        Notification notificationA = lg2Var.a();
        notificationA.getClass();
        final int i4 = 1;
        try {
            startForeground(1, notificationA);
        } catch (SecurityException e) {
            Log.e("VolumeStyles", "", e);
            FirebaseCrashlytics.getInstance().recordException(e);
            q7 q7Var = q7.g;
            if (q7Var != null) {
                q7Var.m();
            }
            stopSelf();
        }
        b = this;
        if (a() == ce3.a) {
            new Handler().postDelayed(new Runnable(this) { // from class: fe3
                public final /* synthetic */ ScreenshotService b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i5 = i3;
                    ScreenshotService screenshotService = this.b;
                    switch (i5) {
                        case 0:
                            ScreenshotService screenshotService2 = ScreenshotService.b;
                            screenshotService.a();
                            break;
                        default:
                            ScreenshotService screenshotService3 = ScreenshotService.b;
                            q7 q7Var2 = q7.g;
                            if (q7Var2 != null) {
                                q7Var2.m();
                            }
                            screenshotService.stopSelf();
                            break;
                    }
                }
            }, 50L);
        }
        new Handler().postDelayed(new Runnable(this) { // from class: fe3
            public final /* synthetic */ ScreenshotService b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                ScreenshotService screenshotService = this.b;
                switch (i5) {
                    case 0:
                        ScreenshotService screenshotService2 = ScreenshotService.b;
                        screenshotService.a();
                        break;
                    default:
                        ScreenshotService screenshotService3 = ScreenshotService.b;
                        q7 q7Var2 = q7.g;
                        if (q7Var2 != null) {
                            q7Var2.m();
                        }
                        screenshotService.stopSelf();
                        break;
                }
            }
        }, 500L);
        return 2;
    }
}
