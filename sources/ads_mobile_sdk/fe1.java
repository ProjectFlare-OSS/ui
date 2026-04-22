package ads_mobile_sdk;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.ei4;
import defpackage.es4;
import defpackage.f25;
import defpackage.hm4;
import defpackage.kv4;
import defpackage.mm4;
import defpackage.ns4;
import defpackage.rk4;
import defpackage.rv4;
import defpackage.s34;
import defpackage.sr4;
import defpackage.tr4;
import defpackage.uw4;
import defpackage.yk4;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fe1 implements yk4, es4, f25 {
    public static final gr u;
    public final Context a;
    public final ns4 b;
    public final ExecutorService c;
    public final rk4 d;
    public final boolean e;
    public final String f;
    public final long g;
    public final long h;
    public final double i;
    public final String j;
    public final i5 k;
    public final long l;
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final Object n = new Object();
    public final Object o = new Object();
    public final Object p = new Object();
    public final tr4 q = o5.o();
    public final ArrayList r = new ArrayList();
    public boolean s = false;
    public final HashMap t = new HashMap();

    static {
        mm4 mm4VarO = gr.o();
        mm4VarO.e(er.ADSHIELD);
        u = (gr) mm4VarO.a();
    }

    public fe1(Context context, ns4 ns4Var, ExecutorService executorService, rk4 rk4Var, Random random, String str, long j, long j2, double d, String str2, i5 i5Var, long j3) {
        this.a = context;
        this.b = ns4Var;
        this.c = executorService;
        this.d = rk4Var;
        this.f = str;
        this.g = j;
        this.h = j2;
        this.i = d;
        this.j = str2;
        this.k = i5Var;
        this.l = j3;
        this.e = random.nextDouble() < d;
    }

    public final void a(o5 o5Var) {
        try {
            uw4 uw4VarO = w5.o();
            gr grVar = u;
            uw4VarO.b();
            w5 w5Var = (w5) uw4VarO.b;
            w5Var.getClass();
            grVar.getClass();
            w5Var.clientPingMetadata_ = grVar;
            w5Var.bitField0_ |= 1;
            kv4 kv4VarO = u5.o();
            kv4VarO.b();
            u5 u5Var = (u5) kv4VarO.b;
            u5Var.getClass();
            u5Var.adshieldMonitoringMessage_ = o5Var;
            u5Var.bitField0_ |= 1;
            u5 u5Var2 = (u5) kv4VarO.a();
            uw4VarO.b();
            w5 w5Var2 = (w5) uw4VarO.b;
            w5Var2.getClass();
            sr4 sr4Var = w5Var2.payloads_;
            if (!((j) sr4Var).a) {
                w5Var2.payloads_ = ei4.c(sr4Var);
            }
            w5Var2.payloads_.add(u5Var2);
            ((fv0) this.d).a(this.f, true, ((w5) uw4VarO.a()).a(), "application/x-protobuf");
        } catch (RuntimeException unused) {
        }
    }

    public final void b() {
        oe0 oe0Var;
        if (!this.e || this.m.getAndSet(true)) {
            return;
        }
        Context context = this.a;
        String str = this.j;
        i5 i5Var = this.k;
        double d = this.i;
        long j = this.l;
        Locale locale = Locale.getDefault();
        int number = i5Var.getNumber();
        ku0 ku0Var = number != 0 ? number != 1 ? number != 2 ? number != 3 ? null : ku0.GPAY : ku0.YOUTUBE : ku0.GMA : ku0.UNKNOWN_HOST_TYPE;
        if (ku0Var == null) {
            ku0Var = ku0.UNKNOWN_HOST_TYPE;
        }
        tr4 tr4VarO = o5.o();
        long j2 = Build.VERSION.SDK_INT;
        tr4VarO.b();
        o5 o5Var = (o5) tr4VarO.b;
        o5Var.bitField0_ = 1 | o5Var.bitField0_;
        o5Var.apiLevel_ = j2;
        String str2 = Build.MODEL;
        tr4VarO.b();
        o5 o5Var2 = (o5) tr4VarO.b;
        o5Var2.getClass();
        str2.getClass();
        o5Var2.bitField0_ |= 2;
        o5Var2.model_ = Build.MODEL;
        String language = locale.getLanguage();
        tr4VarO.b();
        o5 o5Var3 = (o5) tr4VarO.b;
        o5Var3.getClass();
        language.getClass();
        o5Var3.bitField0_ |= 4;
        o5Var3.locale_ = language;
        String country = locale.getCountry();
        tr4VarO.b();
        o5 o5Var4 = (o5) tr4VarO.b;
        o5Var4.getClass();
        country.getClass();
        o5Var4.bitField0_ |= 8;
        o5Var4.country_ = country;
        tr4VarO.b();
        o5 o5Var5 = (o5) tr4VarO.b;
        o5Var5.getClass();
        str.getClass();
        o5Var5.bitField0_ |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
        o5Var5.hostVersion_ = str;
        tr4VarO.b();
        o5 o5Var6 = (o5) tr4VarO.b;
        o5Var6.getClass();
        o5Var6.hostType_ = ku0Var.getNumber();
        o5Var6.bitField0_ |= 2048;
        a12 a12Var = a12.ANDROID;
        tr4VarO.b();
        o5 o5Var7 = (o5) tr4VarO.b;
        o5Var7.getClass();
        o5Var7.osType_ = a12Var.getNumber();
        o5Var7.bitField0_ |= 4096;
        String packageName = context.getPackageName();
        tr4VarO.b();
        o5 o5Var8 = (o5) tr4VarO.b;
        o5Var8.getClass();
        packageName.getClass();
        o5Var8.bitField0_ |= 32;
        o5Var8.appId_ = packageName;
        tr4VarO.b();
        o5 o5Var9 = (o5) tr4VarO.b;
        o5Var9.bitField0_ |= UserMetadata.MAX_ATTRIBUTE_SIZE;
        o5Var9.requestedAdshieldVersion_ = j;
        if (d > 0.0d) {
            tr4VarO.b();
            o5 o5Var10 = (o5) tr4VarO.b;
            o5Var10.bitField0_ |= 512;
            o5Var10.samplingDenominator_ = (int) (1.0d / d);
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            long j3 = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
            tr4VarO.b();
            o5 o5Var11 = (o5) tr4VarO.b;
            o5Var11.bitField0_ |= 64;
            o5Var11.appVersionCode_ = j3;
        } catch (Exception unused) {
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                oe0Var = oe0.DEVICE_TYPE_AUTO;
            } else if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                oe0Var = oe0.DEVICE_TYPE_WATCH;
            } else if (packageManager.hasSystemFeature("android.hardware.type.pc")) {
                oe0Var = oe0.DEVICE_TYPE_PC;
            } else {
                UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
                oe0Var = (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? oe0.DEVICE_TYPE_PHONE : oe0.DEVICE_TYPE_TV;
            }
            tr4VarO.b();
            o5 o5Var12 = (o5) tr4VarO.b;
            o5Var12.getClass();
            o5Var12.deviceType_ = oe0Var.a;
            o5Var12.bitField0_ |= 16;
        } catch (RuntimeException unused2) {
        }
        o5 o5Var13 = (o5) tr4VarO.a();
        synchronized (this.n) {
            tr4 tr4Var = this.q;
            if (!tr4Var.a.equals(o5Var13)) {
                tr4Var.b();
                po0.a(tr4Var.b, o5Var13);
            }
        }
    }

    public final void c() {
        tr4 tr4Var;
        defpackage.qj1 qj1VarQ;
        String string;
        synchronized (this.n) {
            tr4 tr4Var2 = this.q;
            po0 po0Var = (po0) tr4Var2.a.a(5, (ro0) null);
            boolean zJ = tr4Var2.b.j();
            ro0 ro0Var = tr4Var2.b;
            if (zJ) {
                ro0Var.k();
                ro0Var = tr4Var2.b;
            }
            po0Var.b = ro0Var;
            tr4Var = (tr4) po0Var;
        }
        synchronized (this.o) {
            qj1VarQ = defpackage.qj1.q(this.r);
            this.r.clear();
            this.s = false;
        }
        defpackage.nj1 nj1VarR = qj1VarQ.listIterator(0);
        int i = 0;
        while (nj1VarR.hasNext()) {
            ee1 ee1Var = (ee1) nj1VarR.next();
            if (i >= this.g) {
                a((o5) tr4Var.a());
                tr4Var.b();
                o5 o5Var = (o5) tr4Var.b;
                o5Var.getClass();
                o5Var.logEvents_ = s92.e;
                i = 0;
            }
            rv4 rv4VarO = ud1.o();
            long j = ee1Var.a;
            rv4VarO.b();
            ud1 ud1Var = (ud1) rv4VarO.b;
            ud1Var.bitField0_ |= 1;
            ud1Var.eventId_ = j;
            long j2 = ee1Var.b;
            rv4VarO.b();
            ud1 ud1Var2 = (ud1) rv4VarO.b;
            ud1Var2.bitField0_ |= 2;
            ud1Var2.runtimeMs_ = j2;
            long j3 = ee1Var.e;
            rv4VarO.b();
            ud1 ud1Var3 = (ud1) rv4VarO.b;
            ud1Var3.bitField0_ |= 32;
            ud1Var3.eventCount_ = j3;
            String str = ee1Var.d;
            if (str != null) {
                rv4VarO.b();
                ud1 ud1Var4 = (ud1) rv4VarO.b;
                ud1Var4.getClass();
                ud1Var4.bitField0_ |= 64;
                ud1Var4.debugInfo_ = str;
            }
            Throwable th = ee1Var.c;
            gx2 gx2Var = th == null ? gx2.STATUS_SUCCESS : gx2.STATUS_FAIL;
            rv4VarO.b();
            ud1 ud1Var5 = (ud1) rv4VarO.b;
            ud1Var5.getClass();
            ud1Var5.status_ = gx2Var.a;
            ud1Var5.bitField0_ |= 4;
            if (th != null) {
                String name = th.getClass().getName();
                rv4VarO.b();
                ud1 ud1Var6 = (ud1) rv4VarO.b;
                ud1Var6.getClass();
                ud1Var6.bitField0_ |= 8;
                ud1Var6.exceptionName_ = name;
                try {
                    StringWriter stringWriter = new StringWriter();
                    try {
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        try {
                            th.printStackTrace(printWriter);
                            string = stringWriter.toString();
                            printWriter.close();
                            stringWriter.close();
                        } catch (Throwable th2) {
                            try {
                                printWriter.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } finally {
                    }
                } catch (IOException unused) {
                    string = "";
                }
                rv4VarO.b();
                ud1 ud1Var7 = (ud1) rv4VarO.b;
                ud1Var7.getClass();
                string.getClass();
                ud1Var7.bitField0_ |= 16;
                ud1Var7.stackTrace_ = string;
            }
            ud1 ud1Var8 = (ud1) rv4VarO.a();
            tr4Var.b();
            o5 o5Var2 = (o5) tr4Var.b;
            o5Var2.getClass();
            sr4 sr4Var = o5Var2.logEvents_;
            if (!((j) sr4Var).a) {
                o5Var2.logEvents_ = ei4.c(sr4Var);
            }
            o5Var2.logEvents_.add(ud1Var8);
            i++;
        }
        if (i > 0) {
            a((o5) tr4Var.a());
            tr4Var.b();
            o5 o5Var3 = (o5) tr4Var.b;
            o5Var3.getClass();
            o5Var3.logEvents_ = s92.e;
        }
    }

    @Override // defpackage.es4
    public final defpackage.my1 a() {
        hm4 hm4Var = new hm4(this, 1);
        ExecutorService executorService = this.c;
        s34 s34Var = new s34(Executors.callable(hm4Var, null));
        executorService.execute(s34Var);
        return s34Var;
    }

    public final void a(int i, long j, Throwable th, String str) {
        if (this.e) {
            synchronized (this.o) {
                try {
                    this.r.add(new ee1(i, j, th, str, a(i)));
                    if (!this.s) {
                        this.s = true;
                        this.b.a(new hm4(this, 0), this.h);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final long a(int i) {
        long jLongValue;
        synchronized (this.p) {
            try {
                Long l = (Long) this.t.get(Integer.valueOf(i));
                if (l == null) {
                    l = 0L;
                }
                jLongValue = l.longValue() + 1;
                this.t.put(Integer.valueOf(i), Long.valueOf(jLongValue));
            } catch (Throwable th) {
                throw th;
            }
        }
        return jLongValue;
    }
}
