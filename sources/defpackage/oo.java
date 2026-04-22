package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oo extends zz1 {
    public final long a;
    public final Integer b;
    public final z70 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final we2 h;
    public final cy0 i;

    public oo(long j, Integer num, z70 z70Var, long j2, byte[] bArr, String str, long j3, we2 we2Var, cy0 cy0Var) {
        this.a = j;
        this.b = num;
        this.c = z70Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = we2Var;
        this.i = cy0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zz1) {
            zz1 zz1Var = (zz1) obj;
            oo ooVar = (oo) zz1Var;
            if (this.a == ooVar.a) {
                Integer num = ooVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    z70 z70Var = ooVar.c;
                    z70 z70Var2 = this.c;
                    if (z70Var2 != null ? z70Var2.equals(z70Var) : z70Var == null) {
                        if (this.d == ooVar.d) {
                            if (Arrays.equals(this.e, zz1Var instanceof oo ? ((oo) zz1Var).e : ooVar.e)) {
                                String str = ooVar.f;
                                String str2 = this.f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.g == ooVar.g) {
                                        we2 we2Var = ooVar.h;
                                        we2 we2Var2 = this.h;
                                        if (we2Var2 != null ? we2Var2.equals(we2Var) : we2Var == null) {
                                            cy0 cy0Var = ooVar.i;
                                            cy0 cy0Var2 = this.i;
                                            if (cy0Var2 != null ? cy0Var2.equals(cy0Var) : cy0Var == null) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        z70 z70Var = this.c;
        int iHashCode2 = (iHashCode ^ (z70Var == null ? 0 : z70Var.hashCode())) * 1000003;
        long j2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (iHashCode4 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        we2 we2Var = this.h;
        int iHashCode5 = (i2 ^ (we2Var == null ? 0 : we2Var.hashCode())) * 1000003;
        cy0 cy0Var = this.i;
        return iHashCode5 ^ (cy0Var != null ? cy0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
