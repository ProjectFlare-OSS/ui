package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class np1 {
    public static final np1 d = new np1();
    public final j20 a;
    public final m51 b;
    public final te2 c;

    public np1() {
        j20 j20Var = new j20(1);
        m51 m51Var = vk5.c;
        this.a = j20Var;
        this.b = m51Var;
        this.c = new te2(18);
    }

    public final Object a(er1 er1Var, String str) {
        byte bJ;
        er1Var.getClass();
        this.a.getClass();
        s20 s20Var = new s20(str);
        Object objN = new v6(this, lh4.c, s20Var, er1Var.d()).n(er1Var);
        String str2 = (String) s20Var.f;
        int i = s20Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char cCharAt = str2.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                s20Var.b = i2;
                bJ = jg0.j(cCharAt);
                break;
            }
            i = i2;
        }
        s20Var.b = str2.length();
        bJ = 10;
        if (bJ == 10) {
            return objN;
        }
        s20.m(s20Var, "Expected EOF after parsing, but had " + str.charAt(s20Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(er1 er1Var, Object obj) {
        char[] cArr;
        er1Var.getClass();
        y75 y75Var = new y75(5);
        x10 x10Var = x10.c;
        synchronized (x10Var) {
            ql qlVar = x10Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (qlVar.isEmpty() ? null : qlVar.removeLast());
            if (cArr2 != null) {
                x10Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[UserMetadata.MAX_ROLLOUT_ASSIGNMENTS];
        }
        y75Var.c = cArr;
        try {
            lh4 lh4Var = lh4.c;
            m00[] m00VarArr = new m00[lh4.h.a()];
            this.a.getClass();
            new m00(new gv(y75Var), this, lh4Var, m00VarArr).k(er1Var, obj);
            return y75Var.toString();
        } finally {
            y75Var.i();
        }
    }
}
