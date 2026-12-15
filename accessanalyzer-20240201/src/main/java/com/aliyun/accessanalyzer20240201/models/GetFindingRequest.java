// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingRequest extends TeaModel {
    /**
     * <p>The name of the analyzer to which the finding belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analyzer-example</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The ID of the finding.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>da167948-446e-4df8-b8cb-159a3930f148</p>
     */
    @NameInMap("FindingId")
    public String findingId;

    public static GetFindingRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFindingRequest self = new GetFindingRequest();
        return TeaModel.build(map, self);
    }

    public GetFindingRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public GetFindingRequest setFindingId(String findingId) {
        this.findingId = findingId;
        return this;
    }
    public String getFindingId() {
        return this.findingId;
    }

}
