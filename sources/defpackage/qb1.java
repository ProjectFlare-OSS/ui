package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qb1 implements Handler.Callback {
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status q = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object r = new Object();
    public static qb1 s;
    public long a;
    public boolean b;
    public nx3 c;
    public ub1 d;
    public final Context e;
    public final mb1 f;
    public final ps3 g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;
    public tz4 k;
    public final am l;
    public final am m;
    public final i43 n;
    public volatile boolean o;

    public qb1(Context context, Looper looper) {
        mb1 mb1Var = mb1.d;
        this.a = 10000L;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = null;
        this.l = new am(0);
        this.m = new am(0);
        this.o = true;
        this.e = context;
        i43 i43Var = new i43(looper, this);
        Looper.getMainLooper();
        this.n = i43Var;
        this.f = mb1Var;
        this.g = new ps3(17);
        PackageManager packageManager = context.getPackageManager();
        if (dk0.i == null) {
            dk0.i = Boolean.valueOf(z34.B() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (dk0.i.booleanValue()) {
            this.o = false;
        }
        i43Var.sendMessage(i43Var.obtainMessage(6));
    }

    public static Status d(oh ohVar, pb0 pb0Var) {
        return new Status(17, "API: " + ((String) ohVar.b.c) + " is not available on this device. Connection failed with: " + String.valueOf(pb0Var), pb0Var.h, pb0Var);
    }

    public static qb1 f(Context context) {
        qb1 qb1Var;
        HandlerThread handlerThread;
        synchronized (r) {
            if (s == null) {
                synchronized (ib1.a) {
                    try {
                        handlerThread = ib1.c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            ib1.c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = ib1.c;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = mb1.c;
                s = new qb1(applicationContext, looper);
            }
            qb1Var = s;
        }
        return qb1Var;
    }

    public final void a(tz4 tz4Var) {
        synchronized (r) {
            try {
                if (this.k != tz4Var) {
                    this.k = tz4Var;
                    this.l.clear();
                }
                this.l.addAll(tz4Var.f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        if (this.b) {
            return false;
        }
        c93 c93Var = (c93) b93.q().b;
        if (c93Var != null && !c93Var.g) {
            return false;
        }
        int i = ((SparseIntArray) this.g.b).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean c(pb0 pb0Var, int i) {
        mb1 mb1Var = this.f;
        mb1Var.getClass();
        Context context = this.e;
        if (!nl1.E(context)) {
            int i2 = pb0Var.g;
            PendingIntent activity = pb0Var.h;
            if (!((i2 == 0 || activity == null) ? false : true)) {
                activity = null;
                Intent intentA = mb1Var.a(i2, context, null);
                if (intentA != null) {
                    activity = PendingIntent.getActivity(context, 0, intentA, 201326592);
                }
            }
            if (activity != null) {
                int i3 = GoogleApiActivity.b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                mb1Var.g(context, i2, PendingIntent.getActivity(context, 0, intent, x05.a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final xz4 e(kb1 kb1Var) {
        oh ohVar = kb1Var.e;
        ConcurrentHashMap concurrentHashMap = this.j;
        xz4 xz4Var = (xz4) concurrentHashMap.get(ohVar);
        if (xz4Var == null) {
            xz4Var = new xz4(this, kb1Var);
            concurrentHashMap.put(ohVar, xz4Var);
        }
        if (xz4Var.b.requiresSignIn()) {
            this.m.add(ohVar);
        }
        xz4Var.j();
        return xz4Var;
    }

    public final void g(pb0 pb0Var, int i) {
        if (c(pb0Var, i)) {
            return;
        }
        i43 i43Var = this.n;
        i43Var.sendMessage(i43Var.obtainMessage(5, i, 0, pb0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x0321  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r14) {
        /*
            Method dump skipped, instruction units count: 1104
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb1.handleMessage(android.os.Message):boolean");
    }
}
