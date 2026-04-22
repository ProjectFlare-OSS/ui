package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.android.billingclient.api.Purchase;
import com.tombayley.volumepanel.app.ui.blacklist.BlacklistActivity;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public Object v;
    public Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, Object obj2, Object obj3, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.x;
        switch (i) {
            case 0:
                return new c0((tk) this.w, (z) obj2, ee0Var, 0);
            case 1:
                return new c0((HashMap) this.v, (File) this.w, (ly2) obj2, ee0Var, 1);
            case 2:
                return new c0((st) this.v, (Activity) this.w, (ly2) obj2, ee0Var, 2);
            case 3:
                return new c0((Purchase) this.v, (st) this.w, (r33) obj2, ee0Var, 3);
            case 4:
                return new c0((BlacklistActivity) this.v, (ly2) this.w, (String[]) obj2, ee0Var, 4);
            case 5:
                c0 c0Var = new c0((j31) this.w, (l10) obj2, ee0Var, 5);
                c0Var.v = obj;
                return c0Var;
            case 6:
                c0 c0Var2 = new c0((gl0) obj2, ee0Var, 6);
                c0Var2.w = obj;
                return c0Var2;
            case 7:
                c0 c0Var3 = new c0((gl0) this.w, (e91) obj2, ee0Var, 7);
                c0Var3.v = obj;
                return c0Var3;
            case 8:
                return new c0((lx) obj2, ee0Var, 8);
            case 9:
                return new c0((uf1) this.w, (MainActivity) obj2, ee0Var, 9);
            case 10:
                return new c0((x52) this.v, (Uri) this.w, (InputEvent) obj2, ee0Var, 10);
            case 11:
                c0 c0Var4 = new c0((File) obj2, ee0Var, 11);
                c0Var4.w = obj;
                return c0Var4;
            case 12:
                return new c0((eo2) this.w, (LinkedList) obj2, ee0Var, 12);
            case 13:
                return new c0((v33) this.w, (zt2) obj2, ee0Var, 13);
            case 14:
                c0 c0Var5 = new c0((c23) this.w, (pf) obj2, ee0Var, 14);
                c0Var5.v = obj;
                return c0Var5;
            case 15:
                c0 c0Var6 = new c0((q70) this.w, (e91) obj2, ee0Var, 15);
                c0Var6.v = obj;
                return c0Var6;
            case 16:
                return new c0((ws3) this.v, (List) this.w, (Context) obj2, ee0Var, 16);
            default:
                c0 c0Var7 = new c0((n34) obj2, ee0Var, 17);
                c0Var7.w = obj;
                return c0Var7;
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 1:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 2:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 3:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 4:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 5:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 6:
                return ((c0) create((j31) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 7:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 8:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 9:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 10:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 11:
                return ((c0) create((tx2) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 12:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 13:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 14:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 15:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 16:
                return ((c0) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            default:
                return ((c0) create((s14) obj, (ee0) obj2)).invokeSuspend(y44Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x035c, code lost:
    
        if (defpackage.ow.d(r4, r5, r22) == r1) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x05c0, code lost:
    
        if (r0 == r3) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x06e7, code lost:
    
        if (defpackage.st.a(r4, r7, r22) == r10) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x07b1, code lost:
    
        if (r1.emit(r2, r22) == r10) goto L408;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0418 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0422 A[Catch: all -> 0x03f5, TryCatch #11 {all -> 0x03f5, blocks: (B:219:0x03ef, B:229:0x041a, B:231:0x0422, B:232:0x0430, B:240:0x0441, B:226:0x040b, B:242:0x0444, B:244:0x0449, B:245:0x044a, B:225:0x0406, B:233:0x0431, B:235:0x0437), top: B:521:0x03e2, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07a5  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v48, types: [j10] */
    /* JADX WARN: Type inference failed for: r3v50, types: [lx] */
    /* JADX WARN: Type inference failed for: r3v51, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v52, types: [j10] */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r8v0, types: [ee0] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:227:0x0416 -> B:229:0x041a). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, Object obj2, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.w = obj;
        this.x = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.x = obj;
    }
}
