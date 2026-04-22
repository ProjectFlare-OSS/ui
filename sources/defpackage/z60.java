package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z60 implements e91 {
    public final /* synthetic */ int a;

    public /* synthetic */ z60(int i) {
        this.a = i;
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        a70 a70Var;
        ch chVar;
        Object objA;
        boolean z = true;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                we0 we0Var = (we0) obj2;
                str.getClass();
                we0Var.getClass();
                if (str.length() == 0) {
                    return we0Var.toString();
                }
                return str + ", " + we0Var;
            case 1:
                ye0 ye0Var = (ye0) obj;
                we0 we0Var2 = (we0) obj2;
                ye0Var.getClass();
                we0Var2.getClass();
                ye0 ye0VarMinusKey = ye0Var.minusKey(we0Var2.getKey());
                zv0 zv0Var = zv0.a;
                if (ye0VarMinusKey == zv0Var) {
                    return we0Var2;
                }
                ju0 ju0Var = ju0.f;
                bf0 bf0Var = (bf0) ye0VarMinusKey.get(ju0Var);
                if (bf0Var == null) {
                    a70Var = new a70(we0Var2, ye0VarMinusKey);
                } else {
                    ye0 ye0VarMinusKey2 = ye0VarMinusKey.minusKey(ju0Var);
                    if (ye0VarMinusKey2 == zv0Var) {
                        return new a70(bf0Var, we0Var2);
                    }
                    a70Var = new a70(bf0Var, new a70(we0Var2, ye0VarMinusKey2));
                }
                return a70Var;
            case 2:
                we0 we0Var3 = (we0) obj2;
                if (!((Boolean) obj).booleanValue() && !(we0Var3 instanceof te0)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                ye0 ye0Var2 = (ye0) obj;
                we0 we0Var4 = (we0) obj2;
                return we0Var4 instanceof te0 ? ye0Var2.plus(((te0) we0Var4).copyForChild()) : ye0Var2.plus(we0Var4);
            case 4:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 5:
                ah ahVar = (ah) obj2;
                return ei4.e(ahVar.b, zc3.a(ahVar.a, zc3.a, (ec3) obj));
            case 6:
                return Integer.valueOf(((vx3) obj2).a);
            case 7:
                dy3 dy3Var = (dy3) obj2;
                return ei4.e(Float.valueOf(dy3Var.a), Float.valueOf(dy3Var.b));
            case 8:
                ec3 ec3Var = (ec3) obj;
                ey3 ey3Var = (ey3) obj2;
                ty3 ty3Var = new ty3(ey3Var.a);
                yc3 yc3Var = zc3.v;
                return ei4.e(zc3.a(ty3Var, yc3Var, ec3Var), zc3.a(new ty3(ey3Var.b), yc3Var, ec3Var));
            case 9:
                return Integer.valueOf(((d61) obj2).a);
            case 10:
                cx1 cx1Var = (cx1) obj2;
                return ei4.e(cx1Var.a, zc3.a(cx1Var.b, zc3.i, (ec3) obj));
            case 11:
                return Float.valueOf(((ms) obj2).a);
            case 12:
                ec3 ec3Var2 = (ec3) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(zc3.a((zg) list.get(i), zc3.b, ec3Var2));
                }
                return arrayList;
            case 13:
                ry3 ry3Var = (ry3) obj2;
                return ei4.e(Integer.valueOf((int) (ry3Var.a >> 32)), Integer.valueOf((int) (ry3Var.a & 4294967295L)));
            case 14:
                ec3 ec3Var3 = (ec3) obj;
                ki3 ki3Var = (ki3) obj2;
                return ei4.e(zc3.a(new s50(ki3Var.a), zc3.p, ec3Var3), zc3.a(new hh2(ki3Var.b), zc3.x, ec3Var3), Float.valueOf(ki3Var.c));
            case 15:
                return Integer.valueOf(((px3) obj2).a);
            case 16:
                return Integer.valueOf(((xx3) obj2).a);
            case 17:
                return Integer.valueOf(((kh1) obj2).a);
            case 18:
                return Integer.valueOf(((b61) obj2).a);
            case 19:
                return Integer.valueOf(((c61) obj2).a);
            case 20:
                ty3 ty3Var2 = (ty3) obj2;
                return ty3Var2 != null ? ty3.a(ty3Var2.a, ty3.c) : false ? Boolean.FALSE : ei4.e(Float.valueOf(ty3.c(ty3Var2.a)), zc3.a(new uy3(ty3.b(ty3Var2.a)), zc3.w, (ec3) obj));
            case 21:
                bx1 bx1Var = (bx1) obj2;
                return ei4.e(bx1Var.a, zc3.a(bx1Var.b, zc3.i, (ec3) obj));
            case 22:
                long j = ((uy3) obj2).a;
                if (uy3.a(j, 8589934592L)) {
                    return 0;
                }
                if (uy3.a(j, 4294967296L)) {
                    return 1;
                }
                return Boolean.FALSE;
            case 23:
                hh2 hh2Var = (hh2) obj2;
                return hh2Var != null ? hh2.a(hh2Var.a, 9205357640488583168L) : false ? Boolean.FALSE : ei4.e(Float.valueOf(Float.intBitsToFloat((int) (hh2Var.a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (hh2Var.a & 4294967295L))));
            case 24:
                ec3 ec3Var4 = (ec3) obj;
                zg zgVar = (zg) obj2;
                Object obj3 = zgVar.a;
                if (obj3 instanceof hp2) {
                    chVar = ch.a;
                } else if (obj3 instanceof gp3) {
                    chVar = ch.b;
                } else if (obj3 instanceof o84) {
                    chVar = ch.c;
                } else if (obj3 instanceof u64) {
                    chVar = ch.d;
                } else if (obj3 instanceof cx1) {
                    chVar = ch.e;
                } else if (obj3 instanceof bx1) {
                    chVar = ch.f;
                } else {
                    if (!(obj3 instanceof xr3)) {
                        ki4.r();
                        return null;
                    }
                    chVar = ch.g;
                }
                switch (chVar.ordinal()) {
                    case 0:
                        obj3.getClass();
                        objA = zc3.a((hp2) obj3, zc3.g, ec3Var4);
                        break;
                    case 1:
                        obj3.getClass();
                        objA = zc3.a((gp3) obj3, zc3.h, ec3Var4);
                        break;
                    case 2:
                        obj3.getClass();
                        objA = zc3.a((o84) obj3, zc3.c, ec3Var4);
                        break;
                    case 3:
                        obj3.getClass();
                        objA = zc3.a((u64) obj3, zc3.d, ec3Var4);
                        break;
                    case 4:
                        obj3.getClass();
                        objA = zc3.a((cx1) obj3, zc3.e, ec3Var4);
                        break;
                    case 5:
                        obj3.getClass();
                        objA = zc3.a((bx1) obj3, zc3.f, ec3Var4);
                        break;
                    case 6:
                        obj3.getClass();
                        objA = ((xr3) obj3).a;
                        break;
                    default:
                        ki4.a();
                        return null;
                }
                return ei4.e(chVar, objA, Integer.valueOf(zgVar.b), Integer.valueOf(zgVar.c), zgVar.d);
            case 25:
                ec3 ec3Var5 = (ec3) obj;
                List list2 = ((oz1) obj2).a;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList2.add(zc3.a((nz1) list2.get(i2), zc3.z, ec3Var5));
                }
                return arrayList2;
            case 26:
                return ((nz1) obj2).a.toLanguageTag();
            case 27:
                ec3 ec3Var6 = (ec3) obj;
                pw1 pw1Var = (pw1) obj2;
                return ei4.e(zc3.a(new mw1(pw1Var.a), zc3.B, ec3Var6), zc3.a(new ow1(pw1Var.b), zc3.C, ec3Var6), zc3.a(new nw1(pw1Var.c), zc3.D, ec3Var6));
            case 28:
                return Float.valueOf(((mw1) obj2).a);
            default:
                return Integer.valueOf(((ow1) obj2).a);
        }
    }
}
