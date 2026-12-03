// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.iacservice20210806.models;

import com.aliyun.tea.*;

public class UpdateParameterSetAttributeRequest extends TeaModel {
    /**
     * <p>The description of the parameter set. The maximum length is 1,024 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>This is parameterSet</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the parameter set. The maximum length is 128 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>demo</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The list of parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;,&quot;vpcId&quot;:&quot;vpc-bp145sc90s26q0qbkfb6i&quot;,&quot;functionName&quot;:&quot;filemgr-cn-hangzhou-063fd4aead&quot;,&quot;mountPointsServerAddr&quot;:&quot;063fd4aead-dex50.cn-hangzhou.nas.aliyuncs.com&quot;}</p>
     */
    @NameInMap("parameters")
    public java.util.List<UpdateParameterSetAttributeRequestParameters> parameters;

    public static UpdateParameterSetAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateParameterSetAttributeRequest self = new UpdateParameterSetAttributeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateParameterSetAttributeRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateParameterSetAttributeRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateParameterSetAttributeRequest setParameters(java.util.List<UpdateParameterSetAttributeRequestParameters> parameters) {
        this.parameters = parameters;
        return this;
    }
    public java.util.List<UpdateParameterSetAttributeRequestParameters> getParameters() {
        return this.parameters;
    }

    public static class UpdateParameterSetAttributeRequestParameters extends TeaModel {
        /**
         * <p>The description of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace api monitor update test</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The name of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>region</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Specifies whether the parameter is a secret parameter. Secret parameters are hidden in API responses and the console, and are stored in an encrypted manner.</p>
         */
        @NameInMap("secret")
        public Boolean secret;

        /**
         * <p>The status of the parameter. Valid values:</p>
         * <ul>
         * <li>HAS_VALUE: A specific value is defined. This is the default value.</li>
         * <li>EXPLICIT_NULL: The value is explicitly set to null.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HAS_VALUE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The type of the parameter. Valid values: string, number, bool, map(string), and list(string).</p>
         * 
         * <strong>example:</strong>
         * <p>string</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The value of the parameter. For complex types, use a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-zhangjiakou</p>
         */
        @NameInMap("value")
        public String value;

        public static UpdateParameterSetAttributeRequestParameters build(java.util.Map<String, ?> map) throws Exception {
            UpdateParameterSetAttributeRequestParameters self = new UpdateParameterSetAttributeRequestParameters();
            return TeaModel.build(map, self);
        }

        public UpdateParameterSetAttributeRequestParameters setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateParameterSetAttributeRequestParameters setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateParameterSetAttributeRequestParameters setSecret(Boolean secret) {
            this.secret = secret;
            return this;
        }
        public Boolean getSecret() {
            return this.secret;
        }

        public UpdateParameterSetAttributeRequestParameters setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateParameterSetAttributeRequestParameters setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateParameterSetAttributeRequestParameters setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
