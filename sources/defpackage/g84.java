package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g84 extends f84 {
    public br2[] a;
    public String b;
    public int c;

    public g84(g84 g84Var) {
        this.a = null;
        this.c = 0;
        this.b = g84Var.b;
        br2[] br2VarArr = g84Var.a;
        br2[] br2VarArr2 = new br2[br2VarArr.length];
        for (int i = 0; i < br2VarArr.length; i++) {
            br2VarArr2[i] = new br2(br2VarArr[i]);
        }
        this.a = br2VarArr2;
    }

    public br2[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(br2[] br2VarArr) {
        br2[] br2VarArr2 = this.a;
        if (br2VarArr2 != null && br2VarArr != null && br2VarArr2.length == br2VarArr.length) {
            for (int i = 0; i < br2VarArr2.length; i++) {
                br2 br2Var = br2VarArr2[i];
                char c = br2Var.a;
                br2 br2Var2 = br2VarArr[i];
                if (c == br2Var2.a && br2Var.b.length == br2Var2.b.length) {
                }
            }
            br2[] br2VarArr3 = this.a;
            for (int i2 = 0; i2 < br2VarArr.length; i2++) {
                br2VarArr3[i2].a = br2VarArr[i2].a;
                int i3 = 0;
                while (true) {
                    float[] fArr = br2VarArr[i2].b;
                    if (i3 < fArr.length) {
                        br2VarArr3[i2].b[i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            return;
        }
        br2[] br2VarArr4 = new br2[br2VarArr.length];
        for (int i4 = 0; i4 < br2VarArr.length; i4++) {
            br2VarArr4[i4] = new br2(br2VarArr[i4]);
        }
        this.a = br2VarArr4;
    }

    public g84() {
        this.a = null;
        this.c = 0;
    }
}
