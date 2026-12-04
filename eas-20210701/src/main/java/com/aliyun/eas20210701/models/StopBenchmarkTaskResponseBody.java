// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eas20210701.models;

import com.aliyun.tea.*;

public class StopBenchmarkTaskResponseBody extends TeaModel {
    /**
     * <p>The operation result message.</p>
     * 
     * <strong>example:</strong>
     * <p>Benchmark task [benchmark-larec-test-dbe5] is Stopping</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>40325405-579C-4D82****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static StopBenchmarkTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        StopBenchmarkTaskResponseBody self = new StopBenchmarkTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public StopBenchmarkTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public StopBenchmarkTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
