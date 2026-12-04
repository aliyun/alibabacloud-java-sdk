// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListPeriodicTaskJobsResponseBody extends TeaModel {
    @NameInMap("data")
    public ListPeriodicTaskJobsResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static ListPeriodicTaskJobsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPeriodicTaskJobsResponseBody self = new ListPeriodicTaskJobsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPeriodicTaskJobsResponseBody setData(ListPeriodicTaskJobsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListPeriodicTaskJobsResponseBodyData getData() {
        return this.data;
    }

    public ListPeriodicTaskJobsResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListPeriodicTaskJobsResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListPeriodicTaskJobsResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListPeriodicTaskJobsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListPeriodicTaskJobsResponseBodyDataDataList extends TeaModel {
        @NameInMap("endAtTime")
        public Long endAtTime;

        @NameInMap("instId")
        public String instId;

        @NameInMap("status")
        public String status;

        @NameInMap("submittedAtTime")
        public Long submittedAtTime;

        public static ListPeriodicTaskJobsResponseBodyDataDataList build(java.util.Map<String, ?> map) throws Exception {
            ListPeriodicTaskJobsResponseBodyDataDataList self = new ListPeriodicTaskJobsResponseBodyDataDataList();
            return TeaModel.build(map, self);
        }

        public ListPeriodicTaskJobsResponseBodyDataDataList setEndAtTime(Long endAtTime) {
            this.endAtTime = endAtTime;
            return this;
        }
        public Long getEndAtTime() {
            return this.endAtTime;
        }

        public ListPeriodicTaskJobsResponseBodyDataDataList setInstId(String instId) {
            this.instId = instId;
            return this;
        }
        public String getInstId() {
            return this.instId;
        }

        public ListPeriodicTaskJobsResponseBodyDataDataList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListPeriodicTaskJobsResponseBodyDataDataList setSubmittedAtTime(Long submittedAtTime) {
            this.submittedAtTime = submittedAtTime;
            return this;
        }
        public Long getSubmittedAtTime() {
            return this.submittedAtTime;
        }

    }

    public static class ListPeriodicTaskJobsResponseBodyData extends TeaModel {
        @NameInMap("dataList")
        public java.util.List<ListPeriodicTaskJobsResponseBodyDataDataList> dataList;

        @NameInMap("marker")
        public String marker;

        @NameInMap("maxItem")
        public Integer maxItem;

        public static ListPeriodicTaskJobsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListPeriodicTaskJobsResponseBodyData self = new ListPeriodicTaskJobsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListPeriodicTaskJobsResponseBodyData setDataList(java.util.List<ListPeriodicTaskJobsResponseBodyDataDataList> dataList) {
            this.dataList = dataList;
            return this;
        }
        public java.util.List<ListPeriodicTaskJobsResponseBodyDataDataList> getDataList() {
            return this.dataList;
        }

        public ListPeriodicTaskJobsResponseBodyData setMarker(String marker) {
            this.marker = marker;
            return this;
        }
        public String getMarker() {
            return this.marker;
        }

        public ListPeriodicTaskJobsResponseBodyData setMaxItem(Integer maxItem) {
            this.maxItem = maxItem;
            return this;
        }
        public Integer getMaxItem() {
            return this.maxItem;
        }

    }

}
