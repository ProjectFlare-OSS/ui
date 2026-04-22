package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.AssetManager;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.os.Handler;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import com.tombayley.volumepanel.service.MyNotificationService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m00 {
    public static m00 i;
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;

    public m00(AssetManager assetManager, Executor executor, zx2 zx2Var, String str, File file) {
        byte[] bArr;
        this.a = false;
        this.b = executor;
        this.c = zx2Var;
        this.f = str;
        this.e = file;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 31) {
            switch (i2) {
                case 24:
                case 25:
                    bArr = ei4.f;
                    break;
                case 26:
                    bArr = ei4.e;
                    break;
                case 27:
                    bArr = ei4.d;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = ei4.c;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = ei4.b;
        }
        this.d = bArr;
    }

    public static final void a(m00 m00Var, MediaController mediaController) {
        m00Var.g = mediaController;
        for (cd2 cd2Var : (CopyOnWriteArrayList) m00Var.d) {
            boolean z = mediaController != null;
            MyAccessibilityService myAccessibilityService = cd2Var.a;
            o44 o44Var = z ? o44.g : myAccessibilityService.c;
            o44Var.getClass();
            myAccessibilityService.d = o44Var;
        }
    }

    public m00 b(ng3 ng3Var) {
        m00 m00Var;
        m00[] m00VarArr = (m00[]) this.e;
        ng3Var.getClass();
        np1 np1Var = (np1) this.c;
        lh4 lh4VarD0 = sg0.d0(np1Var, ng3Var);
        char c = lh4VarD0.a;
        gv gvVar = (gv) this.b;
        gvVar.f(c);
        gvVar.b = true;
        String str = (String) this.g;
        if (str != null) {
            String strA = (String) this.h;
            if (strA == null) {
                strA = ng3Var.a();
            }
            gvVar.e();
            gvVar.g(str);
            gvVar.f(':');
            l(strA);
            this.g = null;
            this.h = null;
        }
        return ((lh4) this.d) == lh4VarD0 ? this : (m00VarArr == null || (m00Var = m00VarArr[lh4VarD0.ordinal()]) == null) ? new m00(gvVar, np1Var, lh4VarD0, m00VarArr) : m00Var;
    }

    public void c() {
        new Handler().postDelayed(new d5(10, this), 50L);
    }

    public void d(ng3 ng3Var, int i2) {
        gv gvVar = (gv) this.b;
        ng3Var.getClass();
        int iOrdinal = ((lh4) this.d).ordinal();
        boolean z = true;
        if (iOrdinal == 1) {
            if (!gvVar.b) {
                gvVar.f(',');
            }
            gvVar.e();
            return;
        }
        if (iOrdinal == 2) {
            if (gvVar.b) {
                this.a = true;
                gvVar.e();
                return;
            }
            if (i2 % 2 == 0) {
                gvVar.f(',');
                gvVar.e();
            } else {
                gvVar.f(':');
                gvVar.h();
                z = false;
            }
            this.a = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!gvVar.b) {
                gvVar.f(',');
            }
            gvVar.e();
            ow.A((np1) this.c, ng3Var);
            l(ng3Var.g(i2));
            gvVar.f(':');
            gvVar.h();
            return;
        }
        if (i2 == 0) {
            this.a = true;
        }
        if (i2 == 1) {
            gvVar.f(',');
            gvVar.h();
            this.a = false;
        }
    }

    public void e(int i2) {
        if (this.a) {
            l(String.valueOf(i2));
        } else {
            ((y75) ((gv) this.b).c).p(String.valueOf(i2));
        }
    }

    public void f(long j) {
        if (this.a) {
            l(String.valueOf(j));
        } else {
            ((y75) ((gv) this.b).c).p(String.valueOf(j));
        }
    }

    public void g(ng3 ng3Var, int i2, long j) {
        ng3Var.getClass();
        d(ng3Var, i2);
        f(j);
    }

    public void h() {
        gv gvVar = (gv) this.b;
        gvVar.getClass();
        ((y75) gvVar.c).p("null");
    }

    public void i(ng3 ng3Var, int i2, er1 er1Var, Object obj) {
        ng3Var.getClass();
        er1Var.getClass();
        if (obj != null || ((j20) this.f).b) {
            ng3Var.getClass();
            er1Var.getClass();
            d(ng3Var, i2);
            if (er1Var.d().c()) {
                k(er1Var, obj);
            } else if (obj == null) {
                h();
            } else {
                k(er1Var, obj);
            }
        }
    }

    public void j(ng3 ng3Var, int i2, er1 er1Var, Object obj) {
        ng3Var.getClass();
        er1Var.getClass();
        d(ng3Var, i2);
        k(er1Var, obj);
    }

    public void k(er1 er1Var, Object obj) {
        String strDiscriminator;
        er1Var.getClass();
        j20 j20Var = ((np1) this.c).a;
        j20Var.getClass();
        int iOrdinal = ((t30) j20Var.f).ordinal();
        if (iOrdinal == 0) {
            strDiscriminator = null;
        } else {
            if (iOrdinal == 1) {
                n52 n52VarE = er1Var.d().e();
                if (um1.d(n52VarE, ls3.g) || um1.d(n52VarE, ls3.j)) {
                    ng3 ng3VarD = er1Var.d();
                    ng3VarD.getClass();
                    Iterator it = ng3VarD.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strDiscriminator = (String) j20Var.e;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof qp1) {
                            strDiscriminator = ((qp1) annotation).discriminator();
                            break;
                        }
                    }
                }
            } else if (iOrdinal != 2) {
                ki4.a();
                return;
            }
            strDiscriminator = null;
        }
        if (strDiscriminator != null) {
            String strA = er1Var.d().a();
            this.g = strDiscriminator;
            this.h = strA;
        }
        er1Var.b(this, obj);
    }

    public void l(String str) {
        str.getClass();
        ((gv) this.b).g(str);
    }

    public void m(ng3 ng3Var) {
        ng3Var.getClass();
        lh4 lh4Var = (lh4) this.d;
        gv gvVar = (gv) this.b;
        gvVar.getClass();
        gvVar.b = false;
        gvVar.f(lh4Var.b);
    }

    public int n() {
        MediaController.PlaybackInfo playbackInfo;
        MediaController mediaController = (MediaController) this.g;
        if (mediaController == null || (playbackInfo = mediaController.getPlaybackInfo()) == null) {
            return 0;
        }
        return playbackInfo.getCurrentVolume();
    }

    public int o() {
        MediaController.PlaybackInfo playbackInfo;
        MediaController mediaController = (MediaController) this.g;
        if (mediaController == null || (playbackInfo = mediaController.getPlaybackInfo()) == null) {
            return 0;
        }
        return playbackInfo.getMaxVolume();
    }

    public void p() {
        k00 k00Var = (k00) this.h;
        MediaSessionManager mediaSessionManager = (MediaSessionManager) this.e;
        if (!this.a && rj2.B((Context) this.b)) {
            ComponentName componentName = new ComponentName("com.tombayley.volumepanel", MyNotificationService.class.getName());
            this.a = true;
            mediaSessionManager.addOnActiveSessionsChangedListener(k00Var, componentName);
            k00Var.onActiveSessionsChanged(mediaSessionManager.getActiveSessions(componentName));
        }
    }

    public FileInputStream q(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((zx2) this.c).k();
            return null;
        }
    }

    public void r(int i2, Serializable serializable) {
        ((Executor) this.b).execute(new la(this, i2, 4, serializable));
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0055 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s() {
        /*
            Method dump skipped, instruction units count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m00.s():void");
    }

    public boolean t(ng3 ng3Var) {
        ((j20) this.f).getClass();
        return false;
    }

    public m00(Context context) {
        this.b = context;
        this.c = new CopyOnWriteArrayList();
        this.d = new CopyOnWriteArrayList();
        this.f = new HashMap();
        this.h = new k00(this);
        i = this;
        Object systemService = context.getSystemService("media_session");
        systemService.getClass();
        this.e = (MediaSessionManager) systemService;
        p();
    }

    public m00(Context context, za1 za1Var) {
        this.f = new ArrayList();
        this.g = new ni(7, this);
        this.h = new cd(22, this);
        this.b = context;
        this.c = za1Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }

    public m00(gv gvVar, np1 np1Var, lh4 lh4Var, m00[] m00VarArr) {
        gvVar.getClass();
        this.b = gvVar;
        this.c = np1Var;
        this.d = lh4Var;
        this.e = m00VarArr;
        this.f = np1Var.a;
        int iOrdinal = lh4Var.ordinal();
        if (m00VarArr != null) {
            m00 m00Var = m00VarArr[iOrdinal];
            if (m00Var == null && m00Var == this) {
                return;
            }
            m00VarArr[iOrdinal] = this;
        }
    }
}
