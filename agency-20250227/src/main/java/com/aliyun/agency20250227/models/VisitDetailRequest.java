// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class VisitDetailRequest extends TeaModel {
    /**
     * <p>The visit ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("VisitId")
    public Long visitId;

    public static VisitDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        VisitDetailRequest self = new VisitDetailRequest();
        return TeaModel.build(map, self);
    }

    public VisitDetailRequest setVisitId(Long visitId) {
        this.visitId = visitId;
        return this;
    }
    public Long getVisitId() {
        return this.visitId;
    }

}
