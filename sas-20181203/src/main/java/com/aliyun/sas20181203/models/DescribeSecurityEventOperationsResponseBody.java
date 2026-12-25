// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSecurityEventOperationsResponseBody extends TeaModel {
    /**
     * <p>The request ID. Alibaba Cloud generates a unique identifier for each request to help troubleshoot and locate issues.</p>
     * 
     * <strong>example:</strong>
     * <p>B7A2000F-497E-5DA0-B14D-615CD410DD7E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of details about the operations for handling the alert event.</p>
     */
    @NameInMap("SecurityEventOperationsResponse")
    public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse> securityEventOperationsResponse;

    public static DescribeSecurityEventOperationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSecurityEventOperationsResponseBody self = new DescribeSecurityEventOperationsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSecurityEventOperationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSecurityEventOperationsResponseBody setSecurityEventOperationsResponse(java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse> securityEventOperationsResponse) {
        this.securityEventOperationsResponse = securityEventOperationsResponse;
        return this;
    }
    public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse> getSecurityEventOperationsResponse() {
        return this.securityEventOperationsResponse;
    }

    public static class DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields extends TeaModel {
        /**
         * <p>The description of the whitelist configuration for precise defense.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Specifies whether the value of the current whitelisted field can be modified. Valid values:</p>
         * <ul>
         * <li><strong>CUSTOM</strong>: modifiable</li>
         * <li><strong>SYSTEM</strong>: not modifiable</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM</p>
         */
        @NameInMap("FillType")
        public String fillType;

        /**
         * <p>The maximum length of the value for the whitelist configuration of precise defense.</p>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        @NameInMap("MaxLength")
        public Integer maxLength;

        /**
         * <p>The minimum length of the value for the whitelist configuration of precise defense.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("MinLength")
        public Integer minLength;

        /**
         * <p>The name of the field that can be whitelisted for precise defense.</p>
         * 
         * <strong>example:</strong>
         * <p>pid</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Specifies whether the parameter is required. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: required</li>
         * <li><strong>false</strong>: not required</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Required")
        public Boolean required;

        /**
         * <p>The display name of the field to be whitelisted in the whitelist rule.</p>
         * 
         * <strong>example:</strong>
         * <p>pid</p>
         */
        @NameInMap("ShowName")
        public String showName;

        /**
         * <p>The display name of the field that can be whitelisted for precise defense.</p>
         * 
         * <strong>example:</strong>
         * <p>1791</p>
         */
        @NameInMap("ShowValue")
        public String showValue;

        /**
         * <p>The value of the field that can be whitelisted for precise defense.</p>
         * 
         * <strong>example:</strong>
         * <p>1791</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields build(java.util.Map<String, ?> map) throws Exception {
            DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields self = new DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields();
            return TeaModel.build(map, self);
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setFillType(String fillType) {
            this.fillType = fillType;
            return this;
        }
        public String getFillType() {
            return this.fillType;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setMaxLength(Integer maxLength) {
            this.maxLength = maxLength;
            return this;
        }
        public Integer getMaxLength() {
            return this.maxLength;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setMinLength(Integer minLength) {
            this.minLength = minLength;
            return this;
        }
        public Integer getMinLength() {
            return this.minLength;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setRequired(Boolean required) {
            this.required = required;
            return this;
        }
        public Boolean getRequired() {
            return this.required;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setShowName(String showName) {
            this.showName = showName;
            return this;
        }
        public String getShowName() {
            return this.showName;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setShowValue(String showValue) {
            this.showValue = showValue;
            return this;
        }
        public String getShowValue() {
            return this.showValue;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField extends TeaModel {
        /**
         * <p>The name of the field to be whitelisted in the configured whitelist rule.</p>
         * 
         * <strong>example:</strong>
         * <p>file path</p>
         */
        @NameInMap("FiledAliasName")
        public String filedAliasName;

        /**
         * <p>The field to be whitelisted in the configured whitelist rule.</p>
         * 
         * <strong>example:</strong>
         * <p>gmtModified</p>
         */
        @NameInMap("FiledName")
        public String filedName;

        /**
         * <p>The wildcard in the configured whitelist rule. Valid values:</p>
         * <ul>
         * <li><strong>contains</strong>: contains</li>
         * <li><strong>notContains</strong>: does not contain</li>
         * <li><strong>regex</strong>: regular expression</li>
         * <li><strong>strEqual</strong>: equals</li>
         * <li><strong>strNotEqual</strong>: does not equal</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>contains</p>
         */
        @NameInMap("MarkMisType")
        public String markMisType;

        /**
         * <p>The rule value of the configured whitelist rule.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-04-25 10:11:04</p>
         */
        @NameInMap("MarkMisValue")
        public String markMisValue;

        /**
         * <p>The specific operations supported for adding to the whitelist.</p>
         */
        @NameInMap("SupportedMisType")
        public java.util.List<String> supportedMisType;

        /**
         * <p>The UUID of the server where the alert event occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>3d6b4a75-c28f-447b-9142-38f6252c****</p>
         */
        @NameInMap("Uuid")
        public String uuid;

        public static DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField build(java.util.Map<String, ?> map) throws Exception {
            DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField self = new DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField();
            return TeaModel.build(map, self);
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField setFiledAliasName(String filedAliasName) {
            this.filedAliasName = filedAliasName;
            return this;
        }
        public String getFiledAliasName() {
            return this.filedAliasName;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField setFiledName(String filedName) {
            this.filedName = filedName;
            return this;
        }
        public String getFiledName() {
            return this.filedName;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField setMarkMisType(String markMisType) {
            this.markMisType = markMisType;
            return this;
        }
        public String getMarkMisType() {
            return this.markMisType;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField setMarkMisValue(String markMisValue) {
            this.markMisValue = markMisValue;
            return this;
        }
        public String getMarkMisValue() {
            return this.markMisValue;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField setSupportedMisType(java.util.List<String> supportedMisType) {
            this.supportedMisType = supportedMisType;
            return this;
        }
        public java.util.List<String> getSupportedMisType() {
            return this.supportedMisType;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField setUuid(String uuid) {
            this.uuid = uuid;
            return this;
        }
        public String getUuid() {
            return this.uuid;
        }

    }

    public static class DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource extends TeaModel {
        /**
         * <p>The name of the field to be whitelisted in the whitelist rule.</p>
         * 
         * <strong>example:</strong>
         * <p>file path</p>
         */
        @NameInMap("FiledAliasName")
        public String filedAliasName;

        /**
         * <p>The field to be whitelisted in the whitelist rule.</p>
         * 
         * <strong>example:</strong>
         * <p>gmtModified</p>
         */
        @NameInMap("FiledName")
        public String filedName;

        /**
         * <p>The rule value for configuring the whitelist rule.</p>
         * 
         * <strong>example:</strong>
         * <p>contains</p>
         */
        @NameInMap("MarkMisValue")
        public String markMisValue;

        /**
         * <p>The specific operations supported for adding to the whitelist.</p>
         */
        @NameInMap("SupportedMisType")
        public java.util.List<String> supportedMisType;

        public static DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource build(java.util.Map<String, ?> map) throws Exception {
            DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource self = new DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource();
            return TeaModel.build(map, self);
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource setFiledAliasName(String filedAliasName) {
            this.filedAliasName = filedAliasName;
            return this;
        }
        public String getFiledAliasName() {
            return this.filedAliasName;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource setFiledName(String filedName) {
            this.filedName = filedName;
            return this;
        }
        public String getFiledName() {
            return this.filedName;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource setMarkMisValue(String markMisValue) {
            this.markMisValue = markMisValue;
            return this;
        }
        public String getMarkMisValue() {
            return this.markMisValue;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource setSupportedMisType(java.util.List<String> supportedMisType) {
            this.supportedMisType = supportedMisType;
            return this;
        }
        public java.util.List<String> getSupportedMisType() {
            return this.supportedMisType;
        }

    }

    public static class DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse extends TeaModel {
        /**
         * <p>The list of whitelist configurations for precise defense.</p>
         */
        @NameInMap("MappingMarkFields")
        public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields> mappingMarkFields;

        /**
         * <p>The list of configurations for the <strong>advance_mark_mis_info</strong> operation.</p>
         */
        @NameInMap("MarkField")
        public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField> markField;

        /**
         * <p>The list of available configuration types for the whitelist operation.</p>
         */
        @NameInMap("MarkFieldsSource")
        public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource> markFieldsSource;

        /**
         * <p>The operation for handling the alert. Valid values:</p>
         * <ul>
         * <li><strong>block_ip</strong>: block</li>
         * <li><strong>advance_mark_mis_info</strong>: add to whitelist</li>
         * <li><strong>ignore</strong>: ignore</li>
         * <li><strong>manual_handled</strong>: manually handled</li>
         * <li><strong>kill_process</strong>: terminate process</li>
         * <li><strong>cleanup</strong>: deep scan and remove</li>
         * <li><strong>kill_and_quara</strong>: virus scan and removal</li>
         * <li><strong>disable_malicious_defense</strong>: disable malicious behavior defense</li>
         * <li><strong>client_problem_check</strong>: troubleshoot</li>
         * <li><strong>quara</strong>: quarantine</li>
         * <li><strong>defense_mark_mis_info</strong>: defend without notification</li>
         * <li><strong>rm_defense_mark_mis_info</strong>: enable message notification</li>
         * <li><strong>rm_mark_mis_info</strong>: remove from whitelist</li>
         * <li><strong>cancle_manual</strong>: cancel manual handling</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>advance_mark_mis_info</p>
         */
        @NameInMap("OperationCode")
        public String operationCode;

        /**
         * <p>The configuration of the sub-operation for handling the alert event.</p>
         * <blockquote>
         * <p>This parameter is required only when the value of <strong>OperationCode</strong> is <strong>kill_and_quara</strong> or <strong>block_ip</strong>. If <strong>OperationCode</strong> is set to other values, this parameter can be left empty.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;expireTime&quot;:1641566807783}</p>
         */
        @NameInMap("OperationParams")
        public String operationParams;

        /**
         * <p>Specifies whether the current edition of Security Center allows you to handle this alert. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: allowed</li>
         * <li><strong>false</strong>: not allowed</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("UserCanOperate")
        public Boolean userCanOperate;

        public static DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse build(java.util.Map<String, ?> map) throws Exception {
            DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse self = new DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse();
            return TeaModel.build(map, self);
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse setMappingMarkFields(java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields> mappingMarkFields) {
            this.mappingMarkFields = mappingMarkFields;
            return this;
        }
        public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMappingMarkFields> getMappingMarkFields() {
            return this.mappingMarkFields;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse setMarkField(java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField> markField) {
            this.markField = markField;
            return this;
        }
        public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkField> getMarkField() {
            return this.markField;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse setMarkFieldsSource(java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource> markFieldsSource) {
            this.markFieldsSource = markFieldsSource;
            return this;
        }
        public java.util.List<DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponseMarkFieldsSource> getMarkFieldsSource() {
            return this.markFieldsSource;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse setOperationCode(String operationCode) {
            this.operationCode = operationCode;
            return this;
        }
        public String getOperationCode() {
            return this.operationCode;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse setOperationParams(String operationParams) {
            this.operationParams = operationParams;
            return this;
        }
        public String getOperationParams() {
            return this.operationParams;
        }

        public DescribeSecurityEventOperationsResponseBodySecurityEventOperationsResponse setUserCanOperate(Boolean userCanOperate) {
            this.userCanOperate = userCanOperate;
            return this;
        }
        public Boolean getUserCanOperate() {
            return this.userCanOperate;
        }

    }

}
