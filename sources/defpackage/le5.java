package defpackage;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class le5 extends vd5 {
    public String d;
    public String e;
    public int f;
    public String g;
    public String h;
    public long i;
    public final long j;
    public final long k;
    public List l;
    public String m;
    public int n;
    public String o;
    public String p;
    public long q;
    public String r;

    public le5(ji5 ji5Var, long j, long j2) {
        super(ji5Var);
        this.q = 0L;
        this.r = null;
        this.j = j;
        this.k = j2;
    }

    @Override // defpackage.vd5
    public final boolean s() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x025f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0259  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.aw5 t(java.lang.String r47) {
        /*
            Method dump skipped, instruction units count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.le5.t(java.lang.String):aw5");
    }

    public final void u() {
        String str;
        p();
        ji5 ji5Var = (ji5) this.b;
        ug5 ug5Var = ji5Var.e;
        if5 if5Var = ji5Var.f;
        ji5.j(ug5Var);
        if (ug5Var.w().i(sk5.c)) {
            byte[] bArr = new byte[16];
            iu5 iu5Var = ji5Var.i;
            ji5.j(iu5Var);
            iu5Var.m0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            ji5.l(if5Var);
            if5Var.n.b("Analytics Storage consent is not granted");
            str = null;
        }
        ji5.l(if5Var);
        if5Var.n.b("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.p = str;
        ji5Var.k.getClass();
        this.q = System.currentTimeMillis();
    }

    public final String v() {
        q();
        n95.j(this.d);
        return this.d;
    }

    public final String w() {
        p();
        q();
        n95.j(this.o);
        return this.o;
    }
}
