// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class ListIndexFileDetailsShrinkRequest extends TeaModel {
    /**
     * <p>Filters the returned file detail list by file name. Default value: empty. This indicates that the results are not filtered by file name.</p>
     * 
     * <strong>example:</strong>
     * <p>Translation platform O&amp;M document</p>
     */
    @NameInMap("DocumentName")
    public String documentName;

    /**
     * <p>Filters the returned file list by file import status. Valid values:</p>
     * <ul>
     * <li>INSERT_ERROR: Index import failed.</li>
     * <li>RUNNING: Index building in progress.</li>
     * <li>DELETED: Deleted.</li>
     * <li>FINISH: Index built successfully.</li>
     * <li>PARSE_FAILED: Parsing failed.</li>
     * <li>DOC_PARSING: Parsing in progress.</li>
     * </ul>
     * <p>Default value: empty. This indicates that the results are not filtered by file import status.</p>
     * 
     * <strong>example:</strong>
     * <p>FINISH</p>
     */
    @NameInMap("DocumentStatus")
    public String documentStatus;

    /**
     * <p>Specifies whether to enable fuzzy match for file names. This parameter is used together with the <code>DocumentName</code> parameter. Valid values:</p>
     * <ul>
     * <li>true: Enables fuzzy match for the returned file list based on file names.</li>
     * <li>false: Disables fuzzy match and uses exact match based on file names.</li>
     * </ul>
     * <p>Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableNameLike")
    public String enableNameLike;

    /**
     * <p>The list of file IDs to query. You can specify up to 100 file IDs in a single query.</p>
     */
    @NameInMap("FileIds")
    public String fileIdsShrink;

    /**
     * <p>The knowledge base ID, which is the <code>Data.Id</code> value returned by the <strong>CreateIndex</strong> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>79c0alxxxx</p>
     */
    @NameInMap("IndexId")
    public String indexId;

    /**
     * <p>The page number to query. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>Specifies the number of files to return per page for a paged query. Maximum value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    public static ListIndexFileDetailsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIndexFileDetailsShrinkRequest self = new ListIndexFileDetailsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListIndexFileDetailsShrinkRequest setDocumentName(String documentName) {
        this.documentName = documentName;
        return this;
    }
    public String getDocumentName() {
        return this.documentName;
    }

    public ListIndexFileDetailsShrinkRequest setDocumentStatus(String documentStatus) {
        this.documentStatus = documentStatus;
        return this;
    }
    public String getDocumentStatus() {
        return this.documentStatus;
    }

    public ListIndexFileDetailsShrinkRequest setEnableNameLike(String enableNameLike) {
        this.enableNameLike = enableNameLike;
        return this;
    }
    public String getEnableNameLike() {
        return this.enableNameLike;
    }

    public ListIndexFileDetailsShrinkRequest setFileIdsShrink(String fileIdsShrink) {
        this.fileIdsShrink = fileIdsShrink;
        return this;
    }
    public String getFileIdsShrink() {
        return this.fileIdsShrink;
    }

    public ListIndexFileDetailsShrinkRequest setIndexId(String indexId) {
        this.indexId = indexId;
        return this;
    }
    public String getIndexId() {
        return this.indexId;
    }

    public ListIndexFileDetailsShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListIndexFileDetailsShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

}
