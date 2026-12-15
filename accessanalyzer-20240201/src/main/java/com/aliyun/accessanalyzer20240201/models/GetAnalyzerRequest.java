// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetAnalyzerRequest extends TeaModel {
    /**
     * <p>The Analyzer name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analyzer1</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    public static GetAnalyzerRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAnalyzerRequest self = new GetAnalyzerRequest();
        return TeaModel.build(map, self);
    }

    public GetAnalyzerRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

}
