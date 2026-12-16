// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class IdentifyCredential extends TeaModel {
    /**
     * <p>The data source.</p>
     */
    @NameInMap("DataSource")
    public IdentifyCredentialDataSource dataSource;

    /**
     * <p>The ID of the workspace. This parameter is optional.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>The DataWorks user ID (baseId) of the target user. This parameter is required when you create an identity credential. To configure a credential for a workspace member, call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListProjectMembers">ListProjectMembers</a> operation and obtain the ID of the target member from PagingInfo.ProjectMembers[].UserId. If UserType is set to Role, prefix the role ID with ROLE_.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("UserId")
    public String userId;

    /**
     * <p>The user type. Valid values:</p>
     * <ul>
     * <li>PrimaryAccount: Alibaba Cloud account.</li>
     * <li>SubAccount: RAM user.</li>
     * <li>Role: Role.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SubAccount</p>
     */
    @NameInMap("UserType")
    public String userType;

    public static IdentifyCredential build(java.util.Map<String, ?> map) throws Exception {
        IdentifyCredential self = new IdentifyCredential();
        return TeaModel.build(map, self);
    }

    public IdentifyCredential setDataSource(IdentifyCredentialDataSource dataSource) {
        this.dataSource = dataSource;
        return this;
    }
    public IdentifyCredentialDataSource getDataSource() {
        return this.dataSource;
    }

    public IdentifyCredential setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public IdentifyCredential setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public IdentifyCredential setUserType(String userType) {
        this.userType = userType;
        return this;
    }
    public String getUserType() {
        return this.userType;
    }

    public static class IdentifyCredentialDataSource extends TeaModel {
        /**
         * <p>The ID of the data source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>710007423244</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The name of the data source instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-2zez82ho69yex7s7g</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The password of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>ExamplePass***2026</p>
         */
        @NameInMap("Password")
        public String password;

        /**
         * <p>The data source user type. Valid values:</p>
         * <ul>
         * <li>Admin</li>
         * <li>RegularUser</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RegularUser</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>The data source type. Valid values:</p>
         * <ul>
         * <li>hive</li>
         * <li>lindorm_for_engine</li>
         * <li>starrocks</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>starrocks</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The username of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>tom</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static IdentifyCredentialDataSource build(java.util.Map<String, ?> map) throws Exception {
            IdentifyCredentialDataSource self = new IdentifyCredentialDataSource();
            return TeaModel.build(map, self);
        }

        public IdentifyCredentialDataSource setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public IdentifyCredentialDataSource setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public IdentifyCredentialDataSource setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public IdentifyCredentialDataSource setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public IdentifyCredentialDataSource setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public IdentifyCredentialDataSource setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

}
