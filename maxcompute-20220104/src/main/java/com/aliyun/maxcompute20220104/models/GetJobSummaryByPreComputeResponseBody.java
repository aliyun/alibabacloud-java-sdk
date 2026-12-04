// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobSummaryByPreComputeResponseBody extends TeaModel {
    @NameInMap("data")
    public GetJobSummaryByPreComputeResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static GetJobSummaryByPreComputeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetJobSummaryByPreComputeResponseBody self = new GetJobSummaryByPreComputeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetJobSummaryByPreComputeResponseBody setData(GetJobSummaryByPreComputeResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetJobSummaryByPreComputeResponseBodyData getData() {
        return this.data;
    }

    public GetJobSummaryByPreComputeResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetJobSummaryByPreComputeResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetJobSummaryByPreComputeResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetJobSummaryByPreComputeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList extends TeaModel {
        @NameInMap("endNum")
        public Integer endNum;

        @NameInMap("runNum")
        public Integer runNum;

        @NameInMap("submittedNum")
        public Integer submittedNum;

        @NameInMap("time")
        public Long time;

        @NameInMap("total")
        public Integer total;

        public static GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList build(java.util.Map<String, ?> map) throws Exception {
            GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList self = new GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList();
            return TeaModel.build(map, self);
        }

        public GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList setEndNum(Integer endNum) {
            this.endNum = endNum;
            return this;
        }
        public Integer getEndNum() {
            return this.endNum;
        }

        public GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList setRunNum(Integer runNum) {
            this.runNum = runNum;
            return this;
        }
        public Integer getRunNum() {
            return this.runNum;
        }

        public GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList setSubmittedNum(Integer submittedNum) {
            this.submittedNum = submittedNum;
            return this;
        }
        public Integer getSubmittedNum() {
            return this.submittedNum;
        }

        public GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList setTime(Long time) {
            this.time = time;
            return this;
        }
        public Long getTime() {
            return this.time;
        }

        public GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

    public static class GetJobSummaryByPreComputeResponseBodyData extends TeaModel {
        @NameInMap("jobSummaryInfoList")
        public java.util.List<GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList> jobSummaryInfoList;

        public static GetJobSummaryByPreComputeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetJobSummaryByPreComputeResponseBodyData self = new GetJobSummaryByPreComputeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetJobSummaryByPreComputeResponseBodyData setJobSummaryInfoList(java.util.List<GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList> jobSummaryInfoList) {
            this.jobSummaryInfoList = jobSummaryInfoList;
            return this;
        }
        public java.util.List<GetJobSummaryByPreComputeResponseBodyDataJobSummaryInfoList> getJobSummaryInfoList() {
            return this.jobSummaryInfoList;
        }

    }

}
