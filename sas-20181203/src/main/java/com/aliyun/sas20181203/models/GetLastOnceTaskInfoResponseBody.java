// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetLastOnceTaskInfoResponseBody extends TeaModel {
    /**
     * <p>The execution time of the task. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1671184531000</p>
     */
    @NameInMap("CollectTime")
    public Long collectTime;

    /**
     * <p>The number of completed tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>67</p>
     */
    @NameInMap("FinishCount")
    public Integer finishCount;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>BE120DAB-F4E7-4C53-ADC3-A97578AB****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the latest scan task.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("TaskId")
    public Long taskId;

    /**
     * <p>The information about the latest task.</p>
     */
    @NameInMap("TaskInfo")
    public GetLastOnceTaskInfoResponseBodyTaskInfo taskInfo;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>44</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static GetLastOnceTaskInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLastOnceTaskInfoResponseBody self = new GetLastOnceTaskInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLastOnceTaskInfoResponseBody setCollectTime(Long collectTime) {
        this.collectTime = collectTime;
        return this;
    }
    public Long getCollectTime() {
        return this.collectTime;
    }

    public GetLastOnceTaskInfoResponseBody setFinishCount(Integer finishCount) {
        this.finishCount = finishCount;
        return this;
    }
    public Integer getFinishCount() {
        return this.finishCount;
    }

    public GetLastOnceTaskInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetLastOnceTaskInfoResponseBody setTaskId(Long taskId) {
        this.taskId = taskId;
        return this;
    }
    public Long getTaskId() {
        return this.taskId;
    }

    public GetLastOnceTaskInfoResponseBody setTaskInfo(GetLastOnceTaskInfoResponseBodyTaskInfo taskInfo) {
        this.taskInfo = taskInfo;
        return this;
    }
    public GetLastOnceTaskInfoResponseBodyTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public GetLastOnceTaskInfoResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class GetLastOnceTaskInfoResponseBodyTaskInfo extends TeaModel {
        /**
         * <p>The progress percentage of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>69</p>
         */
        @NameInMap("Progress")
        public Integer progress;

        /**
         * <p>The execution result of the scan task. Valid values:</p>
         * <ul>
         * <li><strong>SUCCESS</strong>: The scan task is executed successfully.</li>
         * <li><strong>TASK_NOT_SUPPORT_REGION</strong>: The image is in a region that does not support scanning.</li>
         * <li><strong>TASK_NOT_EXISTS</strong>: The task does not exist.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Result")
        public String result;

        /**
         * <p>The status of the task. Valid values:</p>
         * <ul>
         * <li><strong>INIT</strong>: Pending.</li>
         * <li><strong>START</strong>: Started.</li>
         * <li><strong>SUCCESS</strong>: Completed.</li>
         * <li><strong>TIMEOUT</strong>: Timed out.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetLastOnceTaskInfoResponseBodyTaskInfo build(java.util.Map<String, ?> map) throws Exception {
            GetLastOnceTaskInfoResponseBodyTaskInfo self = new GetLastOnceTaskInfoResponseBodyTaskInfo();
            return TeaModel.build(map, self);
        }

        public GetLastOnceTaskInfoResponseBodyTaskInfo setProgress(Integer progress) {
            this.progress = progress;
            return this;
        }
        public Integer getProgress() {
            return this.progress;
        }

        public GetLastOnceTaskInfoResponseBodyTaskInfo setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public GetLastOnceTaskInfoResponseBodyTaskInfo setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
