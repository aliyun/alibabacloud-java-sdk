// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetPeriodicTaskResponseBody extends TeaModel {
    @NameInMap("data")
    public GetPeriodicTaskResponseBodyData data;

    @NameInMap("errorCode")
    public String errorCode;

    @NameInMap("errorMsg")
    public String errorMsg;

    @NameInMap("httpCode")
    public Integer httpCode;

    @NameInMap("requestId")
    public String requestId;

    public static GetPeriodicTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPeriodicTaskResponseBody self = new GetPeriodicTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPeriodicTaskResponseBody setData(GetPeriodicTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetPeriodicTaskResponseBodyData getData() {
        return this.data;
    }

    public GetPeriodicTaskResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetPeriodicTaskResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetPeriodicTaskResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetPeriodicTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetPeriodicTaskResponseBodyData extends TeaModel {
        @NameInMap("condition")
        public String condition;

        @NameInMap("createdTime")
        public Long createdTime;

        @NameInMap("executeCnt")
        public Long executeCnt;

        @NameInMap("id")
        public String id;

        @NameInMap("lastExecuteTime")
        public Long lastExecuteTime;

        @NameInMap("lastModifiedTime")
        public Long lastModifiedTime;

        @NameInMap("name")
        public String name;

        @NameInMap("owner")
        public String owner;

        @NameInMap("query")
        public String query;

        @NameInMap("scheduleText")
        public String scheduleText;

        @NameInMap("status")
        public String status;

        public static GetPeriodicTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetPeriodicTaskResponseBodyData self = new GetPeriodicTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetPeriodicTaskResponseBodyData setCondition(String condition) {
            this.condition = condition;
            return this;
        }
        public String getCondition() {
            return this.condition;
        }

        public GetPeriodicTaskResponseBodyData setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public GetPeriodicTaskResponseBodyData setExecuteCnt(Long executeCnt) {
            this.executeCnt = executeCnt;
            return this;
        }
        public Long getExecuteCnt() {
            return this.executeCnt;
        }

        public GetPeriodicTaskResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetPeriodicTaskResponseBodyData setLastExecuteTime(Long lastExecuteTime) {
            this.lastExecuteTime = lastExecuteTime;
            return this;
        }
        public Long getLastExecuteTime() {
            return this.lastExecuteTime;
        }

        public GetPeriodicTaskResponseBodyData setLastModifiedTime(Long lastModifiedTime) {
            this.lastModifiedTime = lastModifiedTime;
            return this;
        }
        public Long getLastModifiedTime() {
            return this.lastModifiedTime;
        }

        public GetPeriodicTaskResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetPeriodicTaskResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetPeriodicTaskResponseBodyData setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public GetPeriodicTaskResponseBodyData setScheduleText(String scheduleText) {
            this.scheduleText = scheduleText;
            return this;
        }
        public String getScheduleText() {
            return this.scheduleText;
        }

        public GetPeriodicTaskResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
