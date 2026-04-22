package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y53 {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final ih1 b;
    public String c;
    public hh1 d;
    public final r53 e = new r53();
    public final te2 f;
    public e72 g;
    public final boolean h;
    public final bk1 i;
    public final xg0 j;
    public v53 k;

    public y53(String str, ih1 ih1Var, String str2, ge1 ge1Var, e72 e72Var, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = ih1Var;
        this.c = str2;
        this.g = e72Var;
        this.h = z;
        if (ge1Var != null) {
            this.f = ge1Var.c();
        } else {
            this.f = new te2(25);
        }
        if (z2) {
            this.j = new xg0(15);
            return;
        }
        if (z3) {
            bk1 bk1Var = new bk1(11);
            this.i = bk1Var;
            e72 e72Var2 = ob2.f;
            e72Var2.getClass();
            if (e72Var2.b.equals("multipart")) {
                bk1Var.c = e72Var2;
            } else {
                ms1.p(e72Var2, "multipart != ");
                throw null;
            }
        }
    }

    public final void a(String str, String str2, boolean z) {
        xg0 xg0Var = this.j;
        if (z) {
            xg0Var.getClass();
            str.getClass();
            ((ArrayList) xg0Var.b).add(u11.l(0, 0, 83, str, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            ((ArrayList) xg0Var.c).add(u11.l(0, 0, 83, str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            return;
        }
        xg0Var.getClass();
        str.getClass();
        ((ArrayList) xg0Var.b).add(u11.l(0, 0, 91, str, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
        ((ArrayList) xg0Var.c).add(u11.l(0, 0, 91, str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
    }

    public final void b(String str, String str2, boolean z) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = e72.d;
                this.g = jw.o(str2);
                return;
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException(s82.p("Malformed content type: ", str2), e);
            }
        }
        te2 te2Var = this.f;
        if (z) {
            te2Var.p(str, str2);
        } else {
            te2Var.c(str, str2);
        }
    }

    public final void c(ge1 ge1Var, v53 v53Var) {
        bk1 bk1Var = this.i;
        bk1Var.getClass();
        v53Var.getClass();
        if (ge1Var.a("Content-Type") != null) {
            xw.l("Unexpected header: Content-Type");
        } else if (ge1Var.a("Content-Length") != null) {
            xw.l("Unexpected header: Content-Length");
        } else {
            ((ArrayList) bk1Var.d).add(new nb2(ge1Var, v53Var));
        }
    }

    public final void d(String str, String str2, boolean z) {
        hh1 hh1Var;
        String str3 = this.c;
        if (str3 != null) {
            ih1 ih1Var = this.b;
            ih1Var.getClass();
            try {
                hh1Var = new hh1(0);
                hh1Var.e(ih1Var, str3);
            } catch (IllegalArgumentException unused) {
                hh1Var = null;
            }
            this.d = hh1Var;
            if (hh1Var == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(ih1Var);
                tk3.n(sb, ", Relative: ", this.c);
                return;
            }
            this.c = null;
        }
        hh1 hh1Var2 = this.d;
        if (z) {
            hh1Var2.getClass();
            str.getClass();
            if (((ArrayList) hh1Var2.i) == null) {
                hh1Var2.i = new ArrayList();
            }
            ArrayList arrayList = (ArrayList) hh1Var2.i;
            arrayList.getClass();
            arrayList.add(u11.l(0, 0, 211, str, " \"'<>#&="));
            ArrayList arrayList2 = (ArrayList) hh1Var2.i;
            arrayList2.getClass();
            arrayList2.add(str2 != null ? u11.l(0, 0, 211, str2, " \"'<>#&=") : null);
            return;
        }
        hh1Var2.getClass();
        str.getClass();
        if (((ArrayList) hh1Var2.i) == null) {
            hh1Var2.i = new ArrayList();
        }
        ArrayList arrayList3 = (ArrayList) hh1Var2.i;
        arrayList3.getClass();
        arrayList3.add(u11.l(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~"));
        ArrayList arrayList4 = (ArrayList) hh1Var2.i;
        arrayList4.getClass();
        arrayList4.add(str2 != null ? u11.l(0, 0, 219, str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~") : null);
    }
}
