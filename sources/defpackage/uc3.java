package defpackage;

import android.content.res.Resources;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uc3 implements q81 {
    public final /* synthetic */ int a;

    public /* synthetic */ uc3(int i) {
        this.a = i;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) throws Exception {
        zg zgVar;
        int i = this.a;
        y44 y44Var = y44.a;
        qv0Var = null;
        qv0 qv0Var = null;
        ki3Var = null;
        ki3 ki3Var = null;
        qy3Var = null;
        qy3 qy3Var = null;
        bx1Var = null;
        bx1 bx1Var = null;
        cx1Var = null;
        cx1 cx1Var = null;
        u64Var = null;
        u64 u64Var = null;
        o84Var = null;
        o84 o84Var = null;
        gp3Var = null;
        gp3 gp3Var = null;
        hp2Var = null;
        hp2 hp2Var = null;
        oy3Var = null;
        oy3 oy3Var = null;
        switch (i) {
            case 0:
                Boolean bool = Boolean.FALSE;
                if (um1.d(obj, bool)) {
                    return new ty3(ty3.c);
                }
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f = obj2 != null ? (Float) obj2 : null;
                f.getClass();
                float fFloatValue = f.floatValue();
                Object obj3 = list.get(1);
                yc3 yc3Var = zc3.w;
                um1.d(obj3, bool);
                uy3 uy3Var = obj3 != null ? (uy3) yc3Var.b.invoke(obj3) : null;
                uy3Var.getClass();
                return new ty3(a74.v(uy3Var.a, fFloatValue));
            case 1:
                return um1.d(obj, 0) ? new uy3(8589934592L) : um1.d(obj, 1) ? new uy3(4294967296L) : new uy3(0L);
            case 2:
                if (um1.d(obj, Boolean.FALSE)) {
                    return new hh2(9205357640488583168L);
                }
                obj.getClass();
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                Float f2 = obj4 != null ? (Float) obj4 : null;
                f2.getClass();
                float fFloatValue2 = f2.floatValue();
                Object obj5 = list2.get(1);
                Float f3 = obj5 != null ? (Float) obj5 : null;
                f3.getClass();
                return new hh2((((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(f3.floatValue())) & 4294967295L));
            case 3:
                obj.getClass();
                List list3 = (List) obj;
                ArrayList arrayList = new ArrayList(list3.size());
                int size = list3.size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj6 = list3.get(i2);
                    nz1 nz1Var = (um1.d(obj6, Boolean.FALSE) || obj6 == null) ? null : (nz1) ((q81) zc3.z.c).invoke(obj6);
                    nz1Var.getClass();
                    arrayList.add(nz1Var);
                }
                return new oz1(arrayList);
            case 4:
                obj.getClass();
                String str = (String) obj;
                ys2.a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag(str);
                if (um1.d(localeForLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new nz1(localeForLanguageTag);
            case 5:
                obj.getClass();
                List list4 = (List) obj;
                Object obj7 = list4.get(0);
                String str2 = obj7 != null ? (String) obj7 : null;
                str2.getClass();
                Object obj8 = list4.get(1);
                l92 l92Var = zc3.i;
                if (!um1.d(obj8, Boolean.FALSE) && obj8 != null) {
                    oy3Var = (oy3) ((q81) l92Var.c).invoke(obj8);
                }
                return new bx1(str2, oy3Var);
            case 6:
                obj.getClass();
                List list5 = (List) obj;
                Object obj9 = list5.get(0);
                float f4 = mw1.b;
                yc3 yc3Var2 = zc3.B;
                Boolean bool2 = Boolean.FALSE;
                um1.d(obj9, bool2);
                mw1 mw1Var = obj9 != null ? (mw1) yc3Var2.b.invoke(obj9) : null;
                mw1Var.getClass();
                float f5 = mw1Var.a;
                Object obj10 = list5.get(1);
                yc3 yc3Var3 = zc3.C;
                um1.d(obj10, bool2);
                ow1 ow1Var = obj10 != null ? (ow1) yc3Var3.b.invoke(obj10) : null;
                ow1Var.getClass();
                int i3 = ow1Var.a;
                Object obj11 = list5.get(2);
                yc3 yc3Var4 = zc3.D;
                um1.d(obj11, bool2);
                nw1 nw1Var = obj11 != null ? (nw1) yc3Var4.b.invoke(obj11) : null;
                nw1Var.getClass();
                return new pw1(i3, f5, nw1Var.a);
            case 7:
                obj.getClass();
                float fFloatValue3 = ((Float) obj).floatValue();
                mw1.a(fFloatValue3);
                return new mw1(fFloatValue3);
            case 8:
                obj.getClass();
                return new ow1(((Integer) obj).intValue());
            case 9:
                obj.getClass();
                List list6 = (List) obj;
                Object obj12 = list6.get(0);
                ch chVar = obj12 != null ? (ch) obj12 : null;
                chVar.getClass();
                Object obj13 = list6.get(2);
                Integer num = obj13 != null ? (Integer) obj13 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj14 = list6.get(3);
                Integer num2 = obj14 != null ? (Integer) obj14 : null;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                Object obj15 = list6.get(4);
                String str3 = obj15 != null ? (String) obj15 : null;
                str3.getClass();
                switch (chVar.ordinal()) {
                    case 0:
                        Object obj16 = list6.get(1);
                        l92 l92Var2 = zc3.g;
                        if (!um1.d(obj16, Boolean.FALSE) && obj16 != null) {
                            hp2Var = (hp2) ((q81) l92Var2.c).invoke(obj16);
                        }
                        hp2Var.getClass();
                        zgVar = new zg(hp2Var, iIntValue, iIntValue2, str3);
                        break;
                    case 1:
                        Object obj17 = list6.get(1);
                        l92 l92Var3 = zc3.h;
                        if (!um1.d(obj17, Boolean.FALSE) && obj17 != null) {
                            gp3Var = (gp3) ((q81) l92Var3.c).invoke(obj17);
                        }
                        gp3Var.getClass();
                        zgVar = new zg(gp3Var, iIntValue, iIntValue2, str3);
                        break;
                    case 2:
                        Object obj18 = list6.get(1);
                        l92 l92Var4 = zc3.c;
                        if (!um1.d(obj18, Boolean.FALSE) && obj18 != null) {
                            o84Var = (o84) ((q81) l92Var4.c).invoke(obj18);
                        }
                        o84Var.getClass();
                        zgVar = new zg(o84Var, iIntValue, iIntValue2, str3);
                        break;
                    case 3:
                        Object obj19 = list6.get(1);
                        l92 l92Var5 = zc3.d;
                        if (!um1.d(obj19, Boolean.FALSE) && obj19 != null) {
                            u64Var = (u64) ((q81) l92Var5.c).invoke(obj19);
                        }
                        u64Var.getClass();
                        zgVar = new zg(u64Var, iIntValue, iIntValue2, str3);
                        break;
                    case 4:
                        Object obj20 = list6.get(1);
                        l92 l92Var6 = zc3.e;
                        if (!um1.d(obj20, Boolean.FALSE) && obj20 != null) {
                            cx1Var = (cx1) ((q81) l92Var6.c).invoke(obj20);
                        }
                        cx1Var.getClass();
                        zgVar = new zg(cx1Var, iIntValue, iIntValue2, str3);
                        break;
                    case 5:
                        Object obj21 = list6.get(1);
                        l92 l92Var7 = zc3.f;
                        if (!um1.d(obj21, Boolean.FALSE) && obj21 != null) {
                            bx1Var = (bx1) ((q81) l92Var7.c).invoke(obj21);
                        }
                        bx1Var.getClass();
                        zgVar = new zg(bx1Var, iIntValue, iIntValue2, str3);
                        break;
                    case 6:
                        Object obj22 = list6.get(1);
                        String str4 = obj22 != null ? (String) obj22 : null;
                        str4.getClass();
                        zgVar = new zg(new xr3(str4), iIntValue, iIntValue2, str3);
                        break;
                    default:
                        ki4.a();
                        return null;
                }
                return zgVar;
            case 10:
                obj.getClass();
                return new nw1(((Integer) obj).intValue());
            case 11:
                String str5 = obj != null ? (String) obj : null;
                str5.getClass();
                return new o84(str5);
            case 12:
                String str6 = obj != null ? (String) obj : null;
                str6.getClass();
                return new u64(str6);
            case 13:
                obj.getClass();
                List list7 = (List) obj;
                Object obj23 = list7.get(0);
                yc3 yc3Var5 = zc3.q;
                Boolean bool3 = Boolean.FALSE;
                um1.d(obj23, bool3);
                px3 px3Var = obj23 != null ? (px3) yc3Var5.b.invoke(obj23) : null;
                px3Var.getClass();
                int i4 = px3Var.a;
                Object obj24 = list7.get(1);
                yc3 yc3Var6 = zc3.r;
                um1.d(obj24, bool3);
                xx3 xx3Var = obj24 != null ? (xx3) yc3Var6.b.invoke(obj24) : null;
                xx3Var.getClass();
                int i5 = xx3Var.a;
                Object obj25 = list7.get(2);
                uy3[] uy3VarArr = ty3.b;
                yc3 yc3Var7 = zc3.v;
                um1.d(obj25, bool3);
                ty3 ty3Var = obj25 != null ? (ty3) yc3Var7.b.invoke(obj25) : null;
                ty3Var.getClass();
                long j = ty3Var.a;
                Object obj26 = list7.get(3);
                int i6 = ey3.c;
                ey3 ey3Var = (um1.d(obj26, bool3) || obj26 == null) ? null : (ey3) ((q81) zc3.l.c).invoke(obj26);
                Object obj27 = list7.get(4);
                dt2 dt2Var = (um1.d(obj27, bool3) || obj27 == null) ? null : (dt2) ((q81) ad3.a.c).invoke(obj27);
                Object obj28 = list7.get(5);
                int i7 = pw1.d;
                pw1 pw1Var = (um1.d(obj28, bool3) || obj28 == null) ? null : (pw1) ((q81) zc3.A.c).invoke(obj28);
                Object obj29 = list7.get(6);
                lw1 lw1Var = (um1.d(obj29, bool3) || obj29 == null) ? null : (lw1) ((q81) ad3.c.c).invoke(obj29);
                lw1Var.getClass();
                int i8 = lw1Var.a;
                Object obj30 = list7.get(7);
                yc3 yc3Var8 = zc3.s;
                um1.d(obj30, bool3);
                kh1 kh1Var = obj30 != null ? (kh1) yc3Var8.b.invoke(obj30) : null;
                kh1Var.getClass();
                int i9 = kh1Var.a;
                Object obj31 = list7.get(8);
                boolean zD = um1.d(obj31, bool3);
                l92 l92Var8 = ad3.d;
                if (!zD && obj31 != null) {
                    qy3Var = (qy3) ((q81) l92Var8.c).invoke(obj31);
                }
                return new hp2(i4, i5, j, ey3Var, dt2Var, pw1Var, i8, i9, qy3Var);
            case 14:
                obj.getClass();
                List list8 = (List) obj;
                Object obj32 = list8.get(0);
                int i10 = s50.g;
                Boolean bool4 = Boolean.FALSE;
                um1.d(obj32, bool4);
                s50 s50Var = obj32 != null ? obj32.equals(bool4) ? new s50(s50.f) : new s50(wx4.b(((Integer) obj32).intValue())) : null;
                s50Var.getClass();
                long j2 = s50Var.a;
                Object obj33 = list8.get(1);
                uy3[] uy3VarArr2 = ty3.b;
                q81 q81Var = zc3.v.b;
                um1.d(obj33, bool4);
                ty3 ty3Var2 = obj33 != null ? (ty3) q81Var.invoke(obj33) : null;
                ty3Var2.getClass();
                long j3 = ty3Var2.a;
                Object obj34 = list8.get(2);
                d61 d61Var = d61.b;
                d61 d61Var2 = (um1.d(obj34, bool4) || obj34 == null) ? null : (d61) ((q81) zc3.m.c).invoke(obj34);
                Object obj35 = list8.get(3);
                b61 b61Var = (um1.d(obj35, bool4) || obj35 == null) ? null : (b61) ((q81) zc3.t.c).invoke(obj35);
                Object obj36 = list8.get(4);
                c61 c61Var = (um1.d(obj36, bool4) || obj36 == null) ? null : (c61) ((q81) zc3.u.c).invoke(obj36);
                Object obj37 = list8.get(6);
                String str7 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list8.get(7);
                um1.d(obj38, bool4);
                ty3 ty3Var3 = obj38 != null ? (ty3) q81Var.invoke(obj38) : null;
                ty3Var3.getClass();
                long j4 = ty3Var3.a;
                Object obj39 = list8.get(8);
                ms msVar = (um1.d(obj39, bool4) || obj39 == null) ? null : (ms) ((q81) zc3.n.c).invoke(obj39);
                Object obj40 = list8.get(9);
                dy3 dy3Var = (um1.d(obj40, bool4) || obj40 == null) ? null : (dy3) ((q81) zc3.k.c).invoke(obj40);
                Object obj41 = list8.get(10);
                oz1 oz1Var = oz1.c;
                oz1 oz1Var2 = (um1.d(obj41, bool4) || obj41 == null) ? null : (oz1) ((q81) zc3.y.c).invoke(obj41);
                Object obj42 = list8.get(11);
                um1.d(obj42, bool4);
                s50 s50Var2 = obj42 != null ? obj42.equals(bool4) ? new s50(s50.f) : new s50(wx4.b(((Integer) obj42).intValue())) : null;
                s50Var2.getClass();
                long j5 = s50Var2.a;
                Object obj43 = list8.get(12);
                vx3 vx3Var = (um1.d(obj43, bool4) || obj43 == null) ? null : (vx3) ((q81) zc3.j.c).invoke(obj43);
                Object obj44 = list8.get(13);
                int i11 = ki3.d;
                l92 l92Var9 = zc3.o;
                if (!um1.d(obj44, bool4) && obj44 != null) {
                    ki3Var = (ki3) ((q81) l92Var9.c).invoke(obj44);
                }
                return new gp3(j2, j3, d61Var2, b61Var, c61Var, null, str7, j4, msVar, dy3Var, oz1Var2, j5, vx3Var, ki3Var, 49184);
            case 15:
                obj.getClass();
                List list9 = (List) obj;
                Object obj45 = list9.get(0);
                Boolean bool5 = obj45 != null ? (Boolean) obj45 : null;
                bool5.getClass();
                boolean zBooleanValue = bool5.booleanValue();
                Object obj46 = list9.get(1);
                boolean zD2 = um1.d(obj46, Boolean.FALSE);
                l92 l92Var10 = ad3.b;
                if (!zD2 && obj46 != null) {
                    qv0Var = (qv0) ((q81) l92Var10.c).invoke(obj46);
                }
                qv0Var.getClass();
                return new dt2(qv0Var.a, zBooleanValue);
            case 16:
                obj.getClass();
                return new qv0(((Integer) obj).intValue());
            case 17:
                obj.getClass();
                return new lw1(((Integer) obj).intValue());
            case 18:
                obj.getClass();
                List list10 = (List) obj;
                Object obj47 = list10.get(0);
                py3 py3Var = (um1.d(obj47, Boolean.FALSE) || obj47 == null) ? null : (py3) ((q81) ad3.e.c).invoke(obj47);
                py3Var.getClass();
                int i12 = py3Var.a;
                Object obj48 = list10.get(1);
                Boolean bool6 = obj48 != null ? (Boolean) obj48 : null;
                bool6.getClass();
                return new qy3(i12, bool6.booleanValue());
            case 19:
                obj.getClass();
                return new py3(((Integer) obj).intValue());
            case 20:
                lb3 lb3Var = (lb3) obj;
                lb3Var.getClass();
                rb3 rb3VarR = lb3Var.R("\n        SELECT * FROM shortcut_items\n        ORDER BY position ASC\n        ");
                try {
                    int iP = w22.p(rb3VarR, "shortcut_key");
                    int iP2 = w22.p(rb3VarR, "position");
                    int iP3 = w22.p(rb3VarR, "type");
                    int iP4 = w22.p(rb3VarR, "intent_uri");
                    int iP5 = w22.p(rb3VarR, "package_name");
                    ArrayList arrayList2 = new ArrayList();
                    while (rb3VarR.N()) {
                        arrayList2.add(new zk3((int) rb3VarR.getLong(iP2), (int) rb3VarR.getLong(iP3), rb3VarR.C(iP), rb3VarR.C(iP4), rb3VarR.C(iP5)));
                        break;
                    }
                    return arrayList2;
                } finally {
                }
            case 21:
                lb3 lb3Var2 = (lb3) obj;
                lb3Var2.getClass();
                try {
                    lb3Var2.R("DELETE FROM shortcut_items").N();
                    return y44Var;
                } finally {
                }
            case 22:
                uc3 uc3Var = fo3.a;
                return y44Var;
            case 23:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                vo2Var.a(true);
                return y44Var;
            case 24:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.getClass();
                vo2Var2.a(true);
                return y44Var;
            case 25:
                Resources resources = (Resources) obj;
                resources.getClass();
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            case 26:
                rb3 rb3Var = (rb3) obj;
                rb3Var.getClass();
                return Boolean.valueOf(rb3Var.N());
            default:
                rb3 rb3Var2 = (rb3) obj;
                rb3Var2.getClass();
                yh3 yh3Var = new yh3();
                while (rb3Var2.N()) {
                    yh3Var.add(Integer.valueOf((int) rb3Var2.getLong(0)));
                }
                return rj2.i(yh3Var);
        }
    }
}
