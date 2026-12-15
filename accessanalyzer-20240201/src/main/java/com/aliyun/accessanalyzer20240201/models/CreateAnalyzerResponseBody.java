// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class CreateAnalyzerResponseBody extends TeaModel {
    /**
     * <p>The Alibaba Cloud Resource Name (ARN) of the Analyzer.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:accessanalyzer:cn-hangzhou:123456789012:analyzer/my-analyzer</p>
     */
    @NameInMap("AnalyzerArn")
    public String analyzerArn;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D1936189-2F04-56BE-868F-C06A0417E9EB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateAnalyzerResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAnalyzerResponseBody self = new CreateAnalyzerResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAnalyzerResponseBody setAnalyzerArn(String analyzerArn) {
        this.analyzerArn = analyzerArn;
        return this;
    }
    public String getAnalyzerArn() {
        return this.analyzerArn;
    }

    public CreateAnalyzerResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
