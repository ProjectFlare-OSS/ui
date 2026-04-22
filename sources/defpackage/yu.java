package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yu implements er1 {
    public static final yu a = new yu();
    public static final cx2 b = new cx2("kotlin.Boolean", xw2.g);

    @Override // defpackage.er1
    public final Object a(v6 v6Var) {
        boolean z;
        boolean z2;
        v6Var.getClass();
        s20 s20Var = (s20) v6Var.d;
        int iX = s20Var.x();
        String str = (String) s20Var.f;
        if (iX == str.length()) {
            s20.m(s20Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(iX) == '\"') {
            iX++;
            z = true;
        } else {
            z = false;
        }
        int iV = s20Var.v(iX);
        if (iV >= str.length() || iV == -1) {
            s20.m(s20Var, "EOF", 0, 6);
            throw null;
        }
        int i = iV + 1;
        int iCharAt = str.charAt(iV) | ' ';
        if (iCharAt == 102) {
            s20Var.e(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                s20.m(s20Var, "Expected valid boolean literal prefix, but had '" + s20Var.j() + '\'', 0, 6);
                throw null;
            }
            s20Var.e(i, "rue");
            z2 = true;
        }
        if (z) {
            if (s20Var.b == str.length()) {
                s20.m(s20Var, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(s20Var.b) != '\"') {
                s20.m(s20Var, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            s20Var.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // defpackage.er1
    public final void b(m00 m00Var, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (m00Var.a) {
            m00Var.l(String.valueOf(zBooleanValue));
        } else {
            ((y75) ((gv) m00Var.b).c).p(String.valueOf(zBooleanValue));
        }
    }

    @Override // defpackage.er1
    public final ng3 d() {
        return b;
    }
}
