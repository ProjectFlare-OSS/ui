package defpackage;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rv0 extends vl5 {
    public final TextView h;
    public final lv0 i;
    public boolean j = true;

    public rv0(TextView textView) {
        this.h = textView;
        this.i = new lv0(textView);
    }

    @Override // defpackage.vl5
    public final boolean A() {
        return this.j;
    }

    @Override // defpackage.vl5
    public final void D(boolean z) {
        if (z) {
            TextView textView = this.h;
            textView.setTransformationMethod(H(textView.getTransformationMethod()));
        }
    }

    @Override // defpackage.vl5
    public final void E(boolean z) {
        this.j = z;
        TextView textView = this.h;
        textView.setTransformationMethod(H(textView.getTransformationMethod()));
        textView.setFilters(r(textView.getFilters()));
    }

    @Override // defpackage.vl5
    public final TransformationMethod H(TransformationMethod transformationMethod) {
        return this.j ? ((transformationMethod instanceof vv0) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new vv0(transformationMethod) : transformationMethod instanceof vv0 ? ((vv0) transformationMethod).a : transformationMethod;
    }

    @Override // defpackage.vl5
    public final InputFilter[] r(InputFilter[] inputFilterArr) {
        if (!this.j) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof lv0) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            lv0 lv0Var = this.i;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = lv0Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == lv0Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }
}
