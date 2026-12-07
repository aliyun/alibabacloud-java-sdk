// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeKeyContentResponseBody extends TeaModel {
    /**
     * <p>The API key associated with the ID.</p>
     * 
     * <strong>example:</strong>
     * <p>akm-xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
     */
    @NameInMap("ApiKey")
    public String apiKey;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeKeyContentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeKeyContentResponseBody self = new DescribeKeyContentResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeKeyContentResponseBody setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }
    public String getApiKey() {
        return this.apiKey;
    }

    public DescribeKeyContentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
