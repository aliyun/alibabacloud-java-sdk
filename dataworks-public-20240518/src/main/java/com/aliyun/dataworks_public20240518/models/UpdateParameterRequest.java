// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateParameterRequest extends TeaModel {
    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a test parameter</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the parameter to be updated. You can obtain the ID from the <code>PagingInfo.Parameters[].Id</code> field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListParameters">ListParameters</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The account ID of the owner.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The property configurations of the parameter values to be updated. You can omit this parameter if you only update the owner or description. If you specify <code>Prod</code>, the value cannot be empty. If the same environment is specified multiple times, the last item is used.</p>
     */
    @NameInMap("Properties")
    public java.util.List<UpdateParameterRequestProperties> properties;

    public static UpdateParameterRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateParameterRequest self = new UpdateParameterRequest();
        return TeaModel.build(map, self);
    }

    public UpdateParameterRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateParameterRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateParameterRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public UpdateParameterRequest setProperties(java.util.List<UpdateParameterRequestProperties> properties) {
        this.properties = properties;
        return this;
    }
    public java.util.List<UpdateParameterRequestProperties> getProperties() {
        return this.properties;
    }

    public static class UpdateParameterRequestProperties extends TeaModel {
        /**
         * <p>The project environment.</p>
         * <ul>
         * <li>Prod: Production.</li>
         * <li>Dev: Development.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Prod</p>
         */
        @NameInMap("EnvType")
        public String envType;

        /**
         * <p>The parameter value.</p>
         * 
         * <strong>example:</strong>
         * <p>value123</p>
         */
        @NameInMap("Value")
        public String value;

        public static UpdateParameterRequestProperties build(java.util.Map<String, ?> map) throws Exception {
            UpdateParameterRequestProperties self = new UpdateParameterRequestProperties();
            return TeaModel.build(map, self);
        }

        public UpdateParameterRequestProperties setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public UpdateParameterRequestProperties setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
