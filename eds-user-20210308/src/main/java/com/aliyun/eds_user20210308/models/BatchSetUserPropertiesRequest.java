// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class BatchSetUserPropertiesRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of custom user properties to set.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Properties")
    public java.util.List<BatchSetUserPropertiesRequestProperties> properties;

    /**
     * <p>The list of target users.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Users")
    public java.util.List<BatchSetUserPropertiesRequestUsers> users;

    public static BatchSetUserPropertiesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchSetUserPropertiesRequest self = new BatchSetUserPropertiesRequest();
        return TeaModel.build(map, self);
    }

    public BatchSetUserPropertiesRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public BatchSetUserPropertiesRequest setProperties(java.util.List<BatchSetUserPropertiesRequestProperties> properties) {
        this.properties = properties;
        return this;
    }
    public java.util.List<BatchSetUserPropertiesRequestProperties> getProperties() {
        return this.properties;
    }

    public BatchSetUserPropertiesRequest setUsers(java.util.List<BatchSetUserPropertiesRequestUsers> users) {
        this.users = users;
        return this;
    }
    public java.util.List<BatchSetUserPropertiesRequestUsers> getUsers() {
        return this.users;
    }

    public static class BatchSetUserPropertiesRequestProperties extends TeaModel {
        /**
         * <p>The name of the custom user property.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("PropertyKey")
        public String propertyKey;

        /**
         * <p>The value of the custom user property.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        @NameInMap("PropertyValue")
        public String propertyValue;

        public static BatchSetUserPropertiesRequestProperties build(java.util.Map<String, ?> map) throws Exception {
            BatchSetUserPropertiesRequestProperties self = new BatchSetUserPropertiesRequestProperties();
            return TeaModel.build(map, self);
        }

        public BatchSetUserPropertiesRequestProperties setPropertyKey(String propertyKey) {
            this.propertyKey = propertyKey;
            return this;
        }
        public String getPropertyKey() {
            return this.propertyKey;
        }

        public BatchSetUserPropertiesRequestProperties setPropertyValue(String propertyValue) {
            this.propertyValue = propertyValue;
            return this;
        }
        public String getPropertyValue() {
            return this.propertyValue;
        }

    }

    public static class BatchSetUserPropertiesRequestUsers extends TeaModel {
        /**
         * <p>The user ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>111****</p>
         */
        @NameInMap("UserId")
        public Long userId;

        /**
         * <p>The username.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        @NameInMap("UserName")
        public String userName;

        public static BatchSetUserPropertiesRequestUsers build(java.util.Map<String, ?> map) throws Exception {
            BatchSetUserPropertiesRequestUsers self = new BatchSetUserPropertiesRequestUsers();
            return TeaModel.build(map, self);
        }

        public BatchSetUserPropertiesRequestUsers setUserId(Long userId) {
            this.userId = userId;
            return this;
        }
        public Long getUserId() {
            return this.userId;
        }

        public BatchSetUserPropertiesRequestUsers setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

}
