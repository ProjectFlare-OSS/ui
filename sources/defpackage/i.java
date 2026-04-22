package defpackage;

import android.content.Context;
import androidx.preference.Preference;
import java.util.LinkedList;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements q81 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = 0;
        switch (this.a) {
            case 0:
                r rVar = (r) this.b;
                Context context = (Context) this.c;
                Preference preference = (Preference) obj;
                preference.getClass();
                preference.e = new j(preference, rVar, context, i);
                return y44.a;
            case 1:
                bw1 bw1Var = (bw1) this.b;
                sc2 sc2Var = (sc2) this.c;
                ((tp0) obj).getClass();
                m01 m01Var = new m01(0, sc2Var);
                bw1Var.getLifecycle().a(m01Var);
                return new wd(2, bw1Var, m01Var);
            case 2:
                ((td1) this.b).c.removeCallbacks((ma) this.c);
                return y44.a;
            case 3:
                LinkedList<zk3> linkedList = (LinkedList) this.b;
                eo2 eo2Var = (eo2) this.c;
                vo2 vo2Var = (vo2) obj;
                vo2Var.setShortcuts(linkedList);
                vo2Var.getPanelShortcuts().post(new ma(27, vo2Var, eo2Var));
                return y44.a;
            case 4:
                ca0 ca0Var = (ca0) this.b;
                mc2 mc2Var = (mc2) this.c;
                ca0Var.v(obj);
                if (mc2Var != null) {
                    mc2Var.a(obj);
                }
                return y44.a;
            default:
                d23 d23Var = (d23) this.b;
                Throwable th = (Throwable) this.c;
                Throwable th2 = (Throwable) obj;
                synchronized (d23Var.c) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                sg0.f(th, th2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    d23Var.e = th;
                    zq3 zq3Var = d23Var.u;
                    z13 z13Var = z13.a;
                    zq3Var.getClass();
                    zq3Var.j(null, z13Var);
                }
                return y44.a;
        }
    }
}
