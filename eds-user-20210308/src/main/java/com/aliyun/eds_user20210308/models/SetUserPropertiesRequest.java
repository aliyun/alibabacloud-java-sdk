// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class SetUserPropertiesRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of custom user properties to set.</p>
     */
    @NameInMap("Properties")
    public java.util.List<SetUserPropertiesRequestProperties> properties;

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

    public static SetUserPropertiesRequest build(java.util.Map<String, ?> map) throws Exception {
        SetUserPropertiesRequest self = new SetUserPropertiesRequest();
        return TeaModel.build(map, self);
    }

    public SetUserPropertiesRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public SetUserPropertiesRequest setProperties(java.util.List<SetUserPropertiesRequestProperties> properties) {
        this.properties = properties;
        return this;
    }
    public java.util.List<SetUserPropertiesRequestProperties> getProperties() {
        return this.properties;
    }

    public SetUserPropertiesRequest setUserId(Long userId) {
        this.userId = userId;
        return this;
    }
    public Long getUserId() {
        return this.userId;
    }

    public SetUserPropertiesRequest setUserName(String userName) {
        this.userName = userName;
        return this;
    }
    public String getUserName() {
        return this.userName;
    }

    public static class SetUserPropertiesRequestProperties extends TeaModel {
        /**
         * <p>The name of the custom user property.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("PropertyKey")
        public String propertyKey;

        /**
         * <p>The value of the custom user property.</p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        @NameInMap("PropertyValue")
        public String propertyValue;

        public static SetUserPropertiesRequestProperties build(java.util.Map<String, ?> map) throws Exception {
            SetUserPropertiesRequestProperties self = new SetUserPropertiesRequestProperties();
            return TeaModel.build(map, self);
        }

        public SetUserPropertiesRequestProperties setPropertyKey(String propertyKey) {
            this.propertyKey = propertyKey;
            return this;
        }
        public String getPropertyKey() {
            return this.propertyKey;
        }

        public SetUserPropertiesRequestProperties setPropertyValue(String propertyValue) {
            this.propertyValue = propertyValue;
            return this;
        }
        public String getPropertyValue() {
            return this.propertyValue;
        }

    }

}
