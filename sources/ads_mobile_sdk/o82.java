package ads_mobile_sdk;

import defpackage.as4;
import defpackage.mr4;
import defpackage.ru4;
import defpackage.tu4;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o82 extends p23 {
    public final n82 g;
    public final mr4 h;
    public final tu4 i;
    public o82 j;
    public final h32 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o82(iq0 iq0Var, List list, UUID uuid, e33 e33Var, n82 n82Var, mr4 mr4Var, tu4 tu4Var, int i, p23 p23Var, int i2, Boolean bool, boolean z) {
        super(iq0Var, e33Var, uuid, p23Var, System.currentTimeMillis(), z);
        mr4Var.getClass();
        this.g = n82Var;
        this.h = mr4Var;
        this.i = tu4Var;
        int iC = p23Var != null ? p23Var.c() : -1;
        long jF = f();
        long jF2 = f() - defpackage.dk0.n;
        long jF3 = defpackage.dk0.o < 0 ? -1L : f() - defpackage.dk0.o;
        ru4 ru4VarA = qu1.a();
        Integer numValueOf = ru4VarA != null ? Integer.valueOf(((eu1) ru4VarA).a()) : null;
        ru4 ru4VarA2 = qu1.a();
        this.k = new h32(i2, e33Var, iq0Var, list, uuid, iC, i, jF, jF2, jF3, z, bool, numValueOf, ru4VarA2 != null ? Integer.valueOf(((eu1) ru4VarA2).b()) : null, 536868864);
    }

    @Override // ads_mobile_sdk.p23
    public final void a() {
        h32[] h32VarArr;
        super.a();
        h32 h32Var = this.k;
        if (h32Var.a == 0) {
            tu4 tu4Var = this.i;
            UUID uuid = h32Var.e;
            o82 o82Var = (o82) this.g.a.get();
            if (o82Var == null) {
                h32VarArr = new h32[0];
            } else {
                h32[] h32VarArr2 = new h32[o82Var.k.a + 1];
                while (o82Var != null) {
                    h32 h32Var2 = o82Var.k;
                    h32VarArr2[h32Var2.a] = h32Var2;
                    o82Var = o82Var.j;
                }
                h32VarArr = (h32[]) defpackage.bm.g0(h32VarArr2).toArray(new h32[0]);
            }
            i33 i33Var = new i33(uuid, h32VarArr);
            w23 w23Var = (w23) tu4Var;
            w23Var.getClass();
            if (!w23Var.k) {
                ArrayList arrayList = new ArrayList();
                for (h32 h32Var3 : h32VarArr) {
                    Boolean bool = (Boolean) w23Var.o.get(String.valueOf(h32Var3.c.getNumber()));
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(h32Var3);
                    }
                }
                i33Var = !arrayList.isEmpty() ? new i33(i33Var.a, (h32[]) arrayList.toArray(new h32[0])) : null;
            }
            if (i33Var != null) {
                w23Var.d.a(i33Var);
                if (w23Var.n) {
                    for (h32 h32Var4 : i33Var.b) {
                        Throwable th = h32Var4.o;
                        if (th == null) {
                            th = h32Var4.n;
                        }
                        Throwable th2 = th;
                        if (th2 != null) {
                            w23Var.e.a(new gh0(th2, h32Var4.c.name(), h32Var4.b, true, h32Var4.h));
                        }
                    }
                }
            }
        }
    }

    @Override // ads_mobile_sdk.p23
    public final h32 e() {
        return this.k;
    }

    @Override // ads_mobile_sdk.p23
    public final void h() {
        h32 h32Var = this.k;
        int i = defpackage.es0.d;
        this.h.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        defpackage.gs0 gs0Var = defpackage.gs0.MILLISECONDS;
        h32Var.p = defpackage.es0.g(as4.H(jCurrentTimeMillis, gs0Var), as4.H(this.c, gs0Var));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ o82(iq0 iq0Var, List list, UUID uuid, e33 e33Var, n82 n82Var, mr4 mr4Var, tu4 tu4Var, int i, p23 p23Var, boolean z, int i2) {
        p23 p23Var2 = (i2 & 256) != 0 ? null : p23Var;
        int i3 = (i2 & 512) != 0 ? -1 : 0;
        ru4 ru4VarA = qu1.a();
        this(iq0Var, list, uuid, e33Var, n82Var, mr4Var, tu4Var, i, p23Var2, i3, ru4VarA != null ? Boolean.valueOf(((eu1) ru4VarA).c()) : null, z);
    }

    @Override // ads_mobile_sdk.p23
    public final p23 a(iq0 iq0Var, List list, boolean z) {
        iq0Var.getClass();
        list.getClass();
        h32 h32Var = this.k;
        o82 o82Var = new o82(iq0Var, list, h32Var.e, this.a, this.g, this.h, this.i, h32Var.g + 1, this, z, 1536);
        o82Var.k.x = this.k.x;
        n82 n82Var = this.g;
        n82Var.getClass();
        while (true) {
            Object obj = n82Var.a.get();
            obj.getClass();
            o82 o82Var2 = (o82) obj;
            o82Var.a(o82Var2.k.a + 1, o82Var2);
            AtomicReference atomicReference = n82Var.a;
            while (!atomicReference.compareAndSet(o82Var2, o82Var)) {
                if (atomicReference.get() != o82Var2) {
                    break;
                }
            }
            return o82Var;
        }
    }

    public final void a(int i, o82 o82Var) {
        o82Var.getClass();
        boolean z = b().get();
        h32 h32Var = this.k;
        if (z) {
            q23.a("This trace " + h32Var.c.name() + " has already finished");
            return;
        }
        h32Var.a = i;
        this.j = o82Var;
    }
}
