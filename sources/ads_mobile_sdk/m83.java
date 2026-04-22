package ads_mobile_sdk;

import defpackage.mo4;
import defpackage.pk4;
import defpackage.wp4;
import defpackage.xw;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m83 {
    public static final mo4 a;

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    static {
        /*
            boolean r0 = ads_mobile_sdk.jc.b()
            if (r0 != 0) goto L1f
            boolean r0 = ads_mobile_sdk.g73.e
            if (r0 == 0) goto L1f
            boolean r0 = ads_mobile_sdk.g73.d
            if (r0 != 0) goto Lf
            goto L1f
        Lf:
            java.lang.String r0 = "PROTOBUF_DISABLE_UNSAFE_UTF8_PROCESSOR_FOR_TESTING"
            java.lang.String r0 = java.lang.System.getenv(r0)     // Catch: java.lang.SecurityException -> L18
            if (r0 == 0) goto L18
            goto L1f
        L18:
            dp4 r0 = new dp4
            r1 = 1
            r0.<init>(r1)
            goto L25
        L1f:
            dp4 r0 = new dp4
            r1 = 0
            r0.<init>(r1)
        L25:
            ads_mobile_sdk.m83.a = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.m83.<clinit>():void");
    }

    public static int a(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (true) {
            if (i >= length) {
                break;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
                i++;
            } else {
                try {
                    int length2 = str.length();
                    int i3 = 0;
                    while (i < length2) {
                        char cCharAt2 = str.charAt(i);
                        if (cCharAt2 < 2048) {
                            i3 += (127 - cCharAt2) >>> 31;
                        } else {
                            i3 += 2;
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                                if (Character.codePointAt(str, i) < 65536) {
                                    throw new wp4("Unpaired surrogate at index " + i + " of " + length2);
                                }
                                i++;
                            }
                        }
                        i++;
                    }
                    i2 += i3;
                } catch (wp4 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
        }
        if (i2 >= length) {
            return i2;
        }
        xw.l(pk4.m(((long) i2) + 4294967296L, "UTF-8 length does not fit in int: "));
        return 0;
    }

    public static boolean a(byte[] bArr, int i, int i2) {
        return a.d(bArr, i, i2);
    }
}
