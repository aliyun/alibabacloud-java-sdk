// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityByProjectRequest extends TeaModel {
    /**
     * <p>The start date of the statistical period in the yyyyMMdd format. This date is inclusive.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260101</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>The end date of the statistical period in the yyyyMMdd format. This date is inclusive and must not be earlier than from.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260107</p>
     */
    @NameInMap("to")
    public String to;

    public static GetAutoMvUtilityByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityByProjectRequest self = new GetAutoMvUtilityByProjectRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityByProjectRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public GetAutoMvUtilityByProjectRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

}
