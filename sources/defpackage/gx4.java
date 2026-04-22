package defpackage;

import ads_mobile_sdk.vq2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gx4 implements m91 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vq2 b;

    public /* synthetic */ gx4(vq2 vq2Var, int i) {
        this.a = i;
        this.b = vq2Var;
    }

    @Override // defpackage.m91
    public final Object apply(Object obj) {
        int i = this.a;
        vq2 vq2Var = this.b;
        byte[] bArr = (byte[]) obj;
        switch (i) {
            case 0:
                return vq2Var.b(bArr);
            default:
                return vq2Var.a(bArr);
        }
    }
}
