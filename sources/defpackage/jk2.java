package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jk2 extends zk2 {
    public static final jk2 c = new jk2(1, 0, 2);

    @Override // defpackage.zk2
    public final void a(y40 y40Var, il ilVar, rn3 rn3Var, x43 x43Var, al2 al2Var) {
        int[] iArr;
        pb pbVar;
        int iC;
        int iD = y40Var.d(0);
        if (rn3Var.n != 0) {
            s90.a("Cannot move a group while inserting");
        }
        if (iD < 0) {
            s90.a("Parameter offset is out of bounds");
        }
        if (iD == 0) {
            return;
        }
        int i = rn3Var.t;
        int i2 = rn3Var.v;
        int i3 = rn3Var.u;
        int i4 = i;
        while (true) {
            iArr = rn3Var.b;
            if (iD <= 0) {
                break;
            }
            i4 += iArr[(rn3Var.r(i4) * 5) + 3];
            if (i4 > i3) {
                s90.a("Parameter offset is out of bounds");
            }
            iD--;
        }
        int i5 = iArr[(rn3Var.r(i4) * 5) + 3];
        int iG = rn3Var.g(rn3Var.b, rn3Var.r(rn3Var.t));
        int iG2 = rn3Var.g(rn3Var.b, rn3Var.r(i4));
        int i6 = i4 + i5;
        int iG3 = rn3Var.g(rn3Var.b, rn3Var.r(i6));
        int i7 = iG3 - iG2;
        rn3Var.x(i7, Math.max(rn3Var.t - 1, 0));
        rn3Var.w(i5);
        int[] iArr2 = rn3Var.b;
        int iR = rn3Var.r(i6) * 5;
        bm.W(rn3Var.r(i) * 5, iR, (i5 * 5) + iR, iArr2, iArr2);
        if (i7 > 0) {
            Object[] objArr = rn3Var.c;
            int iH = rn3Var.h(iG2 + i7);
            System.arraycopy(objArr, iH, objArr, iG, rn3Var.h(iG3 + i7) - iH);
        }
        int i8 = iG2 + i7;
        int i9 = i8 - iG;
        int i10 = rn3Var.k;
        int i11 = rn3Var.l;
        int length = rn3Var.c.length;
        int i12 = rn3Var.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int iR2 = rn3Var.r(i14);
            int i15 = i9;
            int[] iArr3 = iArr2;
            iArr3[(iR2 * 5) + 4] = rn3.i(rn3.i(rn3Var.g(iArr2, iR2) - i15, i12 < iR2 ? 0 : i10, i11, length), rn3Var.k, rn3Var.l, rn3Var.c.length);
            i14++;
            i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int iP = rn3Var.p();
        int iA = qn3.a(rn3Var.d, i6, iP);
        ArrayList arrayList = new ArrayList();
        if (iA >= 0) {
            while (iA < rn3Var.d.size() && (iC = rn3Var.c((pbVar = (pb) rn3Var.d.get(iA)))) >= i6 && iC < i16) {
                arrayList.add(pbVar);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            pb pbVar2 = (pb) arrayList.get(i18);
            int iC2 = rn3Var.c(pbVar2) + i17;
            if (iC2 >= rn3Var.g) {
                pbVar2.a = -(iP - iC2);
            } else {
                pbVar2.a = iC2;
            }
            rn3Var.d.add(qn3.a(rn3Var.d, iC2, iP), pbVar2);
        }
        if (rn3Var.H(i6, i5)) {
            s90.a("Unexpectedly removed anchors");
        }
        rn3Var.m(i2, rn3Var.u, i);
        if (i7 > 0) {
            rn3Var.I(i8, i7, i6 - 1);
        }
    }
}
