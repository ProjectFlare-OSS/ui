package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class do1 {
    public static final /* synthetic */ dr1[] d;
    public final String a;
    public final ThreadLocal b;
    public final kk0 c;

    static {
        fy2 fy2Var = new fy2(az.NO_RECEIVER, do1.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        x33.a.getClass();
        d = new dr1[]{fy2Var};
    }

    public do1(Context context, String str) {
        bv2 bv2Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final int i = 0;
        vm2 vm2Var = new vm2(9, new q81(this) { // from class: co1
            public final /* synthetic */ do1 b;

            {
                this.b = this;
            }

            @Override // defpackage.q81
            public final Object invoke(Object obj) {
                int i2 = i;
                do1 do1Var = this.b;
                switch (i2) {
                    case 0:
                        pf0 pf0Var = (pf0) obj;
                        pf0Var.getClass();
                        Log.w(x33.a(do1.class).c(), "CorruptionException in " + do1Var.a + " DataStore running in process " + Process.myPid(), pf0Var);
                        return new hc2(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = do1Var.a;
                        LinkedHashSet linkedHashSet = ak3.a;
                        linkedHashSet.getClass();
                        return ei4.r(new yj3(context2, str2, bk3.a, new fl(linkedHashSet, null, 12), new zj3(3, null)));
                }
            }
        });
        final int i2 = 1;
        q81 q81Var = new q81(this) { // from class: co1
            public final /* synthetic */ do1 b;

            {
                this.b = this;
            }

            @Override // defpackage.q81
            public final Object invoke(Object obj) {
                int i22 = i2;
                do1 do1Var = this.b;
                switch (i22) {
                    case 0:
                        pf0 pf0Var = (pf0) obj;
                        pf0Var.getClass();
                        Log.w(x33.a(do1.class).c(), "CorruptionException in " + do1Var.a + " DataStore running in process " + Process.myPid(), pf0Var);
                        return new hc2(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = do1Var.a;
                        LinkedHashSet linkedHashSet = ak3.a;
                        linkedHashSet.getClass();
                        return ei4.r(new yj3(context2, str2, bk3.a, new fl(linkedHashSet, null, 12), new zj3(3, null)));
                }
            }
        };
        nm0 nm0Var = pp0.a;
        ce0 ce0VarE = wx4.e(am0.c.plus(rj2.a()));
        cv2 cv2Var = new cv2(str, vm2Var, q81Var, ce0VarE);
        d[0].getClass();
        bv2 bv2Var2 = (bv2) cv2Var.c;
        if (bv2Var2 == null) {
            synchronized (cv2Var.b) {
                try {
                    if (((bv2) cv2Var.c) == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        List list = (List) q81Var.invoke(applicationContext);
                        wc wcVar = new wc(6, applicationContext, cv2Var);
                        list.getClass();
                        cv2Var.c = new bv2(new bv2(new gl0(new rz0(ke1.q, yc.o, new q(11, wcVar)), ei4.r(new i5(list, null, 10)), vm2Var, ce0VarE)));
                    }
                    bv2Var = (bv2) cv2Var.c;
                    bv2Var.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            bv2Var2 = bv2Var;
        }
        this.c = bv2Var2;
    }
}
