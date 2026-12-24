// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class AsyncTask extends TeaModel {
    /**
     * <p>The number of retries after the asynchronous task fails.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("alreadyRetriedTimes")
    public Long alreadyRetriedTimes;

    /**
     * <p>The final status of the asynchronous task.</p>
     * 
     * <strong>example:</strong>
     * <p>Succeeded</p>
     */
    @NameInMap("destinationStatus")
    public String destinationStatus;

    /**
     * <p>The execution duration of the asynchronous task.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("durationMs")
    public Long durationMs;

    /**
     * <p>The end time of the asynchronous task, in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1633449590000</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The list of asynchronous task events.</p>
     */
    @NameInMap("events")
    public java.util.List<AsyncTaskEvent> events;

    /**
     * <p>The function resource identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:fc:cn-shanghai:1234/functions/my-func</p>
     */
    @NameInMap("functionArn")
    public String functionArn;

    /**
     * <p>The ID of the instance corresponding to the asynchronous task.</p>
     * 
     * <strong>example:</strong>
     * <p>D4-*******9FD1-882707E</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The version or alias of the function.</p>
     * 
     * <strong>example:</strong>
     * <p>prod</p>
     */
    @NameInMap("qualifier")
    public String qualifier;

    /**
     * <p>The request ID corresponding to the asynchronous task.</p>
     * 
     * <strong>example:</strong>
     * <p>e026ae92-61e5-472f-b32d-1c9e3c4e****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The response content after the asynchronous task execution is complete. The size limit is 1 MB. This field is currently in closed beta. To use it, <a href="https://help.aliyun.com/document_detail/2513733.html">contact us</a> to request access.</p>
     * 
     * <strong>example:</strong>
     * <p>result</p>
     */
    @NameInMap("returnPayload")
    public String returnPayload;

    /**
     * <p>The start time of the asynchronous task, in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1633449590000</p>
     */
    @NameInMap("startedTime")
    public Long startedTime;

    /**
     * <p>The execution status of the asynchronous task. Valid values:</p>
     * <ul>
     * <li>Enqueued: The asynchronous message is enqueued and waiting to be processed.</li>
     * <li>Succeeded: The invocation succeeded.</li>
     * <li>Failed: The invocation failed.</li>
     * <li>Running: The invocation is running.</li>
     * <li>Stopped: The invocation was stopped.</li>
     * <li>Stopping: The invocation is being stopped.</li>
     * <li>Invalid: The invocation is in an invalid state because the function was deleted or for other reasons. The task was not executed.</li>
     * <li>Expired: A maximum queue waiting period was configured for the task, and the task was discarded due to expiration. The task was not executed.</li>
     * <li>Retrying: The asynchronous invocation is being retried due to an execution error.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The error message for the asynchronous task failure.</p>
     * 
     * <strong>example:</strong>
     * <p>UnhandledInvocationError</p>
     */
    @NameInMap("taskErrorMessage")
    public String taskErrorMessage;

    /**
     * <p>The ID of the asynchronous task.</p>
     * 
     * <strong>example:</strong>
     * <p>e026ae92-61e5-472f-b32d-1c9e3c4e****</p>
     */
    @NameInMap("taskId")
    public String taskId;

    /**
     * <p>The input payload during the execution of the asynchronous task.</p>
     * 
     * <strong>example:</strong>
     * <p>body</p>
     */
    @NameInMap("taskPayload")
    public String taskPayload;

    public static AsyncTask build(java.util.Map<String, ?> map) throws Exception {
        AsyncTask self = new AsyncTask();
        return TeaModel.build(map, self);
    }

    public AsyncTask setAlreadyRetriedTimes(Long alreadyRetriedTimes) {
        this.alreadyRetriedTimes = alreadyRetriedTimes;
        return this;
    }
    public Long getAlreadyRetriedTimes() {
        return this.alreadyRetriedTimes;
    }

    public AsyncTask setDestinationStatus(String destinationStatus) {
        this.destinationStatus = destinationStatus;
        return this;
    }
    public String getDestinationStatus() {
        return this.destinationStatus;
    }

    public AsyncTask setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
        return this;
    }
    public Long getDurationMs() {
        return this.durationMs;
    }

    public AsyncTask setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public AsyncTask setEvents(java.util.List<AsyncTaskEvent> events) {
        this.events = events;
        return this;
    }
    public java.util.List<AsyncTaskEvent> getEvents() {
        return this.events;
    }

    public AsyncTask setFunctionArn(String functionArn) {
        this.functionArn = functionArn;
        return this;
    }
    public String getFunctionArn() {
        return this.functionArn;
    }

    public AsyncTask setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public AsyncTask setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }
    public String getQualifier() {
        return this.qualifier;
    }

    public AsyncTask setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AsyncTask setReturnPayload(String returnPayload) {
        this.returnPayload = returnPayload;
        return this;
    }
    public String getReturnPayload() {
        return this.returnPayload;
    }

    public AsyncTask setStartedTime(Long startedTime) {
        this.startedTime = startedTime;
        return this;
    }
    public Long getStartedTime() {
        return this.startedTime;
    }

    public AsyncTask setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public AsyncTask setTaskErrorMessage(String taskErrorMessage) {
        this.taskErrorMessage = taskErrorMessage;
        return this;
    }
    public String getTaskErrorMessage() {
        return this.taskErrorMessage;
    }

    public AsyncTask setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public AsyncTask setTaskPayload(String taskPayload) {
        this.taskPayload = taskPayload;
        return this;
    }
    public String getTaskPayload() {
        return this.taskPayload;
    }

}
