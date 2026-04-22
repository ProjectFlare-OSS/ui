package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class iy implements Iterable, Serializable {
    public static final iy c = new iy(mm1.b);
    public static final fy d;
    public int a = 0;
    public final byte[] b;

    static {
        d = zb.a() ? new ul5(18) : new uk5(17);
    }

    public iy(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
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

    public static iy d(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new iy(d.a(bArr, i, i2));
    }

    public byte b(int i) {
        return this.b[i];
    }

    public int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof iy) && size() == ((iy) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof iy)) {
                return obj.equals(this);
            }
            iy iyVar = (iy) obj;
            int i = this.a;
            int i2 = iyVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > iyVar.size()) {
                    ki4.b(size, size());
                    return false;
                }
                if (size > iyVar.size()) {
                    StringBuilder sbR = pk4.r(size, "Ran off end of other: 0, ", ", ");
                    sbR.append(iyVar.size());
                    throw new IllegalArgumentException(sbR.toString());
                }
                byte[] bArr = iyVar.b;
                int iE = e() + size;
                int iE2 = e();
                int iE3 = iyVar.e();
                while (iE2 < iE) {
                    if (this.b[iE2] == bArr[iE3]) {
                        iE2++;
                        iE3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iE = e();
        int i2 = size;
        for (int i3 = iE; i3 < iE + size; i3++) {
            i2 = (i2 * 31) + this.b[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zx(this);
    }

    public byte k(int i) {
        return this.b[i];
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = n95.q(this);
        } else {
            int iC = c(0, 47, size());
            strConcat = n95.q(iC == 0 ? c : new cy(this.b, e(), iC)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return pk4.p(sb, strConcat, "\">");
    }
}
