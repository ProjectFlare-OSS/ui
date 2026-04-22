package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b10 extends od4 {
    public final ArrayList k;
    public int l;

    public b10(ad0 ad0Var, int i) {
        ad0 ad0Var2;
        super(ad0Var);
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i;
        ad0 ad0Var3 = this.b;
        ad0 ad0VarK = ad0Var3.k(i);
        while (true) {
            ad0Var2 = ad0Var3;
            ad0Var3 = ad0VarK;
            if (ad0Var3 == null) {
                break;
            } else {
                ad0VarK = ad0Var3.k(this.f);
            }
        }
        this.b = ad0Var2;
        int i2 = this.f;
        arrayList.add(i2 == 0 ? ad0Var2.d : i2 == 1 ? ad0Var2.e : null);
        ad0 ad0VarJ = ad0Var2.j(this.f);
        while (ad0VarJ != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? ad0VarJ.d : i3 == 1 ? ad0VarJ.e : null);
            ad0VarJ = ad0VarJ.j(this.f);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            od4 od4Var = (od4) obj;
            int i5 = this.f;
            if (i5 == 0) {
                od4Var.b.b = this;
            } else if (i5 == 1) {
                od4Var.b.c = this;
            }
        }
        if (this.f == 0 && ((bd0) this.b.S).u0 && arrayList.size() > 1) {
            this.b = ((od4) arrayList.get(arrayList.size() - 1)).b;
        }
        int i6 = this.f;
        ad0 ad0Var4 = this.b;
        this.l = i6 == 0 ? ad0Var4.h0 : ad0Var4.i0;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // defpackage.zn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.zn0 r28) {
        /*
            Method dump skipped, instruction units count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b10.a(zn0):void");
    }

    @Override // defpackage.od4
    public final void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((od4) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        ad0 ad0Var = ((od4) arrayList.get(0)).b;
        ad0 ad0Var2 = ((od4) arrayList.get(size2 - 1)).b;
        int i2 = this.f;
        do0 do0Var = this.i;
        do0 do0Var2 = this.h;
        if (i2 == 0) {
            ic0 ic0Var = ad0Var.H;
            ic0 ic0Var2 = ad0Var2.J;
            do0 do0VarI = od4.i(ic0Var, 0);
            int iD = ic0Var.d();
            ad0 ad0VarM = m();
            if (ad0VarM != null) {
                iD = ad0VarM.H.d();
            }
            if (do0VarI != null) {
                od4.b(do0Var2, do0VarI, iD);
            }
            do0 do0VarI2 = od4.i(ic0Var2, 0);
            int iD2 = ic0Var2.d();
            ad0 ad0VarN = n();
            if (ad0VarN != null) {
                iD2 = ad0VarN.J.d();
            }
            if (do0VarI2 != null) {
                od4.b(do0Var, do0VarI2, -iD2);
            }
        } else {
            ic0 ic0Var3 = ad0Var.I;
            ic0 ic0Var4 = ad0Var2.K;
            do0 do0VarI3 = od4.i(ic0Var3, 1);
            int iD3 = ic0Var3.d();
            ad0 ad0VarM2 = m();
            if (ad0VarM2 != null) {
                iD3 = ad0VarM2.I.d();
            }
            if (do0VarI3 != null) {
                od4.b(do0Var2, do0VarI3, iD3);
            }
            do0 do0VarI4 = od4.i(ic0Var4, 1);
            int iD4 = ic0Var4.d();
            ad0 ad0VarN2 = n();
            if (ad0VarN2 != null) {
                iD4 = ad0VarN2.K.d();
            }
            if (do0VarI4 != null) {
                od4.b(do0Var, do0VarI4, -iD4);
            }
        }
        do0Var2.a = this;
        do0Var.a = this;
    }

    @Override // defpackage.od4
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((od4) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // defpackage.od4
    public final void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((od4) obj).f();
        }
    }

    @Override // defpackage.od4
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            od4 od4Var = (od4) arrayList.get(i);
            j = ((long) od4Var.i.f) + od4Var.j() + j + ((long) od4Var.h.f);
        }
        return j;
    }

    @Override // defpackage.od4
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((od4) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final ad0 m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            ad0 ad0Var = ((od4) arrayList.get(i)).b;
            if (ad0Var.f0 != 8) {
                return ad0Var;
            }
            i++;
        }
    }

    public final ad0 n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ad0 ad0Var = ((od4) arrayList.get(size)).b;
            if (ad0Var.f0 != 8) {
                return ad0Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((od4) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
