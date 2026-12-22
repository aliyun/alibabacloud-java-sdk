// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateEnumDimTableRequest extends TeaModel {
    /**
     * <p>Required. Pass this parameter as a JSON object. Specify at least one field to be modified. Fields that are not passed retain their original values. Example: {&quot;EnumValues&quot;:[{&quot;Value&quot;:&quot;1&quot;,&quot;Description&quot;:&quot;Valid&quot;},{&quot;Value&quot;:&quot;0&quot;,&quot;Description&quot;:&quot;Invalid&quot;}]}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateEnumDimTableRequestCommand command;

    /**
     * <p>Required. The ModelId of the enumeration dimension table. You can obtain this value from the DIM row in the response of CreateDimTable or ListLogicalTables. This parameter is only applicable to ENUM_DIM.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223501</p>
     */
    @NameInMap("ModelId")
    public Long modelId;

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
     * <p>The operator user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to pass the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static UpdateEnumDimTableRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEnumDimTableRequest self = new UpdateEnumDimTableRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEnumDimTableRequest setCommand(UpdateEnumDimTableRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateEnumDimTableRequestCommand getCommand() {
        return this.command;
    }

    public UpdateEnumDimTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public UpdateEnumDimTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateEnumDimTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateEnumDimTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateEnumDimTableRequestCommandEnumValues extends TeaModel {
        /**
         * <p>Required. The non-empty business meaning of the current enumeration value, such as &quot;Paid&quot;. Fill this in separately from the description of the dimension itself.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Value A</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Required. A non-empty and unique string for the enumeration value, such as &quot;1&quot;. When updating the description of an existing value, retain the original Value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        @NameInMap("Value")
        public String value;

        public static UpdateEnumDimTableRequestCommandEnumValues build(java.util.Map<String, ?> map) throws Exception {
            UpdateEnumDimTableRequestCommandEnumValues self = new UpdateEnumDimTableRequestCommandEnumValues();
            return TeaModel.build(map, self);
        }

        public UpdateEnumDimTableRequestCommandEnumValues setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateEnumDimTableRequestCommandEnumValues setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateEnumDimTableRequestCommand extends TeaModel {
        /**
         * <p>Optional. The business meaning. If omitted, the current description is retained. You can pass an empty string to clear it. Maximum length: 1,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a update</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters. Maximum length: 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>更新c21c3ac0ae</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. If omitted, the original values are retained. If passed, it must be non-empty and contain all values to be retained. Values not listed will be removed. Each item contains Value and Description, for example, [{&quot;Value&quot;:&quot;1&quot;,&quot;Description&quot;:&quot;Valid&quot;}].</p>
         */
        @NameInMap("EnumValues")
        public java.util.List<UpdateEnumDimTableRequestCommandEnumValues> enumValues;

        public static UpdateEnumDimTableRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateEnumDimTableRequestCommand self = new UpdateEnumDimTableRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateEnumDimTableRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateEnumDimTableRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateEnumDimTableRequestCommand setEnumValues(java.util.List<UpdateEnumDimTableRequestCommandEnumValues> enumValues) {
            this.enumValues = enumValues;
            return this;
        }
        public java.util.List<UpdateEnumDimTableRequestCommandEnumValues> getEnumValues() {
            return this.enumValues;
        }

    }

}
