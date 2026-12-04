// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wss20211221.models;

import com.aliyun.tea.*;

public class DescribeAICallDetailsResponseBody extends TeaModel {
    /**
     * <p>The list of AI invocation details on the current page. If no records are found, an empty array is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("CallDetails")
    public java.util.List<DescribeAICallDetailsResponseBodyCallDetails> callDetails;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The actual end time of the query, in the ISO 8601 standard and UTC+08:00 time zone. Reuse this value when you turn pages.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-06T00:00:00+08:00</p>
     */
    @NameInMap("QueryEndTime")
    public String queryEndTime;

    /**
     * <p>The actual start time of the query, in the ISO 8601 standard and UTC+08:00 time zone. Reuse this value when you turn pages.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-05T00:00:00+08:00</p>
     */
    @NameInMap("QueryStartTime")
    public String queryStartTime;

    /**
     * <p>The request ID of the current API operation, which is used to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of invocation records that meet the query conditions, including records that do not match any deducted points.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeAICallDetailsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAICallDetailsResponseBody self = new DescribeAICallDetailsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAICallDetailsResponseBody setCallDetails(java.util.List<DescribeAICallDetailsResponseBodyCallDetails> callDetails) {
        this.callDetails = callDetails;
        return this;
    }
    public java.util.List<DescribeAICallDetailsResponseBodyCallDetails> getCallDetails() {
        return this.callDetails;
    }

    public DescribeAICallDetailsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeAICallDetailsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeAICallDetailsResponseBody setQueryEndTime(String queryEndTime) {
        this.queryEndTime = queryEndTime;
        return this;
    }
    public String getQueryEndTime() {
        return this.queryEndTime;
    }

    public DescribeAICallDetailsResponseBody setQueryStartTime(String queryStartTime) {
        this.queryStartTime = queryStartTime;
        return this;
    }
    public String getQueryStartTime() {
        return this.queryStartTime;
    }

    public DescribeAICallDetailsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeAICallDetailsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown extends TeaModel {
        /**
         * <p>The explicit cache creation points, in points, represented as a decimal string. A true zero value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0.15</p>
         */
        @NameInMap("ExplicitCacheCreation")
        public String explicitCacheCreation;

        /**
         * <p>The explicit cache hit points, in points, represented as a decimal string. A true zero value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0.01896</p>
         */
        @NameInMap("ExplicitCacheHit")
        public String explicitCacheHit;

        /**
         * <p>The implicit cache hit points, in points, represented as a decimal string. A true zero value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("ImplicitCacheHit")
        public String implicitCacheHit;

        /**
         * <p>The normal input points, in points, represented as a decimal string. A true zero value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0.02</p>
         */
        @NameInMap("NormalInput")
        public String normalInput;

        /**
         * <p>The output points, in points, represented as a decimal string. A true zero value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        @NameInMap("Output")
        public String output;

        public static DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown build(java.util.Map<String, ?> map) throws Exception {
            DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown self = new DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown();
            return TeaModel.build(map, self);
        }

        public DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown setExplicitCacheCreation(String explicitCacheCreation) {
            this.explicitCacheCreation = explicitCacheCreation;
            return this;
        }
        public String getExplicitCacheCreation() {
            return this.explicitCacheCreation;
        }

        public DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown setExplicitCacheHit(String explicitCacheHit) {
            this.explicitCacheHit = explicitCacheHit;
            return this;
        }
        public String getExplicitCacheHit() {
            return this.explicitCacheHit;
        }

        public DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown setImplicitCacheHit(String implicitCacheHit) {
            this.implicitCacheHit = implicitCacheHit;
            return this;
        }
        public String getImplicitCacheHit() {
            return this.implicitCacheHit;
        }

        public DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown setNormalInput(String normalInput) {
            this.normalInput = normalInput;
            return this;
        }
        public String getNormalInput() {
            return this.normalInput;
        }

        public DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown setOutput(String output) {
            this.output = output;
            return this;
        }
        public String getOutput() {
            return this.output;
        }

    }

    public static class DescribeAICallDetailsResponseBodyCallDetails extends TeaModel {
        /**
         * <p>The product or agent type associated with the invocation, which retains the original value from the deduction record. If no match is found or the query fails, this parameter is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>AIComputer</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("AgentType")
        public String agentType;

        /**
         * <p>The ID of the batch task to which the invocation belongs. Multiple sub-requests under the same task share the same BatchId.</p>
         * 
         * <strong>example:</strong>
         * <p>batch-wy-7022562562d7497d808cf9e05c607fcd</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("BatchId")
        public String batchId;

        /**
         * <p>The invocation status. Valid values:</p>
         * <ul>
         * <li>SUCCESS: The invocation is successful (HTTP 2xx).</li>
         * <li>RATE_LIMITED: The invocation is throttled (429).</li>
         * <li>TIMEOUT: The invocation times out (504).</li>
         * <li>FAILED: The invocation fails due to other reasons.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("CallStatus")
        public String callStatus;

        /**
         * <p>The time of the model invocation log, in the ISO 8601 standard and UTC+08:00 time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-05T12:30:00+08:00</p>
         */
        @NameInMap("CallTime")
        public String callTime;

