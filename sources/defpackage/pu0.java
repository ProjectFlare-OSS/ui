package defpackage;

import android.os.Bundle;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pu0 {
    public static final long[] f = new long[0];
    public final /* synthetic */ int a = 1;
    public long b;
    public Object c;
    public Serializable d;
    public final Object e;

    public pu0(ng3 ng3Var, yp1 yp1Var) {
        ng3Var.getClass();
        this.c = ng3Var;
        this.d = yp1Var;
        int iF = ng3Var.f();
        if (iF <= 64) {
            this.b = iF != 64 ? (-1) << iF : 0L;
            this.e = f;
            return;
        }
        this.b = 0L;
        int i = (iF - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iF & 63) != 0) {
            jArr[i - 1] = (-1) << iF;
        }
        this.e = jArr;
    }

    public static pu0 a(p55 p55Var) {
        return new pu0(p55Var.f, p55Var.h, p55Var.g.G(), p55Var.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100 A[PHI: r6 r16 r17
      0x0100: PHI (r6v3 android.database.Cursor) = (r6v4 android.database.Cursor), (r6v6 android.database.Cursor) binds: [B:61:0x012b, B:46:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r16v3 oh5) = (r16v5 oh5), (r16v9 oh5) binds: [B:61:0x012b, B:46:0x00f9] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r17v2 long) = (r17v4 long), (r17v7 long) binds: [B:61:0x012b, B:46:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.oh5 b(java.lang.String r22, defpackage.oh5 r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu0.b(java.lang.String, oh5):oh5");
    }

    public p55 c() {
        return new p55((String) this.c, new n55(new Bundle((Bundle) this.e)), (String) this.d, this.b);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                String str = (String) this.d;
                String string = ((Bundle) this.e).toString();
                int length = String.valueOf(str).length();
                String str2 = (String) this.c;
                StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
                pk4.u(sb, "origin=", str, ",name=", str2);
                return pk4.p(sb, ",params=", string);
            default:
                return super.toString();
        }
    }

    public pu0(String str, String str2, Bundle bundle, long j) {
        this.c = str;
        this.d = str2;
        this.e = bundle;
        this.b = j;
    }
}
