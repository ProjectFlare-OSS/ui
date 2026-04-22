package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.cw0;
import defpackage.qy4;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c33 {
    public static final WeakHashMap a = new WeakHashMap();
    public static final qy4 b = new qy4();

    public static void a(p23 p23Var) {
        h32 h32VarE;
        iq0 iq0Var;
        p23Var.getClass();
        b33 b33VarB = b();
        p23 p23VarA = b33VarB.a();
        if (p23VarA == null) {
            q23.a("Tried to end trace " + p23Var.e().c.name() + " (" + p23Var.c() + "), but there was no active trace. If this is a test, did you forget to add a TraceThreadContextElement to your CoroutineScope?");
        }
        if (p23Var != p23VarA) {
            q23.a("Tried to end trace " + p23Var.e().c.name() + " (" + p23Var.c() + "), but that trace is not the current trace. The current trace is " + ((p23VarA == null || (h32VarE = p23VarA.e()) == null || (iq0Var = h32VarE.c) == null) ? null : iq0Var.name()) + " (" + (p23VarA != null ? Integer.valueOf(p23VarA.c()) : null) + ").");
        }
        a(b33VarB, p23VarA != null ? p23VarA.d() : null);
        p23Var.a();
    }

    public static mh1 b(iq0 iq0Var, List list, boolean z) {
        q23.a("Attempted to start a trace " + iq0Var.name() + " without a parent. Did you forget to start a root trace or propagate an existing one?");
        list.getClass();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        return new mh1(iq0Var, list, uuidRandomUUID, new e33(new qd2(), new e91(), new eg2(), new o6()), 0, 0, null, z);
    }

    public static p23 c() {
        return b().a;
    }

    public static b33 b() {
        qy4 qy4Var = b;
        Object b33Var = qy4Var.get();
        if (b33Var == null) {
            b33Var = new b33(null, SystemClock.currentThreadTimeMillis(), null);
            Thread threadCurrentThread = Thread.currentThread();
            WeakHashMap weakHashMap = a;
            synchronized (weakHashMap) {
            }
            qy4Var.set(b33Var);
        }
        return (b33) b33Var;
    }

    public static p23 a(iq0 iq0Var, List list, boolean z) {
        p23 p23VarB;
        iq0Var.getClass();
        list.getClass();
        p23 p23Var = b().a;
        if (p23Var != null) {
            p23VarB = p23Var.a(iq0Var, list, z);
        } else {
            p23VarB = b(iq0Var, list, z);
        }
        a(b(), p23VarB);
        return p23VarB;
    }

    public static p23 a(b33 b33Var, p23 p23Var) {
        p23 p23Var2 = b33Var.a;
        if (p23Var2 == p23Var) {
            return p23Var;
        }
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        if (p23Var2 != null) {
            int i = defpackage.es0.d;
            p23Var2.e.addAndGet(defpackage.es0.e(as4.H(jCurrentThreadTimeMillis - b33Var.b, defpackage.gs0.MILLISECONDS)));
        }
        b33Var.b = jCurrentThreadTimeMillis;
        b33Var.a = p23Var;
        a33 a33Var = b33Var.c;
        if (a33Var == null) {
            return p23Var2;
        }
        a33Var.a = p23Var;
        return p23Var2;
    }

    public static p23 a() {
        p23 p23Var = b().a;
        if (p23Var != null) {
            return p23Var;
        }
        mh1 mh1VarB = b(iq0.CUI_NAME_UNKNOWN, cw0.a, true);
        a(b(), mh1VarB);
        return mh1VarB;
    }
}
