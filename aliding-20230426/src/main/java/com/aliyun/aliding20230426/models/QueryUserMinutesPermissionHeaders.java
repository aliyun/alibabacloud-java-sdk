// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aliding20230426.models;

import com.aliyun.tea.*;

public class QueryUserMinutesPermissionHeaders extends TeaModel {
    @NameInMap("commonHeaders")
    public java.util.Map<String, String> commonHeaders;

    @NameInMap("AccountContext")
    public QueryUserMinutesPermissionHeadersAccountContext accountContext;

    public static QueryUserMinutesPermissionHeaders build(java.util.Map<String, ?> map) throws Exception {
        QueryUserMinutesPermissionHeaders self = new QueryUserMinutesPermissionHeaders();
        return TeaModel.build(map, self);
    }

    public QueryUserMinutesPermissionHeaders setCommonHeaders(java.util.Map<String, String> commonHeaders) {
        this.commonHeaders = commonHeaders;
        return this;
    }
    public java.util.Map<String, String> getCommonHeaders() {
        return this.commonHeaders;
    }

    public QueryUserMinutesPermissionHeaders setAccountContext(QueryUserMinutesPermissionHeadersAccountContext accountContext) {
        this.accountContext = accountContext;
        return this;
    }
    public QueryUserMinutesPermissionHeadersAccountContext getAccountContext() {
        return this.accountContext;
    }

    public static class QueryUserMinutesPermissionHeadersAccountContext extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>012345</p>
         */
        @NameInMap("accountId")
        public String accountId;

        public static QueryUserMinutesPermissionHeadersAccountContext build(java.util.Map<String, ?> map) throws Exception {
            QueryUserMinutesPermissionHeadersAccountContext self = new QueryUserMinutesPermissionHeadersAccountContext();
            return TeaModel.build(map, self);
        }

        public QueryUserMinutesPermissionHeadersAccountContext setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

    }

}
