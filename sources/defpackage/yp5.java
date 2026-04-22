package defpackage;

import android.content.ComponentName;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yp5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public yp5(yq5 yq5Var, to5 to5Var) {
        this.a = 0;
        this.b = to5Var;
        Objects.requireNonNull(yq5Var);
        this.c = yq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yq5 yq5Var = (yq5) this.c;
                yd5 yd5Var = yq5Var.e;
                ji5 ji5Var = (ji5) yq5Var.b;
                if (yd5Var == null) {
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.g.b("Failed to send current screen to service");
                    return;
                }
                try {
                    to5 to5Var = (to5) this.b;
                    if (to5Var == null) {
                        yd5Var.j(0L, null, null, ji5Var.a.getPackageName());
                    } else {
                        yd5Var.j(to5Var.c, to5Var.a, to5Var.b, ji5Var.a.getPackageName());
                    }
                    yq5Var.C();
                    return;
                } catch (RemoteException e) {
                    if5 if5Var2 = ji5Var.f;
                    ji5.l(if5Var2);
                    if5Var2.g.c(e, "Failed to send current screen to the service");
                    return;
                }
            case 1:
                ((tq5) this.c).c.A((ComponentName) this.b);
                return;
            case 2:
                tq5 tq5Var = (tq5) this.c;
                synchronized (tq5Var) {
                    try {
                        tq5Var.a = false;
                        yq5 yq5Var2 = tq5Var.c;
                        if (!yq5Var2.G()) {
                            if5 if5Var3 = ((ji5) yq5Var2.b).f;
                            ji5.l(if5Var3);
                            if5Var3.n.b("Connected to remote service");
                            yd5 yd5Var2 = (yd5) this.b;
                            yq5Var2.p();
                            n95.j(yd5Var2);
                            yq5Var2.e = yd5Var2;
                            yq5Var2.C();
                            yq5Var2.E();
                        }
                    } finally {
                    }
                    break;
                }
                yq5 yq5Var3 = ((tq5) this.c).c;
                ScheduledExecutorService scheduledExecutorService = yq5Var3.h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                    yq5Var3.h = null;
                    return;
                }
                return;
            case 3:
                ut5 ut5Var = (ut5) this.b;
                ut5Var.B();
                Runnable runnable = (Runnable) this.c;
                ut5Var.b().p();
                if (ut5Var.p == null) {
                    ut5Var.p = new ArrayList();
                }
                ut5Var.p.add(runnable);
                ut5Var.q();
                return;
            case 4:
                bg5 bg5Var = (bg5) this.c;
                try {
                    gx3 gx3VarThen = ((du3) bg5Var.c).then(((gx3) this.b).g());
                    if (gx3VarThen == null) {
                        ((ey5) bg5Var.d).o(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    fp0 fp0Var = ix3.b;
                    gx3VarThen.c(fp0Var, bg5Var);
                    gx3VarThen.b(fp0Var, bg5Var);
                    gx3VarThen.a(fp0Var, bg5Var);
                    return;
                } catch (CancellationException unused) {
                    bg5Var.b();
                    return;
                } catch (kb3 e2) {
                    if (e2.getCause() instanceof Exception) {
                        bg5Var.c((Exception) e2.getCause());
                        return;
                    } else {
                        ((ey5) bg5Var.d).o(e2);
                        return;
                    }
                } catch (Exception e3) {
                    ((ey5) bg5Var.d).o(e3);
                    return;
                }
            default:
                ((g7) this.b).j(((td5) this.c).a());
                return;
        }
    }

    public /* synthetic */ yp5(g7 g7Var, td5 td5Var) {
        this.a = 5;
        this.b = g7Var;
        this.c = td5Var;
    }

    public yp5(la5 la5Var, ut5 ut5Var, Runnable runnable) {
        this.a = 3;
        this.b = ut5Var;
        this.c = runnable;
    }

    public /* synthetic */ yp5(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj2;
        this.c = obj;
    }
}
