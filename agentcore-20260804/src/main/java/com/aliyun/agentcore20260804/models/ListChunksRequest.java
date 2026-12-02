// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListChunksRequest extends TeaModel {
    /**
     * <p>Optional. If specified, only chunks in the current published generation of this asset are queried. If omitted, the entire knowledge base is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>asset-001</p>
     */
    @NameInMap("assetId")
    public String assetId;

    /**
     * <p>Specifies whether to filter chunks by enabling status. A value of true queries only enabled chunks. A value of false queries only disabled chunks. If omitted, chunks are not filtered by enabling status.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>Filters chunks by content keyword. The maximum length is 1,024 characters. This parameter is allowed only when assetId is specified. Otherwise, an InvalidParameter error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>Product documentation</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of records per page. Valid values: 0 to 100. If omitted or set to 0, the default value 20 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The next token returned in the previous response. The token is bound to the tenant, workspace, knowledge base, filter conditions, and sort order, and cannot be reused across different scopes. If assetId is specified, the token is also bound to the current publish result. If the publish result changes, a VersionConflict (409) error is returned. Cross-asset pagination is sorted by assetId and chunkSeq, and a full-base snapshot is not guaranteed.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-next-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListChunksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListChunksRequest self = new ListChunksRequest();
        return TeaModel.build(map, self);
    }

    public ListChunksRequest setAssetId(String assetId) {
        this.assetId = assetId;
        return this;
    }
    public String getAssetId() {
        return this.assetId;
    }

    public ListChunksRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public ListChunksRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListChunksRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListChunksRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
