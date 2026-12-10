// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvUtilityRequest extends TeaModel {
    /**
     * <p>The start date of the statistical period in yyyyMMdd format. This date is inclusive.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260101</p>
     */
    @NameInMap("from")
    public String from;

    /**
     * <p>The end date of the statistical period in yyyyMMdd format. This date is inclusive and must not be earlier than the value of from.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20260107</p>
     */
    @NameInMap("to")
    public String to;

    public static GetAutoMvUtilityRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvUtilityRequest self = new GetAutoMvUtilityRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoMvUtilityRequest setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getFrom() {
        return this.from;
    }

    public GetAutoMvUtilityRequest setTo(String to) {
        this.to = to;
        return this;
    }
    public String getTo() {
        return this.to;
    }

}
