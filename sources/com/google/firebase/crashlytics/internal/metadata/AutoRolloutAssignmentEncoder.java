package com.google.firebase.crashlytics.internal.metadata;

import defpackage.hb0;
import defpackage.hz0;
import defpackage.jw0;
import defpackage.ug2;
import defpackage.vg2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class AutoRolloutAssignmentEncoder implements hb0 {
    public static final int CODEGEN_VERSION = 2;
    public static final hb0 CONFIG = new AutoRolloutAssignmentEncoder();

    /* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
    public static final class RolloutAssignmentEncoder implements ug2 {
        static final RolloutAssignmentEncoder INSTANCE = new RolloutAssignmentEncoder();
        private static final hz0 ROLLOUTID_DESCRIPTOR = hz0.a("rolloutId");
        private static final hz0 PARAMETERKEY_DESCRIPTOR = hz0.a("parameterKey");
        private static final hz0 PARAMETERVALUE_DESCRIPTOR = hz0.a("parameterValue");
        private static final hz0 VARIANTID_DESCRIPTOR = hz0.a("variantId");
        private static final hz0 TEMPLATEVERSION_DESCRIPTOR = hz0.a("templateVersion");

        private RolloutAssignmentEncoder() {
        }

        @Override // defpackage.iw0
        public void encode(RolloutAssignment rolloutAssignment, vg2 vg2Var) {
            vg2Var.a(ROLLOUTID_DESCRIPTOR, rolloutAssignment.getRolloutId());
            vg2Var.a(PARAMETERKEY_DESCRIPTOR, rolloutAssignment.getParameterKey());
            vg2Var.a(PARAMETERVALUE_DESCRIPTOR, rolloutAssignment.getParameterValue());
            vg2Var.a(VARIANTID_DESCRIPTOR, rolloutAssignment.getVariantId());
            vg2Var.g(TEMPLATEVERSION_DESCRIPTOR, rolloutAssignment.getTemplateVersion());
        }
    }

    private AutoRolloutAssignmentEncoder() {
    }

    @Override // defpackage.hb0
    public void configure(jw0 jw0Var) {
        RolloutAssignmentEncoder rolloutAssignmentEncoder = RolloutAssignmentEncoder.INSTANCE;
        jw0Var.a(RolloutAssignment.class, rolloutAssignmentEncoder);
        jw0Var.a(AutoValue_RolloutAssignment.class, rolloutAssignmentEncoder);
    }
}
