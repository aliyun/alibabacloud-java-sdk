// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobAnalyzeQuotaDistributionResponseBody extends TeaModel {
    @NameInMap("data")
    public GetJobAnalyzeQuotaDistributionResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static GetJobAnalyzeQuotaDistributionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetJobAnalyzeQuotaDistributionResponseBody self = new GetJobAnalyzeQuotaDistributionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetJobAnalyzeQuotaDistributionResponseBody setData(GetJobAnalyzeQuotaDistributionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetJobAnalyzeQuotaDistributionResponseBodyData getData() {
        return this.data;
    }

    public GetJobAnalyzeQuotaDistributionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetJobAnalyzeQuotaDistributionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetJobAnalyzeQuotaDistributionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetJobAnalyzeQuotaDistributionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob extends TeaModel {
        @NameInMap("cu")
        public Integer cu;

        @NameInMap("instanceId")
        public String instanceId;

        @NameInMap("percent")
        public Double percent;

        @NameInMap("priority")
        public Integer priority;

        public static GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob build(java.util.Map<String, ?> map) throws Exception {
            GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob self = new GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob();
            return TeaModel.build(map, self);
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob setCu(Integer cu) {
            this.cu = cu;
            return this;
        }
        public Integer getCu() {
            return this.cu;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob setPercent(Double percent) {
            this.percent = percent;
            return this;
        }
        public Double getPercent() {
            return this.percent;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution extends TeaModel {
        @NameInMap("cu")
        public Integer cu;

        @NameInMap("jobCount")
        public Integer jobCount;

        @NameInMap("percent")
        public Double percent;

        @NameInMap("priority")
        public Integer priority;

        public static GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution build(java.util.Map<String, ?> map) throws Exception {
            GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution self = new GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution();
            return TeaModel.build(map, self);
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution setCu(Integer cu) {
            this.cu = cu;
            return this;
        }
        public Integer getCu() {
            return this.cu;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution setJobCount(Integer jobCount) {
            this.jobCount = jobCount;
            return this;
        }
        public Integer getJobCount() {
            return this.jobCount;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution setPercent(Double percent) {
            this.percent = percent;
            return this;
        }
        public Double getPercent() {
            return this.percent;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class GetJobAnalyzeQuotaDistributionResponseBodyDataRunning extends TeaModel {
        @NameInMap("currentJob")
        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob currentJob;

        @NameInMap("distribution")
        public java.util.List<GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution> distribution;

        @NameInMap("totalCu")
        public Integer totalCu;

        @NameInMap("totalJobCount")
        public Integer totalJobCount;

        public static GetJobAnalyzeQuotaDistributionResponseBodyDataRunning build(java.util.Map<String, ?> map) throws Exception {
            GetJobAnalyzeQuotaDistributionResponseBodyDataRunning self = new GetJobAnalyzeQuotaDistributionResponseBodyDataRunning();
            return TeaModel.build(map, self);
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunning setCurrentJob(GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob currentJob) {
            this.currentJob = currentJob;
            return this;
        }
        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunningCurrentJob getCurrentJob() {
            return this.currentJob;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunning setDistribution(java.util.List<GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution> distribution) {
            this.distribution = distribution;
            return this;
        }
        public java.util.List<GetJobAnalyzeQuotaDistributionResponseBodyDataRunningDistribution> getDistribution() {
            return this.distribution;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunning setTotalCu(Integer totalCu) {
            this.totalCu = totalCu;
            return this;
        }
        public Integer getTotalCu() {
            return this.totalCu;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunning setTotalJobCount(Integer totalJobCount) {
            this.totalJobCount = totalJobCount;
            return this;
        }
        public Integer getTotalJobCount() {
            return this.totalJobCount;
        }

    }

    public static class GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob extends TeaModel {
        @NameInMap("cu")
        public Integer cu;

        @NameInMap("instanceId")
        public String instanceId;

        @NameInMap("percent")
        public Double percent;

        @NameInMap("priority")
        public Integer priority;

        public static GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob build(java.util.Map<String, ?> map) throws Exception {
            GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob self = new GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob();
            return TeaModel.build(map, self);
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob setCu(Integer cu) {
            this.cu = cu;
            return this;
        }
        public Integer getCu() {
            return this.cu;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob setPercent(Double percent) {
            this.percent = percent;
            return this;
        }
        public Double getPercent() {
            return this.percent;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution extends TeaModel {
        @NameInMap("cu")
        public Integer cu;

        @NameInMap("jobCount")
        public Integer jobCount;

        @NameInMap("percent")
        public Double percent;

        @NameInMap("priority")
        public Integer priority;

        public static GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution build(java.util.Map<String, ?> map) throws Exception {
            GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution self = new GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution();
            return TeaModel.build(map, self);
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution setCu(Integer cu) {
            this.cu = cu;
            return this;
        }
        public Integer getCu() {
            return this.cu;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution setJobCount(Integer jobCount) {
            this.jobCount = jobCount;
            return this;
        }
        public Integer getJobCount() {
            return this.jobCount;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution setPercent(Double percent) {
            this.percent = percent;
            return this;
        }
        public Double getPercent() {
            return this.percent;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

    }

    public static class GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting extends TeaModel {
        @NameInMap("currentJob")
        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob currentJob;

        @NameInMap("distribution")
        public java.util.List<GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution> distribution;

        @NameInMap("totalCu")
        public Integer totalCu;

        @NameInMap("totalJobCount")
        public Integer totalJobCount;

        public static GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting build(java.util.Map<String, ?> map) throws Exception {
            GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting self = new GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting();
            return TeaModel.build(map, self);
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting setCurrentJob(GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob currentJob) {
            this.currentJob = currentJob;
            return this;
        }
        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingCurrentJob getCurrentJob() {
            return this.currentJob;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting setDistribution(java.util.List<GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution> distribution) {
            this.distribution = distribution;
            return this;
        }
        public java.util.List<GetJobAnalyzeQuotaDistributionResponseBodyDataWaitingDistribution> getDistribution() {
            return this.distribution;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting setTotalCu(Integer totalCu) {
            this.totalCu = totalCu;
            return this;
        }
        public Integer getTotalCu() {
            return this.totalCu;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting setTotalJobCount(Integer totalJobCount) {
            this.totalJobCount = totalJobCount;
            return this;
        }
        public Integer getTotalJobCount() {
            return this.totalJobCount;
        }

    }

    public static class GetJobAnalyzeQuotaDistributionResponseBodyData extends TeaModel {
        @NameInMap("currentTime")
        public Long currentTime;

        @NameInMap("quotaNickname")
        public String quotaNickname;

        @NameInMap("running")
        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunning running;

        @NameInMap("waiting")
        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting waiting;

        public static GetJobAnalyzeQuotaDistributionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetJobAnalyzeQuotaDistributionResponseBodyData self = new GetJobAnalyzeQuotaDistributionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyData setCurrentTime(Long currentTime) {
            this.currentTime = currentTime;
            return this;
        }
        public Long getCurrentTime() {
            return this.currentTime;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyData setQuotaNickname(String quotaNickname) {
            this.quotaNickname = quotaNickname;
            return this;
        }
        public String getQuotaNickname() {
            return this.quotaNickname;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyData setRunning(GetJobAnalyzeQuotaDistributionResponseBodyDataRunning running) {
            this.running = running;
            return this;
        }
        public GetJobAnalyzeQuotaDistributionResponseBodyDataRunning getRunning() {
            return this.running;
        }

        public GetJobAnalyzeQuotaDistributionResponseBodyData setWaiting(GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting waiting) {
            this.waiting = waiting;
            return this;
        }
        public GetJobAnalyzeQuotaDistributionResponseBodyDataWaiting getWaiting() {
            return this.waiting;
        }

    }

}
