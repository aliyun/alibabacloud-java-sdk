// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ExpandCacheDiskResponseBody extends TeaModel {
    /**
     * <p>The URL that is used to pay for the subscription cache disk.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&request=%7B%22gateway_id%22:%22gw-0007va9bnidei3s8a***%E2%80%9D,%E2%80%9DdirectBuy%22:%22false%22,%22gateway_class%22:%22standard%22,%22cache_cloud_efficiency_size%22:0%7D&regionId=cn-hangzhou#/buy">https://common-buy.aliyun.com/?commodityCode=hcs_sgw_csg_pre&amp;request={&quot;gateway_id&quot;:&quot;gw-0007va9bnidei3s8a***”,”directBuy&quot;:&quot;false&quot;,&quot;gateway_class&quot;:&quot;standard&quot;,&quot;cache_cloud_efficiency_size&quot;:0}&amp;regionId=cn-hangzhou#/buy</a></p>
     */
    @NameInMap("BuyURL")
    public String buyURL;

    /**
     * <p>The status code. A status code of 200 indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The message that is returned.</p>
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
     * <p>F8B59F29-453D-49BF-8673-EEB8F9F2D5C6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. Valid values:</p>
     * <ul>
     * <li>true: Yes.</li>
     * <li>false: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The ID of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>t-000eg44nmxbsh3qk3***</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static ExpandCacheDiskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExpandCacheDiskResponseBody self = new ExpandCacheDiskResponseBody();
        return TeaModel.build(map, self);
    }

    public ExpandCacheDiskResponseBody setBuyURL(String buyURL) {
        this.buyURL = buyURL;
        return this;
    }
    public String getBuyURL() {
        return this.buyURL;
    }

    public ExpandCacheDiskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ExpandCacheDiskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ExpandCacheDiskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ExpandCacheDiskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ExpandCacheDiskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
