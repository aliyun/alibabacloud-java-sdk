// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class BatchUndeployHttpApiRoutesResponseBody extends TeaModel {
    /**
     * <p>The request status code. A value of Ok indicates that the request is successful. For the processing result of each route, see data.results.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The undeployment results and quantity statistics for the current batch of routes.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;results&quot;:{&quot;hr-cr82undlhtgr01****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr01****&quot;,&quot;status&quot;:&quot;Pending&quot;},&quot;hr-cr82undlhtgr02****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr02****&quot;,&quot;status&quot;:&quot;Skipped&quot;,&quot;skipReason&quot;:&quot;route is NotDeployed based on the deploy status read in this batch, no undeploy action is required&quot;}},&quot;skippedCount&quot;:1}</p>
     */
    @NameInMap("data")
    public BatchUndeployHttpApiRoutesResponseBodyData data;

    /**
     * <p>The error message returned when the request fails. For the cause of failure of a single route, see the errorMessage of the corresponding result.</p>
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

    public static BatchUndeployHttpApiRoutesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchUndeployHttpApiRoutesResponseBody self = new BatchUndeployHttpApiRoutesResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchUndeployHttpApiRoutesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BatchUndeployHttpApiRoutesResponseBody setData(BatchUndeployHttpApiRoutesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BatchUndeployHttpApiRoutesResponseBodyData getData() {
        return this.data;
    }

    public BatchUndeployHttpApiRoutesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchUndeployHttpApiRoutesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class BatchUndeployHttpApiRoutesResponseBodyData extends TeaModel {
        /**
         * <p>The number of routes that fail to be undeployed. This parameter is returned only in synchronous mode and is omitted in asynchronous mode.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("failedCount")
        public Integer failedCount;

        /**
         * <p>The undeployment results returned by route ID. Each key corresponds to a target route.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;hr-cr82undlhtgr01****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr01****&quot;,&quot;status&quot;:&quot;Pending&quot;},&quot;hr-cr82undlhtgr02****&quot;:{&quot;routeId&quot;:&quot;hr-cr82undlhtgr02****&quot;,&quot;status&quot;:&quot;Skipped&quot;,&quot;skipReason&quot;:&quot;route is NotDeployed based on the deploy status read in this batch, no undeploy action is required&quot;}}</p>
         */
        @NameInMap("results")
        public java.util.Map<String, DataResultsValue> results;

        /**
         * <p>The number of routes whose status is Skipped. This parameter is returned in both synchronous and asynchronous modes. Skipped routes are counted separately.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("skippedCount")
        public Integer skippedCount;

        /**
         * <p>The number of routes that are successfully undeployed. This parameter is returned only in synchronous mode and is omitted in asynchronous mode.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("successCount")
        public Integer successCount;

        public static BatchUndeployHttpApiRoutesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BatchUndeployHttpApiRoutesResponseBodyData self = new BatchUndeployHttpApiRoutesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BatchUndeployHttpApiRoutesResponseBodyData setFailedCount(Integer failedCount) {
            this.failedCount = failedCount;
            return this;
        }
        public Integer getFailedCount() {
            return this.failedCount;
        }

        public BatchUndeployHttpApiRoutesResponseBodyData setResults(java.util.Map<String, DataResultsValue> results) {
            this.results = results;
            return this;
        }
        public java.util.Map<String, DataResultsValue> getResults() {
            return this.results;
        }

        public BatchUndeployHttpApiRoutesResponseBodyData setSkippedCount(Integer skippedCount) {
            this.skippedCount = skippedCount;
            return this;
        }
        public Integer getSkippedCount() {
            return this.skippedCount;
        }

        public BatchUndeployHttpApiRoutesResponseBodyData setSuccessCount(Integer successCount) {
            this.successCount = successCount;
            return this;
        }
        public Integer getSuccessCount() {
            return this.successCount;
        }

    }

}
