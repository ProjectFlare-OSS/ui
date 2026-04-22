package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.cw3;
import defpackage.g02;
import defpackage.hw1;
import defpackage.mc4;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends hw1 {
    public static final String d = g02.g("SystemAlarmService");
    public cw3 b;
    public boolean c;

    public final void a() {
        this.c = true;
        g02.e().b(d, "All commands completed in dispatcher", new Throwable[0]);
        String str = mc4.a;
        HashMap map = new HashMap();
        WeakHashMap weakHashMap = mc4.b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                g02.e().h(mc4.a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // defpackage.hw1, android.app.Service
    public final void onCreate() {
        super.onCreate();
        cw3 cw3Var = new cw3(this);
        this.b = cw3Var;
        if (cw3Var.j != null) {
            g02.e().c(cw3.k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            cw3Var.j = this;
        }
        this.c = false;
    }

    @Override // defpackage.hw1, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.c = true;
        this.b.d();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.c) {
            g02.e().f(d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.b.d();
            cw3 cw3Var = new cw3(this);
            this.b = cw3Var;
            if (cw3Var.j != null) {
                g02.e().c(cw3.k, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
            } else {
                cw3Var.j = this;
            }
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.b.a(intent, i2);
        return 3;
    }
}
