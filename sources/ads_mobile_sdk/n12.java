package ads_mobile_sdk;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n12 extends ax2 {
    public final Context d;
    public final int e;

    public n12(Context context, int i) {
        context.getClass();
        this.d = context;
        this.e = i;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.PACKAGE_INFO;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:9:0x006c
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // defpackage.zi4
    public final java.lang.Object c(defpackage.ee0 r10) {
        /*
            r9 = this;
            ads_mobile_sdk.op0 r10 = new ads_mobile_sdk.op0
            ads_mobile_sdk.m12 r0 = new ads_mobile_sdk.m12
            android.content.Context r1 = r9.d
            java.lang.String r1 = r1.getPackageName()
            r1.getClass()
            android.content.Context r2 = r9.d
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            android.content.Context r3 = r9.d
            java.lang.String r3 = r3.getPackageName()
            r4 = 128(0x80, float:1.8E-43)
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r4)
            java.lang.String r2 = r2.versionName
            int r3 = r9.e
            r4 = r3
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r4)
            android.content.Context r4 = r9.d
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            android.content.Context r5 = r9.d
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo()
            java.lang.CharSequence r4 = r4.getApplicationLabel(r5)
            java.lang.String r4 = r4.toString()
            r5 = 0
            r6 = 30
            int r7 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L6c
            android.content.Context r8 = r9.d
            if (r7 < r6) goto L5b
            android.content.pm.PackageManager r7 = r8.getPackageManager()     // Catch: java.lang.Throwable -> L6c
            android.content.Context r8 = r9.d     // Catch: java.lang.Throwable -> L6c
            android.content.pm.ApplicationInfo r8 = r8.getApplicationInfo()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = r8.packageName     // Catch: java.lang.Throwable -> L6c
            android.content.pm.InstallSourceInfo r7 = defpackage.xe4.d(r7, r8)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r7 = defpackage.xe4.k(r7)     // Catch: java.lang.Throwable -> L6c
            goto L6d
        L5b:
            android.content.pm.PackageManager r7 = r8.getPackageManager()     // Catch: java.lang.Throwable -> L6c
            android.content.Context r8 = r9.d     // Catch: java.lang.Throwable -> L6c
            android.content.pm.ApplicationInfo r8 = r8.getApplicationInfo()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r8 = r8.packageName     // Catch: java.lang.Throwable -> L6c
            java.lang.String r7 = r7.getInstallerPackageName(r8)     // Catch: java.lang.Throwable -> L6c
            goto L6d
        L6c:
            r7 = r5
        L6d:
            int r8 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L87
            if (r8 < r6) goto L87
            android.content.Context r6 = r9.d     // Catch: java.lang.Throwable -> L87
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L87
            android.content.Context r8 = r9.d     // Catch: java.lang.Throwable -> L87
            android.content.pm.ApplicationInfo r8 = r8.getApplicationInfo()     // Catch: java.lang.Throwable -> L87
            java.lang.String r8 = r8.packageName     // Catch: java.lang.Throwable -> L87
            android.content.pm.InstallSourceInfo r6 = defpackage.xe4.d(r6, r8)     // Catch: java.lang.Throwable -> L87
            java.lang.String r5 = defpackage.xe4.w(r6)     // Catch: java.lang.Throwable -> L87
        L87:
            r6 = r5
            int r5 = r9.e
            android.content.Context r9 = r9.d
            java.lang.String r9 = r9.getPackageName()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r5)
            java.lang.String r5 = ".android."
            r8.append(r5)
            r8.append(r9)
            java.lang.String r9 = r8.toString()
            r5 = r7
            r7 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r10.<init>(r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n12.c(ee0):java.lang.Object");
    }
}
