// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ExecuteScriptResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>FE8EE2F1-4880-46BC-A704-5CF63EAF9A04</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of script execution results. Each item in the list corresponds to a script execution result.</p>
     */
    @NameInMap("Results")
    public java.util.List<ExecuteScriptResponseBodyResults> results;

    /**
     * <p>Indicates whether the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ExecuteScriptResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ExecuteScriptResponseBody self = new ExecuteScriptResponseBody();
        return TeaModel.build(map, self);
    }

    public ExecuteScriptResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ExecuteScriptResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ExecuteScriptResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ExecuteScriptResponseBody setResults(java.util.List<ExecuteScriptResponseBodyResults> results) {
        this.results = results;
        return this;
    }
    public java.util.List<ExecuteScriptResponseBodyResults> getResults() {
        return this.results;
    }

    public ExecuteScriptResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ExecuteScriptResponseBodyResults extends TeaModel {
        /**
         * <p>The list of fields in the result set returned when a query script is executed.</p>
         */
        @NameInMap("ColumnNames")
        public java.util.List<String> columnNames;

        /**
         * <p>The error message returned when the execution fails.</p>
         * 
         * <strong>example:</strong>
         * <p>UnknownError</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The number of records returned in the result.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RowCount")
        public Long rowCount;

        /**
         * <p>The data rows in the result returned when a query script is executed.</p>
         */
        @NameInMap("Rows")
        public java.util.List<java.util.Map<String, ?>> rows;

        /**
         * <p>Indicates whether the individual script execution was successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Success")
        public Boolean success;

        public static ExecuteScriptResponseBodyResults build(java.util.Map<String, ?> map) throws Exception {
            ExecuteScriptResponseBodyResults self = new ExecuteScriptResponseBodyResults();
            return TeaModel.build(map, self);
        }

        public ExecuteScriptResponseBodyResults setColumnNames(java.util.List<String> columnNames) {
            this.columnNames = columnNames;
            return this;
        }
        public java.util.List<String> getColumnNames() {
            return this.columnNames;
        }

        public ExecuteScriptResponseBodyResults setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ExecuteScriptResponseBodyResults setRowCount(Long rowCount) {
            this.rowCount = rowCount;
            return this;
        }
        public Long getRowCount() {
            return this.rowCount;
        }

        public ExecuteScriptResponseBodyResults setRows(java.util.List<java.util.Map<String, ?>> rows) {
            this.rows = rows;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getRows() {
            return this.rows;
        }

        public ExecuteScriptResponseBodyResults setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

    }

}
