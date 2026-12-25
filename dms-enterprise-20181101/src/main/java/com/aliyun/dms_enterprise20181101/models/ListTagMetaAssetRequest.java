// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ListTagMetaAssetRequest extends TeaModel {
    /**
     * <p>The parent MetaId of the asset.</p>
     * <ul>
     * <li>To retrieve the database list on the left side of the DataAgent data center, you do not need to specify this parameter.</li>
     * <li>To retrieve the table list of a specific database, set this parameter to the corresponding dbId.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("MetaParentId")
    public String metaParentId;

    /**
     * <p>The metadata type.</p>
     * <ul>
     * <li>To retrieve the database list, set this parameter to META_DATABASE.</li>
     * <li>To retrieve the table list of a specific database, set this parameter to META_TABLE.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>META_DATABASE</p>
     */
    @NameInMap("MetaType")
    public String metaType;

    /**
     * <p>The page number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The search keyword. Fuzzy search is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("SearchKey")
    public String searchKey;

    /**
     * <p>The tag name. To retrieve the database and table information in a DataAgent workspace, pass the value in the following format: <code>sys::DMS-DA::${DataAgentRegionId}::space:${DataAgentWorkspaceId}</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sys::DMS-DA::cn-hangzhou::space:abcde</p>
     */
    @NameInMap("TagName")
    public String tagName;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can obtain the tenant ID by hovering over the profile picture in the upper-right corner of the system. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static ListTagMetaAssetRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTagMetaAssetRequest self = new ListTagMetaAssetRequest();
        return TeaModel.build(map, self);
    }

    public ListTagMetaAssetRequest setMetaParentId(String metaParentId) {
        this.metaParentId = metaParentId;
        return this;
    }
    public String getMetaParentId() {
        return this.metaParentId;
    }

    public ListTagMetaAssetRequest setMetaType(String metaType) {
        this.metaType = metaType;
        return this;
    }
    public String getMetaType() {
        return this.metaType;
    }

    public ListTagMetaAssetRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListTagMetaAssetRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListTagMetaAssetRequest setSearchKey(String searchKey) {
        this.searchKey = searchKey;
        return this;
    }
    public String getSearchKey() {
        return this.searchKey;
    }

    public ListTagMetaAssetRequest setTagName(String tagName) {
        this.tagName = tagName;
        return this;
    }
    public String getTagName() {
        return this.tagName;
    }

    public ListTagMetaAssetRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
