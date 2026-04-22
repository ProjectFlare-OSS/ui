package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class td implements sp0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ td(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.sp0
    public final void a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((wp0) obj).a.invoke();
                break;
            default:
                mq2 mq2Var = (mq2) obj;
                mq2Var.b.clear();
                int[] iArr = mq2Var.c;
                Arrays.fill(iArr, 0, iArr.length, 0);
                break;
        }
    }
}
