// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetRdGlobalOnceTaskResultInfoResponseBody extends TeaModel {
    /**
     * <p>The start time of the task. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1671184531000</p>
     */
    @NameInMap("CollectTime")
    public Long collectTime;

    /**
     * <p>The number of completed subtasks for member accounts.</p>
     * 
     * <strong>example:</strong>
     * <p>47</p>
     */
    @NameInMap("FinishCount")
    public Integer finishCount;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>CE500770-42D3-442E-9DDD-156E0F9F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the global task (root task). The value is a 32-character hexadecimal string.</p>
     * 
     * <strong>example:</strong>
     * <p>9dfa3a7eb9547781632785b49003****</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The task information object.</p>
     */
    @NameInMap("TaskInfo")
    public GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo taskInfo;

    /**
     * <p>The total number of subtasks for the global task, which is the number of managed member accounts covered by the task.</p>
     * 
     * <strong>example:</strong>
     * <p>44</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static GetRdGlobalOnceTaskResultInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetRdGlobalOnceTaskResultInfoResponseBody self = new GetRdGlobalOnceTaskResultInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetRdGlobalOnceTaskResultInfoResponseBody setCollectTime(Long collectTime) {
        this.collectTime = collectTime;
        return this;
    }
    public Long getCollectTime() {
        return this.collectTime;
    }

    public GetRdGlobalOnceTaskResultInfoResponseBody setFinishCount(Integer finishCount) {
        this.finishCount = finishCount;
        return this;
    }
    public Integer getFinishCount() {
        return this.finishCount;
    }

    public GetRdGlobalOnceTaskResultInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetRdGlobalOnceTaskResultInfoResponseBody setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public GetRdGlobalOnceTaskResultInfoResponseBody setTaskInfo(GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo taskInfo) {
        this.taskInfo = taskInfo;
        return this;
    }
    public GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public GetRdGlobalOnceTaskResultInfoResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo extends TeaModel {
        /**
         * <p>The status of the root task. Valid values:</p>
         * <ul>
         * <li><strong>INIT</strong>: Pending.</li>
         * <li><strong>START</strong>: Started.</li>
         * <li><strong>PUSH_SUCCESS</strong>: Delivered.</li>
         * <li><strong>SUCCESS</strong>: Completed.</li>
         * <li><strong>FAIL</strong>: Failed.</li>
         * <li><strong>TIMEOUT</strong>: Timed out.</li>
         * <li><strong>CANCEL</strong>: Canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo build(java.util.Map<String, ?> map) throws Exception {
            GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo self = new GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo();
            return TeaModel.build(map, self);
        }

        public GetRdGlobalOnceTaskResultInfoResponseBodyTaskInfo setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
