package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class bo5 implements Iterable, Serializable {
    public static final bo5 c = new bo5(bq5.b);
    public int a = 0;
    public final byte[] b;

    static {
        int i = ln5.a;
    }

    public bo5(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static bo5 e(byte[] bArr, int i, int i2) {
        k(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new bo5(bArr2);
    }

    public static int k(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof bo5) && d() == ((bo5) obj).d()) {
            if (d() == 0) {
                return true;
            }
            if (!(obj instanceof bo5)) {
                return obj.equals(this);
            }
            bo5 bo5Var = (bo5) obj;
            int i = this.a;
            int i2 = bo5Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int iD = d();
                if (iD > bo5Var.d()) {
                    int iD2 = d();
                    StringBuilder sb = new StringBuilder(String.valueOf(iD).length() + 18 + String.valueOf(iD2).length());
                    sb.append("Length too large: ");
                    sb.append(iD);
                    sb.append(iD2);
                    throw new IllegalArgumentException(sb.toString());
                }
                if (iD <= bo5Var.d()) {
                    byte[] bArr = bo5Var.b;
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < iD) {
                        if (this.b[i3] == bArr[i4]) {
                            i3++;
                            i4++;
                        }
                    }
                    return true;
                }
                int iD3 = bo5Var.d();
                StringBuilder sb2 = new StringBuilder(String.valueOf(iD).length() + 27 + String.valueOf(iD3).length());
                sb2.append("Ran off end of other: 0, ");
                sb2.append(iD);
                sb2.append(", ");
                sb2.append(iD3);
                throw new IllegalArgumentException(sb2.toString());
            }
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
            strConcat = vl5.I(this);
        } else {
            int iK = k(0, 47, d());
            strConcat = vl5.I(iK == 0 ? c : new wn5(this.b, iK)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(iD);
        sb.append(" contents=\"");
        return pk4.p(sb, strConcat, "\">");
    }
}
