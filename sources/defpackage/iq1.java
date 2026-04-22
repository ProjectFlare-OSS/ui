package defpackage;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iq1 extends xp1 {
    public final Serializable a;

    public iq1(Boolean bool) {
        Objects.requireNonNull(bool);
        this.a = bool;
    }

    public static boolean u(iq1 iq1Var) {
        Serializable serializable = iq1Var.a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // defpackage.xp1
    public final xp1 a() {
        return this;
    }

    @Override // defpackage.xp1
    public final boolean b() {
        Serializable serializable = this.a;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(s());
    }

    @Override // defpackage.xp1
    public final double c() {
        return this.a instanceof Number ? r().doubleValue() : Double.parseDouble(s());
    }

    @Override // defpackage.xp1
    public final float d() {
        return this.a instanceof Number ? r().floatValue() : Float.parseFloat(s());
    }

    @Override // defpackage.xp1
    public final int e() {
        return this.a instanceof Number ? r().intValue() : Integer.parseInt(s());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iq1.class != obj.getClass()) {
            return false;
        }
        iq1 iq1Var = (iq1) obj;
        Serializable serializable = iq1Var.a;
        Serializable serializable2 = this.a;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (u(this) && u(iq1Var)) {
            return ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) ? t().equals(iq1Var.t()) : r().longValue() == iq1Var.r().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return (serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : d55.B(s())).compareTo(serializable instanceof BigDecimal ? (BigDecimal) serializable : d55.B(iq1Var.s())) == 0;
        }
        double dC = c();
        double dC2 = iq1Var.c();
        if (dC != dC2) {
            return Double.isNaN(dC) && Double.isNaN(dC2);
        }
        return true;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.a;
        if (serializable == null) {
            return 31;
        }
        if (u(this)) {
            jDoubleToLongBits = r().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(r().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // defpackage.xp1
    public final long q() {
        return this.a instanceof Number ? r().longValue() : Long.parseLong(s());
    }

    @Override // defpackage.xp1
    public final Number r() {
        Serializable serializable = this.a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new ju1((String) serializable);
        }
        ki4.t("Primitive is neither a number nor a string");
        return null;
    }

    @Override // defpackage.xp1
    public final String s() {
        Serializable serializable = this.a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return r().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final BigInteger t() {
        Serializable serializable = this.a;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (u(this)) {
            return BigInteger.valueOf(r().longValue());
        }
        String strS = s();
        d55.i(strS);
        return new BigInteger(strS);
    }

    public iq1(Number number) {
        Objects.requireNonNull(number);
        this.a = number;
    }

    public iq1(String str) {
        Objects.requireNonNull(str);
        this.a = str;
    }
}
