package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kd3 {
    public static final String a = g02.g("Schedulers");

    public static void a(li3 li3Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        l35 l35VarW = workDatabase.w();
        workDatabase.c();
        try {
            ArrayList arrayListF = l35VarW.f(li3Var.c);
            ArrayList arrayListE = l35VarW.e();
            if (arrayListF.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int size = arrayListF.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListF.get(i);
                    i++;
                    l35VarW.n(jCurrentTimeMillis, ((og4) obj).a);
                }
            }
            workDatabase.q();
            workDatabase.h();
            if (arrayListF.size() > 0) {
                og4[] og4VarArr = (og4[]) arrayListF.toArray(new og4[arrayListF.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    id3 id3Var = (id3) it.next();
                    if (id3Var.a()) {
                        id3Var.e(og4VarArr);
                    }
                }
            }
            if (arrayListE.size() > 0) {
                og4[] og4VarArr2 = (og4[]) arrayListE.toArray(new og4[arrayListE.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    id3 id3Var2 = (id3) it2.next();
                    if (!id3Var2.a()) {
                        id3Var2.e(og4VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.h();
            throw th;
        }
    }
}
