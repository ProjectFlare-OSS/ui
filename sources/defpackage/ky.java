package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ky implements Iterable, Serializable {
    public static final hy b = new hy(lm1.b);
    public static final ey c;
    public int a;

    static {
        c = yb.a() ? new uk5(18) : new xm5(16);
    }

    public static int c(int i, int i2, int i3) {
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

    public static hy d(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new hy(c.a(bArr, i, i2));
    }

    public abstract byte b(int i);

    public abstract void e(int i, byte[] bArr);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        hy hyVar = (hy) this;
        int iO = hyVar.o();
        int i2 = size;
        for (int i3 = iO; i3 < iO + size; i3++) {
            i2 = (i2 * 31) + hyVar.d[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public final byte[] k() {
        int size = size();
        if (size == 0) {
            return lm1.b;
        }
        byte[] bArr = new byte[size];
        e(size, bArr);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = k85.h(this);
        } else {
            hy hyVar = (hy) this;
            int iC = c(0, 47, hyVar.size());
            strConcat = k85.h(iC == 0 ? b : new ay(hyVar.d, hyVar.o(), iC)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return pk4.p(sb, strConcat, "\">");
    }
}
