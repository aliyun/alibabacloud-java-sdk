// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class GetIndexMonitorResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The core data object of the response.</p>
     * <p><strong>pipelineCommercialType</strong> (String): The knowledge base edition.</p>
     * <ul>
     * <li><p>standard: Standard Edition.</p>
     * </li>
     * <li><p>enterprise: Ultimate Edition.</p>
     * </li>
     * </ul>
     * <p><strong>storageMonitorData</strong> (Object): The storage monitoring data of the knowledge base.</p>
     * <ul>
     * <li><p>indexStorageLimit (Number): The index storage quota of the knowledge base, in GB.</p>
     * </li>
     * <li><p>indexStorageUsage (Number): The current index storage usage of the knowledge base, in GB.</p>
     * </li>
     * </ul>
     * <p><strong>pipelineCommercialCu</strong> (Integer): The RCU of the Ultimate Edition knowledge base, such as 2.</p>
     * <p><strong>qpsMonitorData</strong> (Object): The retrieve (QPS) aggregation monitoring data of the knowledge base over the entire query period.</p>
     * <ul>
     * <li><p>peakQps (Integer): The peak QPS over the entire period.</p>
     * </li>
     * <li><p>totalRequests (Integer): The total number of requests over the entire period.</p>
     * </li>
     * <li><p>avgQpsOfActiveSeconds (Number): The average QPS of all active seconds (seconds with invoke operations) over the entire period.</p>
     * </li>
     * <li><p>monitorData (Array): The detailed monitoring data array divided by time windows. Each object in the array represents the statistics information of a time window.</p>
     *   <details>
     *   <summary>Sub property</summary>
     *   
     * <ul>
     * <li><p>successData (Object): The statistics information of successful requests within the window.</p>
     * </li>
     * <li><p>limitData (Object): The statistics information of throttled requests within the window.</p>
     * </li>
     * <li><p>failData (Object): The statistics information of failed invoke operations within the window.</p>
     * </li>
     * <li><p>peakQpsInWindowRange (Integer): The total peak QPS (successful + throttled + failed) within the window.</p>
     * </li>
     * <li><p>totalRequests (Integer): The total number of requests (successful + throttled + failed) within the window.</p>
     * </li>
     * <li><p>windowRange (Integer): The start time of the time window (UNIX timestamp in seconds).</p>
     * </li>
     * <li><p>windowRangeEnd (Integer): The end time of the time window (UNIX timestamp in seconds).</p>
     * </li>
     * <li><p>avgQpsOfActiveSeconds (Number): The average QPS of active seconds within the window.</p>
     * </li>
     * </ul>
     * <p>  <strong>The internal structures of successData, limitData, and failData are identical, as follows:</strong></p>
     * <ul>
     * <li><p>peakQpsInWindowRange (Integer): The peak QPS for the corresponding status.</p>
     * </li>
     * <li><p>totalRequests (Integer): The total number of requests for the corresponding status.</p>
     * </li>
     * <li><p>avgQpsOfActiveSeconds (Number): The average QPS of active seconds for the corresponding status.</p>
     * </li>
     * </ul>
     *   </details></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;code&quot;: &quot;Success&quot;,
     *     &quot;status_code&quot;: 200,
     *     &quot;data&quot;: {
     * &quot;pipelineCommercialType&quot;: &quot;standard&quot;,       &quot;storageMonitorData&quot;: Object{...},
     *         &quot;qpsMonitorData&quot;: Object{...}
     *     },
     *     &quot;success&quot;: true,
     *     &quot;message&quot;: &quot;success&quot;,
     *     &quot;request_id&quot;: &quot;65d34b79-b97e-478e-a0a3-xxx&quot;,
     *     &quot;status&quot;: &quot;SUCCESS&quot;
     * }</p>
     */
    @NameInMap("Data")
    public Object data;

    /**
     * <p>The status message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>778C0B3B-xxxx-5FC1-A947-36EDD13606AB</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("Status")
    public Integer status;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetIndexMonitorResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetIndexMonitorResponseBody self = new GetIndexMonitorResponseBody();
        return TeaModel.build(map, self);
    }

    public GetIndexMonitorResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetIndexMonitorResponseBody setData(Object data) {
        this.data = data;
        return this;
    }
    public Object getData() {
        return this.data;
    }

    public GetIndexMonitorResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetIndexMonitorResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetIndexMonitorResponseBody setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public GetIndexMonitorResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
