package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.pk4;
import defpackage.wx4;
import defpackage.y44;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ir0 extends dv3 implements defpackage.e91 {
    public final /* synthetic */ bs0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ UUID c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir0(bs0 bs0Var, String str, UUID uuid, String str2, String str3, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.a = bs0Var;
        this.b = str;
        this.c = uuid;
        this.d = str2;
        this.e = str3;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new ir0(this.a, this.b, this.c, this.d, this.e, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((ir0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    @Override // defpackage.yq
    public final Object invokeSuspend(Object obj) throws Throwable {
        wx4.L(obj);
        bs0 bs0Var = this.a;
        String str = this.b;
        UUID uuid = this.c;
        String str2 = this.d;
        String str3 = this.e;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("({\"id\": \"");
        sb.append(uuid);
        sb.append("\", \"args\": ");
        sb.append(str2);
        bs0Var.evaluateJavascript(pk4.q(sb, ", \"use_javascript_interface\": \"", str3, "\"});"), null);
        return y44.a;
    }
}
