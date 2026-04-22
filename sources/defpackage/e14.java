package defpackage;

import android.app.Application;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class e14 implements zx5 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public /* synthetic */ e14(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
        this.g = obj7;
    }

    public ra3 a() throws GeneralSecurityException {
        vm2 vm2Var;
        vm2 vm2Var2;
        va3 va3Var = (va3) this.a;
        if (va3Var == null) {
            ki4.s("Cannot build without a RSA SSA PKCS1 public key");
            return null;
        }
        vm2 vm2Var3 = (vm2) this.c;
        if (vm2Var3 == null || (vm2Var = (vm2) this.d) == null) {
            ki4.s("Cannot build without prime factors");
            return null;
        }
        vm2 vm2Var4 = (vm2) this.b;
        if (vm2Var4 == null) {
            ki4.s("Cannot build without private exponent");
            return null;
        }
        vm2 vm2Var5 = (vm2) this.e;
        if (vm2Var5 == null || (vm2Var2 = (vm2) this.f) == null) {
            ki4.s("Cannot build without prime exponents");
            return null;
        }
        vm2 vm2Var6 = (vm2) this.g;
        if (vm2Var6 == null) {
            ki4.s("Cannot build without CRT coefficient");
            return null;
        }
        BigInteger bigInteger = va3Var.o.b;
        BigInteger bigInteger2 = va3Var.p;
        BigInteger bigInteger3 = (BigInteger) vm2Var3.b;
        BigInteger bigInteger4 = (BigInteger) vm2Var.b;
        BigInteger bigInteger5 = (BigInteger) vm2Var4.b;
        BigInteger bigInteger6 = (BigInteger) vm2Var5.b;
        BigInteger bigInteger7 = (BigInteger) vm2Var2.b;
        BigInteger bigInteger8 = (BigInteger) vm2Var6.b;
        if (!bigInteger3.isProbablePrime(10)) {
            ki4.s("p is not a prime");
            return null;
        }
        if (!bigInteger4.isProbablePrime(10)) {
            ki4.s("q is not a prime");
            return null;
        }
        if (!bigInteger3.multiply(bigInteger4).equals(bigInteger2)) {
            ki4.s("Prime p times prime q is not equal to the public key's modulus");
            return null;
        }
        BigInteger bigInteger9 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger3.subtract(bigInteger9);
        BigInteger bigIntegerSubtract2 = bigInteger4.subtract(bigInteger9);
        if (!bigInteger.multiply(bigInteger5).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger9)) {
            ki4.s("D is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger6).mod(bigIntegerSubtract).equals(bigInteger9)) {
            ki4.s("dP is invalid.");
            return null;
        }
        if (!bigInteger.multiply(bigInteger7).mod(bigIntegerSubtract2).equals(bigInteger9)) {
            ki4.s("dQ is invalid.");
            return null;
        }
        if (bigInteger4.multiply(bigInteger8).mod(bigInteger3).equals(bigInteger9)) {
            return new ra3((va3) this.a, (vm2) this.c, (vm2) this.d, (vm2) this.b, (vm2) this.e, (vm2) this.f, (vm2) this.g);
        }
        ki4.s("qInv is invalid.");
        return null;
    }

    @Override // defpackage.ay5
    public Object g() {
        Application application = (Application) ((ay5) this.a).g();
        return new o55(application, (o65) ((yx5) this.c).g(), (j45) ((ay5) this.d).g(), (d65) ((ml1) this.e).a, (ps3) this.f, (h85) ((ay5) this.g).g());
    }
}
