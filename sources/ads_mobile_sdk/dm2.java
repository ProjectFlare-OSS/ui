package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.system.StructStat;
import defpackage.s82;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dm2 {
    public static final String[] a = {"com.android.", "com.google.", "com.chrome.", "com.nest.", "com.waymo.", "com.waze", "com.waze."};
    public static final String[] b;
    public static final String[] c;

    static {
        String str = Build.HARDWARE;
        b = new String[]{"media", (str.equals("goldfish") || str.equals("ranchu")) ? "androidx.test.services.storage.runfiles" : ""};
        int i = Build.VERSION.SDK_INT;
        c = new String[]{i <= 25 ? "com.google.android.inputmethod.latin.inputcontent" : "", i <= 25 ? "com.google.android.inputmethod.latin.dev.inputcontent" : "", "com.google.android.apps.docs.storage.legacy"};
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a9, code lost:
    
        if (r13 == false) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[PHI: r1 r2
      0x005c: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v9 java.lang.String) binds: [B:11:0x0041, B:15:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r2v8 android.content.pm.ProviderInfo) = (r2v7 android.content.pm.ProviderInfo), (r2v9 android.content.pm.ProviderInfo) binds: [B:11:0x0041, B:15:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.FileOutputStream a(android.content.Context r13, android.net.Uri r14, ads_mobile_sdk.cm2 r15) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dm2.a(android.content.Context, android.net.Uri, ads_mobile_sdk.cm2):java.io.FileOutputStream");
    }

    public static File[] b(Context context) {
        return context.getExternalCacheDirs();
    }

    public static void a(ParcelFileDescriptor parcelFileDescriptor, String str) throws IOException {
        try {
            StructStat structStatFstat = Os.fstat(parcelFileDescriptor.getFileDescriptor());
            try {
                StructStat structStatLstat = Os.lstat(str);
                if (OsConstants.S_ISLNK(structStatLstat.st_mode)) {
                    throw new FileNotFoundException(s82.p("Can't open file: ", str));
                }
                if (structStatFstat.st_dev != structStatLstat.st_dev || structStatFstat.st_ino != structStatLstat.st_ino) {
                    throw new FileNotFoundException(s82.p("Can't open file: ", str));
                }
            } catch (ErrnoException e) {
                throw new IOException(e);
            }
        } catch (ErrnoException e2) {
            throw new IOException(e2);
        }
    }

    public static boolean a(Context context, String str) throws IOException {
        try {
            for (File file : a(context)) {
                if (file != null) {
                    String canonicalPath = file.getCanonicalPath();
                    if (!canonicalPath.endsWith("/")) {
                        canonicalPath = canonicalPath.concat("/");
                    }
                    if (str.startsWith(canonicalPath)) {
                        return true;
                    }
                }
            }
            try {
                for (File file2 : b(context)) {
                    if (file2 != null) {
                        String canonicalPath2 = file2.getCanonicalPath();
                        if (!canonicalPath2.endsWith("/")) {
                            canonicalPath2 = canonicalPath2.concat("/");
                        }
                        if (str.startsWith(canonicalPath2)) {
                            return true;
                        }
                    }
                }
                return false;
            } catch (NullPointerException e) {
                throw e;
            } catch (Exception e2) {
                defpackage.zz0.m(e2);
                return false;
            }
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Exception e4) {
            defpackage.zz0.m(e4);
            return false;
        }
    }

    public static File[] a(Context context) {
        return context.getExternalFilesDirs(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0090 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r2, android.os.ParcelFileDescriptor r3, android.net.Uri r4, ads_mobile_sdk.cm2 r5) throws java.io.IOException {
        /*
            java.io.File r0 = new java.io.File
            java.lang.String r4 = r4.getPath()
            r0.<init>(r4)
            java.lang.String r4 = r0.getCanonicalPath()
            a(r3, r4)
            java.lang.String r3 = "/proc/"
            boolean r3 = r4.startsWith(r3)
            if (r3 != 0) goto L9c
            java.lang.String r3 = "/data/misc/"
            boolean r3 = r4.startsWith(r3)
            if (r3 != 0) goto L9c
            r5.getClass()
            qj1 r3 = r5.c
            r0 = 0
            nj1 r3 = r3.listIterator(r0)
            boolean r0 = r3.hasNext()
            if (r0 != 0) goto L91
            java.io.File r3 = r2.getDataDir()
            java.lang.String r0 = "/"
            if (r3 == 0) goto L4d
            java.lang.String r3 = r3.getCanonicalPath()
            boolean r1 = r3.endsWith(r0)
            if (r1 != 0) goto L46
            java.lang.String r3 = r3.concat(r0)
        L46:
            boolean r3 = r4.startsWith(r3)
            if (r3 == 0) goto L66
            goto L86
        L4d:
            java.io.File r3 = android.os.Environment.getDataDirectory()
            java.lang.String r3 = r3.getCanonicalPath()
            boolean r1 = r3.endsWith(r0)
            if (r1 != 0) goto L5f
            java.lang.String r3 = r3.concat(r0)
        L5f:
            boolean r3 = r4.startsWith(r3)
            if (r3 == 0) goto L66
            goto L86
        L66:
            android.content.Context r3 = r2.createDeviceProtectedStorageContext()
            if (r3 == 0) goto L88
            java.io.File r3 = r3.getDataDir()
            if (r3 == 0) goto L88
            java.lang.String r3 = r3.getCanonicalPath()
            boolean r1 = r3.endsWith(r0)
            if (r1 != 0) goto L80
            java.lang.String r3 = r3.concat(r0)
        L80:
            boolean r3 = r4.startsWith(r3)
            if (r3 == 0) goto L88
        L86:
            r2 = 1
            goto L8c
        L88:
            boolean r2 = a(r2, r4)
        L8c:
            boolean r3 = r5.a
            if (r2 != r3) goto L9c
            return
        L91:
            java.lang.Object r2 = r3.next()
            r2.getClass()
            defpackage.ki4.p()
            return
        L9c:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.String r3 = "Can't open file: "
            java.lang.String r3 = r3.concat(r4)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.dm2.a(android.content.Context, android.os.ParcelFileDescriptor, android.net.Uri, ads_mobile_sdk.cm2):void");
    }
}
