// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ListGatewayFeaturesResponseBody extends TeaModel {
    /**
     * <p>The response status code. A value of Ok indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data, which contains the list of feature parameter configurations for the gateway.</p>
     */
    @NameInMap("data")
    public ListGatewayFeaturesResponseBodyData data;

    /**
     * <p>The response message, which describes the result of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID, which is used to track the API call.</p>
     * 
     * <strong>example:</strong>
     * <p>393E2630-DBE7-5221-AB35-9E740675491A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListGatewayFeaturesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGatewayFeaturesResponseBody self = new ListGatewayFeaturesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGatewayFeaturesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListGatewayFeaturesResponseBody setData(ListGatewayFeaturesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListGatewayFeaturesResponseBodyData getData() {
        return this.data;
    }

    public ListGatewayFeaturesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListGatewayFeaturesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGatewayFeaturesResponseBodyDataItemsConstraints extends TeaModel {
        /**
         * <p>The maximum size limit for a single body collection, in bytes. This field is returned based on the managed mode of the gateway deployment cluster and is returned only for log-request-response.</p>
         * 
         * <strong>example:</strong>
         * <p>5120</p>
         */
        @NameInMap("bodyMaxSizeLimit")
        public Integer bodyMaxSizeLimit;

        public static ListGatewayFeaturesResponseBodyDataItemsConstraints build(java.util.Map<String, ?> map) throws Exception {
            ListGatewayFeaturesResponseBodyDataItemsConstraints self = new ListGatewayFeaturesResponseBodyDataItemsConstraints();
            return TeaModel.build(map, self);
        }

        public ListGatewayFeaturesResponseBodyDataItemsConstraints setBodyMaxSizeLimit(Integer bodyMaxSizeLimit) {
            this.bodyMaxSizeLimit = bodyMaxSizeLimit;
            return this;
        }
        public Integer getBodyMaxSizeLimit() {
            return this.bodyMaxSizeLimit;
        }

    }

    public static class ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions extends TeaModel {
        /**
         * <p>The value passed for the option, which is the actual submitted value.</p>
         * 
         * <strong>example:</strong>
         * <p>KEEP_UNCHANGED</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The display name of the option.</p>
         * 
         * <strong>example:</strong>
         * <p>Keep unchanged</p>
         */
        @NameInMap("label")
        public String label;

        public static ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions build(java.util.Map<String, ?> map) throws Exception {
            ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions self = new ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions();
            return TeaModel.build(map, self);
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

    }

    public static class ListGatewayFeaturesResponseBodyDataItemsDefinition extends TeaModel {
        /**
         * <p>The default value of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;true&quot;</p>
         */
        @NameInMap("defaultValue")
        public String defaultValue;

        /**
         * <p>The functional description of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>Applies to requests and responses. Enabling gzip compresses requests and responses, which reduces gateway traffic but increases gateway CPU consumption</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the parameter, such as EnableGzip.</p>
         * 
         * <strong>example:</strong>
         * <p>EnableGzip</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The parameter group. Valid values:</p>
         * <ul>
         * <li>Telemetry: Observability parameters.</li>
         * <li>Engine: Engine parameters.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Engine</p>
         */
        @NameInMap("group")
        public String group;

        /**
         * <p>The input type of the parameter. Valid values:</p>
         * <ul>
         * <li>Trigger: Switch.</li>
         * <li>Input: Text input.</li>
         * <li>SingleSelect: Single selection.</li>
         * <li>MultiSelect: Multiple selection.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Trigger</p>
         */
        @NameInMap("inputType")
        public String inputType;

        /**
         * <p>The maximum length supported for the parameter value. This field is valid only when the value type is string.</p>
         * 
         * <strong>example:</strong>
         * <p>64</p>
         */
        @NameInMap("maxLength")
        public Integer maxLength;

        /**
         * <p>The maximum value supported for the parameter. This field is valid only when the value type is int32, int64, or float.</p>
         * 
         * <strong>example:</strong>
         * <p>65535</p>
         */
        @NameInMap("maxValue")
        public String maxValue;

        /**
         * <p>The minimum length supported for the parameter value. This field is valid only when the value type is string.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("minLength")
        public Integer minLength;

        /**
         * <p>The minimum value supported for the parameter. This field is valid only when the value type is int32, int64, or float.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("minValue")
        public String minValue;

        /**
         * <p>The name of the parameter, such as enable-gzip.</p>
         * 
         * <strong>example:</strong>
         * <p>enable-gzip</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Specifies whether the parameter is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        /**
         * <p>The regular expression that the parameter value must match. This field is valid only when the value type is string.</p>
         * 
         * <strong>example:</strong>
         * <p>[a-z].*</p>
         */
        @NameInMap("regex")
        public String regex;

        /**
         * <p>The list of supported options for the parameter value.</p>
         */
        @NameInMap("valueOptions")
        public java.util.List<ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions> valueOptions;

        /**
         * <p>The supported types of the parameter value. Valid values:</p>
         * <ul>
         * <li>bool: Boolean.</li>
         * <li>string: String.</li>
         * <li>int32: 32-bit integer.</li>
         * <li>int64: 64-bit integer.</li>
         * <li>json: JSON format.</li>
         * <li>array: JSON array format.</li>
         * <li>float: Floating-point number.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>bool</p>
         */
        @NameInMap("valueType")
        public String valueType;

        /**
         * <p>The unit of the parameter value, such as byte.</p>
         * 
         * <strong>example:</strong>
         * <p>byte</p>
         */
        @NameInMap("valueUnit")
        public String valueUnit;

        public static ListGatewayFeaturesResponseBodyDataItemsDefinition build(java.util.Map<String, ?> map) throws Exception {
            ListGatewayFeaturesResponseBodyDataItemsDefinition self = new ListGatewayFeaturesResponseBodyDataItemsDefinition();
            return TeaModel.build(map, self);
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setGroup(String group) {
            this.group = group;
            return this;
        }
        public String getGroup() {
            return this.group;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setInputType(String inputType) {
            this.inputType = inputType;
            return this;
        }
        public String getInputType() {
            return this.inputType;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setMaxLength(Integer maxLength) {
            this.maxLength = maxLength;
            return this;
        }
        public Integer getMaxLength() {
            return this.maxLength;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setMaxValue(String maxValue) {
            this.maxValue = maxValue;
            return this;
        }
        public String getMaxValue() {
            return this.maxValue;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setMinLength(Integer minLength) {
            this.minLength = minLength;
            return this;
        }
        public Integer getMinLength() {
            return this.minLength;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setMinValue(String minValue) {
            this.minValue = minValue;
            return this;
        }
        public String getMinValue() {
            return this.minValue;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setRegex(String regex) {
            this.regex = regex;
            return this;
        }
        public String getRegex() {
            return this.regex;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setValueOptions(java.util.List<ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions> valueOptions) {
            this.valueOptions = valueOptions;
            return this;
        }
        public java.util.List<ListGatewayFeaturesResponseBodyDataItemsDefinitionValueOptions> getValueOptions() {
            return this.valueOptions;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setValueType(String valueType) {
            this.valueType = valueType;
            return this;
        }
        public String getValueType() {
            return this.valueType;
        }

        public ListGatewayFeaturesResponseBodyDataItemsDefinition setValueUnit(String valueUnit) {
            this.valueUnit = valueUnit;
            return this;
        }
        public String getValueUnit() {
            return this.valueUnit;
        }

    }

    public static class ListGatewayFeaturesResponseBodyDataItems extends TeaModel {
        /**
         * <p>The runtime constraints calculated based on the current gateway deployment mode. This field is returned only for specific features.</p>
         */
        @NameInMap("constraints")
        public ListGatewayFeaturesResponseBodyDataItemsConstraints constraints;

        /**
         * <p>The definition of the feature parameter, including the name, type, and value constraints.</p>
         */
        @NameInMap("definition")
        public ListGatewayFeaturesResponseBodyDataItemsDefinition definition;

        /**
         * <p>The current configuration value of the parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;true&quot;</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>The current value state. This field is returned only for the client address preservation parameter of a managed Internet-facing NLB. A value of Determined indicates that the value is true or false. A value of Undetermined indicates that the value is undetermined and omitted, and the existing configuration is retained. This field is omitted for other parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>Determined</p>
         */
        @NameInMap("valueState")
        public String valueState;

        public static ListGatewayFeaturesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListGatewayFeaturesResponseBodyDataItems self = new ListGatewayFeaturesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListGatewayFeaturesResponseBodyDataItems setConstraints(ListGatewayFeaturesResponseBodyDataItemsConstraints constraints) {
            this.constraints = constraints;
            return this;
        }
        public ListGatewayFeaturesResponseBodyDataItemsConstraints getConstraints() {
            return this.constraints;
        }

        public ListGatewayFeaturesResponseBodyDataItems setDefinition(ListGatewayFeaturesResponseBodyDataItemsDefinition definition) {
            this.definition = definition;
            return this;
        }
        public ListGatewayFeaturesResponseBodyDataItemsDefinition getDefinition() {
            return this.definition;
        }

        public ListGatewayFeaturesResponseBodyDataItems setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public ListGatewayFeaturesResponseBodyDataItems setValueState(String valueState) {
            this.valueState = valueState;
            return this;
        }
        public String getValueState() {
            return this.valueState;
        }

    }

    public static class ListGatewayFeaturesResponseBodyData extends TeaModel {
        /**
         * <p>The list of feature parameter configurations for the gateway.</p>
         */
        @NameInMap("items")
        public java.util.List<ListGatewayFeaturesResponseBodyDataItems> items;

        public static ListGatewayFeaturesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListGatewayFeaturesResponseBodyData self = new ListGatewayFeaturesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListGatewayFeaturesResponseBodyData setItems(java.util.List<ListGatewayFeaturesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListGatewayFeaturesResponseBodyDataItems> getItems() {
            return this.items;
        }

    }

}
