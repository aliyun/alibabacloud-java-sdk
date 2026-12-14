// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListArtifactsRequest extends TeaModel {
    /**
     * <p>Filters artifact files by type. Separate multiple types with commas to form a union. Valid values: image (images), document (documents), spreadsheet (spreadsheets), ppt (presentations), html (web pages), code (code), and other (others). If this parameter is not specified or is empty, no filtering by type is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>document,spreadsheet</p>
     */
    @NameInMap("fileTypes")
    public String fileTypes;

    /**
     * <p>Filters by a literal substring of the actual file name. Does not match paths or source names. Maximum length: 1024 characters. If this parameter is not specified or is an empty string, no filtering by file name is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>report</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of entries to return on a single page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor. Maximum length: 2048 characters. Do not specify this parameter for the first query. For subsequent queries, keep the filter conditions unchanged and pass the non-empty nextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListArtifactsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListArtifactsRequest self = new ListArtifactsRequest();
        return TeaModel.build(map, self);
    }

    public ListArtifactsRequest setFileTypes(String fileTypes) {
        this.fileTypes = fileTypes;
        return this;
    }
    public String getFileTypes() {
        return this.fileTypes;
    }

    public ListArtifactsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListArtifactsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListArtifactsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
