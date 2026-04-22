package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vc3 implements e91 {
    public final /* synthetic */ int a;

    public /* synthetic */ vc3(int i) {
        this.a = i;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(((nw1) obj2).a);
            case 1:
                return ((o84) obj2).a;
            case 2:
                ec3 ec3Var = (ec3) obj;
                hp2 hp2Var = (hp2) obj2;
                Object objA = zc3.a(new px3(hp2Var.a), zc3.q, ec3Var);
                Object objA2 = zc3.a(new xx3(hp2Var.b), zc3.r, ec3Var);
                Object objA3 = zc3.a(new ty3(hp2Var.c), zc3.v, ec3Var);
                ey3 ey3Var = hp2Var.d;
                int i = ey3.c;
                Object objA4 = zc3.a(ey3Var, zc3.l, ec3Var);
                Object objA5 = zc3.a(hp2Var.e, ad3.a, ec3Var);
                pw1 pw1Var = hp2Var.f;
                int i2 = pw1.d;
                return ei4.e(objA, objA2, objA3, objA4, objA5, zc3.a(pw1Var, zc3.A, ec3Var), zc3.a(new lw1(hp2Var.g), ad3.c, ec3Var), zc3.a(new kh1(hp2Var.h), zc3.s, ec3Var), zc3.a(hp2Var.i, ad3.d, ec3Var));
            case 3:
                return ((u64) obj2).a;
            case 4:
                ec3 ec3Var2 = (ec3) obj;
                gp3 gp3Var = (gp3) obj2;
                s50 s50Var = new s50(gp3Var.a.d());
                yc3 yc3Var = zc3.p;
                Object objA6 = zc3.a(s50Var, yc3Var, ec3Var2);
                ty3 ty3Var = new ty3(gp3Var.b);
                yc3 yc3Var2 = zc3.v;
                Object objA7 = zc3.a(ty3Var, yc3Var2, ec3Var2);
                d61 d61Var = gp3Var.c;
                d61 d61Var2 = d61.b;
                Object objA8 = zc3.a(d61Var, zc3.m, ec3Var2);
                Object objA9 = zc3.a(gp3Var.d, zc3.t, ec3Var2);
                Object objA10 = zc3.a(gp3Var.e, zc3.u, ec3Var2);
                String str = gp3Var.f;
                Object objA11 = zc3.a(new ty3(gp3Var.g), yc3Var2, ec3Var2);
                Object objA12 = zc3.a(gp3Var.h, zc3.n, ec3Var2);
                Object objA13 = zc3.a(gp3Var.i, zc3.k, ec3Var2);
                oz1 oz1Var = gp3Var.j;
                oz1 oz1Var2 = oz1.c;
                Object objA14 = zc3.a(oz1Var, zc3.y, ec3Var2);
                Object objA15 = zc3.a(new s50(gp3Var.k), yc3Var, ec3Var2);
                Object objA16 = zc3.a(gp3Var.l, zc3.j, ec3Var2);
                ki3 ki3Var = gp3Var.m;
                int i3 = ki3.d;
                return ei4.e(objA6, objA7, objA8, objA9, objA10, -1, str, objA11, objA12, objA13, objA14, objA15, objA16, zc3.a(ki3Var, zc3.o, ec3Var2));
            case 5:
                ec3 ec3Var3 = (ec3) obj;
                oy3 oy3Var = (oy3) obj2;
                gp3 gp3Var2 = oy3Var.a;
                l92 l92Var = zc3.h;
                return ei4.e(zc3.a(gp3Var2, l92Var, ec3Var3), zc3.a(oy3Var.b, l92Var, ec3Var3), zc3.a(oy3Var.c, l92Var, ec3Var3), zc3.a(oy3Var.d, l92Var, ec3Var3));
            case 6:
                dt2 dt2Var = (dt2) obj2;
                Boolean boolValueOf = Boolean.valueOf(dt2Var.a);
                l92 l92Var2 = zc3.a;
                return ei4.e(boolValueOf, zc3.a(new qv0(dt2Var.b), ad3.b, (ec3) obj));
            case 7:
                return Integer.valueOf(((qv0) obj2).a);
            case 8:
                return Integer.valueOf(((lw1) obj2).a);
            case 9:
                qy3 qy3Var = (qy3) obj2;
                return ei4.e(zc3.a(new py3(qy3Var.a), ad3.e, (ec3) obj), Boolean.valueOf(qy3Var.b));
            case 10:
                return Integer.valueOf(((py3) obj2).a);
            case 11:
                we0 we0Var = (we0) obj2;
                if (!(we0Var instanceof hz3)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? we0Var : Integer.valueOf(iIntValue + 1);
            case 12:
                hz3 hz3Var = (hz3) obj;
                we0 we0Var2 = (we0) obj2;
                if (hz3Var != null) {
                    return hz3Var;
                }
                if (we0Var2 instanceof hz3) {
                    return (hz3) we0Var2;
                }
                return null;
            default:
                nz3 nz3Var = (nz3) obj;
                we0 we0Var3 = (we0) obj2;
                if (we0Var3 instanceof hz3) {
                    hz3 hz3Var2 = (hz3) we0Var3;
                    Object objUpdateThreadContext = hz3Var2.updateThreadContext(nz3Var.a);
                    Object[] objArr = nz3Var.b;
                    int i4 = nz3Var.d;
                    objArr[i4] = objUpdateThreadContext;
                    hz3[] hz3VarArr = nz3Var.c;
                    nz3Var.d = i4 + 1;
                    hz3VarArr[i4] = hz3Var2;
                }
                return nz3Var;
        }
    }
}
