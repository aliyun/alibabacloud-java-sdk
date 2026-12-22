// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateDimTableRequest extends TeaModel {
    /**
     * <p>Required. Pass as a JSON object. Example: {&quot;BizObjectId&quot;:101,&quot;Name&quot;:&quot;dim_customer&quot;,&quot;DisplayName&quot;:&quot;Customer Dimension&quot;,&quot;PeriodType&quot;:&quot;DAY&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public CreateDimTableRequestCommand command;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The operator ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the destination project. Basic mode operates on the production environment, and standard mode operates on the development environment. You do not need to specify Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static CreateDimTableRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDimTableRequest self = new CreateDimTableRequest();
        return TeaModel.build(map, self);
    }

    public CreateDimTableRequest setCommand(CreateDimTableRequestCommand command) {
        this.command = command;
        return this;
    }
    public CreateDimTableRequestCommand getCommand() {
        return this.command;
    }

    public CreateDimTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public CreateDimTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public CreateDimTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class CreateDimTableRequestCommandEnumValues extends TeaModel {
        /**
         * <p>Required. The non-empty business meaning of the current enumeration value, such as &quot;Paid&quot;. Enter this separately from the description of the dimension itself.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Value A</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. A non-empty and unique string for the enumeration value, such as &quot;1&quot;. Retain the original Value when updating the description of an existing value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateDimTableRequestCommandEnumValues build(java.util.Map<String, ?> map) throws Exception {
            CreateDimTableRequestCommandEnumValues self = new CreateDimTableRequestCommandEnumValues();
            return TeaModel.build(map, self);
        }

        public CreateDimTableRequestCommandEnumValues setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateDimTableRequestCommandEnumValues setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateDimTableRequestCommand extends TeaModel {
        /**
         * <p>Required. The ID of an online common, enumeration, or virtual business object in the current business unit. Do not pass a dimension table ID or a hierarchical business object.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>223387</p>
         */
        @NameInMap("BizObjectId")
        public Long bizObjectId;

        /**
         * <p>Optional. The business meaning.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0an</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. A non-empty Chinese name used for display in the product interface and search by name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>联调c21c3ac0an</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Required and non-empty for enumeration dimensions. Omit this parameter for common and virtual dimensions. Do not pass a non-empty list. Each item contains Value and Description. Example: [{&quot;Value&quot;:&quot;1&quot;,&quot;Description&quot;:&quot;Valid&quot;}].</p>
         */
        @NameInMap("EnumValues")
        public java.util.List<CreateDimTableRequestCommandEnumValues> enumValues;

        /**
         * <p>Required. The complete English name. Use the table naming conventions of the destination project, include the required prefixes, and avoid duplicating existing table names.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Required for common dimensions. Valid values: DAY, HOUR, and MINUTE. The actual valid values depend on the project settings. Enumeration and virtual dimensions only use DAY. We recommend that you omit this parameter for enumeration and virtual dimensions. Default value: DAY.</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PeriodType")
        public String periodType;

        public static CreateDimTableRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            CreateDimTableRequestCommand self = new CreateDimTableRequestCommand();
            return TeaModel.build(map, self);
        }

        public CreateDimTableRequestCommand setBizObjectId(Long bizObjectId) {
            this.bizObjectId = bizObjectId;
            return this;
        }
        public Long getBizObjectId() {
            return this.bizObjectId;
        }

        public CreateDimTableRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateDimTableRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateDimTableRequestCommand setEnumValues(java.util.List<CreateDimTableRequestCommandEnumValues> enumValues) {
            this.enumValues = enumValues;
            return this;
        }
        public java.util.List<CreateDimTableRequestCommandEnumValues> getEnumValues() {
            return this.enumValues;
        }

        public CreateDimTableRequestCommand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateDimTableRequestCommand setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

    }

}
