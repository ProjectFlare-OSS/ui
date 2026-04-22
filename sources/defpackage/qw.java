package defpackage;

import android.util.Log;
import com.tombayley.volumepanel.app.ui.views.PermissionSwitch;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qw implements q81 {
    public final /* synthetic */ int a;

    public /* synthetic */ qw(int i) {
        this.a = i;
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        gp3 gp3Var = null;
        oy3Var = null;
        oy3 oy3Var = null;
        gp3Var = null;
        int i = 0;
        switch (this.a) {
            case 0:
                return y44.a;
            case 1:
                we0 we0Var = (we0) obj;
                if (we0Var instanceof bf0) {
                    return (bf0) we0Var;
                }
                return null;
            case 2:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                vo2Var.a(true);
                return y44.a;
            case 3:
                pf0 pf0Var = (pf0) obj;
                pf0Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", pf0Var);
                return ju0.r;
            case 4:
                synchronized (fo3.c) {
                    List list = fo3.i;
                    int size = list.size();
                    while (i < size) {
                        ((q81) list.get(i)).invoke(obj);
                        i++;
                    }
                }
                return y44.a;
            case 5:
                StringBuilder sb = new StringBuilder("[");
                ((gp2) obj).getClass();
                sb.append(0);
                sb.append(", ");
                return s82.s(sb, 0, ')');
            case 6:
                q qVar = ((of2) obj).a;
                if (qVar != null) {
                    qVar.invoke();
                }
                return y44.a;
            case 7:
                vo2 vo2Var2 = (vo2) obj;
                vo2Var2.getClass();
                vo2Var2.setTypes(vo2Var2.getOriginalTypes());
                vo2Var2.a(true);
                return y44.a;
            case 8:
                vo2 vo2Var3 = (vo2) obj;
                vo2Var3.getClass();
                vo2Var3.a(true);
                return y44.a;
            case 9:
                vo2 vo2Var4 = (vo2) obj;
                vo2Var4.getClass();
                vo2Var4.setAnimateSliderProgressSets(false);
                return y44.a;
            case 10:
                vo2 vo2Var5 = (vo2) obj;
                vo2Var5.getClass();
                vo2Var5.setAnimateSliderProgressSets(true);
                return y44.a;
            case 11:
                vo2 vo2Var6 = (vo2) obj;
                vo2Var6.getClass();
                if (!um1.d(vo2Var6.getTypes(), vo2Var6.getOriginalTypes())) {
                    vo2Var6.setTypes(vo2Var6.getOriginalTypes());
                    vo2Var6.a(true);
                }
                return y44.a;
            case 12:
                vo2 vo2Var7 = (vo2) obj;
                vo2Var7.getClass();
                vo2Var7.F();
                return y44.a;
            case 13:
                ((Boolean) obj).getClass();
                int i2 = PermissionSwitch.w;
                return y44.a;
            case 14:
                obj.getClass();
                List list2 = (List) obj;
                Object obj2 = list2.get(0);
                q81 q81Var = (q81) zc3.h.c;
                Boolean bool = Boolean.FALSE;
                gp3 gp3Var2 = (um1.d(obj2, bool) || obj2 == null) ? null : (gp3) q81Var.invoke(obj2);
                Object obj3 = list2.get(1);
                gp3 gp3Var3 = (um1.d(obj3, bool) || obj3 == null) ? null : (gp3) q81Var.invoke(obj3);
                Object obj4 = list2.get(2);
                gp3 gp3Var4 = (um1.d(obj4, bool) || obj4 == null) ? null : (gp3) q81Var.invoke(obj4);
                Object obj5 = list2.get(3);
                if (!um1.d(obj5, bool) && obj5 != null) {
                    gp3Var = (gp3) q81Var.invoke(obj5);
                }
                return new oy3(gp3Var2, gp3Var3, gp3Var4, gp3Var);
            case 15:
                obj.getClass();
                List list3 = (List) obj;
                Object obj6 = list3.get(1);
                List list4 = (um1.d(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((q81) zc3.a.c).invoke(obj6);
                Object obj7 = list3.get(0);
                String str = obj7 != null ? (String) obj7 : null;
                str.getClass();
                return new ah(list4, str);
            case 16:
                obj.getClass();
                return new vx3(((Integer) obj).intValue());
            case 17:
                obj.getClass();
                List list5 = (List) obj;
                return new dy3(((Number) list5.get(0)).floatValue(), ((Number) list5.get(1)).floatValue());
            case 18:
                obj.getClass();
                List list6 = (List) obj;
                Object obj8 = list6.get(0);
                uy3[] uy3VarArr = ty3.b;
                q81 q81Var2 = zc3.v.b;
                Boolean bool2 = Boolean.FALSE;
                um1.d(obj8, bool2);
                ty3 ty3Var = obj8 != null ? (ty3) q81Var2.invoke(obj8) : null;
                ty3Var.getClass();
                long j = ty3Var.a;
                Object obj9 = list6.get(1);
                um1.d(obj9, bool2);
                ty3 ty3Var2 = obj9 != null ? (ty3) q81Var2.invoke(obj9) : null;
                ty3Var2.getClass();
                return new ey3(j, ty3Var2.a);
            case 19:
                obj.getClass();
                return new d61(((Integer) obj).intValue());
            case 20:
                obj.getClass();
                return new ms(((Float) obj).floatValue());
            case 21:
                obj.getClass();
                List list7 = (List) obj;
                Object obj10 = list7.get(0);
                Integer num = obj10 != null ? (Integer) obj10 : null;
                num.getClass();
                int iIntValue = num.intValue();
                Object obj11 = list7.get(1);
                Integer num2 = obj11 != null ? (Integer) obj11 : null;
                num2.getClass();
                return new ry3(vl5.e(iIntValue, num2.intValue()));
            case 22:
                obj.getClass();
                List list8 = (List) obj;
                Object obj12 = list8.get(0);
                int i3 = s50.g;
                Boolean bool3 = Boolean.FALSE;
                um1.d(obj12, bool3);
                s50 s50Var = obj12 != null ? um1.d(obj12, Boolean.FALSE) ? new s50(s50.f) : new s50(wx4.b(((Integer) obj12).intValue())) : null;
                s50Var.getClass();
                long j2 = s50Var.a;
                Object obj13 = list8.get(1);
                yc3 yc3Var = zc3.x;
                um1.d(obj13, bool3);
                hh2 hh2Var = obj13 != null ? (hh2) yc3Var.b.invoke(obj13) : null;
                hh2Var.getClass();
                long j3 = hh2Var.a;
                Object obj14 = list8.get(2);
                Float f = obj14 != null ? (Float) obj14 : null;
                f.getClass();
                return new ki3(j2, j3, f.floatValue());
            case 23:
                obj.getClass();
                return new px3(((Integer) obj).intValue());
            case 24:
                obj.getClass();
                List list9 = (List) obj;
                Object obj15 = list9.get(0);
                String str2 = obj15 != null ? (String) obj15 : null;
                str2.getClass();
                Object obj16 = list9.get(1);
                l92 l92Var = zc3.i;
                if (!um1.d(obj16, Boolean.FALSE) && obj16 != null) {
                    oy3Var = (oy3) ((q81) l92Var.c).invoke(obj16);
                }
                return new cx1(str2, oy3Var);
            case 25:
                obj.getClass();
                return new xx3(((Integer) obj).intValue());
            case 26:
                obj.getClass();
                return new kh1(((Integer) obj).intValue());
            case 27:
                obj.getClass();
                List list10 = (List) obj;
                ArrayList arrayList = new ArrayList(list10.size());
                int size2 = list10.size();
                while (i < size2) {
                    Object obj17 = list10.get(i);
                    zg zgVar = (um1.d(obj17, Boolean.FALSE) || obj17 == null) ? null : (zg) ((q81) zc3.b.c).invoke(obj17);
                    zgVar.getClass();
                    arrayList.add(zgVar);
                    i++;
                }
                return arrayList;
            case 28:
                obj.getClass();
                return new b61(((Integer) obj).intValue());
            default:
                obj.getClass();
                return new c61(((Integer) obj).intValue());
        }
    }
}
