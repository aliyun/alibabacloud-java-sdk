// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class BatchDeleteHttpApiRoutesResponseBody extends TeaModel {
    /**
     * <p>The request status code. A value of Ok indicates that the request is successful. For the processing result of each route, see data.results.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The deletion results and quantity statistics for the current batch of routes.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;results&quot;:{&quot;hr-cr82undlhtgr01****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr01****&quot;,&quot;status&quot;:&quot;Succeeded&quot;},&quot;hr-cr82undlhtgr02****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr02****&quot;,&quot;status&quot;:&quot;Failed&quot;,&quot;errorMessage&quot;:&quot;ErrorType: Conflict, ErrorCode: DeleteRouteRequireUndeployed, Message: the route orders is in status Deployed, please undeploy it before deleting., Params: [orders Deployed]&quot;}},&quot;successCount&quot;:1,&quot;failedCount&quot;:1}</p>
     */
    @NameInMap("data")
    public BatchDeleteHttpApiRoutesResponseBodyData data;

    /**
     * <p>The error message returned when the request fails. For the cause of failure of a single route, see the errorMessage field in the corresponding result.</p>
     * 
     * <strong>example:</strong>
     * <p>the route one or more requested routes is not found.</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>3A164B87-7D8E-4C42-A818-110000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static BatchDeleteHttpApiRoutesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteHttpApiRoutesResponseBody self = new BatchDeleteHttpApiRoutesResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchDeleteHttpApiRoutesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BatchDeleteHttpApiRoutesResponseBody setData(BatchDeleteHttpApiRoutesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BatchDeleteHttpApiRoutesResponseBodyData getData() {
        return this.data;
    }

    public BatchDeleteHttpApiRoutesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchDeleteHttpApiRoutesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class BatchDeleteHttpApiRoutesResponseBodyData extends TeaModel {
        /**
         * <p>The number of routes that fail to be deleted. This value is returned after the synchronous deletion is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("failedCount")
        public Integer failedCount;

        /**
         * <p>The deletion results returned by route ID. Each key corresponds to a target route.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;hr-cr82undlhtgr01****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr01****&quot;,&quot;status&quot;:&quot;Succeeded&quot;},&quot;hr-cr82undlhtgr02****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr02****&quot;,&quot;status&quot;:&quot;Failed&quot;,&quot;errorMessage&quot;:&quot;ErrorType: Conflict, ErrorCode: DeleteRouteRequireUndeployed, Message: the route orders is in status Deployed, please undeploy it before deleting., Params: [orders Deployed]&quot;}}</p>
         */
        @NameInMap("results")
        public java.util.Map<String, DataResultsValue> results;

        /**
         * <p>The number of routes that are successfully deleted. This value is returned after the synchronous deletion is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("successCount")
        public Integer successCount;

        public static BatchDeleteHttpApiRoutesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BatchDeleteHttpApiRoutesResponseBodyData self = new BatchDeleteHttpApiRoutesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BatchDeleteHttpApiRoutesResponseBodyData setFailedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Integer getFailedCount() {
            return this.failedCount;
        }

        public BatchDeleteHttpApiRoutesResponseBodyData setResults(java.util.Map<String, DataResultsValue> results) {
            this.results = results;
            return this;
        }
        public java.util.Map<String, DataResultsValue> getResults() {
            return this.results;
        }

        public BatchDeleteHttpApiRoutesResponseBodyData setSuccessCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }
        public Integer getSuccessCount() {
            return this.successCount;
        }

    }

}
