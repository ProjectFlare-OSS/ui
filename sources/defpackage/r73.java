package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r73 implements Serializable {

    @wg3("sign_in_id_token")
    private final String a;

    @wg3("style_name")
    private final String b;

    @wg3("style_data")
    private final ji0 c;

    public r73(String str, String str2, ji0 ji0Var) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = ji0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r73)) {
            return false;
        }
        r73 r73Var = (r73) obj;
        return um1.d(this.a, r73Var.a) && um1.d(this.b, r73Var.b) && um1.d(this.c, r73Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s82.k(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        ji0 ji0Var = this.c;
        StringBuilder sbT = pk4.t("StyleDataEntityRequest(signInIdToken=", str, ", styleName=", str2, ", customStyleData=");
        sbT.append(ji0Var);
        sbT.append(")");
        return sbT.toString();
    }
}
