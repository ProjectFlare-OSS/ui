package defpackage;

import android.content.SharedPreferences;
import android.net.Uri;
import com.android.billingclient.api.Purchase;
import com.tombayley.volumepanel.app.ui.shortcutpicker.ActivityListActivity;
import com.tombayley.volumepanel.room.AppDatabase;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class i5 extends dv3 implements e91 {
    public final /* synthetic */ int t;
    public int u;
    public Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(int i, ee0 ee0Var, pd2 pd2Var, yl3 yl3Var) {
        super(2, ee0Var);
        this.t = 29;
        this.v = yl3Var;
        this.w = pd2Var;
        this.u = i;
    }

    @Override // defpackage.yq
    public final ee0 create(Object obj, ee0 ee0Var) {
        int i = this.t;
        Object obj2 = this.w;
        switch (i) {
            case 0:
                return new i5((ActivityListActivity) this.v, (b93) obj2, ee0Var, 0);
            case 1:
                return new i5((AppDatabase) this.v, (SharedPreferences) obj2, ee0Var, 1);
            case 2:
                return new i5((ly2) this.v, (dq) obj2, ee0Var, 2);
            case 3:
                return new i5((st) this.v, (Purchase) obj2, ee0Var, 3);
            case 4:
                i5 i5Var = new i5((q7) obj2, ee0Var, 4);
                i5Var.v = obj;
                return i5Var;
            case 5:
                i5 i5Var2 = new i5((l10) obj2, ee0Var, 5);
                i5Var2.v = obj;
                return i5Var2;
            case 6:
                i5 i5Var3 = new i5((n10) obj2, ee0Var, 6);
                i5Var3.v = obj;
                return i5Var3;
            case 7:
                i5 i5Var4 = new i5((fg3) obj2, ee0Var, 7);
                i5Var4.v = obj;
                return i5Var4;
            case 8:
                return new i5((e91) this.v, (hu2) obj2, ee0Var, 8);
            case 9:
                return new i5((e91) this.v, (v33) obj2, ee0Var, 9);
            case 10:
                i5 i5Var5 = new i5((List) obj2, ee0Var, 10);
                i5Var5.v = obj;
                return i5Var5;
            case 11:
                return new i5((e91) this.v, (bk0) obj2, ee0Var, 11);
            case 12:
                i5 i5Var6 = new i5((gl0) obj2, ee0Var, 12);
                i5Var6.v = obj;
                return i5Var6;
            case 13:
                return new i5((q11) this.v, (vh3) obj2, ee0Var, 13);
            case 14:
                i5 i5Var7 = new i5((i31) obj2, ee0Var, 14);
                i5Var7.v = obj;
                return i5Var7;
            case 15:
                return new i5((uf1) this.v, (String) obj2, ee0Var, 15);
            case 16:
                return new i5((uf1) this.v, (ArrayList) obj2, ee0Var, 16);
            case 17:
                return new i5((uf1) this.v, (zk3) obj2, ee0Var, 17);
            case 18:
                return new i5((do1) this.v, (q81) obj2, ee0Var, 18);
            case 19:
                return new i5((wy1) this.v, obj2, ee0Var, 19);
            case 20:
                return new i5((x52) this.v, (Uri) obj2, ee0Var, 20);
            case 21:
                return new i5((e91) this.v, (tq2) obj2, ee0Var, 21);
            case 22:
                i5 i5Var8 = new i5((e91) obj2, ee0Var, 22);
                i5Var8.v = obj;
                return i5Var8;
            case 23:
                i5 i5Var9 = new i5((sj0) obj2, ee0Var, 23);
                i5Var9.v = obj;
                return i5Var9;
            case 24:
                i5 i5Var10 = new i5((g53) obj2, ee0Var, 24);
                i5Var10.v = obj;
                return i5Var10;
            case 25:
                i5 i5Var11 = new i5((q81) obj2, ee0Var, 25);
                i5Var11.v = obj;
                return i5Var11;
            case 26:
                return new i5((ik3) this.v, (gh3) obj2, ee0Var, 26);
            case 27:
                return new i5((o14) obj2, ee0Var, 27);
            case 28:
                i5 i5Var12 = new i5((cu3) obj2, ee0Var, 28);
                i5Var12.v = obj;
                return i5Var12;
            default:
                yl3 yl3Var = (yl3) this.v;
                return new i5(this.u, ee0Var, (pd2) obj2, yl3Var);
        }
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.t;
        y44 y44Var = y44.a;
        switch (i) {
            case 0:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 1:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 2:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 3:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 4:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 5:
                return ((i5) create((tx2) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 6:
                return ((i5) create((j31) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 7:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 8:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 9:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 10:
                return ((i5) create((nk0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 11:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 12:
                return ((i5) create((w82) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 13:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 14:
                return ((i5) create((wy1) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 15:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 16:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 17:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 18:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 19:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 20:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 21:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 22:
                return ((i5) create((hc2) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 23:
                return ((i5) create((hc2) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 24:
                return ((i5) create((JSONObject) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 25:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 26:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 27:
                return ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
            case 28:
                ((i5) create((j31) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return lf0.a;
            default:
                ((i5) create((kf0) obj, (ee0) obj2)).invokeSuspend(y44Var);
                return y44Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x051d, code lost:
    
        if (r2.b(r20) == r10) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b8, code lost:
    
        if (r0.invoke(r2, r20) != r10) goto L32;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0 A[PHI: r0 r2
      0x00b0: PHI (r0v181 i5) = (r0v187 i5), (r0v194 i5) binds: [B:27:0x00ad, B:23:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x00b0: PHI (r2v57 java.lang.Object) = (r2v60 java.lang.Object), (r2v61 java.lang.Object) binds: [B:27:0x00ad, B:23:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    /* JADX WARN: Type inference failed for: r13v0, types: [ee0] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v55, types: [fk3] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v26, types: [ce0, kf0] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b8 -> B:32:0x00bc). Please report as a decompilation issue!!! */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i5(Object obj, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.w = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i5(Object obj, Object obj2, ee0 ee0Var, int i) {
        super(2, ee0Var);
        this.t = i;
        this.v = obj;
        this.w = obj2;
    }
}
