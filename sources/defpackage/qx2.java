package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qx2 implements wx0 {
    public static final String l = g02.g("Processor");
    public final Context b;
    public final li3 c;
    public final x24 d;
    public final WorkDatabase e;
    public final List h;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();

    public qx2(Context context, li3 li3Var, x24 x24Var, WorkDatabase workDatabase, List list) {
        this.b = context;
        this.c = li3Var;
        this.d = x24Var;
        this.e = workDatabase;
        this.h = list;
    }

    public static boolean c(String str, ug4 ug4Var) {
        boolean zIsDone;
        if (ug4Var == null) {
            g02.e().b(l, s82.p("WorkerWrapper could not be found for ", str), new Throwable[0]);
            return false;
        }
        ug4Var.r = true;
        ug4Var.h();
        my1 my1Var = ug4Var.q;
        if (my1Var != null) {
            zIsDone = my1Var.isDone();
            ug4Var.q.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = ug4Var.e;
        if (listenableWorker == null || zIsDone) {
            g02.e().b(ug4.s, "WorkSpec " + ug4Var.d + " is already done. Not interrupting.", new Throwable[0]);
        } else {
            listenableWorker.e();
        }
        g02.e().b(l, s82.p("WorkerWrapper interrupted for ", str), new Throwable[0]);
        return true;
    }

    public final void a(wx0 wx0Var) {
        synchronized (this.k) {
            this.j.add(wx0Var);
        }
    }

    @Override // defpackage.wx0
    public final void b(String str, boolean z) {
        synchronized (this.k) {
            try {
                this.g.remove(str);
                int i = 0;
                g02.e().b(l, qx2.class.getSimpleName() + " " + str + " executed; reschedule = " + z, new Throwable[0]);
                ArrayList arrayList = this.j;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((wx0) obj).b(str, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(String str) {
        boolean z;
        synchronized (this.k) {
            try {
                z = this.g.containsKey(str) || this.f.containsKey(str);
            } finally {
            }
        }
        return z;
    }

    public final void e(wx0 wx0Var) {
        synchronized (this.k) {
            this.j.remove(wx0Var);
        }
    }

    public final void f(String str, h61 h61Var) {
        synchronized (this.k) {
            try {
                g02.e().f(l, "Moving WorkSpec (" + str + ") to the foreground", new Throwable[0]);
                ug4 ug4Var = (ug4) this.g.remove(str);
                if (ug4Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockA = mc4.a(this.b, "ProcessorForegroundLck");
                        this.a = wakeLockA;
                        wakeLockA.acquire();
                    }
                    this.f.put(str, ug4Var);
                    Intent intentC = hw3.c(this.b, str, h61Var);
                    Context context = this.b;
                    if (Build.VERSION.SDK_INT >= 26) {
                        hh.t(context, intentC);
                    } else {
                        context.startService(intentC);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(String str, p14 p14Var) {
        synchronized (this.k) {
            try {
                if (d(str)) {
                    g02.e().b(l, "Work " + str + " is already enqueued for processing", new Throwable[0]);
                    return false;
                }
                Context context = this.b;
                li3 li3Var = this.c;
                x24 x24Var = this.d;
                WorkDatabase workDatabase = this.e;
                Context applicationContext = context.getApplicationContext();
                List list = this.h;
                ug4 ug4Var = new ug4();
                ug4Var.g = new ny1();
                bi3 bi3Var = new bi3();
                ug4Var.p = bi3Var;
                ug4Var.q = null;
                ug4Var.a = applicationContext;
                ug4Var.f = x24Var;
                ug4Var.i = this;
                ug4Var.b = str;
                ug4Var.c = list;
                ug4Var.e = null;
                ug4Var.h = li3Var;
                ug4Var.j = workDatabase;
                ug4Var.k = workDatabase.w();
                ug4Var.l = workDatabase.r();
                ug4Var.m = workDatabase.x();
                rc0 rc0Var = new rc0(3);
                rc0Var.b = this;
                rc0Var.c = str;
                rc0Var.d = bi3Var;
                bi3Var.a(rc0Var, (jg4) this.d.d);
                this.g.put(str, ug4Var);
                ((pg3) this.d.b).execute(ug4Var);
                g02.e().b(l, s82.y(qx2.class.getSimpleName(), ": processing ", str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        synchronized (this.k) {
            try {
                if (this.f.isEmpty()) {
                    Context context = this.b;
                    String str = hw3.j;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.b.startService(intent);
                    } catch (Throwable th) {
                        g02.e().c(l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean i(String str) {
        boolean zC;
        synchronized (this.k) {
            g02.e().b(l, "Processor stopping foreground work " + str, new Throwable[0]);
            zC = c(str, (ug4) this.f.remove(str));
        }
        return zC;
    }

    public final boolean j(String str) {
        boolean zC;
        synchronized (this.k) {
            g02.e().b(l, "Processor stopping background work " + str, new Throwable[0]);
            zC = c(str, (ug4) this.g.remove(str));
        }
        return zC;
    }
}
