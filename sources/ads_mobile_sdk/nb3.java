package ads_mobile_sdk;

import defpackage.dd4;
import defpackage.dv3;
import defpackage.ed4;
import defpackage.gd4;
import defpackage.ow;
import defpackage.wx4;
import defpackage.y44;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nb3 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ ac3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb3(ac3 ac3Var, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = ac3Var;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new nb3(this.a, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return new nb3(this.a, (defpackage.ee0) obj2).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        this.a.j.getClass();
        dd4 dd4Var = ed4.f;
        if (!dd4Var.b()) {
            throw ed4.a();
        }
        if (defpackage.vm2.c == null) {
            defpackage.vm2.c = new defpackage.vm2(6, gd4.a.getProfileStore());
        }
        defpackage.vm2 vm2Var = defpackage.vm2.c;
        vm2Var.getClass();
        if (dd4Var.b()) {
            return new defpackage.yx2((ProfileBoundaryInterface) ow.i(ProfileBoundaryInterface.class, ((ProfileStoreBoundaryInterface) vm2Var.b).getOrCreateProfile("GMA_WEBVIEW_PROFILE")));
        }
        throw ed4.a();
    }
}
