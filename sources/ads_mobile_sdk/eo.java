package ads_mobile_sdk;

import defpackage.bl4;
import defpackage.ki4;
import defpackage.s82;
import defpackage.uj4;
import defpackage.zx4;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class eo extends bl4 {
    public final byte[] d;

    public eo(byte[] bArr) {
        bArr.getClass();
        this.d = bArr;
    }

    @Override // defpackage.bl4
    public final boolean a(go goVar, int i, int i2) {
        if (i2 > goVar.size()) {
            ki4.b(i2, this.d.length);
            return false;
        }
        int i3 = i + i2;
        if (i3 > goVar.size()) {
            int size = goVar.size();
            StringBuilder sbV = s82.v(i, i2, "Ran off end of other: ", ", ", ", ");
            sbV.append(size);
            throw new IllegalArgumentException(sbV.toString());
        }
        if (goVar instanceof eo) {
            return go.a(this.d, 0, ((eo) goVar).d, i, i2);
        }
        if (!(goVar instanceof ao)) {
            return goVar.b(i, i3).equals(b(0, i2));
        }
        ao aoVar = (ao) goVar;
        return go.a(this.d, 0, aoVar.d, aoVar.e + i, i2);
    }

    @Override // ads_mobile_sdk.go
    public final boolean b(go goVar) {
        return goVar instanceof eo ? Arrays.equals(this.d, ((eo) goVar).d) : goVar instanceof ao ? a(goVar, 0, this.d.length) : goVar.b(this);
    }

    public final ds e() {
        byte[] bArr = this.d;
        int length = bArr.length;
        uj4 uj4Var = new uj4(bArr, 0, length, true);
        try {
            uj4Var.d(length);
            return uj4Var;
        } catch (sa1 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // ads_mobile_sdk.go
    public final int size() {
        return this.d.length;
    }

    @Override // ads_mobile_sdk.go
    public final byte b(int i) {
        return this.d[i];
    }

    @Override // ads_mobile_sdk.go
    public final int b(int i, int i2, int i3) {
        byte[] bArr = this.d;
        byte[] bArr2 = o41.a;
        for (int i4 = i2; i4 < i2 + i3; i4++) {
            i = (i * 31) + bArr[i4];
        }
        return i;
    }

    @Override // ads_mobile_sdk.go
    public final go b(int i, int i2) {
        int iA = go.a(i, i2, this.d.length);
        if (iA == 0) {
            return go.b;
        }
        return new ao(this.d, i, iA);
    }

    @Override // ads_mobile_sdk.go
    public final void a(int i, int i2, int i3, byte[] bArr) {
        System.arraycopy(this.d, i, bArr, i2, i3);
    }

    @Override // ads_mobile_sdk.go
    public final go a(int i, int i2) {
        int iA = go.a(i, i2, this.d.length);
        if (iA == 0) {
            return go.b;
        }
        return new ao(this.d, i, iA);
    }

    @Override // ads_mobile_sdk.go
    public final void a(zx4 zx4Var) {
        byte[] bArr = this.d;
        zx4Var.a(bArr, 0, bArr.length);
    }
}
