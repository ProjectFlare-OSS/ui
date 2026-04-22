package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gs5 {
    public static final o43 a;

    static {
        nj1 nj1Var = qj1.b;
        Object[] objArr = new Object[24];
        objArr[0] = "Version";
        objArr[1] = "GoogleConsent";
        objArr[2] = "VendorConsent";
        objArr[3] = "VendorLegitimateInterest";
        objArr[4] = "gdprApplies";
        objArr[5] = "EnableAdvertiserConsentMode";
        objArr[6] = "PolicyVersion";
        objArr[7] = "PurposeConsents";
        objArr[8] = "PurposeOneTreatment";
        objArr[9] = "Purpose1";
        objArr[10] = "Purpose3";
        objArr[11] = "Purpose4";
        System.arraycopy(new String[]{"Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics"}, 0, objArr, 12, 12);
        k85.d(24, objArr);
        a = qj1.p(24, objArr);
    }

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final boolean b(zm5 zm5Var, t43 t43Var, t43 t43Var2, vj1 vj1Var, char[] cArr, int i, int i2, int i3, String str, String str2, String str3, boolean z, boolean z2) {
        fs5 fs5Var;
        char c;
        int iC = c(zm5Var);
        if (iC > 0 && (i2 != 1 || i != 1)) {
            cArr[iC] = '2';
        }
        if (g(zm5Var, t43Var2) == bn5.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c = '3';
        } else {
            if (zm5Var == zm5.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i3 == 1 && vj1Var.e.equals(str)) {
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = '1';
                }
                return true;
            }
            if (t43Var.containsKey(zm5Var) && (fs5Var = (fs5) t43Var.get(zm5Var)) != null) {
                int iOrdinal = fs5Var.ordinal();
                bn5 bn5Var = bn5.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (iOrdinal != 0) {
                    bn5 bn5Var2 = bn5.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return g(zm5Var, t43Var2) == bn5Var ? f(zm5Var, cArr, str3, z2) : e(zm5Var, cArr, str2, z);
                        }
                        if (iOrdinal == 3) {
                            return g(zm5Var, t43Var2) == bn5Var2 ? e(zm5Var, cArr, str2, z) : f(zm5Var, cArr, str3, z2);
                        }
                        c = '0';
                    } else if (g(zm5Var, t43Var2) != bn5Var2) {
                        return f(zm5Var, cArr, str3, z2);
                    }
                } else if (g(zm5Var, t43Var2) != bn5Var) {
                    return e(zm5Var, cArr, str2, z);
                }
                c = '8';
            } else {
                c = '0';
            }
        }
        if (iC <= 0 || cArr[iC] == '2') {
            return false;
        }
        cArr[iC] = c;
        return false;
    }

    public static final int c(zm5 zm5Var) {
        if (zm5Var == zm5.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (zm5Var == zm5.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (zm5Var == zm5.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return zm5Var == zm5.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public static final String d(zm5 zm5Var, String str, String str2) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < zm5Var.f()) ? "0" : String.valueOf(str.charAt(zm5Var.f() - 1));
        if (!TextUtils.isEmpty(str2) && str2.length() >= zm5Var.f()) {
            strValueOf = String.valueOf(str2.charAt(zm5Var.f() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    public static final boolean e(zm5 zm5Var, char[] cArr, String str, boolean z) {
        char c;
        int iC = c(zm5Var);
        if (!z) {
            c = '4';
        } else {
            if (str.length() >= zm5Var.f()) {
                char cCharAt = str.charAt(zm5Var.f() - 1);
                boolean z2 = cCharAt == '1';
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = cCharAt != '1' ? '6' : '1';
                }
                return z2;
            }
            c = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c;
        }
        return false;
    }

    public static final boolean f(zm5 zm5Var, char[] cArr, String str, boolean z) {
        char c;
        int iC = c(zm5Var);
        if (!z) {
            c = '5';
        } else {
            if (str.length() >= zm5Var.f()) {
                char cCharAt = str.charAt(zm5Var.f() - 1);
                boolean z2 = cCharAt == '1';
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = cCharAt != '1' ? '7' : '1';
                }
                return z2;
            }
            c = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c;
        }
        return false;
    }

    public static final bn5 g(zm5 zm5Var, t43 t43Var) {
        Object obj = t43Var.get(zm5Var);
        if (obj == null) {
            obj = bn5.PURPOSE_RESTRICTION_UNDEFINED;
        }
        return (bn5) obj;
    }
}
