// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class AddSharesToExpressSyncResponseBody extends TeaModel {
    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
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
     * <p>The latency of the first full synchronization, in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>719</p>
     */
    @NameInMap("MnsFullSyncDelay")
    public Long mnsFullSyncDelay;

    /**
     * <p>The internal endpoint of Simple Message Queue (formerly MNS) used by the express synchronization group.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://123.mns.cn-hangzhou-internal.aliyuncs.com/">http://123.mns.cn-hangzhou-internal.aliyuncs.com/</a></p>
     */
    @NameInMap("MnsInnerEndpoint")
    public String mnsInnerEndpoint;

    /**
     * <p>The public endpoint of Simple Message Queue (formerly MNS) used by the express synchronization group.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://123.mns.cn-hangzhou.aliyuncs.com/">http://123.mns.cn-hangzhou.aliyuncs.com/</a></p>
     */
    @NameInMap("MnsPublicEndpoint")
    public String mnsPublicEndpoint;

    /**
     * <p>The Simple Message Queue (formerly MNS) queues used by the express synchronization group.</p>
     * 
     * <strong>example:</strong>
     * <p>sgw-express-sync-queue-gw-0009e51kabuoty9***-341604</p>
     */
    @NameInMap("MnsQueues")
    public String mnsQueues;

    /**
     * <p>The Simple Message Queue (formerly MNS) topic used by the express synchronization group.</p>
     * 
     * <strong>example:</strong>
     * <p>sgw-express-sync-topic-sync-0009e51kabuou08***</p>
     */
    @NameInMap("MnsTopic")
    public String mnsTopic;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>1EDBC004-6B1C-4511-ACF5-0B4875BA3887</p>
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
     * <p>The ID of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>t-0001xv7je357xr6ql***</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static AddSharesToExpressSyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddSharesToExpressSyncResponseBody self = new AddSharesToExpressSyncResponseBody();
        return TeaModel.build(map, self);
    }

    public AddSharesToExpressSyncResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public AddSharesToExpressSyncResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AddSharesToExpressSyncResponseBody setMnsFullSyncDelay(Long mnsFullSyncDelay) {
        this.mnsFullSyncDelay = mnsFullSyncDelay;
        return this;
    }
    public Long getMnsFullSyncDelay() {
        return this.mnsFullSyncDelay;
    }

    public AddSharesToExpressSyncResponseBody setMnsInnerEndpoint(String mnsInnerEndpoint) {
        this.mnsInnerEndpoint = mnsInnerEndpoint;
        return this;
    }
    public String getMnsInnerEndpoint() {
        return this.mnsInnerEndpoint;
    }

    public AddSharesToExpressSyncResponseBody setMnsPublicEndpoint(String mnsPublicEndpoint) {
        this.mnsPublicEndpoint = mnsPublicEndpoint;
        return this;
    }
    public String getMnsPublicEndpoint() {
        return this.mnsPublicEndpoint;
    }

    public AddSharesToExpressSyncResponseBody setMnsQueues(String mnsQueues) {
        this.mnsQueues = mnsQueues;
        return this;
    }
    public String getMnsQueues() {
        return this.mnsQueues;
    }

    public AddSharesToExpressSyncResponseBody setMnsTopic(String mnsTopic) {
        this.mnsTopic = mnsTopic;
        return this;
    }
    public String getMnsTopic() {
        return this.mnsTopic;
    }

    public AddSharesToExpressSyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddSharesToExpressSyncResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public AddSharesToExpressSyncResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
