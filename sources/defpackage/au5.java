package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class au5 implements Iterable, Serializable {
    public static final au5 c = new au5(tv5.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = ot5.a;
    }

    public au5(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static void k(int i) {
        if (((i - 47) | 47) >= 0) {
            return;
        }
        ki4.o(pk4.k(i, "End index: 47 >= "));
    }

    public byte b(int i) {
        return this.b[i];
    }

    public byte c(int i) {
        return this.b[i];
    }

    public int d() {
        return this.b.length;
    }

    public final boolean e(au5 au5Var) {
        if (!(au5Var instanceof au5)) {
            return au5Var.e(this);
        }
        int iD = d();
        if (iD > au5Var.d()) {
            ki4.b(iD, d());
            return false;
        }
        if (iD > au5Var.d()) {
            xw.l(pk4.j(iD, au5Var.d(), "Ran off end of other: 0, ", ", "));
            return false;
        }
        byte[] bArr = au5Var.b;
        int i = 0;
        int i2 = 0;
        while (i < iD) {
            if (this.b[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof au5)) {
            return false;
        }
        au5 au5Var = (au5) obj;
        int iD = d();
        if (iD != au5Var.d()) {
            return false;
        }
        if (iD == 0) {
            return true;
        }
        int i = this.a;
        int i2 = au5Var.a;
        if (i == 0 || i2 == 0 || i == i2) {
            return e(au5Var);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int iD = d();
        int i2 = iD;
        for (int i3 = 0; i3 < iD; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zx(this);
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iD = d();
        if (d() <= 50) {
            strConcat = cf1.S(this);
        } else {
            k(d());
            byte[] bArr = this.b;
            wt5 wt5Var = new wt5(bArr);
            k(bArr.length);
            strConcat = cf1.S(wt5Var).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iD);
        sb.append(" contents=\"");
        return pk4.p(sb, strConcat, "\">");
    }
}
