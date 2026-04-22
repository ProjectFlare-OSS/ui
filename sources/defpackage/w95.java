package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w95 extends mb5 {
    public final /* synthetic */ int e = 2;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ gc5 h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w95(gc5 gc5Var, String str, String str2, Object obj) {
        super(gc5Var, true);
        this.f = str;
        this.g = str2;
        this.i = obj;
        Objects.requireNonNull(gc5Var);
        this.h = gc5Var;
    }

    @Override // defpackage.mb5
    public final void a() {
        switch (this.e) {
            case 0:
                g85 g85Var = this.h.g;
                n95.j(g85Var);
                g85Var.setUserProperty(this.f, this.g, new zg2(this.i), true, this.a);
                break;
            case 1:
                g85 g85Var2 = this.h.g;
                n95.j(g85Var2);
                g85Var2.clearConditionalUserProperty(this.f, this.g, (Bundle) this.i);
                break;
            case 2:
                g85 g85Var3 = this.h.g;
                n95.j(g85Var3);
                g85Var3.getConditionalUserProperties(this.f, this.g, (a85) this.i);
                break;
            default:
                g85 g85Var4 = this.h.g;
                n95.j(g85Var4);
                g85Var4.setCurrentScreenByScionActivityInfo((u95) this.i, this.f, this.g, this.a);
                break;
        }
    }

    @Override // defpackage.mb5
    public void b() {
        switch (this.e) {
            case 2:
                ((a85) this.i).s(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w95(gc5 gc5Var, String str, String str2, Bundle bundle) {
        super(gc5Var, true);
        this.f = str;
        this.g = str2;
        this.i = bundle;
        Objects.requireNonNull(gc5Var);
        this.h = gc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w95(gc5 gc5Var, String str, String str2, a85 a85Var) {
        super(gc5Var, true);
        this.f = str;
        this.g = str2;
        this.i = a85Var;
        Objects.requireNonNull(gc5Var);
        this.h = gc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w95(gc5 gc5Var, u95 u95Var, String str, String str2) {
        super(gc5Var, true);
        this.i = u95Var;
        this.f = str;
        this.g = str2;
        Objects.requireNonNull(gc5Var);
        this.h = gc5Var;
    }
}
