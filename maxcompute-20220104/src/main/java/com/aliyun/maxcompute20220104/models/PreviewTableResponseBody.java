// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class PreviewTableResponseBody extends TeaModel {
    /**
     * <p>The table preview result, including the table name, column definitions, and data rows.</p>
     */
    @NameInMap("data")
    public PreviewTableResponseBodyData data;

    /**
     * <p>The error code returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>ILLEGAL_ARGUMENT</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>projectName cannot be empty</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The HTTP status code returned for an error response. An example is a parameter validation failure.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The ID of the request. You can use this ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static PreviewTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PreviewTableResponseBody self = new PreviewTableResponseBody();
        return TeaModel.build(map, self);
    }

    public PreviewTableResponseBody setData(PreviewTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public PreviewTableResponseBodyData getData() {
        return this.data;
    }

    public PreviewTableResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public PreviewTableResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public PreviewTableResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public PreviewTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class PreviewTableResponseBodyDataRows extends TeaModel {
        /**
         * <p>The values in the current row arranged in column order.</p>
         */
        @NameInMap("values")
        public java.util.List<String> values;

        public static PreviewTableResponseBodyDataRows build(java.util.Map<String, ?> map) throws Exception {
            PreviewTableResponseBodyDataRows self = new PreviewTableResponseBodyDataRows();
            return TeaModel.build(map, self);
        }

        public PreviewTableResponseBodyDataRows setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class PreviewTableResponseBodyDataTableColumnInfo extends TeaModel {
        /**
         * <p>The comment of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>City name</p>
         */
        @NameInMap("comment")
        public String comment;

        /**
         * <p>The data security label of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("label")
        public String label;

        /**
         * <p>The name of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>city</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The data type of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("type")
        public String type;

        public static PreviewTableResponseBodyDataTableColumnInfo build(java.util.Map<String, ?> map) throws Exception {
            PreviewTableResponseBodyDataTableColumnInfo self = new PreviewTableResponseBodyDataTableColumnInfo();
            return TeaModel.build(map, self);
        }

        public PreviewTableResponseBodyDataTableColumnInfo setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public PreviewTableResponseBodyDataTableColumnInfo setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

        public PreviewTableResponseBodyDataTableColumnInfo setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public PreviewTableResponseBodyDataTableColumnInfo setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class PreviewTableResponseBodyData extends TeaModel {
        /**
         * <p>The name of the target table.</p>
         * 
         * <strong>example:</strong>
         * <p>example_table</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The data rows returned for this preview.</p>
         */
        @NameInMap("rows")
        public java.util.List<PreviewTableResponseBodyDataRows> rows;

        /**
         * <p>The column definitions returned in the order they appear in the table.</p>
         */
        @NameInMap("tableColumnInfo")
        public java.util.List<PreviewTableResponseBodyDataTableColumnInfo> tableColumnInfo;

        public static PreviewTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            PreviewTableResponseBodyData self = new PreviewTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public PreviewTableResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public PreviewTableResponseBodyData setRows(java.util.List<PreviewTableResponseBodyDataRows> rows) {
            this.rows = rows;
            return this;
        }
        public java.util.List<PreviewTableResponseBodyDataRows> getRows() {
            return this.rows;
        }

        public PreviewTableResponseBodyData setTableColumnInfo(java.util.List<PreviewTableResponseBodyDataTableColumnInfo> tableColumnInfo) {
            this.tableColumnInfo = tableColumnInfo;
            return this;
        }
        public java.util.List<PreviewTableResponseBodyDataTableColumnInfo> getTableColumnInfo() {
            return this.tableColumnInfo;
        }

    }

}
