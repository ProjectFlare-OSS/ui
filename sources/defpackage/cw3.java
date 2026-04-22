package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cw3 implements wx0 {
    public static final String k = g02.g("SystemAlarmDispatcher");
    public final Context a;
    public final x24 b;
    public final sg4 c;
    public final qx2 d;
    public final ig4 e;
    public final f70 f;
    public final Handler g;
    public final ArrayList h;
    public Intent i;
    public SystemAlarmService j;

    public cw3(SystemAlarmService systemAlarmService) {
        Context applicationContext = systemAlarmService.getApplicationContext();
        this.a = applicationContext;
        this.f = new f70(applicationContext);
        this.c = new sg4();
        ig4 ig4VarB = ig4.b(systemAlarmService);
        this.e = ig4VarB;
        qx2 qx2Var = ig4VarB.f;
        this.d = qx2Var;
        this.b = ig4VarB.d;
        qx2Var.a(this);
        this.h = new ArrayList();
        this.i = null;
        this.g = new Handler(Looper.getMainLooper());
    }

    public final void a(Intent intent, int i) {
        g02 g02VarE = g02.e();
        String str = k;
        int i2 = 0;
        g02VarE.b(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i)), new Throwable[0]);
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            g02.e().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.h) {
                try {
                    ArrayList arrayList = this.h;
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) obj).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.h) {
            try {
                boolean zIsEmpty = this.h.isEmpty();
                this.h.add(intent);
                if (zIsEmpty) {
                    f();
                }
            } finally {
            }
        }
    }

    @Override // defpackage.wx0
    public final void b(String str, boolean z) {
        String str2 = f70.d;
        Intent intent = new Intent(this.a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        e(new rj(this, 0, 3, intent));
    }

    public final void c() {
        if (this.g.getLooper().getThread() == Thread.currentThread()) {
            return;
        }
        xw.p("Needs to be invoked on the main thread.");
    }

    public final void d() {
        g02.e().b(k, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.d.e(this);
        ScheduledExecutorService scheduledExecutorService = this.c.a;
        if (!scheduledExecutorService.isShutdown()) {
            scheduledExecutorService.shutdownNow();
        }
        this.j = null;
    }

    public final void e(Runnable runnable) {
        this.g.post(runnable);
    }

    public final void f() {
        c();
        PowerManager.WakeLock wakeLockA = mc4.a(this.a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.e.d.o(new bw3(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
