// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeGaps extends TeaModel {
    /**
     * <p>The material conflicts.</p>
     */
    @NameInMap("Conflicts")
    public java.util.List<BrandKnowledgeConflict> conflicts;

    /**
     * <p>The missing materials.</p>
     */
    @NameInMap("Missing")
    public java.util.List<BrandKnowledgeMissing> missing;

    public static BrandKnowledgeGaps build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeGaps self = new BrandKnowledgeGaps();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeGaps setConflicts(java.util.List<BrandKnowledgeConflict> conflicts) {
        this.conflicts = conflicts;
        return this;
    }
    public java.util.List<BrandKnowledgeConflict> getConflicts() {
        return this.conflicts;
    }

    public BrandKnowledgeGaps setMissing(java.util.List<BrandKnowledgeMissing> missing) {
        this.missing = missing;
        return this;
    }
    public java.util.List<BrandKnowledgeMissing> getMissing() {
        return this.missing;
    }

}
