package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w41 implements Comparator {
    public static final w41 b = new w41(0);
    public static final w41 c = new w41(1);
    public static final w41 d = new w41(2);
    public static final w41 e = new w41(3);
    public static final w41 f = new w41(4);
    public static final w41 g = new w41(5);
    public static final /* synthetic */ w41 h = new w41(6);
    public static final /* synthetic */ w41 i = new w41(22);
    public final /* synthetic */ int a;

    public /* synthetic */ w41(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                v41 v41Var = (v41) obj;
                v41 v41Var2 = (v41) obj2;
                if (nl1.B(v41Var) && nl1.B(v41Var2)) {
                    du1 du1VarX = jg0.x(v41Var);
                    du1 du1VarX2 = jg0.x(v41Var2);
                    if (!um1.d(du1VarX, du1VarX2)) {
                        Object[] objArr = new du1[16];
                        int i2 = 0;
                        while (du1VarX != null) {
                            int i3 = i2 + 1;
                            if (objArr.length < i3) {
                                int length = objArr.length;
                                Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                System.arraycopy(objArr, 0, objArr2, 0, length);
                                objArr = objArr2;
                            }
                            if (i2 != 0) {
                                System.arraycopy(objArr, 0, objArr, 0 + 1, i2 + 0);
                            }
                            objArr[0] = du1VarX;
                            i2++;
                            du1VarX = du1VarX.q();
                        }
                        Object[] objArr3 = new du1[16];
                        int i4 = 0;
                        while (du1VarX2 != null) {
                            int i5 = i4 + 1;
                            if (objArr3.length < i5) {
                                int length2 = objArr3.length;
                                Object[] objArr4 = new Object[Math.max(i5, length2 * 2)];
                                System.arraycopy(objArr3, 0, objArr4, 0, length2);
                                objArr3 = objArr4;
                            }
                            if (i4 != 0) {
                                System.arraycopy(objArr3, 0, objArr3, 0 + 1, i4 + 0);
                            }
                            objArr3[0] = du1VarX2;
                            i4++;
                            du1VarX2 = du1VarX2.q();
                        }
                        int iMin = Math.min(i2 - 1, i4 - 1);
                        if (iMin >= 0) {
                            int i6 = 0;
                            while (um1.d(objArr[i6], objArr3[i6])) {
                                if (i6 != iMin) {
                                    i6++;
                                }
                            }
                            return um1.g(((du1) objArr[i6]).r(), ((du1) objArr3[i6]).r());
                        }
                        xw.p("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (nl1.B(v41Var)) {
                        return -1;
                    }
                    if (nl1.B(v41Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                f23 f23VarH = ((of3) obj).h();
                f23 f23VarH2 = ((of3) obj2).h();
                int iCompare = Float.compare(f23VarH.a, f23VarH2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(f23VarH.b, f23VarH2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(f23VarH.d, f23VarH2.d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(f23VarH.c, f23VarH2.c);
            case 2:
                du1 du1Var = (du1) obj;
                du1 du1Var2 = (du1) obj2;
                int iG = um1.g(du1Var2.q, du1Var.q);
                return iG != 0 ? iG : um1.g(du1Var.hashCode(), du1Var2.hashCode());
            case 3:
                pj2 pj2Var = (pj2) obj;
                pj2 pj2Var2 = (pj2) obj2;
                pj2Var.getClass();
                pj2Var2.getClass();
                boolean z = pj2Var.a;
                boolean z2 = pj2Var2.a;
                if (z != z2) {
                    return Boolean.compare(z2, z);
                }
                int i7 = pj2Var.b;
                int i8 = pj2Var2.b;
                return i7 != i8 ? um1.g(i7, i8) : String.valueOf(pj2Var.e).compareToIgnoreCase(String.valueOf(pj2Var2.e));
            case 4:
                f23 f23VarH3 = ((of3) obj).h();
                f23 f23VarH4 = ((of3) obj2).h();
                int iCompare4 = Float.compare(f23VarH4.c, f23VarH3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(f23VarH3.b, f23VarH4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(f23VarH3.d, f23VarH4.d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(f23VarH4.a, f23VarH3.a);
            case 5:
                gm2 gm2Var = (gm2) obj;
                gm2 gm2Var2 = (gm2) obj2;
                int iCompare7 = Float.compare(((f23) gm2Var.a).b, ((f23) gm2Var2.a).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((f23) gm2Var.a).d, ((f23) gm2Var2.a).d);
            case 6:
                return ((Scope) obj).g.compareTo(((Scope) obj2).g);
            case 7:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 8:
                return vk5.f(Integer.valueOf(((zg) obj).b), Integer.valueOf(((zg) obj2).b));
            case 9:
                return vk5.f(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 10:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int iMin2 = Math.min(str.length(), str2.length());
                int i9 = 4;
                while (true) {
                    if (i9 >= iMin2) {
                        int length3 = str.length();
                        int length4 = str2.length();
                        if (length3 == length4) {
                            return 0;
                        }
                        if (length3 >= length4) {
                            return 1;
                        }
                    } else {
                        char cCharAt = str.charAt(i9);
                        char cCharAt2 = str2.charAt(i9);
                        if (cCharAt == cCharAt2) {
                            i9++;
                        } else if (um1.g(cCharAt, cCharAt2) >= 0) {
                            return 1;
                        }
                    }
                }
                return -1;
            case 11:
                WeakHashMap weakHashMap = s94.a;
                float fG = j94.g((View) obj);
                float fG2 = j94.g((View) obj2);
                if (fG > fG2) {
                    return -1;
                }
                return fG < fG2 ? 1 : 0;
            case 12:
                du1 du1Var3 = (du1) obj;
                du1 du1Var4 = (du1) obj2;
                int iG2 = um1.g(du1Var3.q, du1Var4.q);
                return iG2 != 0 ? iG2 : um1.g(du1Var3.hashCode(), du1Var4.hashCode());
            case 13:
                v91 v91Var = (v91) obj;
                v91 v91Var2 = (v91) obj2;
                RecyclerView recyclerView = v91Var.d;
                if ((recyclerView == null) == (v91Var2.d == null)) {
                    boolean z3 = v91Var.a;
                    if (z3 == v91Var2.a) {
                        int i10 = v91Var2.b - v91Var.b;
                        if (i10 != 0) {
                            return i10;
                        }
                        int i11 = v91Var.c - v91Var2.c;
                        if (i11 != 0) {
                            return i11;
                        }
                        return 0;
                    }
                    if (!z3) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 14:
                String str3 = ((si1) obj).b;
                Locale locale = Locale.getDefault();
                locale.getClass();
                String lowerCase = str3.toLowerCase(locale);
                lowerCase.getClass();
                String str4 = ((si1) obj2).b;
                Locale locale2 = Locale.getDefault();
                locale2.getClass();
                String lowerCase2 = str4.toLowerCase(locale2);
                lowerCase2.getClass();
                return vk5.f(lowerCase, lowerCase2);
            case 15:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 16:
                return ((xo3) obj).b - ((xo3) obj2).b;
            case 17:
                return vk5.f((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 18:
                return vk5.f((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 19:
                return vk5.f(((yw3) obj).a, ((yw3) obj2).a);
            case 20:
                return vk5.f(((ax3) obj).a, ((ax3) obj2).a);
            case 21:
                return ((Scope) obj).g.compareTo(((Scope) obj2).g);
            default:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
        }
    }
}
