// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetCheckAiAnalysisRequest extends TeaModel {
    /**
     * <p>The ID of the check item.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListCheckItemWarningSummary~~">ListCheckItemWarningSummary</a> operation to obtain this parameter. This parameter is not required when Types includes only recommendation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>76</p>
     */
    @NameInMap("CheckId")
    public Long checkId;

    /**
     * <p>The list of analysis types. If this parameter is not specified or is left empty, all types are returned.</p>
     */
    @NameInMap("Types")
    public java.util.List<String> types;

    public static GetCheckAiAnalysisRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCheckAiAnalysisRequest self = new GetCheckAiAnalysisRequest();
        return TeaModel.build(map, self);
    }

    public GetCheckAiAnalysisRequest setCheckId(Long checkId) {
        this.checkId = checkId;
        return this;
    }
    public Long getCheckId() {
        return this.checkId;
    }

    public GetCheckAiAnalysisRequest setTypes(java.util.List<String> types) {
        this.types = types;
        return this;
    }
    public java.util.List<String> getTypes() {
        return this.types;
    }

}
