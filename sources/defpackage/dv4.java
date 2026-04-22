package defpackage;

import ads_mobile_sdk.h61;
import ads_mobile_sdk.ip0;
import ads_mobile_sdk.mp0;
import ads_mobile_sdk.op0;
import ads_mobile_sdk.tn;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dv4 {
    public static ev4 a(ev4 ev4Var) {
        String strS;
        String strS2;
        ev4Var.getClass();
        if (!(ev4Var instanceof op0)) {
            if (ev4Var instanceof ip0) {
                return ev4Var;
            }
            ki4.a();
            return null;
        }
        fq1 fq1Var = (fq1) ((op0) ev4Var).a();
        xp1 xp1VarA = fq1Var.A("errors");
        String strS3 = xp1VarA != null ? xp1VarA.s() : null;
        xp1 xp1VarA2 = fq1Var.A("valid");
        if (xp1VarA2 != null) {
            boolean z = true;
            if (xp1VarA2.e() == 1) {
                xp1 xp1VarA3 = fq1Var.A("url");
                String strS4 = xp1VarA3 != null ? xp1VarA3.s() : null;
                if (strS4 == null) {
                    return new mp0("BuildAdUrlResult url is null");
                }
                xp1 xp1VarA4 = fq1Var.A("base_uri");
                String strS5 = xp1VarA4 != null ? xp1VarA4.s() : null;
                xp1 xp1VarA5 = fq1Var.A("post_parameters");
                String strS6 = xp1VarA5 != null ? xp1VarA5.s() : null;
                xp1 xp1VarA6 = fq1Var.A("cookies_include");
                if (xp1VarA6 != null && (strS2 = xp1VarA6.s()) != null && !strS2.equals("1") && !strS2.equals("true")) {
                    z = false;
                }
                boolean z2 = z;
                xp1 xp1VarA7 = fq1Var.A("csrb_errors");
                return new op0(new tn(strS3 != null ? bs3.d0(strS3, 6, new String[]{","}) : null, strS5, strS6, z2, strS4, null, (xp1VarA7 == null || (strS = xp1VarA7.s()) == null) ? null : bs3.d0(strS, 6, new String[]{","})));
            }
        }
        return new mp0(s82.p("Error building request URL: ", strS3), h61.INVALID_REQUEST);
    }
}
