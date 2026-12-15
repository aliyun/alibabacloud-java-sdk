// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class StartResourceScanRequest extends TeaModel {
    /**
     * <p>The name of the analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The ARN of the resource to scan.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:oss:oss-cn-hangzhou:1234567890:my-bucket</p>
     */
    @NameInMap("ResourceArn")
    public String resourceArn;

    public static StartResourceScanRequest build(java.util.Map<String, ?> map) throws Exception {
        StartResourceScanRequest self = new StartResourceScanRequest();
        return TeaModel.build(map, self);
    }

    public StartResourceScanRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public StartResourceScanRequest setResourceArn(String resourceArn) {
        this.resourceArn = resourceArn;
        return this;
    }
    public String getResourceArn() {
        return this.resourceArn;
    }

}
