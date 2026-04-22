package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nc2 {
    public static final nc2 b;
    public final AtomicReference a = new AtomicReference(new vg3(new o14(25)));

    static {
        try {
            nc2 nc2Var = new nc2();
            nc2Var.d(new xr1(fv1.class, new ms1(17)));
            b = nc2Var;
        } catch (Exception e) {
            zz0.q(e);
        }
    }

    public final jw a(ky2 ky2Var) throws GeneralSecurityException {
        vg3 vg3Var = (vg3) this.a.get();
        vg3Var.getClass();
        tg3 tg3Var = new tg3(ky2Var.getClass(), ky2Var.b);
        HashMap map = vg3Var.b;
        if (map.containsKey(tg3Var)) {
            return ((sr1) map.get(tg3Var)).b.f(ky2Var);
        }
        tk3.j(tg3Var, " available", "No Key Parser for requested key type ");
        return null;
    }

    public final sp2 b(ly2 ly2Var) throws GeneralSecurityException {
        vg3 vg3Var = (vg3) this.a.get();
        vg3Var.getClass();
        tg3 tg3Var = new tg3(ly2.class, (my) ly2Var.b);
        HashMap map = vg3Var.d;
        if (map.containsKey(tg3Var)) {
            return ((tp2) map.get(tg3Var)).b.a(ly2Var);
        }
        tk3.j(tg3Var, " available", "No Parameters Parser for requested key type ");
        return null;
    }

    public final synchronized void c(sr1 sr1Var) {
        o14 o14Var = new o14((vg3) this.a.get());
        sr1Var.getClass();
        tg3 tg3Var = new tg3(ky2.class, sr1Var.a);
        HashMap map = (HashMap) o14Var.c;
        if (map.containsKey(tg3Var)) {
            sr1 sr1Var2 = (sr1) map.get(tg3Var);
            if (!sr1Var2.equals(sr1Var) || sr1Var != sr1Var2) {
                ms1.l(tg3Var, "Attempt to register non-equal parser for already existing object of type: ");
            }
        } else {
            map.put(tg3Var, sr1Var);
        }
        this.a.set(new vg3(o14Var));
    }

    public final synchronized void d(xr1 xr1Var) {
        o14 o14Var = new o14((vg3) this.a.get());
        ug3 ug3Var = new ug3(xr1Var.a, ky2.class);
        HashMap map = (HashMap) o14Var.b;
        if (map.containsKey(ug3Var)) {
            xr1 xr1Var2 = (xr1) map.get(ug3Var);
            if (!xr1Var2.equals(xr1Var) || xr1Var != xr1Var2) {
                ms1.l(ug3Var, "Attempt to register non-equal serializer for already existing object of type: ");
            }
        } else {
            map.put(ug3Var, xr1Var);
        }
        this.a.set(new vg3(o14Var));
    }

    public final synchronized void e(tp2 tp2Var) {
        o14 o14Var = new o14((vg3) this.a.get());
        tp2Var.getClass();
        tg3 tg3Var = new tg3(ly2.class, tp2Var.a);
        HashMap map = (HashMap) o14Var.e;
        if (map.containsKey(tg3Var)) {
            tp2 tp2Var2 = (tp2) map.get(tg3Var);
            if (!tp2Var2.equals(tp2Var) || tp2Var != tp2Var2) {
                ms1.l(tg3Var, "Attempt to register non-equal parser for already existing object of type: ");
            }
        } else {
            map.put(tg3Var, tp2Var);
        }
        this.a.set(new vg3(o14Var));
    }

    public final synchronized void f(vp2 vp2Var) {
        o14 o14Var = new o14((vg3) this.a.get());
        ug3 ug3Var = new ug3(vp2Var.a, ly2.class);
        HashMap map = (HashMap) o14Var.d;
        if (map.containsKey(ug3Var)) {
            vp2 vp2Var2 = (vp2) map.get(ug3Var);
            if (!vp2Var2.equals(vp2Var) || vp2Var != vp2Var2) {
                ms1.l(ug3Var, "Attempt to register non-equal serializer for already existing object of type: ");
            }
        } else {
            map.put(ug3Var, vp2Var);
        }
        this.a.set(new vg3(o14Var));
    }

    public final rg3 g(jw jwVar) throws GeneralSecurityException {
        vg3 vg3Var = (vg3) this.a.get();
        vg3Var.getClass();
        ug3 ug3Var = new ug3(jwVar.getClass(), ky2.class);
        HashMap map = vg3Var.a;
        if (map.containsKey(ug3Var)) {
            return ((xr1) map.get(ug3Var)).b.b(jwVar);
        }
        tk3.j(ug3Var, " available", "No Key serializer for ");
        return null;
    }
}
