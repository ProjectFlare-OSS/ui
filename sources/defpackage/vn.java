package defpackage;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vn extends d24 {
    public int C;
    public d24[] F;
    public ArrayList A = new ArrayList();
    public boolean D = false;
    public int E = 0;
    public boolean B = false;

    public vn() {
        L(new zy0(2));
        L(new g10());
        L(new zy0(1));
    }

    @Override // defpackage.d24
    public final void A(View view) {
        super.A(view);
        d24[] d24VarArr = this.F;
        this.F = null;
        if (d24VarArr == null) {
            d24VarArr = new d24[this.A.size()];
        }
        d24[] d24VarArr2 = (d24[]) this.A.toArray(d24VarArr);
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            d24VarArr2[i].A(view);
        }
        Arrays.fill(d24VarArr2, (Object) null);
        this.F = d24VarArr2;
    }

    @Override // defpackage.d24
    public final void B() {
        ArrayList arrayList;
        if (this.A.isEmpty()) {
            I();
            n();
            return;
        }
        h24 h24Var = new h24();
        h24Var.c = this;
        ArrayList arrayList2 = this.A;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((d24) obj).a(h24Var);
        }
        this.C = this.A.size();
        if (this.B) {
            ArrayList arrayList3 = this.A;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                ((d24) obj2).B();
            }
            return;
        }
        int i3 = 1;
        while (true) {
            int size3 = this.A.size();
            arrayList = this.A;
            if (i3 >= size3) {
                break;
            }
            ((d24) arrayList.get(i3 - 1)).a(new h24((d24) this.A.get(i3)));
            i3++;
        }
        d24 d24Var = (d24) arrayList.get(0);
        if (d24Var != null) {
            d24Var.B();
        }
    }

    @Override // defpackage.d24
    public final void C(long j) {
        ArrayList arrayList;
        this.c = j;
        if (j < 0 || (arrayList = this.A) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((d24) this.A.get(i)).C(j);
        }
    }

    @Override // defpackage.d24
    public final void D(yi1 yi1Var) {
        this.E |= 8;
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            ((d24) this.A.get(i)).D(yi1Var);
        }
    }

    @Override // defpackage.d24
    public final void E(TimeInterpolator timeInterpolator) {
        this.E |= 1;
        ArrayList arrayList = this.A;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((d24) this.A.get(i)).E(timeInterpolator);
            }
        }
        this.d = timeInterpolator;
    }

    @Override // defpackage.d24
    public final void F(z14 z14Var) {
        super.F(z14Var);
        this.E |= 4;
        if (this.A != null) {
            for (int i = 0; i < this.A.size(); i++) {
                ((d24) this.A.get(i)).F(z14Var);
            }
        }
    }

    @Override // defpackage.d24
    public final void G() {
        this.E |= 2;
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            ((d24) this.A.get(i)).G();
        }
    }

    @Override // defpackage.d24
    public final void H(long j) {
        this.b = j;
    }

    @Override // defpackage.d24
    public final String J(String str) {
        String strJ = super.J(str);
        for (int i = 0; i < this.A.size(); i++) {
            strJ = strJ + "\n" + ((d24) this.A.get(i)).J(str.concat("  "));
        }
        return strJ;
    }

    public final void K(wl3 wl3Var) {
        super.a(wl3Var);
    }

    public final void L(d24 d24Var) {
        this.A.add(d24Var);
        d24Var.i = this;
        long j = this.c;
        if (j >= 0) {
            d24Var.C(j);
        }
        if ((this.E & 1) != 0) {
            d24Var.E(this.d);
        }
        if ((this.E & 2) != 0) {
            d24Var.G();
        }
        if ((this.E & 4) != 0) {
            d24Var.F(this.v);
        }
        if ((this.E & 8) != 0) {
            d24Var.D(null);
        }
    }

    @Override // defpackage.d24
    public final void cancel() {
        super.cancel();
        d24[] d24VarArr = this.F;
        this.F = null;
        if (d24VarArr == null) {
            d24VarArr = new d24[this.A.size()];
        }
        d24[] d24VarArr2 = (d24[]) this.A.toArray(d24VarArr);
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            d24VarArr2[i].cancel();
        }
        Arrays.fill(d24VarArr2, (Object) null);
        this.F = d24VarArr2;
    }

    @Override // defpackage.d24
    public final void e(j24 j24Var) {
        View view = j24Var.b;
        if (v(view)) {
            ArrayList arrayList = this.A;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d24 d24Var = (d24) obj;
                if (d24Var.v(view)) {
                    d24Var.e(j24Var);
                    j24Var.c.add(d24Var);
                }
            }
        }
    }

    @Override // defpackage.d24
    public final void g(j24 j24Var) {
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            ((d24) this.A.get(i)).g(j24Var);
        }
    }

    @Override // defpackage.d24
    public final void h(j24 j24Var) {
        View view = j24Var.b;
        if (v(view)) {
            ArrayList arrayList = this.A;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d24 d24Var = (d24) obj;
                if (d24Var.v(view)) {
                    d24Var.h(j24Var);
                    j24Var.c.add(d24Var);
                }
            }
        }
    }

    @Override // defpackage.d24
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final d24 clone() {
        vn vnVar = (vn) super.clone();
        vnVar.A = new ArrayList();
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            d24 d24VarClone = ((d24) this.A.get(i)).clone();
            vnVar.A.add(d24VarClone);
            d24VarClone.i = vnVar;
        }
        return vnVar;
    }

    @Override // defpackage.d24
    public final void m(ViewGroup viewGroup, k24 k24Var, k24 k24Var2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.b;
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            d24 d24Var = (d24) this.A.get(i);
            if (j > 0 && (this.B || i == 0)) {
                long j2 = d24Var.b;
                if (j2 > 0) {
                    d24Var.H(j2 + j);
                } else {
                    d24Var.H(j);
                }
            }
            d24Var.m(viewGroup, k24Var, k24Var2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.d24
    public final void y(View view) {
        super.y(view);
        int size = this.A.size();
        for (int i = 0; i < size; i++) {
            ((d24) this.A.get(i)).y(view);
        }
    }

    @Override // defpackage.d24
    public final d24 z(c24 c24Var) {
        super.z(c24Var);
        return this;
    }
}
