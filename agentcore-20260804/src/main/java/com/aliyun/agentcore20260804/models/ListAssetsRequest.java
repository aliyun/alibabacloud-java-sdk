// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListAssetsRequest extends TeaModel {
    /**
     * <p>Filters assets by the original file name prefix. The maximum length is 255 characters. If you omit this parameter or leave it empty, no filtering is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>guide</p>
     */
    @NameInMap("fileNamePrefix")
    public String fileNamePrefix;

    /**
     * <p>The maximum number of assets to return per page. The maximum value is 100. If you omit this parameter or set it to 0, the default value 20 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The opaque nextToken returned in the previous response. It is a composite cursor based on the upload time and asset ID, and is bound to the resource scope and filter conditions. Do not pass this parameter for the first request. If you change the resource or filter conditions, start from the first page. Do not parse or modify the token. If you use a legacy or cross-scope token, an InvalidParameter error is returned. In this case, clear the token and query again. Overwriting an upload changes its sorting position, and pagination does not guarantee a cross-page snapshot.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-next-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Filters assets by their current processing status. If you omit this parameter, no filtering is applied. Deleted assets are not included in the list. If you set the status to DELETED, an empty list is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>COMPLETED</p>
     */
    @NameInMap("status")
    public String status;

    public static ListAssetsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAssetsRequest self = new ListAssetsRequest();
        return TeaModel.build(map, self);
    }

    public ListAssetsRequest setFileNamePrefix(String fileNamePrefix) {
        this.fileNamePrefix = fileNamePrefix;
        return this;
    }
    public String getFileNamePrefix() {
        return this.fileNamePrefix;
    }

    public ListAssetsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAssetsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAssetsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
