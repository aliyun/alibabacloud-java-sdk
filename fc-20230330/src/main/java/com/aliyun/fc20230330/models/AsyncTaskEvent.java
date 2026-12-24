// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class AsyncTaskEvent extends TeaModel {
    /**
     * <p>The event payload content.</p>
     * 
     * <strong>example:</strong>
     * <p>body</p>
     */
    @NameInMap("eventDetail")
    public String eventDetail;

    /**
     * <p>The event ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("eventId")
    public Long eventId;

    /**
     * <p>The event execution status. Valid values:</p>
     * <ul>
     * <li><p>Enqueued: The asynchronous message is enqueued and waiting to be processed.</p>
     * </li>
     * <li><p>Succeeded: The call succeeded.</p>
     * </li>
     * <li><p>Failed: The call failed.</p>
     * </li>
     * <li><p>Running: The call is running.</p>
     * </li>
     * <li><p>Stopped: The call is stopped.</p>
     * </li>
     * <li><p>Stopping: The execution is stopping.</p>
     * </li>
     * <li><p>Invalid: The execution is in an invalid state because the function was deleted or for other reasons. The task was not executed.</p>
     * </li>
     * <li><p>Expired: A maximum queue waiting period was configured for the task. The task was discarded because it expired. The task was not executed.</p>
     * </li>
     * <li><p>Retrying: The asynchronous call is being retried due to an execution error.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Succeeded</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The time when the event occurred, in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1647420449721</p>
     */
    @NameInMap("timestamp")
    public Long timestamp;

    public static AsyncTaskEvent build(java.util.Map<String, ?> map) throws Exception {
        AsyncTaskEvent self = new AsyncTaskEvent();
        return TeaModel.build(map, self);
    }

    public AsyncTaskEvent setEventDetail(String eventDetail) {
        this.eventDetail = eventDetail;
        return this;
    }
    public String getEventDetail() {
        return this.eventDetail;
    }

    public AsyncTaskEvent setEventId(Long eventId) {
        this.eventId = eventId;
        return this;
    }
    public Long getEventId() {
        return this.eventId;
    }

    public AsyncTaskEvent setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public AsyncTaskEvent setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
        return this;
    }
    public Long getTimestamp() {
        return this.timestamp;
    }

}
