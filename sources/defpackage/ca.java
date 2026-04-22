package defpackage;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ca implements t7 {
    public static final byte[] a = w22.j("7a806c");
    public static final byte[] b = w22.j("46bb91c3c5");
    public static final byte[] c = w22.j("36864200e0eaf5284d884a0e77d31646");
    public static final byte[] d = w22.j("bae8e37fc83441b16034566b");
    public static final byte[] e = w22.j("af60eb711bd85bc1e4d3e0a462e074eea428a8");

    public static boolean a(Cipher cipher) {
        try {
            byte[] bArr = d;
            cipher.init(2, new SecretKeySpec(c, "AES"), new GCMParameterSpec(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS, bArr, 0, bArr.length));
            cipher.updateAAD(b);
            byte[] bArr2 = e;
            return MessageDigest.isEqual(cipher.doFinal(bArr2, 0, bArr2.length), a);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
