package ads_mobile_sdk;

import android.util.Base64;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.cw0;
import defpackage.ev4;
import defpackage.gm4;
import defpackage.i04;
import defpackage.pi4;
import defpackage.yi1;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vm {
    public final cm0 a;

    public vm(cm0 cm0Var) {
        cm0Var.getClass();
        this.a = cm0Var;
    }

    public final ev4 a(String str) {
        ev4 jp0Var;
        ev4 mp0Var;
        SecretKey secretKeyGenerateKey;
        byte[] encoded;
        str.getClass();
        iq0 iq0Var = iq0.CUI_NAME_BLOB_ENCRYPTION;
        WeakHashMap weakHashMap = c33.a;
        p23 p23VarA = c33.a(iq0Var, cw0.a, true);
        try {
            try {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                keyGenerator.init(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                secretKeyGenerateKey = keyGenerator.generateKey();
                encoded = secretKeyGenerateKey.getEncoded();
            } catch (Exception e) {
                jp0Var = new jp0(e, null, null, 6);
            }
            if (encoded == null || encoded.length != 16) {
                mp0Var = new mp0("Encoded symmetric key had unexected length: " + (encoded != null ? Integer.valueOf(encoded.length) : null));
            } else {
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
                cipher.init(1, secretKeyGenerateKey);
                byte[] iv = cipher.getIV();
                if (iv.length != 16) {
                    mp0Var = new mp0("iv had unexpected length: " + iv.length);
                } else {
                    byte[] bytes = str.getBytes(defpackage.e20.a);
                    bytes.getClass();
                    byte[] bArrDoFinal = cipher.doFinal(bytes);
                    KeyGenerator keyGenerator2 = KeyGenerator.getInstance("HmacSHA1");
                    keyGenerator2.init(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS);
                    SecretKey secretKeyGenerateKey2 = keyGenerator2.generateKey();
                    byte[] encoded2 = secretKeyGenerateKey2.getEncoded();
                    if (encoded2 == null || encoded2.length != 16) {
                        mp0Var = new mp0("Hmac is unexpected size: " + (encoded2 != null ? Integer.valueOf(encoded2.length) : null));
                    } else {
                        byte[] bArrC = yi1.c(encoded, encoded2);
                        if (bArrC == null) {
                            mp0Var = new mp0("Unable to compute sha1 of symmetric key.");
                        } else {
                            byte[] iv2 = cipher.getIV();
                            iv2.getClass();
                            byte[] bArrK0 = defpackage.bm.k0(bArrC, iv2);
                            bArrDoFinal.getClass();
                            byte[] bArrK02 = defpackage.bm.k0(bArrK0, bArrDoFinal);
                            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(this.a.l(), 8)));
                            Cipher cipher2 = Cipher.getInstance("RSA/None/OAEPwithSHA-1andMGF1Padding");
                            cipher2.init(1, publicKeyGeneratePublic);
                            pi4 pi4VarO = bd1.o();
                            pi4VarO.f(go.a(encoded));
                            pi4VarO.e(go.a(encoded2));
                            pi4VarO.b();
                            bd1 bd1Var = (bd1) pi4VarO.b;
                            bd1Var.getClass();
                            bd1Var.type_ = 3;
                            bd1Var.bitField0_ = 1 | bd1Var.bitField0_;
                            byte[] bArrDoFinal2 = cipher2.doFinal(((bd1) pi4VarO.a()).a());
                            byte[] bArrDecode = Base64.decode(this.a.m(), 11);
                            if (bArrDecode.length != 5) {
                                jp0Var = new mp0("sha1 has of public key has unexpected size: " + bArrDecode.length + "}");
                            } else {
                                bArrDoFinal2.getClass();
                                byte[] bArrK03 = defpackage.bm.k0(defpackage.bm.k0(bArrDecode, bArrDoFinal2), bArrK02);
                                Mac mac = Mac.getInstance("HmacSHA1");
                                mac.init(secretKeyGenerateKey2);
                                byte[] bArrDoFinal3 = mac.doFinal(bArrK02);
                                bArrDoFinal3.getClass();
                                jp0Var = new op0(Base64.encodeToString(defpackage.bm.k0(bArrK03, bArrDoFinal3), 11));
                            }
                            mp0Var = jp0Var;
                        }
                    }
                }
            }
            if (mp0Var instanceof ip0) {
                r33.a((ip0) mp0Var, false);
            }
            defpackage.t83.g(p23VarA, null);
            return mp0Var;
        } catch (Throwable th) {
            try {
                p23VarA.b(th);
                if (th instanceof gm4) {
                    throw th;
                }
                p23VarA.a(th);
                if (th instanceof i04) {
                    throw new xq0(th);
                }
                if (th instanceof CancellationException) {
                    throw new vo0(th);
                }
                if (th instanceof tp0) {
                    throw th;
                }
                throw new bp0(th);
            } finally {
            }
        }
    }
}
