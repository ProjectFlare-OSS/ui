package defpackage;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class y45 {
    public static final y45 f = new y45((Boolean) null, 100, (Boolean) null, (String) null);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    public y45(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(sk5.class);
        this.e = enumMap;
        enumMap.put(sk5.d, bool == null ? ok5.b : bool.booleanValue() ? ok5.e : ok5.d);
        this.a = i;
        this.b = d();
        this.c = bool2;
        this.d = str;
    }

    public static y45 b(String str) {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] strArrSplit = str.split(":");
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(sk5.class);
        sk5[] sk5VarArr = pk5.DMA.a;
        int length = sk5VarArr.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(sk5VarArr[i3], tk5.e(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new y45(enumMap, i, (Boolean) null, (String) null);
    }

    public static y45 c(int i, Bundle bundle) {
        if (bundle == null) {
            return new y45((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(sk5.class);
        for (sk5 sk5Var : pk5.DMA.a) {
            enumMap.put(sk5Var, tk5.d(bundle.getString(sk5Var.a)));
        }
        return new y45(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public final ok5 a() {
        ok5 ok5Var = (ok5) this.e.get(sk5.d);
        return ok5Var == null ? ok5.b : ok5Var;
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (sk5 sk5Var : pk5.DMA.a) {
            sb.append(":");
            sb.append(tk5.h((ok5) this.e.get(sk5Var)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y45)) {
            return false;
        }
        y45 y45Var = (y45) obj;
        if (this.b.equalsIgnoreCase(y45Var.b) && Objects.equals(this.c, y45Var.c)) {
            return Objects.equals(this.d, y45Var.d);
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = this.c;
        int i = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.d;
        return ((str == null ? 17 : str.hashCode()) * 137) + this.b.hashCode() + (i * 29);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(tk5.a(this.a));
        for (sk5 sk5Var : pk5.DMA.a) {
            sb.append(",");
            sb.append(sk5Var.a);
            sb.append("=");
            ok5 ok5Var = (ok5) this.e.get(sk5Var);
            if (ok5Var == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = ok5Var.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public y45(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(sk5.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i;
        this.b = d();
        this.c = bool;
        this.d = str;
    }
}
