package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class lz extends mz {
    public final /* synthetic */ int b;
    public final /* synthetic */ ig4 c;

    public /* synthetic */ lz(ig4 ig4Var, int i) {
        this.b = i;
        this.c = ig4Var;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.mz
    public final void b() {
        int i = this.b;
        int i2 = 0;
        ig4 ig4Var = this.c;
        switch (i) {
            case 0:
                WorkDatabase workDatabase = ig4Var.c;
                workDatabase.c();
                try {
                    ArrayList arrayListK = workDatabase.w().k();
                    int size = arrayListK.size();
                    while (i2 < size) {
                        Object obj = arrayListK.get(i2);
                        i2++;
                        mz.a(ig4Var, (String) obj);
                    }
                    workDatabase.q();
                    workDatabase.h();
                    kd3.a(ig4Var.b, ig4Var.c, ig4Var.e);
                    return;
                } catch (Throwable th) {
                    workDatabase.h();
                    throw th;
                }
            default:
                WorkDatabase workDatabase2 = ig4Var.c;
                workDatabase2.c();
                try {
                    ArrayList arrayListJ = workDatabase2.w().j();
                    int size2 = arrayListJ.size();
                    while (i2 < size2) {
                        Object obj2 = arrayListJ.get(i2);
                        i2++;
                        mz.a(ig4Var, (String) obj2);
                    }
                    workDatabase2.q();
                    workDatabase2.h();
                    return;
                } catch (Throwable th2) {
                    workDatabase2.h();
                    throw th2;
                }
        }
    }
}
