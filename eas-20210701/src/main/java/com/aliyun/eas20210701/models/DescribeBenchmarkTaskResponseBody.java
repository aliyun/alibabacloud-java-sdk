// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eas20210701.models;

import com.aliyun.tea.*;

public class DescribeBenchmarkTaskResponseBody extends TeaModel {
    /**
     * <p>The number of available stress testing instances.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("AvailableAgent")
    public Long availableAgent;

    /**
     * <p>The ID of the current caller.</p>
     * 
     * <strong>example:</strong>
     * <p>1640133467****</p>
     */
    @NameInMap("CallerUid")
    public String callerUid;

    /**
     * <p>The expected number of stress testing instances.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("DesiredAgent")
    public Long desiredAgent;

    /**
     * <p>The endpoint of the service gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>192342311234.pai-eas.cn-chengdu.aliyuncs.com</p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The summary of the execution status of the stress testing task.</p>
     * 
     * <strong>example:</strong>
     * <p>Benchmar task is Running</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The Alibaba Cloud account of the current caller.</p>
     * 
     * <strong>example:</strong>
     * <p>1029728669****</p>
     */
    @NameInMap("ParentUid")
    public String parentUid;

    /**
     * <p>The event or reason for the current status of the stress testing task.</p>
     * 
     * <strong>example:</strong>
     * <p>RUNNING</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>40325405-579C-4D82****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The service name for stress testing.</p>
     * 
     * <strong>example:</strong>
     * <p>foo</p>
     */
    @NameInMap("ServiceName")
    public String serviceName;

    /**
     * <p>The execution status of the stress testing task.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the stress testing task.</p>
     * 
     * <strong>example:</strong>
     * <p>eas-b-gv4y86u****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The name of the stress testing task.</p>
     * 
     * <strong>example:</strong>
     * <p>benchmark-larec-test-ae70</p>
     */
    @NameInMap("TaskName")
    public String taskName;

    /**
     * <p>The authentication credential for creating the stress testing task.</p>
     * 
     * <strong>example:</strong>
     * <p>6062787a-9301****</p>
     */
    @NameInMap("Token")
    public String token;

    public static DescribeBenchmarkTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeBenchmarkTaskResponseBody self = new DescribeBenchmarkTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeBenchmarkTaskResponseBody setAvailableAgent(Long availableAgent) {
        this.availableAgent = availableAgent;
        return this;
    }
    public Long getAvailableAgent() {
        return this.availableAgent;
    }

    public DescribeBenchmarkTaskResponseBody setCallerUid(String callerUid) {
        this.callerUid = callerUid;
        return this;
    }
    public String getCallerUid() {
        return this.callerUid;
    }

    public DescribeBenchmarkTaskResponseBody setDesiredAgent(Long desiredAgent) {
        this.desiredAgent = desiredAgent;
        return this;
    }
    public Long getDesiredAgent() {
        return this.desiredAgent;
    }

    public DescribeBenchmarkTaskResponseBody setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public DescribeBenchmarkTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeBenchmarkTaskResponseBody setParentUid(String parentUid) {
        this.parentUid = parentUid;
        return this;
    }
    public String getParentUid() {
        return this.parentUid;
    }

    public DescribeBenchmarkTaskResponseBody setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public DescribeBenchmarkTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeBenchmarkTaskResponseBody setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }
    public String getServiceName() {
        return this.serviceName;
    }

    public DescribeBenchmarkTaskResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeBenchmarkTaskResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public DescribeBenchmarkTaskResponseBody setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public DescribeBenchmarkTaskResponseBody setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}
