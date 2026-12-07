// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeUsersBasicInfoByWyIdResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of basic user information.</p>
     */
    @NameInMap("UsersBasicInfo")
    public java.util.List<DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo> usersBasicInfo;

    public static DescribeUsersBasicInfoByWyIdResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeUsersBasicInfoByWyIdResponseBody self = new DescribeUsersBasicInfoByWyIdResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeUsersBasicInfoByWyIdResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeUsersBasicInfoByWyIdResponseBody setUsersBasicInfo(java.util.List<DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo> usersBasicInfo) {
        this.usersBasicInfo = usersBasicInfo;
        return this;
    }
    public java.util.List<DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo> getUsersBasicInfo() {
        return this.usersBasicInfo;
    }

    public static class DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo extends TeaModel {
        /**
         * <p>The account type of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Simple</p>
         */
        @NameInMap("AccountType")
        public String accountType;

        /**
         * <p>The Alibaba Cloud account ID to which the account belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>176839936483****</p>
         */
        @NameInMap("AliUid")
        public Long aliUid;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>ad.example.com</p>
         */
        @NameInMap("DomainName")
        public String domainName;

        /**
         * <p>The username of the Wuying account.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The globally unique ID of the Wuying account.</p>
         * 
         * <strong>example:</strong>
         * <p>41fd1254d8f7****</p>
         */
        @NameInMap("WyId")
        public String wyId;

        public static DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo self = new DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo();
            return TeaModel.build(map, self);
        }

        public DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo setAliUid(Long aliUid) {
            this.aliUid = aliUid;
            return this;
        }
        public Long getAliUid() {
            return this.aliUid;
        }

        public DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo setDomainName(String domainName) {
            this.domainName = domainName;
            return this;
        }
        public String getDomainName() {
            return this.domainName;
        }

        public DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public DescribeUsersBasicInfoByWyIdResponseBodyUsersBasicInfo setWyId(String wyId) {
            this.wyId = wyId;
            return this;
        }
        public String getWyId() {
            return this.wyId;
        }

    }

}
