package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cs3 extends yi1 {
    public static String A(String str) {
        int i = 2;
        return jg3.B(new i01(new r50(i, str), new gh0("    ", 6), i), "\n");
    }

    public static String B(String str) {
        Comparable comparable;
        String strSubstring;
        List listY = bs3.Y(str);
        List list = listY;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!bs3.U((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(m50.E(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!n52.u(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            comparable = (Comparable) it.next();
            while (it.hasNext()) {
                Comparable comparable2 = (Comparable) it.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listY.size();
        int size2 = listY.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            int i3 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            String str3 = (String) obj3;
            if ((i == 0 || i == size2) && bs3.U(str3)) {
                strSubstring = null;
            } else {
                str3.getClass();
                if (iIntValue >= 0) {
                    int length4 = str3.length();
                    if (iIntValue <= length4) {
                        length4 = iIntValue;
                    }
                    strSubstring = str3.substring(length4);
                } else {
                    xw.o(pk4.l(iIntValue, "Requested character count ", " is less than zero."));
                    strSubstring = null;
                }
            }
            if (strSubstring != null) {
                arrayList3.add(strSubstring);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        l50.R(arrayList3, sb, "\n", "", "", -1, "...", null);
        return sb.toString();
    }

    public static String C(String str) {
        if (bs3.U("|")) {
            xw.l("marginPrefix must be non-blank string.");
            return null;
        }
        List listY = bs3.Y(str);
        int length = str.length();
        listY.size();
        int size = listY.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listY) {
            int i2 = i + 1;
            if (i < 0) {
                ei4.A();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && bs3.U(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!n52.u(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && is3.J(i3, str2, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        l50.R(arrayList, sb, "\n", "", "", -1, "...", null);
        return sb.toString();
    }
}
