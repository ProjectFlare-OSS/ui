package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eb extends nt1 implements q81 {
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(wa1 wa1Var, sq0 sq0Var, r33 r33Var) {
        super(1);
        this.i = 8;
        this.j = r33Var;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        int i = this.i;
        z24 z24Var = z24.b;
        z24 z24Var2 = z24.a;
        int i2 = 0;
        y44 y44Var = y44.a;
        Object obj2 = this.j;
        switch (i) {
            case 0:
                fb fbVar = (fb) obj;
                eu1 eu1Var = (eu1) obj2;
                if (fbVar.n() != Integer.MAX_VALUE) {
                    if (fbVar.l().b) {
                        fbVar.y();
                    }
                    for (Map.Entry entry : fbVar.l().i.entrySet()) {
                        eu1.a(eu1Var, (vf1) entry.getKey(), ((Number) entry.getValue()).intValue(), fbVar.c());
                    }
                    yf2 yf2Var = fbVar.c().q;
                    yf2Var.getClass();
                    while (!yf2Var.equals(eu1Var.a.c())) {
                        for (vf1 vf1Var : eu1Var.b(yf2Var).keySet()) {
                            eu1.a(eu1Var, vf1Var, eu1Var.c(yf2Var, vf1Var), yf2Var);
                        }
                        yf2Var = yf2Var.q;
                        yf2Var.getClass();
                    }
                }
                return y44Var;
            case 1:
                return Boolean.valueOf(((v41) obj).f0(((k41) obj2).a));
            case 2:
                q02 q02Var = (q02) obj;
                ed edVar = ((tc) obj2).q;
                if (edVar.getInsetsListener().g.h() > 0) {
                    sb2 sb2Var = df4.a;
                    q02Var.b = true;
                    t02 t02Var = q02Var.e;
                    tt1 tt1VarA0 = t02Var.a0();
                    if (z34.r(q02Var.c, 9223372034707292159L)) {
                        q02Var.c = q74.S(tt1VarA0.o(0L));
                        q02Var.d = tt1VarA0.k();
                    }
                    t02Var.d0().G.b();
                    long jK = tt1VarA0.k();
                    lc2 lc2Var = edVar.getInsetsListener().f;
                    int i3 = (int) (jK >> 32);
                    int i4 = (int) (jK & 4294967295L);
                    for (bf4 bf4Var : df4.b) {
                        Object objG = lc2Var.g(bf4Var);
                        objG.getClass();
                        kf4 kf4Var = (kf4) objG;
                        df4.a(q02Var, ((cf4) bf4Var).c, kf4Var.h, i3, i4);
                        if (((Boolean) kf4Var.b.getValue()).booleanValue()) {
                            df4.a(q02Var, kf4Var.f, kf4Var.j, i3, i4);
                            df4.a(q02Var, kf4Var.g, kf4Var.k, i3, i4);
                        }
                        df4.a(q02Var, ((cf4) bf4Var).d, kf4Var.i, i3, i4);
                    }
                    ec2 ec2Var = edVar.getInsetsListener().h;
                    if (ec2Var.i()) {
                        oo3 oo3Var = edVar.getInsetsListener().i;
                        Object[] objArr = ec2Var.a;
                        int i5 = ec2Var.b;
                        while (i2 < i5) {
                            sc2 sc2Var = (sc2) objArr[i2];
                            sk1 sk1Var = (sk1) oo3Var.get(i2);
                            Rect rect = (Rect) sc2Var.getValue();
                            q02Var.a(sk1Var.b(), rect.left);
                            q02Var.a(sk1Var.d(), rect.top);
                            q02Var.a(sk1Var.c(), rect.right);
                            q02Var.a(sk1Var.a(), rect.bottom);
                            i2++;
                        }
                    }
                }
                return y44Var;
            case 3:
                ((v33) obj2).a = (v41) obj;
                return Boolean.TRUE;
            case 4:
                return Boolean.valueOf(((ul1) obj2).a(((of3) obj).g));
            case 5:
                return Boolean.valueOf(y25.f((of3) obj, (Resources) obj2));
            case 6:
                return new td(i2, (wp0) obj2);
            case 7:
                Throwable th = (Throwable) obj;
                gl0 gl0Var = (gl0) obj2;
                aw3 aw3Var = gl0Var.j;
                if (th != null) {
                    gl0Var.h.b(new j01(th));
                }
                if (aw3Var.a()) {
                    ((uz0) aw3Var.getValue()).close();
                }
                return y44Var;
            case 8:
                sq0 sq0Var = (sq0) obj;
                if (!sq0Var.o) {
                    return z24Var;
                }
                if (sq0Var.q != null) {
                    mk1.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                sq0Var.q = null;
                r33 r33Var = (r33) obj2;
                r33Var.a = r33Var.a;
                return z24Var2;
            case 9:
                sq0 sq0Var2 = (sq0) obj;
                if (!sq0Var2.b.o) {
                    return z24Var;
                }
                sq0 sq0Var3 = sq0Var2.q;
                if (sq0Var3 != null) {
                    eb ebVar = new eb(9, (wa1) obj2);
                    if (ebVar.invoke(sq0Var3) == z24Var2) {
                        um1.y(sq0Var3, ebVar);
                    }
                }
                sq0Var2.q = null;
                sq0Var2.p = null;
                return z24Var2;
            case 10:
                if (fb1.b.compareAndSet(false, true)) {
                    ((lx) obj2).l(y44Var);
                }
                return y44Var;
            case 11:
                ar0 ar0Var = (ar0) obj;
                mc1 mc1Var = (mc1) obj2;
                bf bfVar = mc1Var.l;
                if (mc1Var.n && mc1Var.w && bfVar != null) {
                    s15 s15VarZ = ar0Var.z();
                    long jR = s15VarZ.r();
                    s15VarZ.p().d();
                    try {
                        ((s15) ((ye2) s15VarZ.b).b).p().f(bfVar);
                        mc1Var.c(ar0Var);
                    } finally {
                        s15VarZ.p().i();
                        s15VarZ.D(jR);
                    }
                } else {
                    mc1Var.c(ar0Var);
                }
                return y44Var;
            case 12:
                ar0 ar0Var2 = (ar0) obj;
                xz xzVarP = ar0Var2.z().p();
                e91 e91Var = ((oc1) obj2).d;
                if (e91Var != null) {
                    e91Var.invoke(xzVarP, (mc1) ar0Var2.z().c);
                }
                return y44Var;
            case 13:
                File file = (File) obj;
                file.getClass();
                return new ab2(((ce0) obj2).a, file);
            case 14:
                ((wc2) obj2).b((v92) obj);
                return Boolean.TRUE;
            case 15:
                return obj == ((ec2) obj2) ? "(this)" : String.valueOf(obj);
            case 16:
                qs2 qs2Var = (qs2) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    qs2.l(qs2Var, (rs2) arrayList.get(i6), 0, 0);
                }
                return y44Var;
            case 17:
                return obj == ((mc2) obj2) ? "(this)" : String.valueOf(obj);
            default:
                dr1[] dr1VarArr = uf3.a;
                ((wf3) obj).a(sf3.a, ei4.r((String) obj2));
                return y44Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eb(int i, Object obj) {
        super(1);
        this.i = i;
        this.j = obj;
    }
}
