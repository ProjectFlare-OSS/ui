package ads_mobile_sdk;

import ads_mobile_sdk.w82;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.em4;
import defpackage.ep0;
import defpackage.ht4;
import defpackage.j41;
import defpackage.lz4;
import defpackage.no4;
import defpackage.rk4;
import defpackage.t2;
import defpackage.vs4;
import defpackage.wu4;
import defpackage.wx4;
import defpackage.yo4;
import defpackage.yy4;
import defpackage.z34;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.RandomAccess;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w82 implements wu4 {
    public final Context a;
    public final ExecutorService b;
    public final rk4 c;
    public final String d;
    public final ku0 e;
    public final String f;
    public final n33 g;
    public final i92 h;

    public w82(Context context, ExecutorService executorService, j5 j5Var, rk4 rk4Var, n33 n33Var, i92 i92Var) {
        this.a = context;
        this.b = executorService;
        this.c = rk4Var;
        this.g = n33Var;
        this.h = i92Var;
        this.d = j5Var.D();
        this.e = a(j5Var.C());
        this.f = j5Var.J().t();
    }

    public final zh0 a(ht4 ht4Var) {
        if (((ev0) ht4Var).a != 200) {
            n33 n33Var = this.g;
            zg0 zg0Var = zg0.EVENT_ID_UNSPECIFIED;
            ((fe1) n33Var.a).a(20002, -1L, null, new String(no4.b(), StandardCharsets.UTF_8));
            fx2 fx2Var = fx2.STATUS_FAILURE_INVALID_RESPONSE_HTTP_ERROR;
            yy4 yy4VarS = zh0.s();
            yy4VarS.e(fx2Var);
            return (zh0) yy4VarS.a();
        }
        try {
            String str = new String(((ev0) ht4Var).b);
            if (TextUtils.isEmpty(str)) {
                this.g.b(zg0.EVENT_ID_ORCAS_FETCHER_PROGRAM_EMPTY_RESPONSE);
                fx2 fx2Var2 = fx2.STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE;
                yy4 yy4VarS2 = zh0.s();
                yy4VarS2.e(fx2Var2);
                return (zh0) yy4VarS2.a();
            }
            s5 s5VarA = s5.a(z34.d(str, true), oh0.b());
            if (s5VarA.p().r() && s5VarA.p().s()) {
                if (!this.h.a(s5VarA)) {
                    this.g.b(zg0.EVENT_ID_ORCAS_FETCHER_PROGRAM_SIGNATURE_VERIFICATION_FAILURE);
                    fx2 fx2Var3 = fx2.STATUS_FAILURE_INVALID_RESPONSE_SIGNATURE_VALIDATION_FAILED;
                    yy4 yy4VarS3 = zh0.s();
                    yy4VarS3.e(fx2Var3);
                    return (zh0) yy4VarS3.a();
                }
                yy4 yy4VarS4 = zh0.s();
                lz4 lz4VarT = b92.t();
                t02 t02VarQ = s5VarA.p().q();
                lz4VarT.b();
                b92 b92Var = (b92) lz4VarT.b;
                b92Var.getClass();
                t02VarQ.getClass();
                b92Var.metadata_ = t02VarQ;
                b92Var.metadataCase_ = 2;
                yo4 yo4VarO = s5VarA.o();
                lz4VarT.b();
                b92 b92Var2 = (b92) lz4VarT.b;
                RandomAccess randomAccess = b92Var2.activeExperimentIds_;
                if (!((j) randomAccess).a) {
                    g41 g41Var = (g41) randomAccess;
                    b92Var2.activeExperimentIds_ = g41Var.a(g41Var.c * 2);
                }
                em4.a(yo4VarO, b92Var2.activeExperimentIds_);
                b92 b92Var3 = (b92) lz4VarT.a();
                yy4VarS4.b();
                zh0 zh0Var = (zh0) yy4VarS4.b;
                zh0Var.getClass();
                zh0Var.metadata_ = b92Var3;
                zh0Var.bitField0_ = 1 | zh0Var.bitField0_;
                go goVarP = s5VarA.p().p();
                yy4VarS4.b();
                zh0 zh0Var2 = (zh0) yy4VarS4.b;
                zh0Var2.getClass();
                goVarP.getClass();
                zh0Var2.bitField0_ |= 2;
                zh0Var2.bytecode_ = goVarP;
                yy4VarS4.e(fx2.STATUS_UPDATE_PROGRAM_BYTECODE);
                return (zh0) yy4VarS4.a();
            }
            this.g.b(zg0.EVENT_ID_ORCAS_FETCHER_PROGRAM_EMPTY_RESPONSE);
            fx2 fx2Var4 = fx2.STATUS_FAILURE_INVALID_RESPONSE_EMPTY_BYTECODE;
            yy4 yy4VarS5 = zh0.s();
            yy4VarS5.e(fx2Var4);
            return (zh0) yy4VarS5.a();
        } catch (Throwable th) {
            n33 n33Var2 = this.g;
            zg0 zg0Var2 = zg0.EVENT_ID_UNSPECIFIED;
            ((fe1) n33Var2.a).a(20004, -1L, th, null);
            fx2 fx2Var5 = fx2.STATUS_FAILURE_INVALID_RESPONSE_DECODE_FAILURE;
            yy4 yy4VarS6 = zh0.s();
            yy4VarS6.e(fx2Var5);
            return (zh0) yy4VarS6.a();
        }
    }

    @Override // defpackage.wu4
    public final defpackage.my1 a() {
        int i;
        n33 n33Var = this.g;
        zg0 zg0Var = zg0.EVENT_ID_ORCAS_FETCHER_FETCH_PROGRAM;
        rk4 rk4Var = this.c;
        vs4 vs4VarO = q5.o();
        byte[] bArrB = no4.b();
        final int i2 = 0;
        eo eoVarA = go.a(bArrB, 0, bArrB.length);
        vs4VarO.b();
        q5 q5Var = (q5) vs4VarO.b;
        q5Var.getClass();
        eoVarA.getClass();
        final int i3 = 1;
        q5Var.bitField0_ |= 1;
        q5Var.vmVersion_ = eoVarA;
        long j = Build.VERSION.SDK_INT;
        vs4VarO.b();
        q5 q5Var2 = (q5) vs4VarO.b;
        final int i4 = 2;
        q5Var2.bitField0_ |= 2;
        q5Var2.apiLevel_ = j;
        String str = Build.MODEL;
        vs4VarO.b();
        q5 q5Var3 = (q5) vs4VarO.b;
        q5Var3.getClass();
        str.getClass();
        q5Var3.bitField0_ |= 4;
        q5Var3.model_ = Build.MODEL;
        String packageName = this.a.getPackageName();
        vs4VarO.b();
        q5 q5Var4 = (q5) vs4VarO.b;
        q5Var4.getClass();
        packageName.getClass();
        q5Var4.bitField0_ |= 8;
        q5Var4.appId_ = packageName;
        try {
            i = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = -1;
        }
        vs4VarO.b();
        q5 q5Var5 = (q5) vs4VarO.b;
        q5Var5.bitField0_ |= 16;
        q5Var5.appVersionCode_ = i;
        String str2 = this.d;
        vs4VarO.b();
        q5 q5Var6 = (q5) vs4VarO.b;
        q5Var6.getClass();
        str2.getClass();
        q5Var6.bitField0_ |= 32;
        q5Var6.hostVersion_ = str2;
        a12 a12Var = a12.ANDROID;
        vs4VarO.b();
        q5 q5Var7 = (q5) vs4VarO.b;
        q5Var7.getClass();
        q5Var7.osType_ = a12Var.getNumber();
        q5Var7.bitField0_ |= 64;
        ku0 ku0Var = this.e;
        vs4VarO.b();
        q5 q5Var8 = (q5) vs4VarO.b;
        q5Var8.getClass();
        q5Var8.hostType_ = ku0Var.getNumber();
        q5Var8.bitField0_ |= UserMetadata.MAX_ROLLOUT_ASSIGNMENTS;
        t2 t2VarQ = wx4.Q(j41.s(((fv0) rk4Var).a(Uri.parse(this.f).buildUpon().appendQueryParameter("aspq", z34.c(true).c(((q5) vs4VarO.a()).a())).build().toString(), false, new byte[0], null)), new defpackage.m91(this) { // from class: sx4
            public final /* synthetic */ w82 b;

            {
                this.b = this;
            }

            @Override // defpackage.m91
            public final Object apply(Object obj) {
                int i5 = i2;
                w82 w82Var = this.b;
                switch (i5) {
                    case 0:
                        return w82Var.a((ht4) obj);
                    case 1:
                        return w82Var.a((UnknownHostException) obj);
                    default:
                        return w82Var.a((SocketException) obj);
                }
            }
        }, this.b);
        defpackage.m91 m91Var = new defpackage.m91(this) { // from class: sx4
            public final /* synthetic */ w82 b;

            {
                this.b = this;
            }

            @Override // defpackage.m91
            public final Object apply(Object obj) {
                int i5 = i3;
                w82 w82Var = this.b;
                switch (i5) {
                    case 0:
                        return w82Var.a((ht4) obj);
                    case 1:
                        return w82Var.a((UnknownHostException) obj);
                    default:
                        return w82Var.a((SocketException) obj);
                }
            }
        };
        ep0 ep0Var = ep0.a;
        return n33Var.a(zg0Var, (defpackage.my1) t2VarQ.r(UnknownHostException.class, m91Var, ep0Var).r(SocketException.class, new defpackage.m91(this) { // from class: sx4
            public final /* synthetic */ w82 b;

            {
                this.b = this;
            }

            @Override // defpackage.m91
            public final Object apply(Object obj) {
                int i5 = i4;
                w82 w82Var = this.b;
                switch (i5) {
                    case 0:
                        return w82Var.a((ht4) obj);
                    case 1:
                        return w82Var.a((UnknownHostException) obj);
                    default:
                        return w82Var.a((SocketException) obj);
                }
            }
        }, ep0Var));
    }

    public static ku0 a(i5 i5Var) {
        ku0 ku0Var;
        int number = i5Var.getNumber();
        if (number == 0) {
            ku0Var = ku0.UNKNOWN_HOST_TYPE;
        } else if (number == 1) {
            ku0Var = ku0.GMA;
        } else if (number != 2) {
            ku0Var = number != 3 ? null : ku0.GPAY;
        } else {
            ku0Var = ku0.YOUTUBE;
        }
        return ku0Var != null ? ku0Var : ku0.UNKNOWN_HOST_TYPE;
    }

    public final zh0 a(UnknownHostException unknownHostException) {
        this.g.b(zg0.EVENT_ID_ORCAS_FETCHER_PROGRAM_UNKNOWN_HOST_EXCEPTION);
        fx2 fx2Var = fx2.STATUS_FAILURE_INVALID_RESPONSE_HTTP_RUNTIME_EXCEPTION;
        yy4 yy4VarS = zh0.s();
        yy4VarS.e(fx2Var);
        return (zh0) yy4VarS.a();
    }

    public final zh0 a(SocketException socketException) {
        this.g.b(zg0.EVENT_ID_ORCAS_FETCHER_PROGRAM_SOCKET_EXCEPTION);
        fx2 fx2Var = fx2.STATUS_FAILURE_INVALID_RESPONSE_HTTP_RUNTIME_EXCEPTION;
        yy4 yy4VarS = zh0.s();
        yy4VarS.e(fx2Var);
        return (zh0) yy4VarS.a();
    }
}
