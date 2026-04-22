package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.wx4;
import defpackage.y44;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class t83 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ Map a;
    public final /* synthetic */ zs0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t83(Map map, zs0 zs0Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = map;
        this.b = zs0Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new t83(this.a, this.b, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new t83(this.a, this.b, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        String str = (String) this.a.get("currentTime");
        y44 y44Var = y44.a;
        if (str != null) {
            try {
                this.b.a(Float.parseFloat(str));
            } catch (NumberFormatException e) {
                r33.a("Could not parse currentTime from timeupdate video GMSG: ".concat(str), e, 4);
            }
            return y44Var;
        }
        r33.a("CurrentTime parameter missing from timeupdate video GMSG: " + this.a, null, 6);
        return y44Var;
    }
}
