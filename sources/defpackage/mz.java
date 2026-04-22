package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mz implements Runnable {
    public final ly2 a = new ly2(3);

    public static void a(ig4 ig4Var, String str) {
        WorkDatabase workDatabase = ig4Var.c;
        l35 l35VarW = workDatabase.w();
        xg0 xg0VarR = workDatabase.r();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            int i = l35VarW.i(str2);
            if (i != 3 && i != 4) {
                l35VarW.s(6, str2);
            }
            linkedList.addAll(xg0VarR.F(str2));
        }
        qx2 qx2Var = ig4Var.f;
        synchronized (qx2Var.k) {
            try {
                g02.e().b(qx2.l, "Processor cancelling " + str, new Throwable[0]);
                qx2Var.i.add(str);
                ug4 ug4Var = (ug4) qx2Var.f.remove(str);
                boolean z = ug4Var != null;
                if (ug4Var == null) {
                    ug4Var = (ug4) qx2Var.g.remove(str);
                }
                qx2.c(str, ug4Var);
                if (z) {
                    qx2Var.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = ig4Var.e.iterator();
        while (it.hasNext()) {
            ((id3) it.next()).c(str);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        ly2 ly2Var = this.a;
        try {
            b();
            ly2Var.z(ly2.e);
        } catch (Throwable th) {
            ly2Var.z(new rk2(th));
        }
    }
}
