// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TagMetaAssetRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable automatic creation of the label if it does not exist. Valid values:</p>
     * <ul>
     * <li>true: Enables automatic creation of the label.</li>
     * <li>false: Does not enable automatic creation of the label.</li>
     * </ul>
     * <p>Set the value to true in DataAgent scenarios.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CreateTagIfNotExists")
    public Boolean createTagIfNotExists;

    /**
     * <p>The list of table assets to which the tag is bound. Specify the list in JSON array format. Each element specifies a table by using MetaId.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("MetaItems")
    public java.util.List<TagMetaAssetRequestMetaItems> metaItems;

    /**
     * <p>The Asset Type to which the label is attached. Set the value to META_TABLE, which indicates a table asset.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>META_TABLE</p>
     */
    @NameInMap("MetaType")
    public String metaType;

    /**
     * <p>The tag name. In DataAgent workspace scenarios, use the following format: <code>sys::DMS-DA::${DataAgentRegionId}::space:${DataAgentWorkspaceId}</code>. DataAgentRegionId is the region ID of DataAgent, and DataAgentWorkspaceId is the workspace ID. Use the same TagName when adding and querying the database and table information of the same workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sys::DMS-DA::cn-hangzhou::space:2vv52gg2ooqqea518c2mp4dbq</p>
     */
    @NameInMap("TagName")
    public String tagName;

    /**
     * <p>Specifies whether to propagate the tag. Valid values:</p>
     * <ul>
     * <li>true: The tag of the table asset is propagated upward to the parent database.</li>
     * <li>false: The tag is not propagated.</li>
     * </ul>
     * <p>Set the value to true in DataAgent scenarios so that the parent database can be obtained by querying the database list through ListTagMetaAsset.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("TagSpread")
    public Boolean tagSpread;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static TagMetaAssetRequest build(java.util.Map<String, ?> map) throws Exception {
        TagMetaAssetRequest self = new TagMetaAssetRequest();
        return TeaModel.build(map, self);
    }

    public TagMetaAssetRequest setCreateTagIfNotExists(Boolean createTagIfNotExists) {
        this.createTagIfNotExists = createTagIfNotExists;
        return this;
    }
    public Boolean getCreateTagIfNotExists() {
        return this.createTagIfNotExists;
    }

    public TagMetaAssetRequest setMetaItems(java.util.List<TagMetaAssetRequestMetaItems> metaItems) {
        this.metaItems = metaItems;
        return this;
    }
    public java.util.List<TagMetaAssetRequestMetaItems> getMetaItems() {
        return this.metaItems;
    }

    public TagMetaAssetRequest setMetaType(String metaType) {
        this.metaType = metaType;
        return this;
    }
    public String getMetaType() {
        return this.metaType;
    }

    public TagMetaAssetRequest setTagName(String tagName) {
        this.tagName = tagName;
        return this;
    }
    public String getTagName() {
        return this.tagName;
    }

    public TagMetaAssetRequest setTagSpread(Boolean tagSpread) {
        this.tagSpread = tagSpread;
        return this;
    }
    public Boolean getTagSpread() {
        return this.tagSpread;
    }

    public TagMetaAssetRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public static class TagMetaAssetRequestMetaItems extends TeaModel {
        /**
         * <p>The identifier of the table asset. When MetaType is set to META_TABLE, the format is <code>dbId,tableFullName</code>, where dbId is the DMS database ID and tableFullName is the table name. For SQL Server tables, use <code>schema name.table name</code> as the tableFullName.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>67040567,slice_snapshot_intervals_2025_11_03</p>
         */
        @NameInMap("MetaId")
        public String metaId;

        public static TagMetaAssetRequestMetaItems build(java.util.Map<String, ?> map) throws Exception {
            TagMetaAssetRequestMetaItems self = new TagMetaAssetRequestMetaItems();
            return TeaModel.build(map, self);
        }

        public TagMetaAssetRequestMetaItems setMetaId(String metaId) {
            this.metaId = metaId;
            return this;
        }
        public String getMetaId() {
            return this.metaId;
        }

    }

}
