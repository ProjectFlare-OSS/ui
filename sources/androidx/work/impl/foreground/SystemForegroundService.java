package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.g02;
import defpackage.hw1;
import defpackage.hw3;
import defpackage.ig4;
import defpackage.kz;
import defpackage.rc0;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends hw1 {
    public static final String f = g02.g("SystemFgService");
    public Handler b;
    public boolean c;
    public hw3 d;
    public NotificationManager e;

    public final void a() {
        this.b = new Handler(Looper.getMainLooper());
        this.e = (NotificationManager) getApplicationContext().getSystemService("notification");
        hw3 hw3Var = new hw3(getApplicationContext());
        this.d = hw3Var;
        if (hw3Var.i != null) {
            g02.e().c(hw3.j, "A callback already exists.", new Throwable[0]);
        } else {
            hw3Var.i = this;
        }
    }

    @Override // defpackage.hw1, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // defpackage.hw1, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.d.g();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.c;
        String str = f;
        if (z) {
            g02.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.d.g();
            a();
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        hw3 hw3Var = this.d;
        ig4 ig4Var = hw3Var.a;
        String str2 = hw3.j;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            g02.e().f(str2, String.format("Started foreground service %s", intent), new Throwable[0]);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            hw3Var.b.o(new rc0(7, hw3Var, ig4Var.c, stringExtra, false));
            hw3Var.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            hw3Var.e(intent);
            return 3;
        }
        if ("ACTION_CANCEL_WORK".equals(action)) {
            g02.e().f(str2, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
            String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
                return 3;
            }
            UUID uuidFromString = UUID.fromString(stringExtra2);
            ig4Var.getClass();
            ig4Var.d.o(new kz(ig4Var, uuidFromString));
            return 3;
        }
        if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        }
        g02.e().f(str2, "Stopping foreground service", new Throwable[0]);
        SystemForegroundService systemForegroundService = hw3Var.i;
        if (systemForegroundService == null) {
            return 3;
        }
        systemForegroundService.c = true;
        g02.e().b(str, "All commands completed.", new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            systemForegroundService.stopForeground(true);
        }
        systemForegroundService.stopSelf();
        return 3;
    }
}
