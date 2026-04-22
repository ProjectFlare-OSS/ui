package ads_mobile_sdk;

import defpackage.k85;
import defpackage.zm4;
import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ie3 {
    public final ArrayDeque a;

    public ie3() {
        int[] iArr = {114723506, 151129280, 1368781114, 134385090, 816173334, -1981646764, 34563124, 1737518944, 282828202};
        int i = iArr[7] % iArr[8];
        this.a = new ArrayDeque();
    }

    public final void a(long j, long j2, long j3) throws zm4 {
        int[] iArr = {1857962504, 67802545, 822753858, 1178641841, 1658857550, -1514359837, 393474692, 1520223205, 452867621};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int iB = k85.b((i2 & (~i)) | i3, (i & i4) | i5, iArr[5], iArr[6]) ^ (iArr[7] % iArr[8]);
        fe3 fe3Var = new fe3(j, j2, j3);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.size() >= iB) {
            throw new zm4();
        }
        arrayDeque.push(fe3Var);
    }

    public final fe3 a() {
        return (fe3) Optional.ofNullable((fe3) this.a.peek()).orElseThrow(ee3.b);
    }
}
