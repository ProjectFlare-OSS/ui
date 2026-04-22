package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class hy extends ky {
    public final byte[] d;

    public hy(byte[] bArr) {
        this.a = 0;
        bArr.getClass();
        this.d = bArr;
    }

    @Override // defpackage.ky
    public byte b(int i) {
        return this.d[i];
    }

    @Override // defpackage.ky
    public void e(int i, byte[] bArr) {
        System.arraycopy(this.d, 0, bArr, 0, i);
    }

    @Override // defpackage.ky
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ky) && size() == ((ky) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof hy)) {
                return obj.equals(this);
            }
            hy hyVar = (hy) obj;
            int i = this.a;
            int i2 = hyVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > hyVar.size()) {
                    ki4.b(size, size());
                    return false;
                }
                if (size > hyVar.size()) {
                    StringBuilder sbR = pk4.r(size, "Ran off end of other: 0, ", ", ");
                    sbR.append(hyVar.size());
                    throw new IllegalArgumentException(sbR.toString());
                }
                byte[] bArr = hyVar.d;
                int iO = o() + size;
                int iO2 = o();
                int iO3 = hyVar.o();
                while (iO2 < iO) {
                    if (this.d[iO2] == bArr[iO3]) {
                        iO2++;
                        iO3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zx(this);
    }

    public int o() {
        return 0;
    }

    public byte p(int i) {
        return this.d[i];
    }

    @Override // defpackage.ky
    public int size() {
        return this.d.length;
    }
}
