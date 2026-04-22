package defpackage;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xw0 implements Runnable {
    public static final String c = g02.g("EnqueueRunnable");
    public final zf4 a;
    public final ly2 b = new ly2(3);

    public xw0(zf4 zf4Var) {
        this.a = zf4Var;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(defpackage.zf4 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xw0.a(zf4):boolean");
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        ly2 ly2Var = this.b;
        zf4 zf4Var = this.a;
        ig4 ig4Var = zf4Var.a;
        try {
            HashSet hashSet = new HashSet();
            hashSet.addAll(zf4Var.c);
            HashSet hashSetA = zf4.a(zf4Var);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(zf4Var.c);
                    z = false;
                    break;
                } else if (hashSetA.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + zf4Var + ")");
            }
            WorkDatabase workDatabase = ig4Var.c;
            workDatabase.c();
            try {
                boolean zA = a(zf4Var);
                workDatabase.q();
                if (zA) {
                    am2.a(ig4Var.a, RescheduleReceiver.class, true);
                    kd3.a(ig4Var.b, ig4Var.c, ig4Var.e);
                }
                ly2Var.z(ly2.e);
            } finally {
                workDatabase.h();
            }
        } catch (Throwable th) {
            ly2Var.z(new rk2(th));
        }
    }
}
