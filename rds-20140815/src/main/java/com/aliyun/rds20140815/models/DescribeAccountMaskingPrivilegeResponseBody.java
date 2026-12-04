// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeAccountMaskingPrivilegeResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public DescribeAccountMaskingPrivilegeResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D0073A98-52F1-3075-8256-394**********</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeAccountMaskingPrivilegeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeAccountMaskingPrivilegeResponseBody self = new DescribeAccountMaskingPrivilegeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeAccountMaskingPrivilegeResponseBody setData(DescribeAccountMaskingPrivilegeResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeAccountMaskingPrivilegeResponseBodyData getData() {
        return this.data;
    }

    public DescribeAccountMaskingPrivilegeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege extends TeaModel {
        /**
         * <p>The expiration time of the permission, in UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-22T02:01:20Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>The permission type. A value of restrictedAccess indicates restricted access, which requires data masking.</p>
         * 
         * <strong>example:</strong>
         * <p>restrictedAccess</p>
         */
        @NameInMap("Privilege")
        public String privilege;

        /**
         * <p>The name of the account.</p>
         * 
         * <strong>example:</strong>
         * <p>rds</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege build(java.util.Map<String, ?> map) throws Exception {
            DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege self = new DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege();
            return TeaModel.build(map, self);
        }

        public DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege setPrivilege(String privilege) {
            this.privilege = privilege;
            return this;
        }
        public String getPrivilege() {
            return this.privilege;
        }

        public DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class DescribeAccountMaskingPrivilegeResponseBodyData extends TeaModel {
        /**
         * <p>The list of encryption or data masking permissions for the user.</p>
         */
        @NameInMap("UserPrivilege")
        public java.util.List<DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege> userPrivilege;

        public static DescribeAccountMaskingPrivilegeResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeAccountMaskingPrivilegeResponseBodyData self = new DescribeAccountMaskingPrivilegeResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeAccountMaskingPrivilegeResponseBodyData setUserPrivilege(java.util.List<DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege> userPrivilege) {
            this.userPrivilege = userPrivilege;
            return this;
        }
        public java.util.List<DescribeAccountMaskingPrivilegeResponseBodyDataUserPrivilege> getUserPrivilege() {
            return this.userPrivilege;
        }

    }

}
