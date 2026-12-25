// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateGatewayCacheDiskResponseBody extends TeaModel {
    /**
     * <p>The purchase URL for subscription gateways.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&request=%7B%22gateway_id%22:%22gw-0007va9bnidei3s8a***%22,%22directBuy%22:%22false%22,%22gateway_class%22:%22standard%22,%22cache_cloud_efficiency_size%22:0%7D&regionId=cn-hangzhou#/buy">https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&amp;request={&quot;gateway_id&quot;:&quot;gw-0007va9bnidei3s8a***&quot;,&quot;directBuy&quot;:&quot;false&quot;,&quot;gateway_class&quot;:&quot;standard&quot;,&quot;cache_cloud_efficiency_size&quot;:0}&amp;regionId=cn-hangzhou#/buy</a></p>
     */
    @NameInMap("BuyURL")
    public String buyURL;

    /**
     * <p>The HTTP status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The description of the request result.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>8E69E1A1-9076-4C8C-8ADF-ACD253886E22</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The ID of the task that creates the cache disk for pay-as-you-go gateways.</p>
     * 
     * <strong>example:</strong>
     * <p>t-0001xv7je357xv4st***</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static CreateGatewayCacheDiskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayCacheDiskResponseBody self = new CreateGatewayCacheDiskResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateGatewayCacheDiskResponseBody setBuyURL(String buyURL) {
        this.buyURL = buyURL;
        return this;
    }
    public String getBuyURL() {
        return this.buyURL;
    }

    public CreateGatewayCacheDiskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateGatewayCacheDiskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateGatewayCacheDiskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateGatewayCacheDiskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public CreateGatewayCacheDiskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
