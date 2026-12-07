// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class BatchDeleteUserPropertiesRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of custom property values to remove.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Properties")
    public java.util.List<BatchDeleteUserPropertiesRequestProperties> properties;

    /**
     * <p>The list of target users.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Users")
    public java.util.List<BatchDeleteUserPropertiesRequestUsers> users;

    public static BatchDeleteUserPropertiesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteUserPropertiesRequest self = new BatchDeleteUserPropertiesRequest();
        return TeaModel.build(map, self);
    }

    public BatchDeleteUserPropertiesRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public BatchDeleteUserPropertiesRequest setProperties(java.util.List<BatchDeleteUserPropertiesRequestProperties> properties) {
        this.properties = properties;
        return this;
    }
    public java.util.List<BatchDeleteUserPropertiesRequestProperties> getProperties() {
        return this.properties;
    }

    public BatchDeleteUserPropertiesRequest setUsers(java.util.List<BatchDeleteUserPropertiesRequestUsers> users) {
        this.users = users;
        return this;
    }
    public java.util.List<BatchDeleteUserPropertiesRequestUsers> getUsers() {
        return this.users;
    }

    public static class BatchDeleteUserPropertiesRequestProperties extends TeaModel {
        /**
         * <p>The ID of the custom property.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("PropertyId")
        public Long propertyId;

        /**
         * <p>The ID of the custom property value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        @NameInMap("PropertyValueId")
        public Long propertyValueId;

        public static BatchDeleteUserPropertiesRequestProperties build(java.util.Map<String, ?> map) throws Exception {
            BatchDeleteUserPropertiesRequestProperties self = new BatchDeleteUserPropertiesRequestProperties();
            return TeaModel.build(map, self);
        }

        public BatchDeleteUserPropertiesRequestProperties setPropertyId(Long propertyId) {
            this.propertyId = propertyId;
            return this;
        }
        public Long getPropertyId() {
            return this.propertyId;
        }

        public BatchDeleteUserPropertiesRequestProperties setPropertyValueId(Long propertyValueId) {
            this.propertyValueId = propertyValueId;
            return this;
        }
        public Long getPropertyValueId() {
            return this.propertyValueId;
        }

    }

    public static class BatchDeleteUserPropertiesRequestUsers extends TeaModel {
        /**
         * <p>The ID of the user.</p>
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

        public static BatchDeleteUserPropertiesRequestUsers build(java.util.Map<String, ?> map) throws Exception {
            BatchDeleteUserPropertiesRequestUsers self = new BatchDeleteUserPropertiesRequestUsers();
            return TeaModel.build(map, self);
        }

        public BatchDeleteUserPropertiesRequestUsers setUserId(Long userId) {
            this.userId = userId;
            return this;
        }
        public Long getUserId() {
            return this.userId;
        }

        public BatchDeleteUserPropertiesRequestUsers setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

}
