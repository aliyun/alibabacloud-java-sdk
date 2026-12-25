// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dyplsapi20170525.models;

import com.aliyun.tea.*;

public class QuerySecretTransferDetailsResponseBody extends TeaModel {
    /**
     * <p>The details of the access denial.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("AccessDeniedDetail")
    public String accessDeniedDetail;

    /**
     * <p>The status code of the request.</p>
     * <ul>
     * <li>A value of OK indicates that the request is successful.</li>
     * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/109196.html">Error codes</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The struct returned after a successful query.</p>
     */
    @NameInMap("Data")
    public QuerySecretTransferDetailsResponseBodyData data;

    /**
     * <p>The message returned in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><p>true: The request is successful. </p>
     * </li>
     * <li><p>false: The request fails.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static QuerySecretTransferDetailsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QuerySecretTransferDetailsResponseBody self = new QuerySecretTransferDetailsResponseBody();
        return TeaModel.build(map, self);
    }

    public QuerySecretTransferDetailsResponseBody setAccessDeniedDetail(String accessDeniedDetail) {
        this.accessDeniedDetail = accessDeniedDetail;
        return this;
    }
    public String getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    public QuerySecretTransferDetailsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public QuerySecretTransferDetailsResponseBody setData(QuerySecretTransferDetailsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public QuerySecretTransferDetailsResponseBodyData getData() {
        return this.data;
    }

    public QuerySecretTransferDetailsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public QuerySecretTransferDetailsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QuerySecretTransferDetailsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QuerySecretTransferDetailsResponseBodyDataList extends TeaModel {
        /**
         * <p>The city.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        @NameInMap("City")
        public String city;

        /**
         * <p>The reason for the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>The number does not exist</p>
         */
        @NameInMap("FailReason")
        public String failReason;

        /**
         * <p>The creation time of the number migration record.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;2026-11-20 00:00:00&quot;</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The last modification time of the number migration record.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;2026-11-20 00:00:00&quot;</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>id</p>
         * 
         * <strong>example:</strong>
         * <p>90</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The ID of the migration record.</p>
         * 
         * <strong>example:</strong>
         * <p>46</p>
         */
        @NameInMap("RecordId")
        public Long recordId;

        /**
         * <p>The privacy number.</p>
         * 
         * <strong>example:</strong>
         * <p>138XXXXXX</p>
         */
        @NameInMap("SecretNo")
        public String secretNo;

        /**
         * <p>The status of the number migration. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The migration failed.</li>
         * <li><strong>1</strong>: The migration succeeded.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Long status;

        public static QuerySecretTransferDetailsResponseBodyDataList build(java.util.Map<String, ?> map) throws Exception {
            QuerySecretTransferDetailsResponseBodyDataList self = new QuerySecretTransferDetailsResponseBodyDataList();
            return TeaModel.build(map, self);
        }

        public QuerySecretTransferDetailsResponseBodyDataList setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public QuerySecretTransferDetailsResponseBodyDataList setFailReason(String failReason) {
            this.failReason = failReason;
            return this;
        }
        public String getFailReason() {
            return this.failReason;
        }

        public QuerySecretTransferDetailsResponseBodyDataList setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public QuerySecretTransferDetailsResponseBodyDataList setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public QuerySecretTransferDetailsResponseBodyDataList setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public QuerySecretTransferDetailsResponseBodyDataList setRecordId(Long recordId) {
            this.recordId = recordId;
            return this;
        }
        public Long getRecordId() {
            return this.recordId;
        }

        public QuerySecretTransferDetailsResponseBodyDataList setSecretNo(String secretNo) {
            this.secretNo = secretNo;
            return this;
        }
        public String getSecretNo() {
            return this.secretNo;
        }

        public QuerySecretTransferDetailsResponseBodyDataList setStatus(Long status) {
            this.status = status;
            return this;
        }
        public Long getStatus() {
            return this.status;
        }

    }

    public static class QuerySecretTransferDetailsResponseBodyData extends TeaModel {
        /**
         * <p>The key-value pairs of each data item.</p>
         */
        @NameInMap("List")
        public java.util.List<QuerySecretTransferDetailsResponseBodyDataList> list;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNo")
        public Long pageNo;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>87</p>
         */
        @NameInMap("Total")
        public Long total;

        public static QuerySecretTransferDetailsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            QuerySecretTransferDetailsResponseBodyData self = new QuerySecretTransferDetailsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public QuerySecretTransferDetailsResponseBodyData setList(java.util.List<QuerySecretTransferDetailsResponseBodyDataList> list) {
            this.list = list;
            return this;
        }
        public java.util.List<QuerySecretTransferDetailsResponseBodyDataList> getList() {
            return this.list;
        }

        public QuerySecretTransferDetailsResponseBodyData setPageNo(Long pageNo) {
            this.pageNo = pageNo;
            return this;
        }
        public Long getPageNo() {
            return this.pageNo;
        }

        public QuerySecretTransferDetailsResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public QuerySecretTransferDetailsResponseBodyData setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
