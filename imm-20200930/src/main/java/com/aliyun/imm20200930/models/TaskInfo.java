// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class TaskInfo extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>ResourceNotFound</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The task end time.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-12-24T03:01:49.480109219Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified resource project is not found.</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The task progress.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Progress")
    public Integer progress;

    /**
     * <p>The task start time.</p>
     * 
     * <strong>example:</strong>
     * <p>2021-12-24T03:01:41.662060377Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The task running status. Valid values:</p>
     * <ul>
     * <li><p>Running: The task is running.</p>
     * </li>
     * <li><p>Succeeded: The task succeeded.</p>
     * </li>
     * <li><p>Failed: The task failed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The tag information of the task, used to search for tasks by tag.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;: &quot;val&quot;}</p>
     */
    @NameInMap("Tags")
    public java.util.Map<String, ?> tags;

    /**
     * <p>The task ID.</p>
     * 
     * <strong>example:</strong>
     * <p>c2b277b9-0d30-4882-ad6d-ad661382****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The format is a JSON string. The content refers to the request parameter definitions for various data processing asynchronous nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;ProjectName&quot;:&quot;test-project&quot;,
     *     &quot;CompressedFormat&quot;:&quot;zip&quot;,
     *     &quot;TargetURI&quot;:&quot;oss://test-bucket/output/test.zip&quot;,
     *     &quot;Sources&quot;:[{&quot;URI&quot;:&quot;oss://test-bucket/input/test.jpg&quot;}]
     * }</p>
     */
    @NameInMap("TaskRequestDefinition")
    public String taskRequestDefinition;

    /**
     * <p>The task type.</p>
     * 
     * <strong>example:</strong>
     * <p>VideoLabelClassification</p>
     */
    @NameInMap("TaskType")
    public String taskType;

    /**
     * <p>The user-defined data.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ID&quot;: &quot;user1&quot;,&quot;Name&quot;: &quot;test-user1&quot;,&quot;Avatar&quot;: &quot;<a href="http://example.com?id=user1%22%7D">http://example.com?id=user1&quot;}</a></p>
     */
    @NameInMap("UserData")
    public String userData;

    public static TaskInfo build(java.util.Map<String, ?> map) throws Exception {
        TaskInfo self = new TaskInfo();
        return TeaModel.build(map, self);
    }

    public TaskInfo setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public TaskInfo setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public TaskInfo setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public TaskInfo setProgress(Integer progress) {
        this.progress = progress;
        return this;
    }
    public Integer getProgress() {
        return this.progress;
    }

    public TaskInfo setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public TaskInfo setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public TaskInfo setTags(java.util.Map<String, ?> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, ?> getTags() {
        return this.tags;
    }

    public TaskInfo setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public TaskInfo setTaskRequestDefinition(String taskRequestDefinition) {
        this.taskRequestDefinition = taskRequestDefinition;
        return this;
    }
    public String getTaskRequestDefinition() {
        return this.taskRequestDefinition;
    }

    public TaskInfo setTaskType(String taskType) {
        this.taskType = taskType;
        return this;
    }
    public String getTaskType() {
        return this.taskType;
    }

    public TaskInfo setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
