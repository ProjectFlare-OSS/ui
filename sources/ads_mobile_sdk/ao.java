package ads_mobile_sdk;

import defpackage.bl4;
import defpackage.ki4;
import defpackage.s82;
import defpackage.zx4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ao extends bl4 {
    public final byte[] d;
    public final int e;
    public final int f;

    public ao(byte[] bArr, int i, int i2) {
        go.a(i, i + i2, bArr.length);
        this.d = bArr;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.bl4
    public final boolean a(go goVar, int i, int i2) {
        if (i2 > goVar.size()) {
            ki4.b(i2, this.f);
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
            return go.a(this.d, this.e, ((eo) goVar).d, i, i2);
        }
        if (goVar instanceof ao) {
            ao aoVar = (ao) goVar;
            return go.a(this.d, this.e, aoVar.d, aoVar.e + i, i2);
        }
        go goVarB = goVar.b(i, i3);
        int i4 = this.e;
        return goVarB.equals(b(i4, i2 + i4));
    }

    @Override // ads_mobile_sdk.go
    public final boolean b(go goVar) {
        return ((goVar instanceof eo) || (goVar instanceof ao)) ? a(goVar, 0, this.f) : goVar.b(this);
    }

    @Override // ads_mobile_sdk.go
    public final int size() {
        return this.f;
    }

    @Override // ads_mobile_sdk.go
    public final byte b(int i) {
        return this.d[this.e + i];
    }

    @Override // ads_mobile_sdk.go
    public final int b(int i, int i2, int i3) {
        byte[] bArr = this.d;
        int i4 = this.e + i2;
        byte[] bArr2 = o41.a;
        for (int i5 = i4; i5 < i4 + i3; i5++) {
            i = (i * 31) + bArr[i5];
        }
        return i;
    }

    @Override // ads_mobile_sdk.go
    public final go b(int i, int i2) {
        int iA = go.a(i, i2, this.f);
        if (iA == 0) {
            return go.b;
        }
        return new ao(this.d, this.e + i, iA);
    }

    @Override // ads_mobile_sdk.go
    public final void a(int i, int i2, int i3, byte[] bArr) {
        System.arraycopy(this.d, this.e + i, bArr, i2, i3);
    }

    @Override // ads_mobile_sdk.go
    public final go a(int i, int i2) {
        int iA = go.a(i, i2, this.f);
        if (iA == 0) {
            return go.b;
        }
        return new ao(this.d, this.e + i, iA);
    }

    @Override // ads_mobile_sdk.go
    public final void a(zx4 zx4Var) {
        zx4Var.a(this.d, this.e, this.f);
    }
}
