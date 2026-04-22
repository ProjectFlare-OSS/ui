package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gk3 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ ik3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk3(ik3 ik3Var, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = ik3Var;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        ik3 ik3Var = this.v;
        switch (i) {
            case 0:
                gk3 gk3Var = new gk3(ik3Var, ee0Var, 0);
                gk3Var.u = obj;
                return gk3Var;
            default:
                gk3 gk3Var2 = new gk3(ik3Var, ee0Var, 1);
                gk3Var2.u = obj;
                return gk3Var2;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        gh3 gh3Var = (gh3) obj;
        ee0 ee0Var = (ee0) obj2;
        switch (i) {
        }
        return ((gk3) create(gh3Var, ee0Var)).invokeSuspend(y44Var);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        int i = this.t;
        ik3 ik3Var = this.v;
        switch (i) {
            case 0:
                wx4.L(obj);
                gh3 gh3Var = (gh3) this.u;
                ik3Var.d.getClass();
                return gh3.a(gh3Var, null, e04.a(), null, 5);
            default:
                wx4.L(obj);
                gh3 gh3Var2 = (gh3) this.u;
                kx2 kx2Var = ik3Var.f;
                boolean zE = ik3Var.e(gh3Var2);
                Map mapB = gh3Var2.c;
                if (mapB != null) {
                    kx2Var.getClass();
                    z = false;
                    if (!kx2Var.f) {
                        ArrayList arrayListO = rd.o(kx2Var.a);
                        ArrayList arrayList = new ArrayList();
                        int size = arrayListO.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayListO.get(i2);
                            i2++;
                            lx2 lx2Var = (lx2) obj2;
                            ix2 ix2Var = (ix2) mapB.get(lx2Var.a);
                            gm2 gm2Var = ix2Var != null ? new gm2(lx2Var, ix2Var) : null;
                            if (gm2Var != null) {
                                arrayList.add(gm2Var);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            z = true;
                        } else {
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (i3 < size2) {
                                Object obj3 = arrayList.get(i3);
                                i3++;
                                gm2 gm2Var2 = (gm2) obj3;
                                lx2 lx2Var2 = (lx2) gm2Var2.a;
                                ix2 ix2Var2 = (ix2) gm2Var2.b;
                                boolean zD = um1.d(kx2Var.a(), lx2Var2.a);
                                int i4 = lx2Var2.b;
                                if (zD) {
                                    if (i4 != ix2Var2.a || !um1.d((String) kx2Var.d.getValue(), ix2Var2.b)) {
                                    }
                                } else if (i4 != ix2Var2.a) {
                                }
                            }
                            z = true;
                        }
                    }
                    if (z) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z = true;
                }
                boolean zD2 = ik3Var.d(gh3Var2);
                if (z) {
                    mapB = kx2Var.b(dw0.a);
                } else if (zD2) {
                    mapB = kx2Var.b(mapB);
                }
                kh3 kh3Var = z ? null : gh3Var2.a;
                if (!zE && !z) {
                    return zD2 ? gh3.a(gh3Var2, null, null, kx2Var.b(mapB), 3) : gh3Var2;
                }
                kh3 kh3VarA = ik3Var.b.a(kh3Var);
                ph3 ph3Var = ik3Var.c;
                mk5.T(wx4.e(ph3Var.e), null, new nh3(ph3Var, kh3VarA, null), 3);
                kx2Var.f = true;
                return new gh3(kh3VarA, null, mapB);
        }
    }
}
