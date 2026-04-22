package defpackage;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e8 {
    public final /* synthetic */ int a;

    public /* synthetic */ e8(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final jw a(sp2 sp2Var, Integer num) throws GeneralSecurityException {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.a) {
            case 0:
                h8 h8Var = (h8) sp2Var;
                int i = h8Var.a;
                if (i != 32) {
                    ki4.s("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                s15 s15Var = new s15(5, false);
                s15Var.c = null;
                s15Var.d = null;
                s15Var.b = h8Var;
                s15Var.c = gj2.u(i);
                s15Var.d = num;
                return s15Var.d();
            case 1:
                w8 w8Var = (w8) sp2Var;
                int i2 = w8Var.a;
                if (i2 != 16 && i2 != 32) {
                    ki4.s("AES key size must be 16 or 32 bytes");
                    return null;
                }
                o14 o14Var = new o14(2, (boolean) (objArr == true ? 1 : 0));
                o14Var.c = null;
                o14Var.d = null;
                o14Var.b = w8Var;
                o14Var.e = num;
                o14Var.c = gj2.u(i2);
                o14Var.d = gj2.u(w8Var.b);
                return o14Var.h();
            case 2:
                o9 o9Var = (o9) sp2Var;
                int i3 = o9Var.a;
                if (i3 == 24) {
                    ki4.s("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                s15 s15Var2 = new s15(7, false);
                s15Var2.c = null;
                s15Var2.b = o9Var;
                s15Var2.d = num;
                s15Var2.c = gj2.u(i3);
                return s15Var2.f();
            case 3:
                z9 z9Var = (z9) sp2Var;
                int i4 = z9Var.a;
                if (i4 == 24) {
                    ki4.s("192 bit AES GCM Parameters are not valid");
                    return null;
                }
                s15 s15Var3 = new s15(8, false);
                s15Var3.c = null;
                s15Var3.b = z9Var;
                s15Var3.d = num;
                s15Var3.c = gj2.u(i4);
                return s15Var3.g();
            case 4:
                ja jaVar = (ja) sp2Var;
                s15 s15Var4 = new s15(9, false);
                s15Var4.c = null;
                s15Var4.b = jaVar;
                s15Var4.d = num;
                s15Var4.c = gj2.u(jaVar.a);
                return s15Var4.h();
            case 5:
                return t00.H(((x00) sp2Var).a, gj2.u(32), num);
            case 6:
                us0 us0Var = (us0) sp2Var;
                ECParameterSpec eCParameterSpec = us0Var.b.b;
                KeyPairGenerator keyPairGenerator = (KeyPairGenerator) vw0.f.a.i("EC");
                keyPairGenerator.initialize(eCParameterSpec);
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenerateKeyPair.getPublic();
                ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
                s15 s15Var5 = new s15(23, false);
                s15Var5.c = null;
                s15Var5.b = us0Var;
                s15Var5.d = num;
                s15Var5.c = eCPublicKey.getW();
                ct0 ct0VarJ = s15Var5.j();
                xg0 xg0Var = new xg0(9, false);
                xg0Var.c = null;
                xg0Var.b = ct0VarJ;
                xg0Var.c = new vm2(11, eCPrivateKey.getS());
                return xg0Var.k();
            case 7:
                pt0 pt0Var = (pt0) sp2Var;
                byte[] bArrA = a13.a(32);
                if (bArrA.length == 32) {
                    return rt0.I(wt0.H(pt0Var.a, my.a(Arrays.copyOf(lt0.h(lt0.e(bArrA)).G(), 32)), num), new gj2(my.a(Arrays.copyOf(bArrA, bArrA.length))));
                }
                xw.l("Given secret seed length is not 32");
                return null;
            case 8:
                qf1 qf1Var = (qf1) sp2Var;
                s15 s15Var6 = new s15(29, false);
                s15Var6.c = null;
                s15Var6.d = null;
                s15Var6.b = qf1Var;
                s15Var6.c = gj2.u(qf1Var.a);
                s15Var6.d = num;
                return s15Var6.k();
            case 9:
                return yu1.H((zu1) sp2Var, num);
            case 10:
                return bv1.H((cv1) sp2Var, num);
            case 11:
                bs1 bs1Var = (bs1) ((gv1) sp2Var).a.c;
                rr1 rr1Var = rr1.d;
                xu1 xu1VarB = rr1Var.b(bs1Var.B());
                if (!((Boolean) rr1Var.b.get(bs1Var.B())).booleanValue()) {
                    ki4.s("Creating new keys is not allowed.");
                    return null;
                }
                ky kyVarC = bs1Var.C();
                xu1VarB.getClass();
                as1 as1VarD = bs1.D();
                as1VarD.i(xu1VarB.a);
                as1VarD.j(kyVarC);
                as1VarD.h(ol2.RAW);
                bs1 bs1Var2 = (bs1) as1VarD.c();
                ly2 ly2Var = new ly2((int) (objArr2 == true ? 1 : 0), (Object) bs1Var2, (Object) j74.a(bs1Var2.B()));
                nc2 nc2Var = nc2.b;
                ky2 ky2Var = (ky2) nc2Var.g(ub2.b.b(nc2Var.b(ly2Var), null));
                ir1 ir1VarD = kr1.D();
                String str = ky2Var.a;
                ir1VarD.g();
                kr1.w((kr1) ir1VarD.b, str);
                ky kyVar = ky2Var.c;
                ir1VarD.g();
                kr1.x((kr1) ir1VarD.b, kyVar);
                jr1 jr1Var = ky2Var.d;
                ir1VarD.g();
                kr1.y((kr1) ir1VarD.b, jr1Var);
                kr1 kr1Var = (kr1) ir1VarD.c();
                return new fv1(ky2.a(kr1Var.B(), kr1Var.C(), kr1Var.A(), bs1Var.A(), num));
            case 12:
                u93 u93Var = (u93) sp2Var;
                KeyPairGenerator keyPairGenerator2 = (KeyPairGenerator) vw0.f.a.i("RSA");
                keyPairGenerator2.initialize(new RSAKeyGenParameterSpec(u93Var.a, new BigInteger(1, u93Var.b.toByteArray())));
                KeyPair keyPairGenerateKeyPair2 = keyPairGenerator2.generateKeyPair();
                RSAPublicKey rSAPublicKey = (RSAPublicKey) keyPairGenerateKeyPair2.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) keyPairGenerateKeyPair2.getPrivate();
                jo2 jo2Var = new jo2(12, (boolean) (objArr3 == true ? 1 : 0));
                jo2Var.b = null;
                jo2Var.d = null;
                jo2Var.c = u93Var;
                jo2Var.b = rSAPublicKey.getModulus();
                jo2Var.d = num;
                ca3 ca3VarK = jo2Var.k();
                w80 w80Var = new w80(1);
                w80Var.c = null;
                w80Var.d = null;
                w80Var.e = null;
                w80Var.f = null;
                w80Var.g = null;
                w80Var.h = null;
                w80Var.b = ca3VarK;
                vm2 vm2Var = new vm2(11, rSAPrivateCrtKey.getPrimeP());
                vm2 vm2Var2 = new vm2(11, rSAPrivateCrtKey.getPrimeQ());
                w80Var.d = vm2Var;
                w80Var.e = vm2Var2;
                w80Var.c = new vm2(11, rSAPrivateCrtKey.getPrivateExponent());
                vm2 vm2Var3 = new vm2(11, rSAPrivateCrtKey.getPrimeExponentP());
                vm2 vm2Var4 = new vm2(11, rSAPrivateCrtKey.getPrimeExponentQ());
                w80Var.f = vm2Var3;
                w80Var.g = vm2Var4;
                w80Var.h = new vm2(11, rSAPrivateCrtKey.getCrtCoefficient());
                return w80Var.g();
            case 13:
                na3 na3Var = (na3) sp2Var;
                KeyPairGenerator keyPairGenerator3 = (KeyPairGenerator) vw0.f.a.i("RSA");
                keyPairGenerator3.initialize(new RSAKeyGenParameterSpec(na3Var.a, new BigInteger(1, na3Var.b.toByteArray())));
                KeyPair keyPairGenerateKeyPair3 = keyPairGenerator3.generateKeyPair();
                RSAPublicKey rSAPublicKey2 = (RSAPublicKey) keyPairGenerateKeyPair3.getPublic();
                RSAPrivateCrtKey rSAPrivateCrtKey2 = (RSAPrivateCrtKey) keyPairGenerateKeyPair3.getPrivate();
                jo2 jo2Var2 = new jo2(13, z);
                jo2Var2.b = null;
                jo2Var2.d = null;
                jo2Var2.c = na3Var;
                jo2Var2.b = rSAPublicKey2.getModulus();
                jo2Var2.d = num;
                va3 va3VarL = jo2Var2.l();
                e14 e14Var = new e14();
                e14Var.b = null;
                e14Var.c = null;
                e14Var.d = null;
                e14Var.e = null;
                e14Var.f = null;
                e14Var.g = null;
                e14Var.a = va3VarL;
                vm2 vm2Var5 = new vm2(11, rSAPrivateCrtKey2.getPrimeP());
                vm2 vm2Var6 = new vm2(11, rSAPrivateCrtKey2.getPrimeQ());
                e14Var.c = vm2Var5;
                e14Var.d = vm2Var6;
                e14Var.b = new vm2(11, rSAPrivateCrtKey2.getPrivateExponent());
                vm2 vm2Var7 = new vm2(11, rSAPrivateCrtKey2.getPrimeExponentP());
                vm2 vm2Var8 = new vm2(11, rSAPrivateCrtKey2.getPrimeExponentQ());
                e14Var.e = vm2Var7;
                e14Var.f = vm2Var8;
                e14Var.g = new vm2(11, rSAPrivateCrtKey2.getCrtCoefficient());
                return e14Var.a();
            case 14:
                return oh4.H((rh4) sp2Var, gj2.u(32), num);
            default:
                return xh4.H(((ai4) sp2Var).a, gj2.u(32), num);
        }
    }
}
