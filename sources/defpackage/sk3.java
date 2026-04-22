package defpackage;

import android.content.res.TypedArray;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sk3 extends wq {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk3(int i) {
        super(2);
        this.c = i;
        switch (i) {
            case 1:
                super(2);
                break;
            default:
                ((uk3) this.b).p = true;
                break;
        }
    }

    @Override // defpackage.wq
    public wq m(TypedArray typedArray) {
        switch (this.c) {
            case 1:
                uk3 uk3Var = (uk3) this.b;
                super.m(typedArray);
                if (typedArray.hasValue(2)) {
                    uk3Var.e = (typedArray.getColor(2, uk3Var.e) & 16777215) | (uk3Var.e & (-16777216));
                }
                if (typedArray.hasValue(12)) {
                    uk3Var.d = typedArray.getColor(12, uk3Var.d);
                }
                return this;
            default:
                return super.m(typedArray);
        }
    }

    @Override // defpackage.wq
    public final wq n() {
        int i = this.c;
        return this;
    }
}
