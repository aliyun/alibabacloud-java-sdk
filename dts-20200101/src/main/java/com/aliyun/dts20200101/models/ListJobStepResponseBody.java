// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dts20200101.models;

import com.aliyun.tea.*;

public class ListJobStepResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The task step information.</p>
     */
    @NameInMap("JobSteps")
    public java.util.List<ListJobStepResponseBodyJobSteps> jobSteps;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>621BB4F8-3016-4FAA-8D5A-5D3163CC****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>Indicates whether the Console 2.0 API is used.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("UseV2API")
    public Boolean useV2API;

    public static ListJobStepResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListJobStepResponseBody self = new ListJobStepResponseBody();
        return TeaModel.build(map, self);
    }

    public ListJobStepResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListJobStepResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListJobStepResponseBody setJobSteps(java.util.List<ListJobStepResponseBodyJobSteps> jobSteps) {
        this.jobSteps = jobSteps;
        return this;
    }
    public java.util.List<ListJobStepResponseBodyJobSteps> getJobSteps() {
        return this.jobSteps;
    }

    public ListJobStepResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListJobStepResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListJobStepResponseBody setUseV2API(Boolean useV2API) {
        this.useV2API = useV2API;
        return this;
    }
    public Boolean getUseV2API() {
        return this.useV2API;
    }

    public static class ListJobStepResponseBodyJobStepsDestConnForUser extends TeaModel {
        /**
         * <p>The IP address of the elastic network interface controller (NIC) used for the destination connection.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.5.20</p>
         */
        @NameInMap("EniIp")
        public String eniIp;

        public static ListJobStepResponseBodyJobStepsDestConnForUser build(java.util.Map<String, ?> map) throws Exception {
            ListJobStepResponseBodyJobStepsDestConnForUser self = new ListJobStepResponseBodyJobStepsDestConnForUser();
            return TeaModel.build(map, self);
        }

        public ListJobStepResponseBodyJobStepsDestConnForUser setEniIp(String eniIp) {
            this.eniIp = eniIp;
            return this;
        }
        public String getEniIp() {
            return this.eniIp;
        }

    }

    public static class ListJobStepResponseBodyJobStepsErrorDetails extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The URL of the help document.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.alibabacloud.com/help/en/dts/">https://www.alibabacloud.com/help/en/dts/</a></p>
         */
        @NameInMap("HelpUrl")
        public String helpUrl;

        public static ListJobStepResponseBodyJobStepsErrorDetails build(java.util.Map<String, ?> map) throws Exception {
            ListJobStepResponseBodyJobStepsErrorDetails self = new ListJobStepResponseBodyJobStepsErrorDetails();
            return TeaModel.build(map, self);
        }

        public ListJobStepResponseBodyJobStepsErrorDetails setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListJobStepResponseBodyJobStepsErrorDetails setHelpUrl(String helpUrl) {
            this.helpUrl = helpUrl;
            return this;
        }
        public String getHelpUrl() {
            return this.helpUrl;
        }

    }

    public static class ListJobStepResponseBodyJobStepsSrcConnForUser extends TeaModel {
        /**
         * <p>The IP address of the elastic network interface controller (NIC) used for the source connection.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.5.10</p>
         */
        @NameInMap("EniIp")
        public String eniIp;

        public static ListJobStepResponseBodyJobStepsSrcConnForUser build(java.util.Map<String, ?> map) throws Exception {
            ListJobStepResponseBodyJobStepsSrcConnForUser self = new ListJobStepResponseBodyJobStepsSrcConnForUser();
            return TeaModel.build(map, self);
        }

        public ListJobStepResponseBodyJobStepsSrcConnForUser setEniIp(String eniIp) {
            this.eniIp = eniIp;
            return this;
        }
        public String getEniIp() {
            return this.eniIp;
        }

    }

    public static class ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails extends TeaModel {
        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>Success</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The URL of the help document.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.alibabacloud.com/help/en/dts/">https://www.alibabacloud.com/help/en/dts/</a></p>
         */
        @NameInMap("HelpUrl")
        public String helpUrl;

        public static ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails build(java.util.Map<String, ?> map) throws Exception {
            ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails self = new ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails();
            return TeaModel.build(map, self);
        }

        public ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails setHelpUrl(String helpUrl) {
            this.helpUrl = helpUrl;
            return this;
        }
        public String getHelpUrl() {
            return this.helpUrl;
        }

    }

    public static class ListJobStepResponseBodyJobStepsSubJobSteps extends TeaModel {
        /**
         * <p>The time when the subtask was started. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2025-01-02T02:00:21Z</p>
         */
        @NameInMap("BootTime")
        public String bootTime;

        /**
         * <p>The identifier of the subtask step.</p>
         * 
         * <strong>example:</strong>
         * <p>03</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The time when the subtask was created. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2024-09-20T02:13:12Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>UncaughtException:java.lang.NullPointerException</p>
         */
        @NameInMap("ErrMsg")
        public String errMsg;

        /**
         * <p>The fault information.</p>
         */
        @NameInMap("ErrorDetails")
        public java.util.List<ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails> errorDetails;

        /**
         * <p>The time when the subtask was finished. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-15T02:15:14Z</p>
         */
        @NameInMap("FinishTime")
        public String finishTime;

        /**
         * <p>The latency of incremental data, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IncLatencyMilliseconds")
        public String incLatencyMilliseconds;

        /**
         * <p>The latency of incremental data, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IncLatencySeconds")
        public Long incLatencySeconds;

        /**
         * <p>The ID of the task.</p>
         * 
         * <strong>example:</strong>
         * <p>mj3z9w9s10am68o_0004_0000</p>
         */
        @NameInMap("JobStepId")
        public String jobStepId;

        /**
         * <p>The name of the subtask step. Valid values:</p>
         * <ul>
         * <li>Precheck: the precheck phase.</li>
         * <li>Incremental data service: the incremental data collection phase.</li>
         * <li>dts.step.struct.load: the schema migration phase.</li>
         * <li>dts.step.data.load: the full data migration phase.</li>
         * <li>etl-check: the ETL phase.</li>
         * <li>Consistency check: the data validation phase.</li>
         * <li>Synchronization: the incremental data synchronization phase.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("JobStepName")
        public String jobStepName;

        /**
         * <p>The time when the subtask was modified. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2024-08-22T02:04:35Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>Indicates whether the acceleration feature is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedAcceleration")
        public Boolean needAcceleration;

        /**
         * <p>The progress of the subtask step.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Progress")
        public Integer progress;

        /**
         * <p>The sequence number of the subtask step. A smaller value indicates an earlier execution order.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("Serial")
        public Integer serial;

        /**
         * <p>The status of the subtask step. Valid values:</p>
         * <ul>
         * <li>Failed: The subtask failed.</li>
         * <li>Pause: The subtask is paused.</li>
         * <li>Schedule: The subtask is scheduled.</li>
         * <li>Init: The subtask is initialized.</li>
         * <li>Running: The subtask is running.</li>
         * <li>Catched: The subtask is waiting for synchronization.</li>
         * <li>Finished: The subtask is finished.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("State")
        public String state;

        public static ListJobStepResponseBodyJobStepsSubJobSteps build(java.util.Map<String, ?> map) throws Exception {
            ListJobStepResponseBodyJobStepsSubJobSteps self = new ListJobStepResponseBodyJobStepsSubJobSteps();
            return TeaModel.build(map, self);
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setBootTime(String bootTime) {
            this.bootTime = bootTime;
            return this;
        }
        public String getBootTime() {
            return this.bootTime;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setErrMsg(String errMsg) {
            this.errMsg = errMsg;
            return this;
        }
        public String getErrMsg() {
            return this.errMsg;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setErrorDetails(java.util.List<ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails> errorDetails) {
            this.errorDetails = errorDetails;
            return this;
        }
        public java.util.List<ListJobStepResponseBodyJobStepsSubJobStepsErrorDetails> getErrorDetails() {
            return this.errorDetails;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setFinishTime(String finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public String getFinishTime() {
            return this.finishTime;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setIncLatencyMilliseconds(String incLatencyMilliseconds) {
            this.incLatencyMilliseconds = incLatencyMilliseconds;
            return this;
        }
        public String getIncLatencyMilliseconds() {
            return this.incLatencyMilliseconds;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setIncLatencySeconds(Long incLatencySeconds) {
            this.incLatencySeconds = incLatencySeconds;
            return this;
        }
        public Long getIncLatencySeconds() {
            return this.incLatencySeconds;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setJobStepId(String jobStepId) {
            this.jobStepId = jobStepId;
            return this;
        }
        public String getJobStepId() {
            return this.jobStepId;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setJobStepName(String jobStepName) {
            this.jobStepName = jobStepName;
            return this;
        }
        public String getJobStepName() {
            return this.jobStepName;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setNeedAcceleration(Boolean needAcceleration) {
            this.needAcceleration = needAcceleration;
            return this;
        }
        public Boolean getNeedAcceleration() {
            return this.needAcceleration;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setProgress(Integer progress) {
            this.progress = progress;
            return this;
        }
        public Integer getProgress() {
            return this.progress;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setSerial(Integer serial) {
            this.serial = serial;
            return this;
        }
        public Integer getSerial() {
            return this.serial;
        }

        public ListJobStepResponseBodyJobStepsSubJobSteps setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

    public static class ListJobStepResponseBodyJobSteps extends TeaModel {
        /**
         * <p>The time when the task was started. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2024-04-11T09:33:23Z</p>
         */
        @NameInMap("BootTime")
        public String bootTime;

        /**
         * <p>The identifier of the task step.</p>
         * 
         * <strong>example:</strong>
         * <p>01</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>The time when the task was created. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2023-11-28T17:13:51Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The destination connection information.</p>
         */
        @NameInMap("DestConnForUser")
        public java.util.List<ListJobStepResponseBodyJobStepsDestConnForUser> destConnForUser;

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>fullcheck find different records : 2372</p>
         */
        @NameInMap("ErrMsg")
        public String errMsg;

        /**
         * <p>The fault information.</p>
         */
        @NameInMap("ErrorDetails")
        public java.util.List<ListJobStepResponseBodyJobStepsErrorDetails> errorDetails;

        /**
         * <p>The time when the task was finished. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-15T02:15:14Z</p>
         */
        @NameInMap("FinishTime")
        public String finishTime;

        /**
         * <p>The latency of incremental data, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("IncLatencyMilliseconds")
        public Long incLatencyMilliseconds;

        /**
         * <p>The latency of incremental data, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("IncLatencySeconds")
        public Long incLatencySeconds;

        /**
         * <p>The ID of the task step.</p>
         * 
         * <strong>example:</strong>
         * <p>l02c1f7h179****</p>
         */
        @NameInMap("JobStepId")
        public String jobStepId;

        /**
         * <p>The name of the task step. Valid values:</p>
         * <ul>
         * <li>Precheck: the precheck phase.</li>
         * <li>Incremental data service: the incremental data collection phase.</li>
         * <li>dts.step.struct.load: the schema migration phase.</li>
         * <li>dts.step.data.load: the full data migration phase.</li>
         * <li>etl-check: the ETL phase.</li>
         * <li>Consistency check: the data validation phase.</li>
         * <li>Synchronization: the incremental data synchronization phase.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Precheck</p>
         */
        @NameInMap("JobStepName")
        public String jobStepName;

        /**
         * <p>The time when the task was modified. The time is displayed in the <i>yyyy-MM-dd</i>T<i>HH:mm:ss</i>Z format (UTC).</p>
         * 
         * <strong>example:</strong>
         * <p>2025-01-03T02:26:14Z</p>
         */
        @NameInMap("ModifyTime")
        public String modifyTime;

        /**
         * <p>Indicates whether the acceleration feature is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("NeedAcceleration")
        public Boolean needAcceleration;

        /**
         * <p>The progress of the task step.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Progress")
        public Integer progress;

        /**
         * <p>The sequence number of the task step. A smaller value indicates an earlier execution order.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Serial")
        public Integer serial;

        /**
         * <p>The source connection information.</p>
         */
        @NameInMap("SrcConnForUser")
        public java.util.List<ListJobStepResponseBodyJobStepsSrcConnForUser> srcConnForUser;

        /**
         * <p>The status of the task step.</p>
         * 
         * <strong>example:</strong>
         * <p>○ Finished</p>
         */
        @NameInMap("State")
        public String state;

        /**
         * <p>The number of subtasks.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SubJobCount")
        public Integer subJobCount;

        /**
         * <p>The step information of the subtask.</p>
         */
        @NameInMap("SubJobSteps")
        public java.util.List<ListJobStepResponseBodyJobStepsSubJobSteps> subJobSteps;

        /**
         * <p>The phase type used to distinguish between the full data and incremental data phases for Redis. Valid values:</p>
         * <ul>
         * <li>full: the full data phase.</li>
         * <li>inc: the incremental data phase.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>full</p>
         */
        @NameInMap("redisPhaseType")
        public String redisPhaseType;

        public static ListJobStepResponseBodyJobSteps build(java.util.Map<String, ?> map) throws Exception {
            ListJobStepResponseBodyJobSteps self = new ListJobStepResponseBodyJobSteps();
            return TeaModel.build(map, self);
        }

        public ListJobStepResponseBodyJobSteps setBootTime(String bootTime) {
            this.bootTime = bootTime;
            return this;
        }
        public String getBootTime() {
            return this.bootTime;
        }

        public ListJobStepResponseBodyJobSteps setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListJobStepResponseBodyJobSteps setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListJobStepResponseBodyJobSteps setDestConnForUser(java.util.List<ListJobStepResponseBodyJobStepsDestConnForUser> destConnForUser) {
            this.destConnForUser = destConnForUser;
            return this;
        }
        public java.util.List<ListJobStepResponseBodyJobStepsDestConnForUser> getDestConnForUser() {
            return this.destConnForUser;
        }

        public ListJobStepResponseBodyJobSteps setErrMsg(String errMsg) {
            this.errMsg = errMsg;
            return this;
        }
        public String getErrMsg() {
            return this.errMsg;
        }

        public ListJobStepResponseBodyJobSteps setErrorDetails(java.util.List<ListJobStepResponseBodyJobStepsErrorDetails> errorDetails) {
            this.errorDetails = errorDetails;
            return this;
        }
        public java.util.List<ListJobStepResponseBodyJobStepsErrorDetails> getErrorDetails() {
            return this.errorDetails;
        }

        public ListJobStepResponseBodyJobSteps setFinishTime(String finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public String getFinishTime() {
            return this.finishTime;
        }

        public ListJobStepResponseBodyJobSteps setIncLatencyMilliseconds(Long incLatencyMilliseconds) {
            this.incLatencyMilliseconds = incLatencyMilliseconds;
            return this;
        }
        public Long getIncLatencyMilliseconds() {
            return this.incLatencyMilliseconds;
        }

        public ListJobStepResponseBodyJobSteps setIncLatencySeconds(Long incLatencySeconds) {
            this.incLatencySeconds = incLatencySeconds;
            return this;
        }
        public Long getIncLatencySeconds() {
            return this.incLatencySeconds;
        }

        public ListJobStepResponseBodyJobSteps setJobStepId(String jobStepId) {
            this.jobStepId = jobStepId;
            return this;
        }
        public String getJobStepId() {
            return this.jobStepId;
        }

        public ListJobStepResponseBodyJobSteps setJobStepName(String jobStepName) {
            this.jobStepName = jobStepName;
            return this;
        }
        public String getJobStepName() {
            return this.jobStepName;
        }

        public ListJobStepResponseBodyJobSteps setModifyTime(String modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public String getModifyTime() {
            return this.modifyTime;
        }

        public ListJobStepResponseBodyJobSteps setNeedAcceleration(Boolean needAcceleration) {
            this.needAcceleration = needAcceleration;
            return this;
        }
        public Boolean getNeedAcceleration() {
            return this.needAcceleration;
        }

        public ListJobStepResponseBodyJobSteps setProgress(Integer progress) {
            this.progress = progress;
            return this;
        }
        public Integer getProgress() {
            return this.progress;
        }

        public ListJobStepResponseBodyJobSteps setSerial(Integer serial) {
            this.serial = serial;
            return this;
        }
        public Integer getSerial() {
            return this.serial;
        }

        public ListJobStepResponseBodyJobSteps setSrcConnForUser(java.util.List<ListJobStepResponseBodyJobStepsSrcConnForUser> srcConnForUser) {
            this.srcConnForUser = srcConnForUser;
            return this;
        }
        public java.util.List<ListJobStepResponseBodyJobStepsSrcConnForUser> getSrcConnForUser() {
            return this.srcConnForUser;
        }

        public ListJobStepResponseBodyJobSteps setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public ListJobStepResponseBodyJobSteps setSubJobCount(Integer subJobCount) {
            this.subJobCount = subJobCount;
            return this;
        }
        public Integer getSubJobCount() {
            return this.subJobCount;
        }

        public ListJobStepResponseBodyJobSteps setSubJobSteps(java.util.List<ListJobStepResponseBodyJobStepsSubJobSteps> subJobSteps) {
            this.subJobSteps = subJobSteps;
            return this;
        }
        public java.util.List<ListJobStepResponseBodyJobStepsSubJobSteps> getSubJobSteps() {
            return this.subJobSteps;
        }

        public ListJobStepResponseBodyJobSteps setRedisPhaseType(String redisPhaseType) {
            this.redisPhaseType = redisPhaseType;
            return this;
        }
        public String getRedisPhaseType() {
            return this.redisPhaseType;
        }

    }

}
