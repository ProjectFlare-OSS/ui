package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m45 implements Iterable, c45 {
    public final String a;

    public m45(String str) {
        if (str != null) {
            this.a = str;
        } else {
            xw.l("StringValue cannot be null.");
            throw null;
        }
    }

    @Override // defpackage.c45
    public final Boolean a() {
        return Boolean.valueOf(!this.a.isEmpty());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m45) {
            return this.a.equals(((m45) obj).a);
        }
        return false;
    }

    @Override // defpackage.c45
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new i45(1, this);
    }

    @Override // defpackage.c45
    public final Iterator k() {
        return new i45(0, this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e4 A[PHI: r8
      0x02e4: PHI (r8v6 boolean) = (r8v12 boolean), (r8v13 boolean), (r8v16 boolean) binds: [B:100:0x02d0, B:101:0x02d2, B:103:0x02e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02ee A[LOOP:0: B:108:0x02ec->B:109:0x02ee, LOOP_END] */
    @Override // defpackage.c45
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.c45 o(java.lang.String r29, defpackage.k24 r30, java.util.ArrayList r31) {
        /*
            Method dump skipped, instruction units count: 1606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m45.o(java.lang.String, k24, java.util.ArrayList):c45");
    }

    @Override // defpackage.c45
    public final Double p() {
        String str = this.a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // defpackage.c45
    public final c45 q() {
        return new m45(this.a);
    }

    public final String toString() {
        String str = this.a;
        return pk4.q(new StringBuilder(str.length() + 2), "\"", str, "\"");
    }
}