        /**
         * <p>The source type of the invocation. This is not the success or failure status.</p>
         * 
         * <strong>example:</strong>
         * <p>REALTIME: real-time invocation;
         * BATCH: batch invocation</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("CallType")
        public String callType;

        /**
         * <p>The latency of the first token, in milliseconds. If the invocation fails or no first token data is available, this parameter is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>620</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("FirstTokenLatencyMs")
        public Long firstTokenLatencyMs;

        /**
         * <p>The actual data region of the invocation log.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("GatewayRegion")
        public String gatewayRegion;

        /**
         * <p>The HTTP status code returned by the AI gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("HttpStatusCode")
        public Integer httpStatusCode;

        /**
         * <p>The number of original input tokens. If no valid data is available, this parameter is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>1200</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("InputToken")
        public Long inputToken;

        /**
         * <p>The instance ID of the product associated with the model invocation.</p>
         * 
         * <strong>example:</strong>
         * <p>example-instance-001</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The ID of the actually invoked model. If the actual model is missing, the requested model is used as a fallback.</p>
         * 
         * <strong>example:</strong>
         * <p>example-model</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The actual deducted points that are matched, returned as a decimal string. A true zero value is returned as 0. If no match is found or the query fails, this parameter is not returned. Do not treat a missing value as zero.</p>
         * 
         * <strong>example:</strong>
         * <p>0.28896</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("Points")
        public String points;

        /**
         * <p>The point composition of the matched deduction record for this invocation, which comes from the same record as Points. If valid details are missing, this object is not returned. If the object exists, all five point items are returned. The sum of the five items equals Points, and a true zero value is returned as the string 0.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;NormalInput&quot;:&quot;0.02&quot;,&quot;Output&quot;:&quot;0.1&quot;,&quot;ImplicitCacheHit&quot;:&quot;0&quot;,&quot;ExplicitCacheCreation&quot;:&quot;0.15&quot;,&quot;ExplicitCacheHit&quot;:&quot;0.01896&quot;}</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("PointsBreakdown")
        public DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown pointsBreakdown;

        /**
         * <p>The request ID of the AI gateway invocation. This ID is different from the request ID of the outer API operation.</p>
         * 
         * <strong>example:</strong>
         * <p>model-call-example-001</p>
         */
        @NameInMap("RequestId")
        public String requestId;

        /**
         * <p>The upstream request ID of a single sub-request, which corresponds to response.request_id in the batch result file. This ID is used to associate results and troubleshoot upstream issues.</p>
         * 
         * <strong>example:</strong>
         * <p>6f159282-52b7-4abf-b37b-b4ccbc96d43a</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("UpstreamRequestId")
        public String upstreamRequestId;

        /**
         * <p>The ID of the user who initiated the model invocation. If no valid data is available, this parameter is empty.</p>
         * 
         * <strong>example:</strong>
         * <p>wy-example-001</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("WyId")
        public String wyId;

        public static DescribeAICallDetailsResponseBodyCallDetails build(java.util.Map<String, ?> map) throws Exception {
            DescribeAICallDetailsResponseBodyCallDetails self = new DescribeAICallDetailsResponseBodyCallDetails();
            return TeaModel.build(map, self);
        }

        public DescribeAICallDetailsResponseBodyCallDetails setAgentType(String agentType) {
            this.agentType = agentType;
            return this;
        }
        public String getAgentType() {
            return this.agentType;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setBatchId(String batchId) {
            this.batchId = batchId;
            return this;
        }
        public String getBatchId() {
            return this.batchId;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setCallStatus(String callStatus) {
            this.callStatus = callStatus;
            return this;
        }
        public String getCallStatus() {
            return this.callStatus;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setCallTime(String callTime) {
            this.callTime = callTime;
            return this;
        }
        public String getCallTime() {
            return this.callTime;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setCallType(String callType) {
            this.callType = callType;
            return this;
        }
        public String getCallType() {
            return this.callType;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setFirstTokenLatencyMs(Long firstTokenLatencyMs) {
            this.firstTokenLatencyMs = firstTokenLatencyMs;
            return this;
        }
        public Long getFirstTokenLatencyMs() {
            return this.firstTokenLatencyMs;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setGatewayRegion(String gatewayRegion) {
            this.gatewayRegion = gatewayRegion;
            return this;
        }
        public String getGatewayRegion() {
            return this.gatewayRegion;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setHttpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }
        public Integer getHttpStatusCode() {
            return this.httpStatusCode;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setInputToken(Long inputToken) {
            this.inputToken = inputToken;
            return this;
        }
        public Long getInputToken() {
            return this.inputToken;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setPoints(String points) {
            this.points = points;
            return this;
        }
        public String getPoints() {
            return this.points;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setPointsBreakdown(DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown pointsBreakdown) {
            this.pointsBreakdown = pointsBreakdown;
            return this;
        }
        public DescribeAICallDetailsResponseBodyCallDetailsPointsBreakdown getPointsBreakdown() {
            return this.pointsBreakdown;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setUpstreamRequestId(String upstreamRequestId) {
            this.upstreamRequestId = upstreamRequestId;
            return this;
        }
        public String getUpstreamRequestId() {
            return this.upstreamRequestId;
        }

        public DescribeAICallDetailsResponseBodyCallDetails setWyId(String wyId) {
            this.wyId = wyId;
            return this;
        }
        public String getWyId() {
            return this.wyId;
        }

    }

}
