package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rb5 implements Iterable, Serializable {
    public static final sb5 b = new sb5(wd5.b);
    public int a = 0;

    static {
        int i = fb5.a;
    }

    public static int q(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            ki4.o(pk4.l(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            ki4.o(pk4.j(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        ki4.o(pk4.j(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static sb5 r(byte[] bArr, int i, int i2) {
        try {
            q(i, i + i2, bArr.length);
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return new sb5(bArr2);
        } catch (be5 e) {
            ki4.h("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ boolean s(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        q(i, i4, bArr.length);
        q(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte b(int i);

    public abstract byte c(int i);

    public abstract int d(int i, int i2);

    public abstract int e();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rb5)) {
            return false;
        }
        rb5 rb5Var = (rb5) obj;
        int iE = e();
        if (iE != rb5Var.e()) {
            return false;
        }
        if (iE == 0) {
            return true;
        }
        int i = this.a;
        int i2 = rb5Var.a;
        if (i == 0 || i2 == 0 || i == i2) {
            return p(rb5Var);
        }
        return false;
    }

    public final int hashCode() {
        int iD = this.a;
        if (iD == 0) {
            int iE = e();
            iD = d(iE, iE);
            if (iD == 0) {
                iD = 1;
            }
            this.a = iD;
        }
        return iD;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zx(this);
    }

    public abstract rb5 k(int i, int i2);

    public abstract void o(yb5 yb5Var);

    public abstract boolean p(rb5 rb5Var);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iE = e();
        String strI = e() <= 50 ? as4.I(this) : as4.I(k(0, 47)).concat("...");
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iE);
        sb.append(" contents=\"");
        return pk4.p(sb, strI, "\">");
    }
}
