package defpackage;

import ads_mobile_sdk.nw;
import ads_mobile_sdk.vl;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class co4 extends vl {
    public static fq1 b(String str, nw nwVar) {
        fq1 fq1Var = new fq1();
        fq1Var.w("bk", str);
        fq1Var.w("sk", str);
        fq1Var.u(Integer.valueOf(nwVar.a), "type");
        return fq1Var;
    }

    public final String c() {
        pp1 pp1Var = new pp1();
        nw nwVar = nw.STRING;
        fq1 fq1Var = new fq1();
        fq1Var.w("consent_key", "gad_has_consent_for_cookies");
        fq1Var.w("consent_value_match", "0");
        fq1Var.u(1, "consent_value_type");
        pp1Var.t(fq1Var);
        fq1 fq1Var2 = new fq1();
        fq1Var2.w("consent_key", "IABTCF_gdprApplies");
        fq1Var2.w("consent_value_match", "1");
        fq1Var2.u(1, "consent_value_type");
        pp1Var.t(fq1Var2);
        return (String) a("gads:full_consent_check_map", pp1Var.toString(), vl.o);
    }

    public final String d() {
        pp1 pp1Var = new pp1();
        nw nwVar = nw.STRING;
        pp1Var.t(b("IABTCF_AddtlConsent", nwVar));
        pp1Var.t(b("IABConsent_CMPPresent", nw.BOOLEAN));
        nw nwVar2 = nw.NUMBER;
        pp1Var.t(b("IABTCF_CmpSdkID", nwVar2));
        pp1Var.t(b("IABConsent_ConsentString", nwVar));
        pp1Var.t(b("IABTCF_gdprApplies", nwVar2));
        pp1Var.t(b("IABGPP_HDR_GppString", nwVar));
        pp1Var.t(b("IABGPP_GppSID", nwVar));
        pp1Var.t(b("gad_has_consent_for_cookies", nwVar2));
        pp1Var.t(b("IABConsent_ParsedPurposeConsents", nwVar));
        pp1Var.t(b("personalized_ad_status", nwVar));
        pp1Var.t(b("IABTCF_PolicyVersion", nwVar2));
        pp1Var.t(b("IABUSPrivacy_String", nwVar));
        pp1Var.t(b("IABTCF_PurposeConsents", nwVar));
        pp1Var.t(b("gad_rdp", nwVar2));
        pp1Var.t(b("IABConsent_SubjectToGDPR", nwVar));
        pp1Var.t(b("IABTCF_TCString", nwVar));
        pp1Var.t(b("UPTC_UptcString", nwVar));
        pp1Var.t(b("IABConsent_ParsedVendorConsents", nwVar));
        pp1Var.t(b("UMP_eids", nwVar));
        return (String) a("gads:sp:json_string", pp1Var.toString(), vl.o);
    }
}
