package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mq5 extends p35 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mq5(String str, int i) {
        super(str);
        this.c = i;
    }

    @Override // defpackage.p35
    public final c45 f(k24 k24Var, List list) {
        int i = this.c;
        o45 o45Var = c45.po;
        switch (i) {
            case 0:
                return o45Var;
            case 1:
            case 2:
                return this;
            case 3:
                return new m35(Double.valueOf(0.0d));
            default:
                return o45Var;
        }
    }
}
