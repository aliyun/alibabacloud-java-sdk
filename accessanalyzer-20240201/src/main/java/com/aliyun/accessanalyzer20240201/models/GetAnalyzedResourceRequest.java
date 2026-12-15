// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetAnalyzedResourceRequest extends TeaModel {
    /**
     * <p>The analyzer name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The resource ARN.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1944809621972557:role/testrole</p>
     */
    @NameInMap("ResourceArn")
    public String resourceArn;

    public static GetAnalyzedResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAnalyzedResourceRequest self = new GetAnalyzedResourceRequest();
        return TeaModel.build(map, self);
    }

    public GetAnalyzedResourceRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public GetAnalyzedResourceRequest setResourceArn(String resourceArn) {
        this.resourceArn = resourceArn;
        return this;
    }
    public String getResourceArn() {
        return this.resourceArn;
    }

}
