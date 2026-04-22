package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ub5 extends mb5 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Activity f;
    public final /* synthetic */ ec5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub5(ec5 ec5Var, Activity activity, int i) {
        super((gc5) ec5Var.b, true);
        this.e = i;
        switch (i) {
            case 1:
                this.f = activity;
                this.g = ec5Var;
                super((gc5) ec5Var.b, true);
                break;
            case 2:
                this.f = activity;
                this.g = ec5Var;
                super((gc5) ec5Var.b, true);
                break;
            case 3:
                this.f = activity;
                this.g = ec5Var;
                super((gc5) ec5Var.b, true);
                break;
            case 4:
                this.f = activity;
                this.g = ec5Var;
                super((gc5) ec5Var.b, true);
                break;
            default:
                this.f = activity;
                this.g = ec5Var;
                break;
        }
    }

    @Override // defpackage.mb5
    public final void a() {
        switch (this.e) {
            case 0:
                g85 g85Var = ((gc5) this.g.b).g;
                n95.j(g85Var);
                g85Var.onActivityStartedByScionActivityInfo(u95.a(this.f), this.b);
                break;
            case 1:
                g85 g85Var2 = ((gc5) this.g.b).g;
                n95.j(g85Var2);
                g85Var2.onActivityResumedByScionActivityInfo(u95.a(this.f), this.b);
                break;
            case 2:
                g85 g85Var3 = ((gc5) this.g.b).g;
                n95.j(g85Var3);
                g85Var3.onActivityPausedByScionActivityInfo(u95.a(this.f), this.b);
                break;
            case 3:
                g85 g85Var4 = ((gc5) this.g.b).g;
                n95.j(g85Var4);
                g85Var4.onActivityStoppedByScionActivityInfo(u95.a(this.f), this.b);
                break;
            default:
                g85 g85Var5 = ((gc5) this.g.b).g;
                n95.j(g85Var5);
                g85Var5.onActivityDestroyedByScionActivityInfo(u95.a(this.f), this.b);
                break;
        }
    }
}
