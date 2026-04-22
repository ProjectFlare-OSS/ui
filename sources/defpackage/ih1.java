package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ih1 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public ih1(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = arrayList2;
        this.h = str5;
        this.i = str6;
        this.j = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(bs3.R(str, ':', length, 4) + 1, bs3.R(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iR = bs3.R(str, '/', length, 4);
        return str.substring(iR, k74.e(iR, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.i;
        int iR = bs3.R(str, '/', length, 4);
        int iE = k74.e(iR, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iR < iE) {
            int i = iR + 1;
            int iF = k74.f(str, '/', i, iE);
            arrayList.add(str.substring(i, iF));
            iR = iF;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.i;
        int iR = bs3.R(str, '?', 0, 6) + 1;
        return str.substring(iR, k74.f(str, '#', iR, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return str.substring(length, k74.e(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ih1) && ((ih1) obj).i.equals(this.i);
    }

    public final String f() {
        hh1 hh1Var;
        try {
            hh1Var = new hh1(0);
            hh1Var.e(this, "/...");
        } catch (IllegalArgumentException unused) {
            hh1Var = null;
        }
        hh1Var.getClass();
        hh1Var.d = u11.l(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        hh1Var.e = u11.l(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        return hh1Var.b().i;
    }

    public final URI g() {
        String strSubstring;
        String strReplaceAll;
        hh1 hh1Var = new hh1(0);
        ArrayList arrayList = (ArrayList) hh1Var.h;
        String str = this.a;
        hh1Var.c = str;
        hh1Var.d = e();
        hh1Var.e = a();
        hh1Var.f = this.d;
        str.getClass();
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.e;
        hh1Var.b = i2 != i ? i2 : -1;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        hh1Var.i = strD != null ? u11.t(u11.l(0, 0, 211, strD, " \"'<>#")) : null;
        if (this.h == null) {
            strSubstring = null;
        } else {
            String str2 = this.i;
            strSubstring = str2.substring(bs3.R(str2, '#', 0, 6) + 1);
        }
        hh1Var.g = strSubstring;
        String str3 = (String) hh1Var.f;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str3).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        hh1Var.f = strReplaceAll;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.set(i3, u11.l(0, 0, 227, (String) arrayList.get(i3), "[]"));
        }
        ArrayList arrayList2 = (ArrayList) hh1Var.i;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                String str4 = (String) arrayList2.get(i4);
                arrayList2.set(i4, str4 != null ? u11.l(0, 0, 195, str4, "\\^`{|}") : null);
            }
        }
        String str5 = (String) hh1Var.g;
        hh1Var.g = str5 != null ? u11.l(0, 0, 163, str5, " \"#<>\\^`{|}") : null;
        String string = hh1Var.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                zz0.m(e);
                return null;
            }
        }
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return this.i;
    }
}
