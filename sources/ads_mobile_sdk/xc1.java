package ads_mobile_sdk;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.gx1;
import defpackage.n95;
import defpackage.sp3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xc1 {
    public static final xc1 a = new xc1();

    public static void a(defpackage.pp1 pp1Var, Bundle bundle, String str) {
        ArrayList arrayList = pp1Var.a;
        ArrayList arrayList2 = pp1Var.a;
        if (arrayList.isEmpty()) {
            sp3 sp3Var = fp0.a;
            fp0.c("Unable to parse empty JsonArray for key: " + str, null);
            return;
        }
        defpackage.xp1 xp1Var = (defpackage.xp1) defpackage.l50.N(pp1Var);
        xp1Var.getClass();
        int i = 0;
        if (xp1Var instanceof defpackage.fq1) {
            ArrayList arrayList3 = new ArrayList(defpackage.m50.E(pp1Var, 10));
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                arrayList3.add(b(((defpackage.xp1) obj).o()));
            }
            bundle.putParcelableArray(str, (Parcelable[]) arrayList3.toArray(new Bundle[0]));
            return;
        }
        if (!(xp1Var instanceof defpackage.iq1)) {
            sp3 sp3Var2 = fp0.a;
            fp0.c("Unable to parse array element type: " + xp1Var, null);
            return;
        }
        ArrayList arrayList4 = new ArrayList(defpackage.m50.E(pp1Var, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            Object objA = a(((defpackage.xp1) obj2).p());
            objA.getClass();
            arrayList4.add(objA);
        }
        if (defpackage.l50.O(arrayList4) instanceof String) {
            ArrayList arrayList5 = new ArrayList(defpackage.m50.E(arrayList4, 10));
            int size3 = arrayList4.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList4.get(i4);
                i4++;
                arrayList5.add(obj3.toString());
            }
            bundle.putStringArray(str, (String[]) arrayList5.toArray(new String[0]));
            return;
        }
        if (defpackage.l50.O(arrayList4) instanceof Integer) {
            int size4 = arrayList4.size();
            int[] iArr = new int[size4];
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                obj4.getClass();
                iArr[i] = ((Integer) obj4).intValue();
                i++;
            }
            bundle.putIntArray(str, iArr);
            return;
        }
        if (defpackage.l50.O(arrayList4) instanceof Double) {
            int size5 = arrayList4.size();
            double[] dArr = new double[size5];
            while (i < size5) {
                Object obj5 = arrayList4.get(i);
                obj5.getClass();
                dArr[i] = ((Double) obj5).doubleValue();
                i++;
            }
            bundle.putDoubleArray(str, dArr);
            return;
        }
        if (!(defpackage.l50.O(arrayList4) instanceof Boolean)) {
            sp3 sp3Var3 = fp0.a;
            fp0.c("Unable to parse array element type: " + defpackage.l50.O(arrayList4), null);
            return;
        }
        int size6 = arrayList4.size();
        boolean[] zArr = new boolean[size6];
        while (i < size6) {
            Object obj6 = arrayList4.get(i);
            obj6.getClass();
            zArr[i] = ((Boolean) obj6).booleanValue();
            i++;
        }
        bundle.putBooleanArray(str, zArr);
    }

    public static Bundle b(defpackage.fq1 fq1Var) {
        fq1Var.getClass();
        Bundle bundleE = e(fq1Var);
        return bundleE == null ? new Bundle() : bundleE;
    }

    public static double c(defpackage.fq1 fq1Var, String str) {
        str.getClass();
        if (fq1Var == null) {
            return 1.0d;
        }
        try {
            return fq1Var.A(str).c();
        } catch (Exception unused) {
            return 1.0d;
        }
    }

    public static defpackage.pp1 d(defpackage.fq1 fq1Var, String str) {
        str.getClass();
        if (fq1Var == null) {
            return null;
        }
        try {
            return fq1Var.B(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bundle e(defpackage.fq1 fq1Var) {
        fq1Var.getClass();
        try {
            Bundle bundle = new Bundle();
            Iterator it = ((defpackage.hx1) fq1Var.a.keySet()).iterator();
            while (((gx1) it).hasNext()) {
                String str = (String) ((gx1) it).c().f;
                defpackage.xp1 xp1VarA = fq1Var.A(str);
                xp1VarA.getClass();
                if (xp1VarA instanceof defpackage.iq1) {
                    defpackage.iq1 iq1VarP = xp1VarA.p();
                    str.getClass();
                    a(iq1VarP, bundle, str);
                } else if (xp1VarA instanceof defpackage.pp1) {
                    defpackage.pp1 pp1VarK = xp1VarA.k();
                    str.getClass();
                    a(pp1VarK, bundle, str);
                } else if (xp1VarA instanceof defpackage.fq1) {
                    bundle.putBundle(str, b(xp1VarA.o()));
                }
            }
            return bundle;
        } catch (Exception e) {
            List list = n95.a(e, e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static long e(defpackage.fq1 fq1Var, String str) {
        str.getClass();
        if (fq1Var == null) {
            return 0L;
        }
        try {
            return fq1Var.A(str).q();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static String a(defpackage.fq1 fq1Var, String str) {
        fq1Var.getClass();
        str.getClass();
        String strS = fq1Var.A(str).s();
        strS.getClass();
        return strS;
    }

    public static Bundle a(String str) {
        str.getClass();
        try {
            return e(defpackage.sg0.U(str).o());
        } catch (Exception e) {
            List list = n95.a(e, e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static defpackage.fq1 a(defpackage.xp1 xp1Var) {
        if (xp1Var == null) {
            return null;
        }
        try {
            return xp1Var.o();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(defpackage.fq1 fq1Var, String str, boolean z) {
        str.getClass();
        if (fq1Var != null) {
            try {
                return fq1Var.A(str).b();
            } catch (Exception unused) {
            }
        }
        return z;
    }

    public static Object a(defpackage.iq1 iq1Var) {
        Serializable serializable = iq1Var.a;
        if (serializable instanceof Boolean) {
            return Boolean.valueOf(iq1Var.b());
        }
        if (serializable instanceof Number) {
            Number numberR = iq1Var.r();
            int iIntValue = numberR.intValue();
            double dDoubleValue = numberR.doubleValue();
            if (iIntValue == dDoubleValue) {
                return Integer.valueOf(iIntValue);
            }
            return Double.valueOf(dDoubleValue);
        }
        if (serializable instanceof String) {
            return iq1Var.s();
        }
        sp3 sp3Var = fp0.a;
        fp0.c("Unexpected primitive json type: " + iq1Var, null);
        return null;
    }

    public static void a(defpackage.iq1 iq1Var, Bundle bundle, String str) {
        Serializable serializable = iq1Var.a;
        if (serializable instanceof Boolean) {
            bundle.putBoolean(str, iq1Var.b());
            return;
        }
        if (serializable instanceof Number) {
            Number numberR = iq1Var.r();
            int iIntValue = numberR.intValue();
            double dDoubleValue = numberR.doubleValue();
            if (iIntValue == dDoubleValue) {
                bundle.putInt(str, iIntValue);
                return;
            } else {
                bundle.putDouble(str, dDoubleValue);
                return;
            }
        }
        if (serializable instanceof String) {
            bundle.putString(str, iq1Var.s());
            return;
        }
        sp3 sp3Var = fp0.a;
        fp0.c("Unexpected primitive json type: " + iq1Var, null);
    }

    public static int a(defpackage.fq1 fq1Var, String str, int i) {
        str.getClass();
        if (fq1Var != null) {
            try {
                return fq1Var.A(str).e();
            } catch (Exception unused) {
            }
        }
        return i;
    }

    public static boolean a(defpackage.fq1 fq1Var) {
        fq1Var.getClass();
        return fq1Var.A("isSuccessful").b();
    }

    public static defpackage.fq1 a(defpackage.fq1 fq1Var, String str, defpackage.fq1 fq1Var2) {
        str.getClass();
        if (fq1Var == null) {
            return fq1Var2;
        }
        try {
            return fq1Var.D(str);
        } catch (Exception unused) {
            return fq1Var2;
        }
    }

    public static defpackage.fq1 a(defpackage.pp1 pp1Var, int i) {
        if (pp1Var == null) {
            return null;
        }
        ArrayList arrayList = pp1Var.a;
        if (i >= arrayList.size()) {
            return null;
        }
        try {
            return ((defpackage.xp1) arrayList.get(i)).o();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(defpackage.fq1 fq1Var, String str, String str2) {
        str.getClass();
        str2.getClass();
        if (fq1Var != null) {
            try {
                String strS = fq1Var.A(str).s();
                strS.getClass();
                return strS;
            } catch (Exception unused) {
            }
        }
        return str2;
    }
}
