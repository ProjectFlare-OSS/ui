package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class x95 extends mb5 {
    public final /* synthetic */ int e = 0;
    public final /* synthetic */ gc5 f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x95(gc5 gc5Var, Bundle bundle) {
        super(gc5Var, true);
        this.g = bundle;
        Objects.requireNonNull(gc5Var);
        this.f = gc5Var;
    }

    @Override // defpackage.mb5
    public final void a() {
        switch (this.e) {
            case 0:
                g85 g85Var = this.f.g;
                n95.j(g85Var);
                g85Var.setConditionalUserProperty((Bundle) this.g, this.a);
                break;
            case 1:
                g85 g85Var2 = this.f.g;
                n95.j(g85Var2);
                g85Var2.retrieveAndUploadBatches(new ka5(this, (t91) this.g));
                break;
            case 2:
                g85 g85Var3 = this.f.g;
                n95.j(g85Var3);
                g85Var3.logHealthData(5, "Error with data collection. Data lost.", new zg2((Exception) this.g), new zg2(null), new zg2(null));
                break;
            default:
                g85 g85Var4 = this.f.g;
                n95.j(g85Var4);
                g85Var4.setEventInterceptor((ob5) this.g);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x95(gc5 gc5Var, t91 t91Var) {
        super(gc5Var, true);
        this.g = t91Var;
        this.f = gc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x95(gc5 gc5Var, Exception exc) {
        super(gc5Var, false);
        this.g = exc;
        this.f = gc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x95(gc5 gc5Var, ob5 ob5Var) {
        super(gc5Var, true);
        this.g = ob5Var;
        Objects.requireNonNull(gc5Var);
        this.f = gc5Var;
    }
}
