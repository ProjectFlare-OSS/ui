package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class z80 implements e91, f91, g91, h91, i91, j91, k91, l91, p81, r81, t81, u81, v81, w81, x81, y81, z81, b91, c91 {
    public final int a;
    public final boolean b;
    public a91 c;
    public x13 d;
    public ArrayList e;

    public z80(int i, boolean z, a91 a91Var) {
        this.a = i;
        this.b = z;
        this.c = a91Var;
    }

    @Override // defpackage.g91
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        return d(obj, obj2, (q90) obj3, ((Number) obj4).intValue());
    }

    public final Object b(q90 q90Var, int i) {
        q90Var.O(this.a);
        e(q90Var);
        int iE = i | (q90Var.c(this) ? w22.e(2, 0) : w22.e(1, 0));
        a91 a91Var = this.c;
        z34.g(2, a91Var);
        Object objInvoke = ((e91) a91Var).invoke(q90Var, Integer.valueOf(iE));
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            x13VarM.d = new y80(2, this, z80.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }
        return objInvoke;
    }

    public final Object c(Object obj, q90 q90Var, int i) {
        q90Var.O(this.a);
        e(q90Var);
        int i2 = 1;
        int iE = q90Var.c(this) ? w22.e(2, 1) : w22.e(1, 1);
        a91 a91Var = this.c;
        z34.g(3, a91Var);
        Object objInvoke = ((f91) a91Var).invoke(obj, q90Var, Integer.valueOf(iE | i));
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            x13VarM.d = new b00(this, i, i2, obj);
        }
        return objInvoke;
    }

    public final Object d(final Object obj, final Object obj2, q90 q90Var, final int i) {
        q90Var.O(this.a);
        e(q90Var);
        int iE = q90Var.c(this) ? w22.e(2, 2) : w22.e(1, 2);
        a91 a91Var = this.c;
        z34.g(4, a91Var);
        Object objA = ((g91) a91Var).a(obj, obj2, q90Var, Integer.valueOf(iE | i));
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            x13VarM.d = new e91() { // from class: x80
                @Override // defpackage.e91
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iP = nl1.P(i) | 1;
                    this.a.d(obj, obj2, (q90) obj3, iP);
                    return y44.a;
                }
            };
        }
        return objA;
    }

    public final void e(q90 q90Var) {
        x13 x13VarR;
        if (!this.b || (x13VarR = q90Var.r()) == null) {
            return;
        }
        x13VarR.b |= 1;
        x13 x13Var = this.d;
        if (x13Var == null || !x13Var.a() || x13Var == x13VarR || um1.d(x13Var.c, x13VarR.c)) {
            this.d = x13VarR;
            return;
        }
        ArrayList arrayList = this.e;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.e = arrayList2;
            arrayList2.add(x13VarR);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            x13 x13Var2 = (x13) arrayList.get(i);
            if (x13Var2 == null || !x13Var2.a() || x13Var2 == x13VarR || um1.d(x13Var2.c, x13VarR.c)) {
                arrayList.set(i, x13VarR);
                return;
            }
        }
        arrayList.add(x13VarR);
    }

    @Override // defpackage.e91
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return b((q90) obj, ((Number) obj2).intValue());
    }

    @Override // defpackage.f91
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return c(obj, (q90) obj2, ((Number) obj3).intValue());
    }
}
