package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class s20 {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;
    public Object d;
    public final Serializable e;
    public Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public s20(String str) {
        this.a = 1;
        str.getClass();
        ve veVar = new ve(6, (byte) (0 == true ? 1 : 0));
        veVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        veVar.d = iArr;
        veVar.b = -1;
        this.c = veVar;
        this.e = new StringBuilder();
        this.f = str;
    }

    public static /* synthetic */ void m(s20 s20Var, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = s20Var.b;
        }
        s20Var.l(i, str, (i2 & 4) != 0 ? "" : "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        throw null;
    }

    public void A(View view) {
        if (((ArrayList) this.e).remove(view)) {
            io2 io2Var = (io2) this.c;
            o33 o33VarN = RecyclerView.N(view);
            if (o33VarN != null) {
                RecyclerView recyclerView = (RecyclerView) io2Var.b;
                int i = o33VarN.p;
                if (recyclerView.R()) {
                    o33VarN.q = i;
                    recyclerView.v0.add(o33VarN);
                } else {
                    o33VarN.a.setImportantForAccessibility(i);
                }
                o33VarN.p = 0;
            }
        }
    }

    public void a(View view, int i, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((io2) this.c).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : r(i);
        ((r20) this.d).f(childCount, z);
        if (z) {
            u(view);
        }
        recyclerView.addView(view, childCount);
        o33 o33VarN = RecyclerView.N(view);
        p23 p23Var = recyclerView.m;
        if (p23Var != null && o33VarN != null) {
            p23Var.n(o33VarN);
        }
        ArrayList arrayList = recyclerView.D;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((z23) recyclerView.D.get(size)).d(view);
            }
        }
    }

    public int b(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.e).append((char) (o(charSequence, i + 3) + (o(charSequence, i) << 12) + (o(charSequence, i + 1) << 8) + (o(charSequence, i + 2) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return b(charSequence, this.b);
        }
        m(this, "Unexpected EOF during unicode escape", 0, 6);
        throw null;
    }

    public void c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) ((io2) this.c).b;
        int childCount = i < 0 ? recyclerView.getChildCount() : r(i);
        ((r20) this.d).f(childCount, z);
        if (z) {
            u(view);
        }
        o33 o33VarN = RecyclerView.N(view);
        if (o33VarN != null) {
            if (!o33VarN.l() && !o33VarN.q()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(o33VarN);
                xw.n(sb, recyclerView.B());
                return;
            } else {
                if (RecyclerView.E0) {
                    Log.d("RecyclerView", "reAttach " + o33VarN);
                }
                o33VarN.j &= -257;
            }
        } else if (RecyclerView.D0) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            String strB = recyclerView.B();
            sb2.append(", index: ");
            sb2.append(childCount);
            sb2.append(strB);
            throw new IllegalArgumentException(sb2.toString());
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    public boolean d() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public void e(int i, String str) {
        String str2 = (String) this.f;
        if (str2.length() - i < str.length()) {
            m(this, "Unexpected end of boolean literal", 0, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                m(this, "Expected valid boolean literal prefix, but had '" + j() + '\'', 0, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public String f() {
        String string;
        StringBuilder sb = (StringBuilder) this.e;
        String str = (String) this.f;
        g('\"');
        int i = this.b;
        int iR = bs3.R(str, '\"', i, 4);
        if (iR == -1) {
            j();
            n((byte) 1, false);
            throw null;
        }
        int i2 = i;
        while (i2 < iR) {
            if (str.charAt(i2) == '\\') {
                int iV = this.b;
                char cCharAt = str.charAt(i2);
                boolean z = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) str, iV, i2);
                        int iV2 = v(i2 + 1);
                        if (iV2 == -1) {
                            m(this, "Expected escape sequence to continue, got EOF", 0, 6);
                            throw null;
                        }
                        int iB = iV2 + 1;
                        char cCharAt2 = str.charAt(iV2);
                        if (cCharAt2 == 'u') {
                            iB = b(str, iB);
                        } else {
                            char c = cCharAt2 < 'u' ? y10.a[cCharAt2] : (char) 0;
                            if (c == 0) {
                                m(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        iV = v(iB);
                        if (iV == -1) {
                            m(this, "Unexpected EOF", iV, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str.length()) {
                            sb.append((CharSequence) str, iV, i2);
                            iV = v(i2);
                            if (iV == -1) {
                                m(this, "Unexpected EOF", iV, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            cCharAt = str.charAt(i2);
                        }
                    }
                    i2 = iV;
                    z = true;
                    cCharAt = str.charAt(i2);
                }
                if (z) {
                    sb.append((CharSequence) str, iV, i2);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    string = string2;
                } else {
                    string = str.subSequence(iV, i2).toString();
                }
                this.b = i2 + 1;
                return string;
            }
            i2++;
        }
        this.b = iR + 1;
        return str.substring(i, iR);
    }

    public void g(char c) {
        int i = this.b;
        if (i == -1) {
            z(c);
            throw null;
        }
        String str = (String) this.f;
        while (i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                if (cCharAt == c) {
                    return;
                }
                z(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        z(c);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0177, code lost:
    
        defpackage.ki4.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x017a, code lost:
    
        return r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x017b, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017c, code lost:
    
        if (r14 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x017e, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0183, code lost:
    
        if (r10 == Long.MIN_VALUE) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0186, code lost:
    
        return -r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0187, code lost:
    
        m(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x018b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x018c, code lost:
    
        m(r24, "Expected numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0191, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e5, code lost:
    
        m(r24, "Unexpected symbol '" + r5 + "' in numeric literal", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fc, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00fd, code lost:
    
        if (r12 == r1) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ff, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0101, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0102, code lost:
    
        if (r1 == r12) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0104, code lost:
    
        if (r14 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0108, code lost:
    
        if (r1 == (r12 - 1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x010e, code lost:
    
        if (r3 == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0110, code lost:
    
        if (r5 == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0118, code lost:
    
        if (r2.charAt(r12) != '\"') goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x011a, code lost:
    
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x011d, code lost:
    
        m(r24, "Expected closing quotation mark", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0123, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0124, code lost:
    
        m(r24, "EOF", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0128, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0129, code lost:
    
        r24.b = r12;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x012d, code lost:
    
        if (r13 == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x012f, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0132, code lost:
    
        if (r11 != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0134, code lost:
    
        r3 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x013c, code lost:
    
        if (r11 != true) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x013e, code lost:
    
        r3 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0143, code lost:
    
        r1 = r1 * r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0148, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x014e, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0156, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0158, code lost:
    
        r10 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x015a, code lost:
    
        m(r24, "Can't convert " + r1 + " to Long", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0171, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0172, code lost:
    
        m(r24, "Numeric value overflow", 0, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0176, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long h() {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s20.h():long");
    }

    public String i() {
        String str = (String) this.d;
        if (str == null) {
            return f();
        }
        str.getClass();
        this.d = null;
        return str;
    }

    public String j() {
        String string;
        StringBuilder sb = (StringBuilder) this.e;
        String str = (String) this.f;
        String str2 = (String) this.d;
        if (str2 != null) {
            str2.getClass();
            this.d = null;
            return str2;
        }
        int iX = x();
        if (iX >= str.length() || iX == -1) {
            m(this, "EOF", iX, 4);
            throw null;
        }
        byte bJ = jg0.j(str.charAt(iX));
        if (bJ == 1) {
            return i();
        }
        if (bJ != 0) {
            m(this, "Expected beginning of the string, but got " + str.charAt(iX), 0, 6);
            throw null;
        }
        boolean z = false;
        while (jg0.j(str.charAt(iX)) == 0) {
            iX++;
            if (iX >= str.length()) {
                sb.append((CharSequence) str, this.b, iX);
                int iV = v(iX);
                if (iV == -1) {
                    this.b = iX;
                    sb.append((CharSequence) str, 0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iX = iV;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str, i, iX);
            String string3 = sb.toString();
            sb.setLength(0);
            string = string3;
        } else {
            string = str.subSequence(i, iX).toString();
        }
        this.b = iX;
        return string;
    }

    public void k(int i) {
        int iR = r(i);
        ((r20) this.d).h(iR);
        RecyclerView recyclerView = (RecyclerView) ((io2) this.c).b;
        View childAt = recyclerView.getChildAt(iR);
        if (childAt != null) {
            o33 o33VarN = RecyclerView.N(childAt);
            if (o33VarN != null) {
                if (o33VarN.l() && !o33VarN.q()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(o33VarN);
                    xw.n(sb, recyclerView.B());
                    return;
                } else {
                    if (RecyclerView.E0) {
                        Log.d("RecyclerView", "tmpDetach " + o33VarN);
                    }
                    o33VarN.a(256);
                }
            }
        } else if (RecyclerView.D0) {
            throw new IllegalArgumentException("No view at offset " + iR + recyclerView.B());
        }
        recyclerView.detachViewFromParent(iR);
    }

    public void l(int i, String str, String str2) {
        str2.getClass();
        throw a74.c(i, (String) this.f, str + " at path: " + ((ve) this.c).f() + (str2.length() == 0 ? "" : "\n".concat(str2)));
    }

    public void n(byte b, boolean z) {
        String str = (String) this.f;
        String strC = jg0.C(b);
        int i = this.b;
        int i2 = z ? i - 1 : i;
        m(this, s82.r("Expected ", strC, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, 4);
        throw null;
    }

    public int o(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, 6);
        throw null;
    }

    public View p(int i) {
        return ((RecyclerView) ((io2) this.c).b).getChildAt(r(i));
    }

    public int q() {
        return ((RecyclerView) ((io2) this.c).b).getChildCount() - ((ArrayList) this.e).size();
    }

    public int r(int i) {
        r20 r20Var = (r20) this.d;
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) ((io2) this.c).b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            int iB = i - (i2 - r20Var.b(i2));
            if (iB == 0) {
                while (r20Var.e(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    public View s(int i) {
        return ((RecyclerView) ((io2) this.c).b).getChildAt(i);
    }

    public int t() {
        return ((RecyclerView) ((io2) this.c).b).getChildCount();
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return ((r20) this.d).toString() + ", hidden list:" + ((ArrayList) this.e).size();
            default:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.f);
                sb.append("', currentPosition=");
                return s82.s(sb, this.b, ')');
        }
    }

    public void u(View view) {
        ((ArrayList) this.e).add(view);
        io2 io2Var = (io2) this.c;
        o33 o33VarN = RecyclerView.N(view);
        if (o33VarN != null) {
            View view2 = o33VarN.a;
            RecyclerView recyclerView = (RecyclerView) io2Var.b;
            int i = o33VarN.q;
            if (i != -1) {
                o33VarN.p = i;
            } else {
                o33VarN.p = view2.getImportantForAccessibility();
            }
            if (!recyclerView.R()) {
                view2.setImportantForAccessibility(4);
            } else {
                o33VarN.q = 4;
                recyclerView.v0.add(o33VarN);
            }
        }
    }

    public int v(int i) {
        if (i < ((String) this.f).length()) {
            return i;
        }
        return -1;
    }

    public void w(int i) {
        io2 io2Var = (io2) this.c;
        int i2 = this.b;
        if (i2 == 1) {
            xw.p("Cannot call removeView(At) within removeView(At)");
            return;
        }
        if (i2 == 2) {
            xw.p("Cannot call removeView(At) within removeViewIfHidden");
            return;
        }
        try {
            int iR = r(i);
            View childAt = ((RecyclerView) io2Var.b).getChildAt(iR);
            if (childAt == null) {
                this.b = 0;
                this.f = null;
                return;
            }
            this.b = 1;
            this.f = childAt;
            if (((r20) this.d).h(iR)) {
                A(childAt);
            }
            io2Var.u(iR);
            this.b = 0;
            this.f = null;
        } catch (Throwable th) {
            this.b = 0;
            this.f = null;
            throw th;
        }
    }

    public int x() {
        char cCharAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.f;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    public boolean y() {
        int iX = x();
        String str = (String) this.f;
        if (iX >= str.length() || iX == -1 || str.charAt(iX) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public void z(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String strJ = j();
                this.b = i;
                if (um1.d(strJ, "null")) {
                    l(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        n(jg0.j(c), true);
        throw null;
    }

    public s20(io2 io2Var) {
        this.a = 0;
        this.b = 0;
        this.c = io2Var;
        this.d = new r20();
        this.e = new ArrayList();
    }
}
