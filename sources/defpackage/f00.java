package defpackage;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class f00 extends qn1 {
    public final /* synthetic */ int d;
    public final /* synthetic */ CarouselLayoutManager e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f00(CarouselLayoutManager carouselLayoutManager, int i) {
        super(1);
        this.d = i;
        switch (i) {
            case 1:
                this.e = carouselLayoutManager;
                super(0);
                break;
            default:
                this.e = carouselLayoutManager;
                break;
        }
    }

    @Override // defpackage.qn1
    public final int g() {
        int i = this.d;
        CarouselLayoutManager carouselLayoutManager = this.e;
        switch (i) {
            case 0:
                return carouselLayoutManager.o;
            default:
                return carouselLayoutManager.o - carouselLayoutManager.getPaddingBottom();
        }
    }

    @Override // defpackage.qn1
    public final int h() {
        switch (this.d) {
            case 0:
                return this.e.getPaddingLeft();
            default:
                return 0;
        }
    }

    @Override // defpackage.qn1
    public final int i() {
        int i = this.d;
        CarouselLayoutManager carouselLayoutManager = this.e;
        switch (i) {
            case 0:
                return carouselLayoutManager.n - carouselLayoutManager.getPaddingRight();
            default:
                return carouselLayoutManager.n;
        }
    }

    @Override // defpackage.qn1
    public final int j() {
        switch (this.d) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.e;
                if (carouselLayoutManager.S0()) {
                    return carouselLayoutManager.n;
                }
                return 0;
        }
    }

    @Override // defpackage.qn1
    public final int k() {
        switch (this.d) {
            case 0:
                return 0;
            default:
                return this.e.getPaddingTop();
        }
    }
}
