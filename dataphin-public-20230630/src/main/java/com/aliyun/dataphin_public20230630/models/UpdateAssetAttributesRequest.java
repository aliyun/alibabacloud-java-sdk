// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateAssetAttributesRequest extends TeaModel {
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
     * <p>The ID of the user who performs the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>The update command.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("UpdateCommand")
    public UpdateAssetAttributesRequestUpdateCommand updateCommand;

    public static UpdateAssetAttributesRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAssetAttributesRequest self = new UpdateAssetAttributesRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAssetAttributesRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateAssetAttributesRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateAssetAttributesRequest setUpdateCommand(UpdateAssetAttributesRequestUpdateCommand updateCommand) {
        this.updateCommand = updateCommand;
        return this;
    }
    public UpdateAssetAttributesRequestUpdateCommand getUpdateCommand() {
        return this.updateCommand;
    }

    public static class UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList extends TeaModel {
        /**
         * <p>The attribute code. The code is case-sensitive. You can query common attributes by calling GetAssetTypeAttributeCodes. The codes for the asset visibility scope options, user IDs, and user group IDs are shelve_view_scope_type, shelve_view_scope_user_ids, and shelve_view_scope_user_groups. The codes for the data profiling report visibility scope are profiling_report_view_scope_type, profiling_report_view_scope_user_ids, and profiling_report_view_scope_user_groups. The attribute code must match the AttributeCode returned by GetAssetTypeAttributeCodes.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>data_level</p>
         */
        @NameInMap("AttributeCode")
        public String attributeCode;

        /**
         * <p>The list of attribute values. Pass values for common attributes according to the original rules. Pass only one value for scope options. Both assets and reports support ALL_USERS_CAN_VIEW (visible to all users) and PART_USERS_CAN_VIEW (visible to some users). Only assets support PART_USERS_CAN_NOT_VIEW (invisible to some users). Only reports support ALL_USERS_CAN_NOT_VIEW (invisible to all users). The list for each group is replaced as a whole. Omitting the user or user group list is equivalent to passing an empty array [], which clears the corresponding list. For the partial users option, you must specify at least one user or user group, with a maximum of 500 items in total for each group. The all users option does not allow a non-empty list. For single-value attributes, pass one element. For multi-value attributes, you can pass multiple elements. Pass an empty array [] to clear the attribute value.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList self = new UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList();
            return TeaModel.build(map, self);
        }

        public UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList setAttributeCode(String attributeCode) {
            this.attributeCode = attributeCode;
            return this;
        }
        public String getAttributeCode() {
            return this.attributeCode;
        }

        public UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList extends TeaModel {
        /**
         * <p>The list of attributes to update. The same attribute code cannot be repeated. Asset and profiling report attributes are configured separately. When you modify one group, you must pass the scope options for that group. The unmodified group retains its original values.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("AttributeList")
        public java.util.List<UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList> attributeList;

        /**
         * <p>The globally unique identifier (GUID) of the asset. You can obtain the GUID by calling operations such as ListCatalogAssets and GetTableColumnByTableGuids.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>odps.project_a.table_orders</p>
         */
        @NameInMap("Guid")
        public String guid;

        public static UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList self = new UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList();
            return TeaModel.build(map, self);
        }

        public UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList setAttributeList(java.util.List<UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList> attributeList) {
            this.attributeList = attributeList;
            return this;
        }
        public java.util.List<UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateListAttributeList> getAttributeList() {
            return this.attributeList;
        }

        public UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList setGuid(String guid) {
            this.guid = guid;
            return this;
        }
        public String getGuid() {
            return this.guid;
        }

    }

    public static class UpdateAssetAttributesRequestUpdateCommand extends TeaModel {
        /**
         * <p>The list of asset attributes to update. You can update up to 50 assets at a time.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("AssetAttributeUpdateList")
        public java.util.List<UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList> assetAttributeUpdateList;

        public static UpdateAssetAttributesRequestUpdateCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetAttributesRequestUpdateCommand self = new UpdateAssetAttributesRequestUpdateCommand();
            return TeaModel.build(map, self);
        }

        public UpdateAssetAttributesRequestUpdateCommand setAssetAttributeUpdateList(java.util.List<UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList> assetAttributeUpdateList) {
            this.assetAttributeUpdateList = assetAttributeUpdateList;
            return this;
        }
        public java.util.List<UpdateAssetAttributesRequestUpdateCommandAssetAttributeUpdateList> getAssetAttributeUpdateList() {
            return this.assetAttributeUpdateList;
        }

    }

}
