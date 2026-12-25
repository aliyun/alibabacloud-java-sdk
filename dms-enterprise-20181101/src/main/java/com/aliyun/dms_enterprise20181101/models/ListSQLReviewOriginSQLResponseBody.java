// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListSQLReviewOriginSQLResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned if the API call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>The list of parsed SQL statements.</p>
     */
    @NameInMap("OriginSQLList")
    public java.util.List<ListSQLReviewOriginSQLResponseBodyOriginSQLList> originSQLList;

    /**
     * <p>The request ID, which is used to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0A00863F-6366-5583-9B96-891DC8D8F88A</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The number of SQL statements contained in the file.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListSQLReviewOriginSQLResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSQLReviewOriginSQLResponseBody self = new ListSQLReviewOriginSQLResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSQLReviewOriginSQLResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListSQLReviewOriginSQLResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListSQLReviewOriginSQLResponseBody setOriginSQLList(java.util.List<ListSQLReviewOriginSQLResponseBodyOriginSQLList> originSQLList) {
        this.originSQLList = originSQLList;
        return this;
    }
    public java.util.List<ListSQLReviewOriginSQLResponseBodyOriginSQLList> getOriginSQLList() {
        return this.originSQLList;
    }

    public ListSQLReviewOriginSQLResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSQLReviewOriginSQLResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListSQLReviewOriginSQLResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListSQLReviewOriginSQLResponseBodyOriginSQLList extends TeaModel {
        /**
         * <p>The check result. Valid values:</p>
         * <ul>
         * <li><strong>new</strong>: waiting for analysis</li>
         * <li><strong>unknown</strong>: parsing exception</li>
         * <li><strong>check_not_pass</strong>: check failed</li>
         * <li><strong>check_pass</strong>: check passed</li>
         * <li><strong>force_pass</strong>: manually approved</li>
         * <li><strong>force_not_pass</strong>: manually rejected</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>check_pass</p>
         */
        @NameInMap("CheckStatus")
        public String checkStatus;

        /**
         * <p>The time when the SQL statement was checked.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-06-09 21:07:00</p>
         */
        @NameInMap("CheckedTime")
        public String checkedTime;

        /**
         * <p>The ID of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>858***</p>
         */
        @NameInMap("FileId")
        public Long fileId;

        /**
         * <p>The name of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>test.sql</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The statistics on SQL review optimization suggestions (JSON character string). Valid values:</p>
         * <ul>
         * <li><strong>MUST_IMPROVE</strong>: must be improved</li>
         * <li><strong>POTENTIAL_ISSUE</strong>: potential issue</li>
         * <li><strong>SUGGEST_IMPROVE</strong>: suggested improvement</li>
         * <li><strong>USEDMSTOOLKIT</strong>: use lock-free structure change</li>
         * <li><strong>USEDMSDML_UNLOCK</strong>: use lock-free data change</li>
         * <li><strong>TABLEINDEXSUGGEST</strong>: index recommendation</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;SUGGEST_IMPROVE&quot;:2,&quot;POTENTIAL_ISSUE&quot;:1}</p>
         */
        @NameInMap("ReviewSummary")
        public String reviewSummary;

        /**
         * <p>The SQL content in the file.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATE TABLE <code>test_sql_review_table</code> (
         *   <code>id</code> bigint(20) unsigned NOT NULL AUTO_INCREMENT,
         *   <code>gmt_create</code> datetime NOT NULL,
         *   <code>name</code> varchar(256) DEFAULT NULL
         * ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;</p>
         */
        @NameInMap("SQLContent")
        public String SQLContent;

        /**
         * <p>The ID of the SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>1111</p>
         */
        @NameInMap("SQLId")
        public Long SQLId;

        /**
         * <p>The name of the SQL statement.</p>
         * 
         * <strong>example:</strong>
         * <p>getByPk</p>
         */
        @NameInMap("SQLName")
        public String SQLName;

        /**
         * <p>The key used to query the information about SQL review optimization suggestions. You can call the <a href="https://help.aliyun.com/document_detail/465919.html">GetSQLReviewOptimizeDetail</a> operation based on this key to obtain the details.</p>
         * 
         * <strong>example:</strong>
         * <p>6e9a4bc6867a4174a96b23c8b48b****</p>
         */
        @NameInMap("SQLReviewQueryKey")
        public String SQLReviewQueryKey;

        /**
         * <p>The value obtained by applying the MD5 hash algorithm to the SQL content.</p>
         * 
         * <strong>example:</strong>
         * <p>c7992dc1b681c6733894aded7834f423</p>
         */
        @NameInMap("SqlHash")
        public String sqlHash;

        /**
         * <p>The description of the check result.</p>
         * 
         * <strong>example:</strong>
         * <p>Check passed</p>
         */
        @NameInMap("StatusDesc")
        public String statusDesc;

        public static ListSQLReviewOriginSQLResponseBodyOriginSQLList build(java.util.Map<String, ?> map) throws Exception {
            ListSQLReviewOriginSQLResponseBodyOriginSQLList self = new ListSQLReviewOriginSQLResponseBodyOriginSQLList();
            return TeaModel.build(map, self);
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setCheckStatus(String checkStatus) {
            this.checkStatus = checkStatus;
            return this;
        }
        public String getCheckStatus() {
            return this.checkStatus;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setCheckedTime(String checkedTime) {
            this.checkedTime = checkedTime;
            return this;
        }
        public String getCheckedTime() {
            return this.checkedTime;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setFileId(Long fileId) {
            this.fileId = fileId;
            return this;
        }
        public Long getFileId() {
            return this.fileId;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setReviewSummary(String reviewSummary) {
            this.reviewSummary = reviewSummary;
            return this;
        }
        public String getReviewSummary() {
            return this.reviewSummary;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setSQLContent(String SQLContent) {
            this.SQLContent = SQLContent;
            return this;
        }
        public String getSQLContent() {
            return this.SQLContent;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setSQLId(Long SQLId) {
            this.SQLId = SQLId;
            return this;
        }
        public Long getSQLId() {
            return this.SQLId;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setSQLName(String SQLName) {
            this.SQLName = SQLName;
            return this;
        }
        public String getSQLName() {
            return this.SQLName;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setSQLReviewQueryKey(String SQLReviewQueryKey) {
            this.SQLReviewQueryKey = SQLReviewQueryKey;
            return this;
        }
        public String getSQLReviewQueryKey() {
            return this.SQLReviewQueryKey;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setSqlHash(String sqlHash) {
            this.sqlHash = sqlHash;
            return this;
        }
        public String getSqlHash() {
            return this.sqlHash;
        }

        public ListSQLReviewOriginSQLResponseBodyOriginSQLList setStatusDesc(String statusDesc) {
            this.statusDesc = statusDesc;
            return this;
        }
        public String getStatusDesc() {
            return this.statusDesc;
        }

    }

}
