package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class bs3 extends is3 {
    public static boolean N(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (S(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (Q(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean O(CharSequence charSequence, char c) {
        charSequence.getClass();
        return R(charSequence, c, 0, 2) >= 0;
    }

    public static final int P(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? Q(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int Q(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        wl1 wl1Var;
        if (z2) {
            charSequence.getClass();
            int length = charSequence.length() - 1;
            if (i > length) {
                i = length;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            wl1Var = new wl1(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length2 = charSequence.length();
            if (i2 > length2) {
                i2 = length2;
            }
            wl1Var = new yl1(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = wl1Var.c;
        int i4 = wl1Var.b;
        int i5 = wl1Var.a;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (!Z(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        if (i5 == i4) {
                            break;
                        }
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    } else {
                        return i5;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (!is3.H(0, i6, str.length(), str, (String) charSequence, z6)) {
                    if (i6 == i4) {
                        break;
                    }
                    i6 += i3;
                    z = z6;
                } else {
                    return i6;
                }
            }
        }
        return -1;
    }

    public static int R(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? T(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int S(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return P(charSequence, str, i, z);
    }

    public static final int T(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(bm.m0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (n52.p(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    public static boolean U(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!n52.u(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char V(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int W(int i, String str, String str2) {
        int length;
        if ((i & 2) != 0) {
            str.getClass();
            length = str.length() - 1;
        } else {
            length = 0;
        }
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, length);
    }

    public static int X(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            str.getClass();
            i = str.length() - 1;
        }
        str.getClass();
        return str.lastIndexOf(c, i);
    }

    public static List Y(String str) {
        ax1 ax1Var = new ax1(str);
        if (!ax1Var.hasNext()) {
            return cw0.a;
        }
        Object next = ax1Var.next();
        if (!ax1Var.hasNext()) {
            return ei4.r(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (ax1Var.hasNext()) {
            arrayList.add(ax1Var.next());
        }
        return arrayList;
    }

    public static final boolean Z(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!n52.p(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String a0(String str, String str2) {
        return is3.K(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static final void b0(int i) {
        if (i >= 0) {
            return;
        }
        xw.o(pk4.k(i, "Limit must be non-negative, but was "));
    }

    public static final List c0(int i, CharSequence charSequence, String str) {
        b0(i);
        int iP = P(charSequence, str, 0, false);
        if (iP == -1 || i == 1) {
            return ei4.r(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iP).toString());
            length = str.length() + iP;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iP = P(charSequence, str, length, false);
        } while (iP != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List d0(String str, int i, String[] strArr) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        str.getClass();
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                return c0(i2, str, str2);
            }
        }
        b0(i2);
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        lg3 lg3Var = new lg3(new sn0(str, i2, new r90(5, listAsList)));
        ArrayList arrayList = new ArrayList(m50.E(lg3Var, 10));
        Iterator it = lg3Var.iterator();
        while (true) {
            rn0 rn0Var = (rn0) it;
            if (!rn0Var.hasNext()) {
                return arrayList;
            }
            yl1 yl1Var = (yl1) rn0Var.next();
            yl1Var.getClass();
            arrayList.add(str.subSequence(yl1Var.a, yl1Var.b + 1).toString());
        }
    }

    public static List e0(String str, char[] cArr) {
        if (cArr.length == 1) {
            return c0(0, str, String.valueOf(cArr[0]));
        }
        b0(0);
        lg3 lg3Var = new lg3(new sn0(str, 0, new r90(4, cArr)));
        ArrayList arrayList = new ArrayList(m50.E(lg3Var, 10));
        Iterator it = lg3Var.iterator();
        while (true) {
            rn0 rn0Var = (rn0) it;
            if (!rn0Var.hasNext()) {
                return arrayList;
            }
            yl1 yl1Var = (yl1) rn0Var.next();
            yl1Var.getClass();
            arrayList.add(str.subSequence(yl1Var.a, yl1Var.b + 1).toString());
        }
    }

    public static String f0(String str, String str2, String str3) {
        int iS = S(str, str2, 0, false, 6);
        return iS == -1 ? str3 : str.substring(str2.length() + iS, str.length());
    }

    public static String g0(int i, String str) {
        str.getClass();
        if (i < 0) {
            xw.o(pk4.l(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static Boolean h0(String str) {
        str.getClass();
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static CharSequence i0(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zU = n52.u(str.charAt(!z ? i : length));
            if (z) {
                if (!zU) {
                    break;
                }
                length--;
            } else if (zU) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1);
    }
}
