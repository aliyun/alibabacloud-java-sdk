// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoMvDetailResponseBody extends TeaModel {
    /**
     * <p>The latest details of the specified automatic materialized view.</p>
     */
    @NameInMap("data")
    public GetAutoMvDetailResponseBodyData data;

    /**
     * <p>The error code returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidArgument</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetAutoMvDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAutoMvDetailResponseBody self = new GetAutoMvDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAutoMvDetailResponseBody setData(GetAutoMvDetailResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAutoMvDetailResponseBodyData getData() {
        return this.data;
    }

    public GetAutoMvDetailResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetAutoMvDetailResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetAutoMvDetailResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetAutoMvDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAutoMvDetailResponseBodyData extends TeaModel {
        /**
         * <p>The time when the view was created, represented as a UNIX timestamp in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1764547200</p>
         */
        @NameInMap("createTime")
        public Long createTime;

        /**
         * <p>The date of the detail statistics, in the yyyyMMdd format.</p>
         * 
         * <strong>example:</strong>
         * <p>20260101</p>
         */
        @NameInMap("date")
        public String date;

        /**
         * <p>The name of the automatic materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>mv_sales_daily</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The owner of the automatic materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>example_owner</p>
         */
        @NameInMap("owner")
        public String owner;

        /**
         * <p>The query statement that defines the automatic materialized view.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT sales_date, SUM(amount) AS amount FROM sales GROUP BY sales_date</p>
         */
        @NameInMap("query")
        public String query;

        /**
         * <p>The number of rows recorded in the view.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("rowCount")
        public Long rowCount;

        /**
         * <p>The amount of storage occupied by the view. For the unit, see unit.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("size")
        public Double size;

        /**
         * <p>The unit of the storage occupied by the view.</p>
         * 
         * <strong>example:</strong>
         * <p>GB</p>
         */
        @NameInMap("unit")
        public String unit;

        public static GetAutoMvDetailResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAutoMvDetailResponseBodyData self = new GetAutoMvDetailResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAutoMvDetailResponseBodyData setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public GetAutoMvDetailResponseBodyData setDate(String date) {
            this.date = date;
            return this;
        }
        public String getDate() {
            return this.date;
        }

        public GetAutoMvDetailResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAutoMvDetailResponseBodyData setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAutoMvDetailResponseBodyData setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public GetAutoMvDetailResponseBodyData setRowCount(Long rowCount) {
            this.rowCount = rowCount;
            return this;
        }
        public Long getRowCount() {
            return this.rowCount;
        }

        public GetAutoMvDetailResponseBodyData setSize(Double size) {
            this.size = size;
            return this;
        }
        public Double getSize() {
            return this.size;
        }

        public GetAutoMvDetailResponseBodyData setUnit(String unit) {
            this.unit = unit;
            return this;
        }
        public String getUnit() {
            return this.unit;
        }

    }

}
