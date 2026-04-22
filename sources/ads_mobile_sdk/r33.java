package ads_mobile_sdk;

import defpackage.ki4;
import defpackage.mk5;
import defpackage.n95;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r33 {
    public static final r33 a = new r33();

    public static void a(ip0 ip0Var, boolean z) {
        String strC;
        ip0Var.getClass();
        if (ip0Var instanceof mp0) {
            strC = ((mp0) ip0Var).c();
        } else if (ip0Var instanceof jp0) {
            jp0 jp0Var = (jp0) ip0Var;
            String strD = jp0Var.d();
            strC = strD == null ? jp0Var.c().getClass().getName() : strD;
        } else if (ip0Var instanceof rp0) {
            strC = "WebView destroyed when method invoked.";
        } else if (ip0Var instanceof qp0) {
            qp0 qp0Var = (qp0) ip0Var;
            strC = qp0Var.d() + ": " + qp0Var.c() + " on url: " + qp0Var.e();
        } else if (ip0Var instanceof lp0) {
            lp0 lp0Var = (lp0) ip0Var;
            strC = Integer.valueOf(lp0Var.c().k) + ": " + lp0Var.c().l;
        } else if (ip0Var instanceof kp0) {
            kp0 kp0Var = (kp0) ip0Var;
            strC = "Code: " + kp0Var.c().b() + ", Message: " + kp0Var.c().c();
        } else if (ip0Var instanceof np0) {
            strC = ((np0) ip0Var).c();
        } else {
            if (!(ip0Var instanceof pp0)) {
                ki4.a();
                return;
            }
            strC = ((pp0) ip0Var).c();
        }
        a(false, strC, ip0Var.b(), z);
    }

    public static void b(Exception exc) {
        exc.getClass();
        a(true, null, exc, false);
    }

    public static void a(String str) {
        str.getClass();
        p23 p23VarA = c33.a();
        p23VarA.e().m = false;
        p23VarA.e().s.add(str);
    }

    public static defpackage.ep1 a(defpackage.kf0 kf0Var, defpackage.e91 e91Var) {
        kf0Var.getClass();
        e91Var.getClass();
        return mk5.T(kf0Var, defpackage.zv0.a, new q33(e91Var, null), 2);
    }

    public static void a(Exception exc) {
        List list = n95.a(exc, exc).s;
        String message = exc.getMessage();
        if (message == null) {
            message = exc.getClass().getName();
        }
        list.add(message);
    }

    public static void a(String str, Exception exc, int i) {
        if ((i & 2) != 0) {
            exc = null;
        }
        str.getClass();
        a(true, str, exc, false);
    }

    public static void a(boolean z, String str, Throwable th, boolean z2) {
        p23 p23VarA;
        if (z2) {
            p23VarA = c33.b().a;
            if (p23VarA == null) {
                return;
            }
        } else {
            p23VarA = c33.a();
        }
        if (str != null) {
            p23VarA.e().s.add(str);
        }
        p23VarA.e().m = false;
        if (th != null) {
            if (z) {
                p23VarA.a(th);
            } else {
                p23VarA.b(th);
            }
        }
    }
}
