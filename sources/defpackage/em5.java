package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class em5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ do5 c;

    public em5(do5 do5Var, long j, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = j;
                Objects.requireNonNull(do5Var);
                this.c = do5Var;
                break;
            default:
                this.b = j;
                Objects.requireNonNull(do5Var);
                this.c = do5Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        long j = this.b;
        do5 do5Var = this.c;
        switch (i) {
            case 0:
                ji5 ji5Var = (ji5) do5Var.b;
                ug5 ug5Var = ji5Var.e;
                ji5.j(ug5Var);
                ug5Var.l.b(j);
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.n.c(Long.valueOf(j), "Session timeout duration set");
                break;
            default:
                do5Var.p();
                do5Var.q();
                ji5 ji5Var2 = (ji5) do5Var.b;
                if5 if5Var2 = ji5Var2.f;
                ji5.l(if5Var2);
                if5Var2.n.b("Resetting analytics data (FE)");
                cs5 cs5Var = ji5Var2.h;
                ji5.k(cs5Var);
                cs5Var.p();
                zr5 zr5Var = cs5Var.g;
                zr5Var.c.c();
                ((ji5) zr5Var.d.b).k.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                zr5Var.a = jElapsedRealtime;
                zr5Var.b = jElapsedRealtime;
                ji5Var2.q().u();
                boolean z = !ji5Var2.d();
                ug5 ug5Var2 = ji5Var2.e;
                ji5.j(ug5Var2);
                ug5Var2.g.b(j);
                ji5 ji5Var3 = (ji5) ug5Var2.b;
                ug5 ug5Var3 = ji5Var3.e;
                ji5.j(ug5Var3);
                if (!TextUtils.isEmpty(ug5Var3.w.b())) {
                    ug5Var2.w.c(null);
                }
                ug5Var2.q.b(0L);
                ug5Var2.r.b(0L);
                if (!ji5Var3.d.C()) {
                    ug5Var2.y(z);
                }
                ug5Var2.x.c(null);
                ug5Var2.y.b(0L);
                ug5Var2.z.l(null);
                yq5 yq5VarO = ji5Var2.o();
                yq5VarO.p();
                yq5VarO.q();
                aw5 aw5VarF = yq5VarO.F(false);
                yq5VarO.B();
                ((ji5) yq5VarO.b).n().t();
                yq5VarO.D(new qp5(yq5VarO, aw5VarF, 0));
                ji5.k(cs5Var);
                cs5Var.f.b();
                do5Var.t = z;
                ji5Var2.o().t(new AtomicReference());
                break;
        }
    }
}
