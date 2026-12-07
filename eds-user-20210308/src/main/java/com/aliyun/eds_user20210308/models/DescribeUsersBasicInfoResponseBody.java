// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeUsersBasicInfoResponseBody extends TeaModel {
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
    @NameInMap("Users")
    public java.util.List<DescribeUsersBasicInfoResponseBodyUsers> users;

    public static DescribeUsersBasicInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeUsersBasicInfoResponseBody self = new DescribeUsersBasicInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeUsersBasicInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeUsersBasicInfoResponseBody setUsers(java.util.List<DescribeUsersBasicInfoResponseBodyUsers> users) {
        this.users = users;
        return this;
    }
    public java.util.List<DescribeUsersBasicInfoResponseBodyUsers> getUsers() {
        return this.users;
    }

    public static class DescribeUsersBasicInfoResponseBodyUsers extends TeaModel {
        /**
         * <p>The email address of the user.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:username@example.com">username@example.com</a></p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The username.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        @NameInMap("EndUserId")
        public String endUserId;

        /**
         * <p>The nickname of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("NickName")
        public String nickName;

        /**
         * <p>The mobile phone number of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>1381111****</p>
         */
        @NameInMap("Phone")
        public String phone;

        /**
         * <p>The status of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Status")
        public Integer status;

        /**
         * <p>The globally unique ID of the account in Wuying.</p>
         * 
         * <strong>example:</strong>
         * <p>41fd1254d8f7****</p>
         */
        @NameInMap("WyId")
        public String wyId;

        public static DescribeUsersBasicInfoResponseBodyUsers build(java.util.Map<String, ?> map) throws Exception {
            DescribeUsersBasicInfoResponseBodyUsers self = new DescribeUsersBasicInfoResponseBodyUsers();
            return TeaModel.build(map, self);
        }

        public DescribeUsersBasicInfoResponseBodyUsers setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public DescribeUsersBasicInfoResponseBodyUsers setEndUserId(String endUserId) {
            this.endUserId = endUserId;
            return this;
        }
        public String getEndUserId() {
            return this.endUserId;
        }

        public DescribeUsersBasicInfoResponseBodyUsers setNickName(String nickName) {
            this.nickName = nickName;
            return this;
        }
        public String getNickName() {
            return this.nickName;
        }

        public DescribeUsersBasicInfoResponseBodyUsers setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public String getPhone() {
            return this.phone;
        }

        public DescribeUsersBasicInfoResponseBodyUsers setStatus(Integer status) {
            this.status = status;
            return this;
        }
        public Integer getStatus() {
            return this.status;
        }

        public DescribeUsersBasicInfoResponseBodyUsers setWyId(String wyId) {
            this.wyId = wyId;
            return this;
        }
        public String getWyId() {
            return this.wyId;
        }

    }

}
