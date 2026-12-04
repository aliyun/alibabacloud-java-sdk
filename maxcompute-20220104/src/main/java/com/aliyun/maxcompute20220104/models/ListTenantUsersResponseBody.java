// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListTenantUsersResponseBody extends TeaModel {
    /**
     * <p>The list of tenant users.</p>
     */
    @NameInMap("data")
    public ListTenantUsersResponseBodyData data;

    /**
     * <p>The unique identifier of the API request. Provide this identifier when troubleshooting API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>0be3e0aa16667684362147582e038f</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListTenantUsersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTenantUsersResponseBody self = new ListTenantUsersResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTenantUsersResponseBody setData(ListTenantUsersResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTenantUsersResponseBodyData getData() {
        return this.data;
    }

    public ListTenantUsersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTenantUsersResponseBodyDataUsers extends TeaModel {
        /**
         * <p>The account ID of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123457</p>
         */
        @NameInMap("accountId")
        public String accountId;

        /**
         * <p>The full account name used in MaxCompute.</p>
         * 
         * <strong>example:</strong>
         * <p>RAM$<a href="mailto:example-owner@example.com">example-owner@example.com</a>:analyst</p>
         */
        @NameInMap("accountName")
        public String accountName;

        /**
         * <p>The account type, which is determined by the prefix before the first dollar sign in the account name.</p>
         * 
         * <strong>example:</strong>
         * <p>RAM</p>
         */
        @NameInMap("accountType")
        public String accountType;

        /**
         * <p>The display name of the user in the console.</p>
         * 
         * <strong>example:</strong>
         * <p>analyst</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The list of tenant role names granted to the user.</p>
         */
        @NameInMap("roles")
        public java.util.List<String> roles;

        /**
         * <p>The MaxCompute tenant ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        public static ListTenantUsersResponseBodyDataUsers build(java.util.Map<String, ?> map) throws Exception {
            ListTenantUsersResponseBodyDataUsers self = new ListTenantUsersResponseBodyDataUsers();
            return TeaModel.build(map, self);
        }

        public ListTenantUsersResponseBodyDataUsers setAccountId(String accountId) {
            this.accountId = accountId;
            return this;
        }
        public String getAccountId() {
            return this.accountId;
        }

        public ListTenantUsersResponseBodyDataUsers setAccountName(String accountName) {
            this.accountName = accountName;
            return this;
        }
        public String getAccountName() {
            return this.accountName;
        }

        public ListTenantUsersResponseBodyDataUsers setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public ListTenantUsersResponseBodyDataUsers setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListTenantUsersResponseBodyDataUsers setRoles(java.util.List<String> roles) {
            this.roles = roles;
            return this;
        }
        public java.util.List<String> getRoles() {
            return this.roles;
        }

        public ListTenantUsersResponseBodyDataUsers setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

    }

    public static class ListTenantUsersResponseBodyData extends TeaModel {
        /**
         * <p>The users and roles in the tenant.</p>
         */
        @NameInMap("users")
        public java.util.List<ListTenantUsersResponseBodyDataUsers> users;

        public static ListTenantUsersResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTenantUsersResponseBodyData self = new ListTenantUsersResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTenantUsersResponseBodyData setUsers(java.util.List<ListTenantUsersResponseBodyDataUsers> users) {
            this.users = users;
            return this;
        }
        public java.util.List<ListTenantUsersResponseBodyDataUsers> getUsers() {
            return this.users;
        }

    }

}
