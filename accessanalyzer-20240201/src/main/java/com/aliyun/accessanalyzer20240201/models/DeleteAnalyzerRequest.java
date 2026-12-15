// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class DeleteAnalyzerRequest extends TeaModel {
    /**
     * <p>The analyzer name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    public static DeleteAnalyzerRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAnalyzerRequest self = new DeleteAnalyzerRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAnalyzerRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

}
