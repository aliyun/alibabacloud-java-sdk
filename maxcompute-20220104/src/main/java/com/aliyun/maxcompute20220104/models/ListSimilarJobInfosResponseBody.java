// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListSimilarJobInfosResponseBody extends TeaModel {
    @NameInMap("data")
    public ListSimilarJobInfosResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static ListSimilarJobInfosResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSimilarJobInfosResponseBody self = new ListSimilarJobInfosResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSimilarJobInfosResponseBody setData(ListSimilarJobInfosResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListSimilarJobInfosResponseBodyData getData() {
        return this.data;
    }

    public ListSimilarJobInfosResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListSimilarJobInfosResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListSimilarJobInfosResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListSimilarJobInfosResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListSimilarJobInfosResponseBodyDataJobInfoList extends TeaModel {
        @NameInMap("cu")
        public Double cu;

        @NameInMap("cuUsage")
        public Long cuUsage;

        @NameInMap("extNodeId")
        public String extNodeId;

        @NameInMap("extNodeName")
        public String extNodeName;

        @NameInMap("inputBytes")
        public Double inputBytes;

        @NameInMap("instanceId")
        public String instanceId;

        @NameInMap("jobOwner")
        public String jobOwner;

        @NameInMap("jobType")
        public String jobType;

        @NameInMap("memoryUsage")
        public Long memoryUsage;

        @NameInMap("priority")
        public Long priority;

        @NameInMap("project")
        public String project;

        @NameInMap("quotaNickname")
        public String quotaNickname;

        @NameInMap("quotaType")
        public String quotaType;

        @NameInMap("runningTime")
        public Long runningTime;

        @NameInMap("signature")
        public String signature;

        @NameInMap("status")
        public String status;

        @NameInMap("submittedAtTime")
        public Long submittedAtTime;

        @NameInMap("taskName")
        public String taskName;

        @NameInMap("waitingTime")
        public Long waitingTime;

        public static ListSimilarJobInfosResponseBodyDataJobInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListSimilarJobInfosResponseBodyDataJobInfoList self = new ListSimilarJobInfosResponseBodyDataJobInfoList();
            return TeaModel.build(map, self);
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setCu(Double cu) {
            this.cu = cu;
            return this;
        }
        public Double getCu() {
            return this.cu;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setCuUsage(Long cuUsage) {
            this.cuUsage = cuUsage;
            return this;
        }
        public Long getCuUsage() {
            return this.cuUsage;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setExtNodeId(String extNodeId) {
            this.extNodeId = extNodeId;
            return this;
        }
        public String getExtNodeId() {
            return this.extNodeId;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setExtNodeName(String extNodeName) {
            this.extNodeName = extNodeName;
            return this;
        }
        public String getExtNodeName() {
            return this.extNodeName;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setInputBytes(Double inputBytes) {
            this.inputBytes = inputBytes;
            return this;
        }
        public Double getInputBytes() {
            return this.inputBytes;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setJobOwner(String jobOwner) {
            this.jobOwner = jobOwner;
            return this;
        }
        public String getJobOwner() {
            return this.jobOwner;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setJobType(String jobType) {
            this.jobType = jobType;
            return this;
        }
        public String getJobType() {
            return this.jobType;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setMemoryUsage(Long memoryUsage) {
            this.memoryUsage = memoryUsage;
            return this;
        }
        public Long getMemoryUsage() {
            return this.memoryUsage;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setPriority(Long priority) {
            this.priority = priority;
            return this;
        }
        public Long getPriority() {
            return this.priority;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setQuotaNickname(String quotaNickname) {
            this.quotaNickname = quotaNickname;
            return this;
        }
        public String getQuotaNickname() {
            return this.quotaNickname;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setQuotaType(String quotaType) {
            this.quotaType = quotaType;
            return this;
        }
        public String getQuotaType() {
            return this.quotaType;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setRunningTime(Long runningTime) {
            this.runningTime = runningTime;
            return this;
        }
        public Long getRunningTime() {
            return this.runningTime;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setSignature(String signature) {
            this.signature = signature;
            return this;
        }
        public String getSignature() {
            return this.signature;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setSubmittedAtTime(Long submittedAtTime) {
            this.submittedAtTime = submittedAtTime;
            return this;
        }
        public Long getSubmittedAtTime() {
            return this.submittedAtTime;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setTaskName(String taskName) {
            this.taskName = taskName;
            return this;
        }
        public String getTaskName() {
            return this.taskName;
        }

        public ListSimilarJobInfosResponseBodyDataJobInfoList setWaitingTime(Long waitingTime) {
            this.waitingTime = waitingTime;
            return this;
        }
        public Long getWaitingTime() {
            return this.waitingTime;
        }

    }

    public static class ListSimilarJobInfosResponseBodyData extends TeaModel {
        @NameInMap("jobInfoList")
        public java.util.List<ListSimilarJobInfosResponseBodyDataJobInfoList> jobInfoList;

        @NameInMap("pageNumber")
        public Long pageNumber;

        @NameInMap("pageSize")
        public Long pageSize;

        @NameInMap("totalCount")
        public Long totalCount;

        public static ListSimilarJobInfosResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListSimilarJobInfosResponseBodyData self = new ListSimilarJobInfosResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListSimilarJobInfosResponseBodyData setJobInfoList(java.util.List<ListSimilarJobInfosResponseBodyDataJobInfoList> jobInfoList) {
            this.jobInfoList = jobInfoList;
            return this;
        }
        public java.util.List<ListSimilarJobInfosResponseBodyDataJobInfoList> getJobInfoList() {
            return this.jobInfoList;
        }

        public ListSimilarJobInfosResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListSimilarJobInfosResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListSimilarJobInfosResponseBodyData setTotalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Long getTotalCount() {
            return this.totalCount;
        }

    }

}
