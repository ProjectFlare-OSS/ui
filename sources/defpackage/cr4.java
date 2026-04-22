package defpackage;

import ads_mobile_sdk.k93;
import ads_mobile_sdk.r82;
import ads_mobile_sdk.wd3;
import java.util.Locale;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cr4 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public cr4(k93 k93Var, r82 r82Var, long j) {
        int iB = k85.b(((~2143124030) & 85005376) | 430547086, (2143124030 & 878451808) | 1894615585, -1294155075, 737454769) ^ (1747844822 % 1617876982);
        Locale locale = Locale.US;
        Object[] objArr = new Object[iB];
        objArr[0] = Long.valueOf(k93Var.a());
        objArr[1] = Long.valueOf(r82Var.b());
        Long lValueOf = Long.valueOf(j);
        objArr[2] = lValueOf;
        super(String.format(locale, wd3.a("bk3t6gFTc30="), objArr));
        Optional.of(r82Var);
        Optional.of(lValueOf);
    }

    public cr4(k93 k93Var, Exception exc) {
        super(String.format(Locale.US, wd3.a("bk0="), Long.valueOf(k93Var.a())), exc);
        Optional.empty();
        Optional.empty();
    }
}
