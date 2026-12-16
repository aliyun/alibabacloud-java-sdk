// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quickbi_public20220101.models;

import com.aliyun.tea.*;

public class QueryUserCreditUsageResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>DC4E1E63-B337-44F8-8C22-6F00DF67E2C3</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The actual result returned by the service.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Result")
    public QueryUserCreditUsageResponseBodyResult result;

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

    public static QueryUserCreditUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        QueryUserCreditUsageResponseBody self = new QueryUserCreditUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public QueryUserCreditUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public QueryUserCreditUsageResponseBody setResult(QueryUserCreditUsageResponseBodyResult result) {
        this.result = result;
        return this;
    }
    public QueryUserCreditUsageResponseBodyResult getResult() {
        return this.result;
    }

    public QueryUserCreditUsageResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class QueryUserCreditUsageResponseBodyResultRecords extends TeaModel {
        /**
         * <p>The current consumption progress, represented as a decimal ratio without a cap. If a limit exists, the value is the used credit divided by the limit, rounded to four decimal places. If there is no limit, the value is null. If the account is locked, the value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("ConsumeProgress")
        public Double consumeProgress;

        /**
         * <p>The current effective credit consumption limit for the user. Valid values:</p>
         * <ul>
         * <li>null: No limit.</li>
         * <li>0: Locked (consumption is prohibited).</li>
         * <li>Greater than 0: The specific limit value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("CreditLimit")
        public Double creditLimit;

        /**
         * <p>The username, which is the nickname of the organization member.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Nick")
        public String nick;

        /**
         * <p>The remaining available credit within the current usage cycle. If there is no limit, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("RemainingCredit")
        public Double remainingCredit;

        /**
         * <p>The credit actually consumed within the current usage cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("UsedCredit")
        public Double usedCredit;

        /**
         * <p>The Quick BI user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>asdasf</p>
         */
        @NameInMap("UserId")
        public String userId;

        /**
         * <p>The user account name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("YunAccount")
        public String yunAccount;

        public static QueryUserCreditUsageResponseBodyResultRecords build(java.util.Map<String, ?> map) throws Exception {
            QueryUserCreditUsageResponseBodyResultRecords self = new QueryUserCreditUsageResponseBodyResultRecords();
            return TeaModel.build(map, self);
        }

        public QueryUserCreditUsageResponseBodyResultRecords setConsumeProgress(Double consumeProgress) {
            this.consumeProgress = consumeProgress;
            return this;
        }
        public Double getConsumeProgress() {
            return this.consumeProgress;
        }

        public QueryUserCreditUsageResponseBodyResultRecords setCreditLimit(Double creditLimit) {
            this.creditLimit = creditLimit;
            return this;
        }
        public Double getCreditLimit() {
            return this.creditLimit;
        }

        public QueryUserCreditUsageResponseBodyResultRecords setNick(String nick) {
            this.nick = nick;
            return this;
        }
        public String getNick() {
            return this.nick;
        }

        public QueryUserCreditUsageResponseBodyResultRecords setRemainingCredit(Double remainingCredit) {
            this.remainingCredit = remainingCredit;
            return this;
        }
        public Double getRemainingCredit() {
            return this.remainingCredit;
        }

        public QueryUserCreditUsageResponseBodyResultRecords setUsedCredit(Double usedCredit) {
            this.usedCredit = usedCredit;
            return this;
        }
        public Double getUsedCredit() {
            return this.usedCredit;
        }

        public QueryUserCreditUsageResponseBodyResultRecords setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public QueryUserCreditUsageResponseBodyResultRecords setYunAccount(String yunAccount) {
            this.yunAccount = yunAccount;
            return this;
        }
        public String getYunAccount() {
            return this.yunAccount;
        }

    }

    public static class QueryUserCreditUsageResponseBodyResult extends TeaModel {
        /**
         * <p>Indicates whether more pages exist.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNum")
        public Integer pageNum;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The list of credit usage details for members on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>[]</p>
         */
        @NameInMap("Records")
        public java.util.List<QueryUserCreditUsageResponseBodyResultRecords> records;

        /**
         * <p>The total number of members that meet the filter conditions. If no valid credit cycle pool exists, 0 is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>492</p>
         */
        @NameInMap("Total")
        public Long total;

        public static QueryUserCreditUsageResponseBodyResult build(java.util.Map<String, ?> map) throws Exception {
            QueryUserCreditUsageResponseBodyResult self = new QueryUserCreditUsageResponseBodyResult();
            return TeaModel.build(map, self);
        }

        public QueryUserCreditUsageResponseBodyResult setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public QueryUserCreditUsageResponseBodyResult setPageNum(Integer pageNum) {
            this.pageNum = pageNum;
            return this;
        }
        public Integer getPageNum() {
            return this.pageNum;
        }

        public QueryUserCreditUsageResponseBodyResult setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public QueryUserCreditUsageResponseBodyResult setRecords(java.util.List<QueryUserCreditUsageResponseBodyResultRecords> records) {
            this.records = records;
            return this;
        }
        public java.util.List<QueryUserCreditUsageResponseBodyResultRecords> getRecords() {
            return this.records;
        }

        public QueryUserCreditUsageResponseBodyResult setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

    }

}
