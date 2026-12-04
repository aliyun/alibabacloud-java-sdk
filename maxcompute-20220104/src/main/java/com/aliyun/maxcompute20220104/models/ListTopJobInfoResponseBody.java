// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTopJobInfoResponseBody extends TeaModel {
    @NameInMap("data")
    public ListTopJobInfoResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static ListTopJobInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTopJobInfoResponseBody self = new ListTopJobInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTopJobInfoResponseBody setData(ListTopJobInfoResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTopJobInfoResponseBodyData getData() {
        return this.data;
    }

    public ListTopJobInfoResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListTopJobInfoResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListTopJobInfoResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListTopJobInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTopJobInfoResponseBodyDataTopJobInfoList extends TeaModel {
        @NameInMap("id")
        public String id;

        @NameInMap("status")
        public String status;

        @NameInMap("valueMap")
        public java.util.Map<String, Double> valueMap;

        public static ListTopJobInfoResponseBodyDataTopJobInfoList build(java.util.Map<String, ?> map) throws Exception {
            ListTopJobInfoResponseBodyDataTopJobInfoList self = new ListTopJobInfoResponseBodyDataTopJobInfoList();
            return TeaModel.build(map, self);
        }

        public ListTopJobInfoResponseBodyDataTopJobInfoList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListTopJobInfoResponseBodyDataTopJobInfoList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListTopJobInfoResponseBodyDataTopJobInfoList setValueMap(java.util.Map<String, Double> valueMap) {
            this.valueMap = valueMap;
            return this;
        }
        public java.util.Map<String, Double> getValueMap() {
            return this.valueMap;
        }

    }

    public static class ListTopJobInfoResponseBodyData extends TeaModel {
        @NameInMap("jobInfoType")
        public String jobInfoType;

        @NameInMap("metric")
        public String metric;

        @NameInMap("topJobInfoList")
        public java.util.List<ListTopJobInfoResponseBodyDataTopJobInfoList> topJobInfoList;

        @NameInMap("type")
        public String type;

        public static ListTopJobInfoResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTopJobInfoResponseBodyData self = new ListTopJobInfoResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTopJobInfoResponseBodyData setJobInfoType(String jobInfoType) {
            this.jobInfoType = jobInfoType;
            return this;
        }
        public String getJobInfoType() {
            return this.jobInfoType;
        }

        public ListTopJobInfoResponseBodyData setMetric(String metric) {
            this.metric = metric;
            return this;
        }
        public String getMetric() {
            return this.metric;
        }

        public ListTopJobInfoResponseBodyData setTopJobInfoList(java.util.List<ListTopJobInfoResponseBodyDataTopJobInfoList> topJobInfoList) {
            this.topJobInfoList = topJobInfoList;
            return this;
        }
        public java.util.List<ListTopJobInfoResponseBodyDataTopJobInfoList> getTopJobInfoList() {
            return this.topJobInfoList;
        }

        public ListTopJobInfoResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
