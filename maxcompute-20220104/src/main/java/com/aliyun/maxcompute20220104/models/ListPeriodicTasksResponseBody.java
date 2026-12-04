// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListPeriodicTasksResponseBody extends TeaModel {
    @NameInMap("data")
    public ListPeriodicTasksResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static ListPeriodicTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPeriodicTasksResponseBody self = new ListPeriodicTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPeriodicTasksResponseBody setData(ListPeriodicTasksResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListPeriodicTasksResponseBodyData getData() {
        return this.data;
    }

    public ListPeriodicTasksResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListPeriodicTasksResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ListPeriodicTasksResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ListPeriodicTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListPeriodicTasksResponseBodyDataDataList extends TeaModel {
        @NameInMap("createdTime")
        public Long createdTime;

        @NameInMap("id")
        public String id;

        @NameInMap("lastModifiedTime")
        public Long lastModifiedTime;

        @NameInMap("name")
        public String name;

        @NameInMap("owner")
        public String owner;

        @NameInMap("status")
        public String status;

        public static ListPeriodicTasksResponseBodyDataDataList build(java.util.Map<String, ?> map) throws Exception {
            ListPeriodicTasksResponseBodyDataDataList self = new ListPeriodicTasksResponseBodyDataDataList();
            return TeaModel.build(map, self);
        }

        public ListPeriodicTasksResponseBodyDataDataList setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public ListPeriodicTasksResponseBodyDataDataList setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListPeriodicTasksResponseBodyDataDataList setLastModifiedTime(Long lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        public ListPeriodicTasksResponseBodyDataDataList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListPeriodicTasksResponseBodyDataDataList setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListPeriodicTasksResponseBodyDataDataList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListPeriodicTasksResponseBodyData extends TeaModel {
        @NameInMap("dataList")
        public java.util.List<ListPeriodicTasksResponseBodyDataDataList> dataList;

        @NameInMap("marker")
        public String marker;

        @NameInMap("maxItem")
        public Integer maxItem;

        public static ListPeriodicTasksResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListPeriodicTasksResponseBodyData self = new ListPeriodicTasksResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListPeriodicTasksResponseBodyData setDataList(java.util.List<ListPeriodicTasksResponseBodyDataDataList> dataList) {
            this.dataList = dataList;
            return this;
        }
        public java.util.List<ListPeriodicTasksResponseBodyDataDataList> getDataList() {
            return this.dataList;
        }

        public ListPeriodicTasksResponseBodyData setMarker(String marker) {
            this.marker = marker;
            return this;
        }
        public String getMarker() {
            return this.marker;
        }

        public ListPeriodicTasksResponseBodyData setMaxItem(Integer maxItem) {
            this.maxItem = maxItem;
            return this;
        }
        public Integer getMaxItem() {
            return this.maxItem;
        }

    }

}
